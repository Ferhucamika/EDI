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
               String message0;
               do {
                  if (!var5.hasNext()) {
                     if (!reponseMessageList.isEmpty()) {
                        date = new Date();
                        formatter = new SimpleDateFormat("dd-MM-yyyy-HH-mm-ss");
                        filename = "EDI856_" + formatter.format(date);
                        String column0 = StringUtils.rightPad("Business Partner", 20, "");
                        String column1 = StringUtils.rightPad("Outbound Delivery Id", 15, "");
                        (new StringBuilder()).append(column0).append(column1).toString();
                        Iterator var25 = reponseMessageList.iterator();

                        while(var25.hasNext()) {
                           message0 = (String)var25.next();
                           LogWriter.writeTextFile(message0, filename, System.getProperty("user.dir") + "/integrationHome/fileprocessing/edi856/log/" + filename + ".txt");
                        }
                     }

                     return;
                  }

                  customOBDI = (CustomOutboundDeliveryQueryByElementsSimpleByConfirmation)var5.next();
                  EDI856StandardODIRequestHandler edi856StandardODIRequestHandler = new EDI856StandardODIRequestHandler();
                  System.out.println(customOBDI.getOutboundDeliveryID().getValue());
                  StandardODIResponse = edi856StandardODIRequestHandler.readRequestStandardOdi(customOBDI.getOutboundDeliveryUUID().getValue());
               } while(StandardODIResponse.getOutboundDelivery().size() <= 0);

               String message1;
               String id;
               if (((ODByIDResponse)StandardODIResponse.getOutboundDelivery().get(0)).isEnableASN() == null) {
                  CustomOutboundDeliveryReadByIDResponseMessageSync readResponse = edi856CustomODIRequestHander.ODIReadRequestHandler(customOBDI.getOutboundDeliveryID().getValue());
                  EDI856ResponseXMLFile responseXMLFile = new EDI856ResponseXMLFile();
                  responseXMLFile.fileCreation(StandardODIResponse, customOBDI.getOutboundDeliveryID().getValue(), readResponse);
                  FtpConnection ftpConnection = new FtpConnection();
                  message1 = ((ODByIDResponse)StandardODIResponse.getOutboundDelivery().get(0)).getTradingPartnerId();
                  ftpConnection.FtpServerConn856(message1);
                  TimeUnit.SECONDS.sleep(10L);
                  id = customOBDI.getOutboundDeliveryID().getValue();
                  edi856CustomODIRequestHander.ODIUpdateRequestHandler(id);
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
                  reponseMessageList.add(message);
                  TimeUnit.SECONDS.sleep(10L);
               } else {
                  String id = customOBDI.getOutboundDeliveryID().getValue();
                  edi856CustomODIRequestHander.ODIUpdateRequestHandler(id);
                  message0 = StringUtils.rightPad(((ODByIDResponse)StandardODIResponse.getOutboundDelivery().get(0)).getID().getValue(), 20, "");
                  message1 = StringUtils.rightPad("Outbound delivery is not enabled for ASN", 15, "");
                  id = message0 + message1;
                  reponseMessageList.add(id);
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
