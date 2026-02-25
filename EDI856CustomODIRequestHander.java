/* Decompiler 7ms, total 118ms, lines 66 */
package com.erplogic.sps.shipment.edi856;

import com.erplogic.sps.common.utilities.PropertyFileHandler;
import com.erplogic.sps.common.utilities.SoapWebServiceConnection;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryQueryByElementsSimpleByConfirmationMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryQueryByElementsSimpleByRequest;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryQueryByElementsSimpleByRequestMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryQueryByElementsSimpleByRequestSelectionByIsProcessed;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryReadByIDQuery;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryReadByIDQueryMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryReadByIDResponseMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryUpdateConfirmationMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryUpdateRequest;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryUpdateRequestMessageSync;
import com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage;
import com.sap.xi.ap.common.gdt.BusinessTransactionDocumentID;
import com.sap.xi.ap.common.gdt.QueryProcessingConditions;

public class EDI856CustomODIRequestHander {
   CustomOutboundDeliveryQueryByElementsSimpleByConfirmationMessageSync response;
   CustomOutboundDeliveryReadByIDResponseMessageSync readResponse = null;
   CustomOutboundDeliveryUpdateConfirmationMessageSync updateResponse = null;

   public CustomOutboundDeliveryQueryByElementsSimpleByConfirmationMessageSync ODIQueryRequestHander() throws StandardFaultMessage {
      CustomOutboundDeliveryQueryByElementsSimpleByRequestSelectionByIsProcessed selectionByIsprocessed = new CustomOutboundDeliveryQueryByElementsSimpleByRequestSelectionByIsProcessed();
      selectionByIsprocessed.setInclusionExclusionCode("I");
      selectionByIsprocessed.setIntervalBoundaryTypeCode("1");
      selectionByIsprocessed.setLowerBoundaryIsProcessed(false);
      CustomOutboundDeliveryQueryByElementsSimpleByRequest simpleByRequest = new CustomOutboundDeliveryQueryByElementsSimpleByRequest();
      simpleByRequest.getSelectionByIsProcessed().add(selectionByIsprocessed);
      QueryProcessingConditions processingConditions = new QueryProcessingConditions();
      processingConditions.setQueryHitsUnlimitedIndicator(false);
      CustomOutboundDeliveryQueryByElementsSimpleByRequestMessageSync CustomODIrequest = new CustomOutboundDeliveryQueryByElementsSimpleByRequestMessageSync();
      CustomODIrequest.setCustomOutboundDeliverySimpleSelectionBy(simpleByRequest);
      CustomODIrequest.setProcessingConditions(processingConditions);
      SoapWebServiceConnection webServiceConnection = new SoapWebServiceConnection(PropertyFileHandler.PROPERTY_OBJECT.getProperty("EDI_856_CUSTOM_QUERY_ODI_URL"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("HMS_WEBSERVICE_USERNAME"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("HMS_WEBSERVICE_PASSWORD"), "EDI_856_CUSTOM_QUERY_ODI");
      this.response = webServiceConnection.CustomQueryODI(CustomODIrequest);
      return this.response;
   }

   public CustomOutboundDeliveryReadByIDResponseMessageSync ODIReadRequestHandler(String customOBDIID) throws StandardFaultMessage {
      BusinessTransactionDocumentID OBDIID = new BusinessTransactionDocumentID();
      OBDIID.setValue(customOBDIID);
      CustomOutboundDeliveryReadByIDQuery readByIDQuery = new CustomOutboundDeliveryReadByIDQuery();
      readByIDQuery.setOutboundDeliveryID(OBDIID);
      CustomOutboundDeliveryReadByIDQueryMessageSync readRequest = new CustomOutboundDeliveryReadByIDQueryMessageSync();
      readRequest.setCustomOutboundDelivery(readByIDQuery);
      SoapWebServiceConnection webServiceConnection = new SoapWebServiceConnection(PropertyFileHandler.PROPERTY_OBJECT.getProperty("EDI_856_CUSTOM_QUERY_ODI_URL"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("HMS_WEBSERVICE_USERNAME"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("HMS_WEBSERVICE_PASSWORD"), "EDI_856_CUSTOM_QUERY_ODI");
      this.readResponse = webServiceConnection.CustomReadODI(readRequest);
      return this.readResponse;
   }

   public CustomOutboundDeliveryUpdateConfirmationMessageSync ODIUpdateRequestHandler(String customOBDIID) throws StandardFaultMessage {
      BusinessTransactionDocumentID OBDIID = new BusinessTransactionDocumentID();
      OBDIID.setValue(customOBDIID);
      CustomOutboundDeliveryUpdateRequest updateRequest = new CustomOutboundDeliveryUpdateRequest();
      updateRequest.setOutboundDeliveryID(OBDIID);
      updateRequest.setIsProcessed(true);
      CustomOutboundDeliveryUpdateRequestMessageSync updateReq = new CustomOutboundDeliveryUpdateRequestMessageSync();
      updateReq.setCustomOutboundDelivery(updateRequest);
      SoapWebServiceConnection webServiceConnection = new SoapWebServiceConnection(PropertyFileHandler.PROPERTY_OBJECT.getProperty("EDI_856_CUSTOM_QUERY_ODI_URL"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("HMS_WEBSERVICE_USERNAME"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("HMS_WEBSERVICE_PASSWORD"), "EDI_856_CUSTOM_QUERY_ODI");
      this.updateResponse = webServiceConnection.CustomUpadeODI(updateReq);
      return this.updateResponse;
   }
}
