/* Decompiler 15ms, total 123ms, lines 54 */
package com.erplogic.sps.common.utilities;

import com.erplogic.sps.po.edi850.EDI850RequestHandler;
import com.sap.xi.a1s.global.CustomerByElementsQueryMessageSync;
import com.sap.xi.a1s.global.CustomerResponseMessageSync;
import com.sap.xi.a1s.global.CustomerSelectionByElements;
import com.sap.xi.a1s.global.StandardFaultMessage;
import com.sap.xi.ap.common.gdt.QueryProcessingConditions;
import com.sap.xi.ap.common.global.SelectionByName;
import com.sap.xi.extensibility.global.ExtSelectionByLongText;
import java.util.logging.Level;
import java.util.logging.Logger;

public class QueryCustomer {
   public CustomerResponseMessageSync QueryCustomerBasedOnTradingPartnerId(String tradingPartnerId, String EDIBrand) {
      CustomerResponseMessageSync CustomerMasterDataResponse = null;

      try {
         SelectionByName selectionByName = new SelectionByName();
         selectionByName.setInclusionExclusionCode(PropertyFileHandler.PROPERTY_OBJECT.getProperty("850_INCLUSION_EXCLUSION_CODE"));
         selectionByName.setIntervalBoundaryTypeCode(PropertyFileHandler.PROPERTY_OBJECT.getProperty("850_INTERVAL_BOUNDARY_TYPE_CODE"));
         selectionByName.setLowerBoundaryName(tradingPartnerId);
         ExtSelectionByLongText extSelectionByText = new ExtSelectionByLongText();
         extSelectionByText.getSelectionByText().add(selectionByName);
         SelectionByName EDIBrandselectionByName = new SelectionByName();
         ExtSelectionByLongText EDIBrandextSelectionByText = new ExtSelectionByLongText();
         if (!EDIBrand.isEmpty()) {
            EDIBrandselectionByName.setInclusionExclusionCode(PropertyFileHandler.PROPERTY_OBJECT.getProperty("850_INCLUSION_EXCLUSION_CODE"));
            EDIBrandselectionByName.setIntervalBoundaryTypeCode(PropertyFileHandler.PROPERTY_OBJECT.getProperty("850_INTERVAL_BOUNDARY_TYPE_CODE"));
            EDIBrandselectionByName.setLowerBoundaryName(EDIBrand);
            EDIBrandextSelectionByText.getSelectionByText().add(EDIBrandselectionByName);
         }

         CustomerSelectionByElements customerSelectionByElements = new CustomerSelectionByElements();
         customerSelectionByElements.setTradingPartnerIdEA8AE8AUBVHCSXVYS0FJ1R3ON(extSelectionByText);
         if (!EDIBrand.isEmpty()) {
            customerSelectionByElements.setEDIBrandEA8AE8AUBVHCSXVYS0FJ1R3ON(EDIBrandextSelectionByText);
         }

         QueryProcessingConditions customerQueryProcessingConition = new QueryProcessingConditions();
         customerQueryProcessingConition.setQueryHitsUnlimitedIndicator(false);
         CustomerByElementsQueryMessageSync CustomerQueryByElements = new CustomerByElementsQueryMessageSync();
         CustomerQueryByElements.setCustomerSelectionByElements(customerSelectionByElements);
         CustomerQueryByElements.setProcessingConditions(customerQueryProcessingConition);
         SoapWebServiceConnection webserviceCall = new SoapWebServiceConnection(PropertyFileHandler.PROPERTY_OBJECT.getProperty("850_WEBSERVICE_QUERY_CUSTOMER"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("HMS_WEBSERVICE_USERNAME"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("HMS_WEBSERVICE_PASSWORD"), "EDI_850_Query_Customer");
         CustomerMasterDataResponse = webserviceCall.QueryCustomerIn(CustomerQueryByElements);
      } catch (StandardFaultMessage var12) {
         Logger.getLogger(EDI850RequestHandler.class.getName()).log(Level.SEVERE, (String)null, var12);
      }

      return CustomerMasterDataResponse;
   }
}
