/* Decompiler 57ms, total 200ms, lines 124 */
package com.erplogic.sps.shipment.edi856;

import com.erplog.sps.ftpaccess.FtpConnection;
import com.erplogic.sps.common.utilities.LogWriter;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryQueryByElementsSimpleByConfirmation;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryQueryByElementsSimpleByConfirmationMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryReadByIDResponseMessageSync;
import com.sap.xi.a1s.global.ODByIDResponse;
import com.sap.xi.a1s.global.ODByIDResponseMessageSync;
import com.sap.xi.a1s.global.OutboundDeliveryByIDResponseVendorPartyUsedAddressOrganisationName;
import com.sap.xi.a1s.global.StandardFaultMessage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.xml.bind.JAXBException;
import org.apache.commons.lang.StringUtils;

public class Edi856MainProcess {
   public static void main(String[] args) throws JAXBException, StandardFaultMessage, com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage, InterruptedException {
      String filename = "";
      ArrayList<String> reponseMessageList = new ArrayList();
      EDI856CustomODIRequestHander edi856CustomODIRequestHander = new EDI856CustomODIRequestHander();
      CustomOutboundDeliveryQueryByElementsSimpleByConfirmationMessageSync response = edi856CustomODIRequestHander.ODIQueryRequestHander();
      Date date;
      SimpleDateFormat formatter;
      if (!response.getCustomOutboundDelivery().isEmpty()) {
         Iterator var5 = response.getCustomOutboundDelivery().iterator();

         while(true) {
            while(true) {
               CustomOutboundDeliveryQueryByElementsSimpleByConfirmation customOBDI;
               ODByIDResponseMessageSync StandardODIResponse;
               do {
                  if (!var5.hasNext()) {
                     if (!reponseMessageList.isEmpty()) {
                        date = new Date();
                        formatter = new SimpleDateFormat("dd-MM-yyyy-HH-mm-ss");
                        filename = "EDI856_" + formatter.format(date);
                        // FIX #4: build header string and write it into the log file
                        String column0 = StringUtils.rightPad("Business Partner", 20, "");
                        String column1 = StringUtils.rightPad("Outbound Delivery Id", 15, "");
                        String header = column0 + column1;
                        LogWriter.writeTextFile(header, filename, System.getProperty("user.dir") + "/integrationHome/fileprocessing/edi856/log/" + filename + ".txt");
                        Iterator var25 = reponseMessageList.iterator();

                        while(var25.hasNext()) {
                           String msg = (String)var25.next();
                           LogWriter.writeTextFile(msg, filename, System.getProperty("user.dir") + "/integrationHome/fileprocessing/edi856/log/" + filename + ".txt");
                        }
                     }

                     return;
                  }

                  customOBDI = (CustomOutboundDeliveryQueryByElementsSimpleByConfirmation)var5.next();
                  EDI856StandardODIRequestHandler edi856StandardODIRequestHandler = new EDI856StandardODIRequestHandler();
                  System.out.println(customOBDI.getOutboundDeliveryID().getValue());
                  StandardODIResponse = edi856StandardODIRequestHandler.readRequestStandardOdi(customOBDI.getOutboundDeliveryUUID().getValue());
               } while(StandardODIResponse.getOutboundDelivery().size() <= 0);

               String id = customOBDI.getOutboundDeliveryID().getValue();

               // FIX #1: original code triggered processing when isEnableASN() == null (missing/unset),
               // which is backwards. Process only when ASN is explicitly enabled (non-null and true).
               Boolean enableASN = ((ODByIDResponse)StandardODIResponse.getOutboundDelivery().get(0)).isEnableASN();
               if (enableASN != null && enableASN) {
                  CustomOutboundDeliveryReadByIDResponseMessageSync readResponse = edi856CustomODIRequestHander.ODIReadRequestHandler(id);
                  EDI856ResponseXMLFile responseXMLFile = new EDI856ResponseXMLFile();
                  responseXMLFile.fileCreation(StandardODIResponse, id, readResponse);
                  FtpConnection ftpConnection = new FtpConnection();
                  String tradingPartnerId = ((ODByIDResponse)StandardODIResponse.getOutboundDelivery().get(0)).getTradingPartnerId();
                  // NOTE: FtpServerConn856 currently ignores the accountname parameter;
                  // partner-specific FTP routing should be added inside that method.
                  ftpConnection.FtpServerConn856(tradingPartnerId);
                  TimeUnit.SECONDS.sleep(10L);

                  // FIX #2: collect AccountName and build log entry BEFORE marking as processed,
                  // so the record is not permanently flagged if an exception occurs here.
                  String AccountName = "";
                  if (StandardODIResponse.getOutboundDelivery() != null) {
                     Iterator var16 = StandardODIResponse.getOutboundDelivery().iterator();

                     label66:
                     while(true) {
                        ODByIDResponse outboundDel;
                        do {
                           if (!var16.hasNext()) {
                              break label66;
                           }

                           outboundDel = (ODByIDResponse)var16.next();
                        } while(outboundDel.getProductRecipientParty().getUsedAddress().getOrganisationName() == null);

                        Iterator var18 = outboundDel.getProductRecipientParty().getUsedAddress().getOrganisationName().iterator();

                        while(var18.hasNext()) {
                           OutboundDeliveryByIDResponseVendorPartyUsedAddressOrganisationName name = (OutboundDeliveryByIDResponseVendorPartyUsedAddressOrganisationName)var18.next();
                           if (name.getName() != null && name.getName().getFirstLineName() != null) {
                              AccountName = name.getName().getFirstLineName();
                           }
                        }
                     }
                  }

                  String message0 = StringUtils.rightPad(AccountName, 20, "");
                  String message1 = StringUtils.rightPad(id, 15, "");
                  String message = message0 + message1;
                  // FIX #2: update only after log entry is ready
                  edi856CustomODIRequestHander.ODIUpdateRequestHandler(id);
                  reponseMessageList.add(message);
                  // FIX #5: removed redundant second 10-second sleep (was sleeping 20s total per delivery)
               } else {
                  // Delivery not enabled for ASN — log it and mark as processed
                  String message0 = StringUtils.rightPad(((ODByIDResponse)StandardODIResponse.getOutboundDelivery().get(0)).getID().getValue(), 20, "");
                  String message1 = StringUtils.rightPad("Outbound delivery is not enabled for ASN", 15, "");
                  String logEntry = message0 + message1;
                  // FIX #2: build log entry before calling update
                  edi856CustomODIRequestHander.ODIUpdateRequestHandler(id);
                  reponseMessageList.add(logEntry);
               }
            }
         }
      } else if (response.getProcessingConditions() != null) {
         date = new Date();
         formatter = new SimpleDateFormat("dd-MM-yyyy-HH-mm-ss");
         filename = "EDI856 " + formatter.format(date);
         LogWriter.writeTextFile(filename + " Outbound query result count : " + response.getProcessingConditions().getReturnedQueryHitsNumberValue(), "result", System.getProperty("user.dir") + "/integrationHome/fileprocessing/edi856/log/Result.txt");
      }

   }
}
