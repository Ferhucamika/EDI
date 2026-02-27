/* Decompiler 2116ms, total 2283ms, lines 731 */
package com.erplogic.sps.shipment.edi856;

import com.erplogic.sps.common.utilities.LogWriter;
import com.erplogic.sps.common.utilities.QueryCustomer;
import com.erplogic.sps.po.edi850.EDI850RequestHandler;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryReadByIDResponseItem;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryReadByIDResponseMessageSync;
import com.sap.xi.a1s.global.AccessTextCollectionText;
import com.sap.xi.a1s.global.CopyOfOutboundDeliveryByIDResponseItem;
import com.sap.xi.a1s.global.CustomerReponseCustomer;
import com.sap.xi.a1s.global.CustomerReponseCustomerContactPerson;
import com.sap.xi.a1s.global.CustomerResponseMessageSync;
import com.sap.xi.a1s.global.MaterialByElementsResponseMaterialCustomerPartNumber;
import com.sap.xi.a1s.global.MaterialByElementsResponseMaterialGlobaldTradeItemNumber;
import com.sap.xi.a1s.global.MaterialByElementsResponseMaterialSync;
import com.sap.xi.a1s.global.MaterialByElementsResponseMessageSync;
import com.sap.xi.a1s.global.ODByIDResponse;
import com.sap.xi.a1s.global.ODByIDResponseMessageSync;
import com.sap.xi.a1s.global.OutboundDeliveryByIDResponseItemBusinessTransactionDocumentReference;
import com.sap.xi.a1s.global.OutboundDeliveryByIDResponseShipToLocationLocationDescription;
import com.sap.xi.a1s.global.OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress;
import com.sap.xi.a1s.global.SalesOrderByElementsResponse;
import com.sap.xi.a1s.global.SalesOrderByElementsResponseItem;
import com.sap.xi.a1s.global.SalesOrderByElementsResponseMessageSync;
import com.spscommerce.rsx.ItemLevel;
import com.spscommerce.rsx.OrderLevel;
import com.spscommerce.rsx.PackLevel;
import com.spscommerce.rsx.Shipment;
import com.spscommerce.rsx.Shipments;
import com.spscommerce.rsx.Summary;
import com.spscommerce.rsx.ItemLevel.Dates;
import com.spscommerce.rsx.ItemLevel.ProductOrItemDescription;
import com.spscommerce.rsx.ItemLevel.ShipmentLine;
import com.spscommerce.rsx.ItemLevel.Subline;
import com.spscommerce.rsx.ItemLevel.Subline.SublineItemDetail;
import com.spscommerce.rsx.OrderLevel.OrderHeader;
import com.spscommerce.rsx.PackLevel.Pack;
import com.spscommerce.rsx.PackLevel.PalletInformation;
import com.spscommerce.rsx.PackLevel.PhysicalDetails;
import com.spscommerce.rsx.Shipment.Header;
import com.spscommerce.rsx.Shipment.Meta;
import com.spscommerce.rsx.Shipment.Header.Address;
import com.spscommerce.rsx.Shipment.Header.CarrierInformation;
import com.spscommerce.rsx.Shipment.Header.Contacts;
import com.spscommerce.rsx.Shipment.Header.Notes;
import com.spscommerce.rsx.Shipment.Header.QuantityAndWeight;
import com.spscommerce.rsx.Shipment.Header.References;
import com.spscommerce.rsx.Shipment.Header.ShipmentHeader;
import java.io.File;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.PropertyException;

public class EDI856ResponseXMLFile {
   private Contacts shipmentContacts;
   private Address shipmentToAddress;
   private SalesOrderByElementsResponseMessageSync saleOrder;
   private String productID;

   public void fileCreation(ODByIDResponseMessageSync readMODIResponse, String OBDIid, CustomOutboundDeliveryReadByIDResponseMessageSync readResponse) throws JAXBException {
      Date date;
      SimpleDateFormat formatter;
      try {
         EDI850RequestHandler edi850RequestHandler = new EDI850RequestHandler();
         date = null;
         formatter = null;
         if (readMODIResponse.getOutboundDelivery() != null) {
            Iterator var54 = readMODIResponse.getOutboundDelivery().iterator();

            while(var54.hasNext()) {
               ODByIDResponse od = (ODByIDResponse)var54.next();
               ShipmentHeader shipmentHeader = new ShipmentHeader();
               if (od.getTradingPartnerId() != null) {
                  shipmentHeader.setTradingPartnerId(od.getTradingPartnerId());
               }

               if (od.getThirdPartyTracking() != null) {
                  shipmentHeader.setShipmentIdentification(od.getThirdPartyTracking());
               }

               // FIX #7: guard the entire null chain before accessing getValue()
               if (od.getShippingPeriod() != null
                     && od.getShippingPeriod().getDateTimePeriod() != null
                     && od.getShippingPeriod().getDateTimePeriod().getStartDateTime() != null
                     && od.getShippingPeriod().getDateTimePeriod().getStartDateTime().getValue() != null) {
                  shipmentHeader.setShipDate(od.getShippingPeriod().getDateTimePeriod().getStartDateTime().getValue());
                  shipmentHeader.setShipmentTime(od.getShippingPeriod().getDateTimePeriod().getStartDateTime().getValue());
                  shipmentHeader.setCurrentScheduledDeliveryDate(od.getShippingPeriod().getDateTimePeriod().getStartDateTime().getValue());
               }

               if (od.getTsetPurposeCode1() != null) {
                  shipmentHeader.setTsetPurposeCode(od.getTsetPurposeCode1());
               } else {
                  shipmentHeader.setTsetPurposeCode("00");
               }

               if (od.getSystemAdministrativeData().getCreationDateTime() != null) {
                  shipmentHeader.setShipNoticeTime(od.getSystemAdministrativeData().getCreationDateTime());
                  shipmentHeader.setShipNoticeDate(od.getSystemAdministrativeData().getCreationDateTime());
               }

               if (od.getASNStructureCode() != null) {
                  shipmentHeader.setASNStructureCode(od.getASNStructureCode());
               }

               if (od.getBillOfLading() != null) {
                  shipmentHeader.setBillOfLadingNumber(od.getBillOfLading());
               }

               References shipmentReferences = new References();
               if (od.getReferenceQual() != null) {
                  shipmentReferences.setReferenceQual(od.getReferenceQual());
               }

               if (od.getReferenceID() != null) {
                  shipmentReferences.setReferenceID(od.getReferenceID());
               }

               Notes notes = new Notes();
               if (od.getTextCollection() != null && ((AccessTextCollectionText)od.getTextCollection().getText().get(0)).getTextContent().getText().getValue() != null) {
                  notes.setNoteCode(((AccessTextCollectionText)od.getTextCollection().getText().get(0)).getTextContent().getText().getValue());
               }

               String accountNameAmikaKohls = "";
               String accountNameAmazonLuxuryBeauty = "";
               String ContactName = "";
               String givenName = "";
               StringBuilder familyName = new StringBuilder();
               QueryCustomer queryCustomerBasedTP = new QueryCustomer();
               CustomerResponseMessageSync responseToIdentifyBP = queryCustomerBasedTP.QueryCustomerBasedOnTradingPartnerId(od.getTradingPartnerId(), "");
               if (responseToIdentifyBP != null) {
                  Iterator var17 = responseToIdentifyBP.getCustomer().iterator();

                  label453:
                  while(var17.hasNext()) {
                     CustomerReponseCustomer customer = (CustomerReponseCustomer)var17.next();
                     if (customer.getInternalID() != null) {
                        Iterator var19;
                        CustomerReponseCustomerContactPerson name;
                        if (customer.getInternalID().equalsIgnoreCase("C1093")) {
                           accountNameAmazonLuxuryBeauty = customer.getInternalID();
                           if (customer.getContactPerson() == null) {
                              break;
                           }

                           var19 = customer.getContactPerson().iterator();

                           do {
                              if (!var19.hasNext()) {
                                 break label453;
                              }

                              name = (CustomerReponseCustomerContactPerson)var19.next();
                              if (name.getGivenName() != null) {
                                 givenName = name.getGivenName();
                              }

                              if (name.getFamilyName() != null) {
                                 familyName = new StringBuilder(name.getFamilyName());
                              }
                           } while(name.isDefaultContactPersonIndicator() == null || !name.isDefaultContactPersonIndicator());

                           ContactName = String.valueOf(familyName.insert(0, givenName + " "));
                           break;
                        }

                        if (customer.getInternalID().equalsIgnoreCase("1006662")) {
                           accountNameAmikaKohls = customer.getInternalID();
                           if (customer.getContactPerson() == null) {
                              break;
                           }

                           var19 = customer.getContactPerson().iterator();

                           do {
                              if (!var19.hasNext()) {
                                 break label453;
                              }

                              name = (CustomerReponseCustomerContactPerson)var19.next();
                              if (name.getGivenName() != null) {
                                 givenName = name.getGivenName();
                              }

                              if (name.getFamilyName() != null) {
                                 familyName = new StringBuilder(name.getFamilyName());
                              }
                           } while(name.isDefaultContactPersonIndicator() == null || !name.isDefaultContactPersonIndicator());

                           ContactName = String.valueOf(familyName.insert(0, givenName + " "));
                           break;
                        }
                     }
                  }
               }

               Contacts shipmentContacts = new Contacts();
               shipmentContacts.setContactTypeCode("IC");
               if (!ContactName.isEmpty()) {
                  shipmentContacts.setContactName(ContactName);
               }

               Address shipmentToAddress = new Address();
               shipmentToAddress.setAddressTypeCode("ST");
               if (accountNameAmazonLuxuryBeauty.equalsIgnoreCase("C1093")) {
                  shipmentToAddress.setLocationCodeQualifier("UL");
               } else {
                  shipmentToAddress.setLocationCodeQualifier(od.getLocationcodequalifier());
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getCityName() != null) {
                  shipmentToAddress.setAddressLocationNumber(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getCityName());
               }

               if (od.getAddressName() != null) {
                  shipmentToAddress.setAddressName(od.getAddressName());
               }

               if (od.getShipToLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddressDescription() != null) {
                  shipmentToAddress.setAddressAlternateName(od.getShipToLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddressDescription());
               }

               if (od.getShipToLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddress().getFirstLineDescription() != null) {
                  shipmentToAddress.setAddress1(od.getShipToLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddress().getFirstLineDescription());
               }

               if (od.getShipToLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddress().getThirdLineDescription() != null) {
                  shipmentToAddress.setAddress3(od.getShipToLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddress().getThirdLineDescription());
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getCityName() != null) {
                  shipmentToAddress.setCity(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getCityName());
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getRegionCode().getValue() != null) {
                  shipmentToAddress.setState(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getRegionCode().getValue());
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getStreetPostalCode() != null) {
                  shipmentToAddress.setPostalCode(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getStreetPostalCode());
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getCountryCode() != null) {
                  shipmentToAddress.setCountry(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getCountryCode());
               }

               com.spscommerce.rsx.Shipment.Header.Address.Contacts addressToContacts = new com.spscommerce.rsx.Shipment.Header.Address.Contacts();
               addressToContacts.setContactTypeCode("SD");
               if (!ContactName.isEmpty()) {
                  addressToContacts.setContactName(ContactName);
               }

               if (od.getShipToLocation() != null && od.getShipToLocation().getLocation() != null && od.getShipToLocation().getLocation().getDescription() != null && !od.getShipToLocation().getLocation().getDescription().isEmpty() && ((OutboundDeliveryByIDResponseShipToLocationLocationDescription)od.getShipToLocation().getLocation().getDescription().get(0)).getDescription().getValue() != null) {
                  addressToContacts.setContactName(((OutboundDeliveryByIDResponseShipToLocationLocationDescription)od.getShipToLocation().getLocation().getDescription().get(0)).getDescription().getValue());
               }

               Address shipmentFromAddress = new Address();
               shipmentFromAddress.setAddressTypeCode("SF");
               if (od.getLocationcodequalifier() != null) {
                  shipmentFromAddress.setLocationCodeQualifier("ZZ");
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getCityName() != null) {
                  shipmentFromAddress.setAddressLocationNumber(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getCityName());
               }

               if (od.getAddressName() != null) {
                  shipmentFromAddress.setAddressName(od.getAddressName());
               }

               if (od.getShipFromLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddressDescription() != null) {
                  shipmentFromAddress.setAddressAlternateName(od.getShipFromLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddressDescription());
               }

               if (od.getShipFromLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddress().getFirstLineDescription() != null) {
                  shipmentFromAddress.setAddress1(od.getShipFromLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddress().getFirstLineDescription());
               }

               if (od.getShipFromLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddress().getThirdLineDescription() != null) {
                  shipmentFromAddress.setAddress3(od.getShipFromLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddress().getThirdLineDescription());
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getCityName() != null) {
                  shipmentFromAddress.setCity(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getCityName());
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getRegionCode().getValue() != null) {
                  shipmentFromAddress.setState(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getRegionCode().getValue());
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getStreetPostalCode() != null) {
                  shipmentFromAddress.setPostalCode(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getStreetPostalCode());
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getCountryCode() != null) {
                  shipmentFromAddress.setCountry(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipFromLocation().getUsedAddress().getPostalAddress().get(0)).getCountryCode());
               }

               com.spscommerce.rsx.Shipment.Header.Address.Contacts addressContactsShipFrom = new com.spscommerce.rsx.Shipment.Header.Address.Contacts();
               addressContactsShipFrom.setContactTypeCode("SD");
               if (od.getShipFromLocation() != null && od.getShipFromLocation().getLocation() != null && od.getShipFromLocation().getLocation().getDescription() != null && !od.getShipFromLocation().getLocation().getDescription().isEmpty() && ((OutboundDeliveryByIDResponseShipToLocationLocationDescription)od.getShipFromLocation().getLocation().getDescription().get(0)).getDescription().getValue() != null) {
                  // FIX #6: was setting on addressToContacts (ship-to) — copy-paste bug; must set on addressContactsShipFrom
                  addressContactsShipFrom.setContactName(((OutboundDeliveryByIDResponseShipToLocationLocationDescription)od.getShipFromLocation().getLocation().getDescription().get(0)).getDescription().getValue());
               }

               shipmentFromAddress.getContacts().add(addressContactsShipFrom);
               CarrierInformation carrierInformation = new CarrierInformation();
               if (od.getStatus().getReleaseStatusCode().equalsIgnoreCase("3")) {
                  carrierInformation.setStatusCode("CL");
               } else if (od.getStatus().getReleaseStatusCode().equalsIgnoreCase("2")) {
                  carrierInformation.setStatusCode("PR");
               }

               if (accountNameAmikaKohls.equalsIgnoreCase("1006662")) {
                  carrierInformation.setCarrierTransMethodCode("E");
               } else {
                  carrierInformation.setCarrierTransMethodCode("ZZ");
               }

               if (od.getCarrierAlphaCode() != null) {
                  carrierInformation.setCarrierAlphaCode(od.getCarrierAlphaCode());
               }

               if (od.getCarrierRouting() != null) {
                  carrierInformation.setCarrierRouting(od.getCarrierRouting());
               }

               if (od.getEquipmentdescriptioncode() != null) {
                  carrierInformation.setEquipmentDescriptionCode(od.getEquipmentdescriptioncode());
               }

               if (od.getCarrierequipmentinitial() != null) {
                  carrierInformation.setCarrierEquipmentInitial(od.getCarrierequipmentinitial());
               }

               if (od.getCarrierequipmentnumber() != null) {
                  carrierInformation.setCarrierEquipmentNumber(od.getCarrierequipmentnumber());
               }

               QuantityAndWeight quantityAndWeight = new QuantityAndWeight();
               if (od.getPackingMedium() != null) {
                  quantityAndWeight.setPackingMedium(od.getPackingMedium());
               }

               if (od.getLadingQuantity() != null) {
                  quantityAndWeight.setLadingQuantity(Integer.valueOf(od.getLadingQuantity()));
               } else {
                  quantityAndWeight.setLadingQuantity(0);
               }

               quantityAndWeight.setWeightQualifier("G");
               if (od.getGrossWeightMeasure() != null) {
                  if (od.getGrossWeightMeasure().getMeasure().getValue() != null) {
                     quantityAndWeight.setWeight(od.getGrossWeightMeasure().getMeasure().getValue());
                  } else {
                     quantityAndWeight.setWeight(BigDecimal.ZERO);
                  }

                  if (accountNameAmazonLuxuryBeauty.equalsIgnoreCase("C1093")) {
                     quantityAndWeight.setWeightUOM("LB");
                  } else if (od.getGrossWeightMeasure().getMeasure().getUnitCode() != null) {
                     quantityAndWeight.setWeightUOM(od.getGrossWeightMeasure().getMeasure().getUnitCode());
                  } else {
                     quantityAndWeight.setWeightUOM("");
                  }
               }

               OrderHeader orderHeader = new OrderHeader();
               if (od.getPurchaseOrderNumber() != null) {
                  orderHeader.setPurchaseOrderNumber(od.getPurchaseOrderNumber());
               } else {
                  orderHeader.setPurchaseOrderNumber("");
               }

               if (od.getPurchaseOrderDate() != null) {
                  orderHeader.setPurchaseOrderDate(od.getPurchaseOrderDate());
               }

               if (od.getDepartment() != null) {
                  orderHeader.setDepartment(od.getDepartment());
               }

               if (od.getVendor() != null) {
                  orderHeader.setVendor(od.getVendor());
               }

               com.spscommerce.rsx.OrderLevel.Address orderLevelAddress = new com.spscommerce.rsx.OrderLevel.Address();
               orderLevelAddress.setAddressTypeCode("BT");
               // FIX #8: removed dead `new Subline()` — instantiation with no assignment was a no-op
               SublineItemDetail sublineItemDetail = new SublineItemDetail();
               if (((CopyOfOutboundDeliveryByIDResponseItem)od.getItem().get(0)).getID() != null) {
                  sublineItemDetail.setLineSequenceNumber(((CopyOfOutboundDeliveryByIDResponseItem)od.getItem().get(0)).getID());
               }

               com.spscommerce.rsx.OrderLevel.Address SOAddress = new com.spscommerce.rsx.OrderLevel.Address();
               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getCityName() != null) {
                  SOAddress.setAddressLocationNumber(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getCityName());
               }

               com.spscommerce.rsx.OrderLevel.QuantityAndWeight orderQuantityAndWeight = new com.spscommerce.rsx.OrderLevel.QuantityAndWeight();
               if (od.getPackingMedium() != null) {
                  orderQuantityAndWeight.setPackingMedium(od.getPackingMedium());
               }

               if (od.getPackingMaterial() != null) {
                  orderQuantityAndWeight.setPackingMaterial(od.getPackingMaterial());
               }

               orderQuantityAndWeight.setWeightQualifier("G");
               if (od.getGrossWeightMeasure() != null) {
                  if (od.getGrossWeightMeasure().getMeasure().getValue() != null) {
                     orderQuantityAndWeight.setWeight(od.getGrossWeightMeasure().getMeasure().getValue());
                  }

                  if (od.getGrossWeightMeasure().getMeasure().getUnitCode() != null) {
                     orderQuantityAndWeight.setWeightUOM(od.getGrossWeightMeasure().getMeasure().getUnitCode());
                  }
               }

               com.spscommerce.rsx.OrderLevel.CarrierInformation orderLevelCarrierInformation = new com.spscommerce.rsx.OrderLevel.CarrierInformation();
               if (od.getStatus().getReleaseStatusCode().equalsIgnoreCase("3")) {
                  orderLevelCarrierInformation.setStatusCode("CL");
               } else if (od.getStatus().getReleaseStatusCode().equalsIgnoreCase("2")) {
                  orderLevelCarrierInformation.setStatusCode("PR");
               }

               com.spscommerce.rsx.OrderLevel.Address OLAddress = new com.spscommerce.rsx.OrderLevel.Address();
               if (od.getAddresstypecode() != null) {
                  OLAddress.setAddressTypeCode(od.getAddresstypecode());
               }

               if (((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getCityName() != null) {
                  OLAddress.setAddressLocationNumber(((OutboundDeliveryByIDResponseVendorPartyUsedAddressPostalAddress)od.getShipToLocation().getUsedAddress().getPostalAddress().get(0)).getCityName());
               }

               if (od.getShipToLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddressDescription() != null) {
                  OLAddress.setAddressAlternateName(od.getShipToLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddressDescription());
               }

               if (od.getAddressName() != null) {
                  OLAddress.setAddressName(od.getAddressName());
               }

               if (od.getShipToLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddress().getFirstLineDescription() != null) {
                  OLAddress.setAddress1(od.getShipToLocation().getUsedAddress().getFormattedAddress().getFormattedPostalAddress().getFirstLineDescription());
               }

               com.spscommerce.rsx.OrderLevel.Address.Contacts OLAddressContact = new com.spscommerce.rsx.OrderLevel.Address.Contacts();
               OLAddressContact.setContactTypeCode("IC");
               OLAddress.getContacts().add(OLAddressContact);
               PackLevel SOPacklevel = new PackLevel();
               Pack SOPpack = new Pack();
               if (od.getPackLevelType() != null) {
                  SOPpack.setPackLevelType(od.getPackLevelType());
               } else {
                  SOPpack.setPackLevelType("");
               }

               if (od.getShippingSerialId() != null) {
                  SOPpack.setShippingSerialID(od.getShippingSerialId());
               } else {
                  SOPpack.setShippingSerialID("");
               }

               if (od.getCarrierpackageId() != null) {
                  SOPpack.setCarrierPackageID(od.getCarrierpackageId());
               } else {
                  SOPpack.setCarrierPackageID("");
               }

               SOPacklevel.setPack(SOPpack);
               PhysicalDetails physicalDetails = new PhysicalDetails();
               if (od.getPackQualifier() != null) {
                  // FIX #12: was hardcoded to "OU" — use the actual qualifier from the data
                  physicalDetails.setPackQualifier(od.getPackQualifier());
               }

               if (od.getPackvalue() != null) {
                  physicalDetails.setPackValue(Integer.valueOf(od.getPackvalue()));
               } else {
                  physicalDetails.setPackValue(0);
               }

               if (od.getPackSize() != null) {
                  // FIX #10: Long.parseLong() truncates decimals and throws on values like "1.5"
                  physicalDetails.setPackSize(new BigDecimal(od.getPackSize()));
               } else {
                  physicalDetails.setPackSize(BigDecimal.ZERO);
               }

               if (od.getPackUOM() != null) {
                  physicalDetails.setPackUOM(od.getPackUOM());
               } else {
                  physicalDetails.setPackUOM("");
               }

               SOPacklevel.getPhysicalDetails().add(physicalDetails);
               PalletInformation palletInformation = new PalletInformation();
               if (od.getPalletQualifier() != null) {
                  palletInformation.setPalletQualifier(od.getPalletQualifier());
               }

               if (od.getPalletValue() != null) {
                  palletInformation.setPalletValue(Integer.valueOf(od.getPalletValue()));
               }

               // FIX #11: was guarded by getPalletValue() != null — wrong field; check the field being set
               if (od.getPalletStructureCode() != null) {
                  palletInformation.setPalletStructureCode(od.getPalletStructureCode());
               }

               SOPacklevel.getPalletInformation().add(palletInformation);
               if (!od.getItem().isEmpty()) {
                  int bydItemCount = true;

                  ItemLevel SOPItemLevel;
                  Dates dates;
                  for(Iterator var38 = od.getItem().iterator(); var38.hasNext(); SOPItemLevel.getDates().add(dates)) {
                     CopyOfOutboundDeliveryByIDResponseItem lineItem = (CopyOfOutboundDeliveryByIDResponseItem)var38.next();
                     SOPItemLevel = new ItemLevel();
                     ShipmentLine SOPIshipmentLine = new ShipmentLine();
                     if (lineItem.getID() != null) {
                        SOPIshipmentLine.setLineSequenceNumber(lineItem.getID());
                     }

                     if (lineItem.getProduct().getProductKey().getProductID().getValue() != null) {
                        this.productID = lineItem.getProduct().getProductKey().getProductID().getValue();
                     }

                     MaterialByElementsResponseMessageSync queryResponse;
                     Iterator var43;
                     MaterialByElementsResponseMaterialSync material;
                     Iterator var45;
                     MaterialByElementsResponseMaterialCustomerPartNumber partNum;
                     String partID;
                     if (accountNameAmikaKohls.equalsIgnoreCase("1006662")) {
                        queryResponse = edi850RequestHandler.QueryMaterial(this.productID);
                        if (queryResponse != null && !queryResponse.getMaterial().isEmpty()) {
                           var43 = queryResponse.getMaterial().iterator();

                           while(var43.hasNext()) {
                              material = (MaterialByElementsResponseMaterialSync)var43.next();
                              var45 = material.getCustomerPartNumber().iterator();

                              while(var45.hasNext()) {
                                 partNum = (MaterialByElementsResponseMaterialCustomerPartNumber)var45.next();
                                 if (partNum.getProductCustomerID() != null && partNum.getCustomerInternalID() != null && lineItem.getBuyerItemParty().getPartyKey().getPartyTypeCode().getValue().equalsIgnoreCase("159")) {
                                    partID = lineItem.getBuyerItemParty().getPartyKey().getPartyID().getValue();
                                    if (partID.equalsIgnoreCase(partNum.getCustomerInternalID())) {
                                       SOPIshipmentLine.setBuyerPartNumber(partNum.getProductCustomerID());
                                    }
                                 }
                              }

                              if (material.getGlobalTradeItemNumber() != null && ((MaterialByElementsResponseMaterialGlobaldTradeItemNumber)material.getGlobalTradeItemNumber().get(0)).getGlobalTradeID().getValue() != null) {
                                 SOPIshipmentLine.setConsumerPackageCode(((MaterialByElementsResponseMaterialGlobaldTradeItemNumber)material.getGlobalTradeItemNumber().get(0)).getGlobalTradeID().getValue());
                              }
                           }
                        }
                     } else {
                        queryResponse = edi850RequestHandler.QueryMaterial(this.productID);
                        if (queryResponse != null && !queryResponse.getMaterial().isEmpty()) {
                           var43 = queryResponse.getMaterial().iterator();

                           while(var43.hasNext()) {
                              material = (MaterialByElementsResponseMaterialSync)var43.next();
                              var45 = material.getCustomerPartNumber().iterator();

                              while(var45.hasNext()) {
                                 partNum = (MaterialByElementsResponseMaterialCustomerPartNumber)var45.next();
                                 if (partNum.getProductCustomerID() != null && partNum.getCustomerInternalID() != null && lineItem.getBuyerItemParty().getPartyKey().getPartyTypeCode().getValue().equalsIgnoreCase("159")) {
                                    partID = lineItem.getBuyerItemParty().getPartyKey().getPartyID().getValue();
                                    if (partID.equalsIgnoreCase(partNum.getCustomerInternalID())) {
                                       SOPIshipmentLine.setBuyerPartNumber(partNum.getProductCustomerID());
                                    }
                                 }
                              }
                           }
                        }
                     }

                     if (lineItem.getDeliveryQuantity().getQuantity().getValue() != null) {
                        SOPIshipmentLine.setShipQty(lineItem.getDeliveryQuantity().getQuantity().getValue());
                     }

                     if (lineItem.getDeliveryQuantity().getQuantity().getUnitCode() != null) {
                        SOPIshipmentLine.setShipQtyUOM(lineItem.getDeliveryQuantity().getQuantity().getUnitCode());
                     }

                     if (this.productID != null) {
                        SOPIshipmentLine.setVendorPartNumber(this.productID);
                     }

                     com.spscommerce.rsx.ItemLevel.PhysicalDetails SOPIPhysicalDetails = new com.spscommerce.rsx.ItemLevel.PhysicalDetails();
                     Iterator var70;
                     if (readResponse != null && readResponse.getCustomOutboundDelivery() != null && readResponse.getCustomOutboundDelivery().getItem() != null) {
                        int count = true;
                        var70 = readResponse.getCustomOutboundDelivery().getItem().iterator();

                        while(var70.hasNext()) {
                           CustomOutboundDeliveryReadByIDResponseItem item = (CustomOutboundDeliveryReadByIDResponseItem)var70.next();
                           if (item.getItemUUID().getValue() != null && item.getItemUUID().getValue().equalsIgnoreCase(lineItem.getUUID().getValue())) {
                              if (item.getItemStatusCode() != null) {
                                 SOPIshipmentLine.setItemStatusCode(item.getItemStatusCode());
                              }

                              if (item.getItemPackQualifier() != null) {
                                 SOPIPhysicalDetails.setPackQualifier(item.getItemPackQualifier());
                              }

                              if (item.getItemPackValue() != null) {
                                 SOPIPhysicalDetails.setPackValue(Integer.valueOf(item.getItemPackValue()));
                              }
                           }
                        }
                     }

                     SOPItemLevel.setShipmentLine(SOPIshipmentLine);
                     SOPItemLevel.getPhysicalDetails().add(SOPIPhysicalDetails);
                     com.spscommerce.rsx.ItemLevel.CarrierInformation SOPICarrierInfo = new com.spscommerce.rsx.ItemLevel.CarrierInformation();
                     if (!od.getItem().isEmpty() && !lineItem.getBusinessTransactionDocumentReference().isEmpty()) {
                        var70 = lineItem.getBusinessTransactionDocumentReference().iterator();

                        label679:
                        while(true) {
                           do {
                              do {
                                 do {
                                    OutboundDeliveryByIDResponseItemBusinessTransactionDocumentReference docRef;
                                    do {
                                       do {
                                          do {
                                             if (!var70.hasNext()) {
                                                break label679;
                                             }

                                             docRef = (OutboundDeliveryByIDResponseItemBusinessTransactionDocumentReference)var70.next();
                                          } while(docRef.getBusinessTransactionDocumentReference().getTypeCode() == null);
                                       } while(docRef.getBusinessTransactionDocumentReference().getTypeCode().getValue() == null);
                                    } while(!docRef.getBusinessTransactionDocumentReference().getTypeCode().getValue().equalsIgnoreCase("114"));

                                    this.saleOrder = edi850RequestHandler.QuerySalesOrder(docRef.getBusinessTransactionDocumentReference().getID());
                                 } while(this.saleOrder == null);
                              } while(this.saleOrder.getSalesOrder() == null);
                           } while(((SalesOrderByElementsResponse)this.saleOrder.getSalesOrder().get(0)).getItem().isEmpty());

                           Iterator var77 = ((SalesOrderByElementsResponse)this.saleOrder.getSalesOrder().get(0)).getItem().iterator();

                           while(var77.hasNext()) {
                              SalesOrderByElementsResponseItem item = (SalesOrderByElementsResponseItem)var77.next();
                              if (item.getID().equalsIgnoreCase(lineItem.getID())) {
                                 if (item.getStatus().getFulfilmentProcessingStatusCode().equalsIgnoreCase("3")) {
                                    SOPICarrierInfo.setStatusCode("CL");
                                 } else if (item.getStatus().getFulfilmentProcessingStatusCode().equalsIgnoreCase("2")) {
                                    SOPICarrierInfo.setStatusCode("PR");
                                 }
                              }
                           }
                        }
                     }

                     SOPItemLevel.getCarrierInformation().add(SOPICarrierInfo);
                     ProductOrItemDescription productOrItemDescription = new ProductOrItemDescription();
                     productOrItemDescription.setProductCharacteristicCode("08");
                     if (lineItem.getProduct().getMaterialOverview().getDescription() != null) {
                        productOrItemDescription.setProductDescription(lineItem.getProduct().getMaterialOverview().getDescription());
                     }

                     SOPItemLevel.getProductOrItemDescription().add(productOrItemDescription);
                     SOPacklevel.getItemLevel().add(SOPItemLevel);
                     dates = new Dates();
                     dates.setDateTimeQualifier("011");
                     // FIX #7 (continued): same null-chain guard applied here
                     if (od.getShippingPeriod() != null
                           && od.getShippingPeriod().getDateTimePeriod() != null
                           && od.getShippingPeriod().getDateTimePeriod().getStartDateTime() != null
                           && od.getShippingPeriod().getDateTimePeriod().getStartDateTime().getValue() != null) {
                        dates.setDate(od.getShippingPeriod().getDateTimePeriod().getStartDateTime().getValue());
                     }
                  }
               }

               shipmentToAddress.getContacts().add(addressToContacts);
               Header header = new Header();
               header.setShipmentHeader(shipmentHeader);
               header.getDates().add((Object)null);
               header.getReferences().add(shipmentReferences);
               header.getNotes().add(notes);
               header.getContacts().add(shipmentContacts);
               header.getAddress().add(shipmentToAddress);
               header.getAddress().add(shipmentFromAddress);
               header.getCarrierInformation().add(carrierInformation);
               header.getQuantityAndWeight().add(quantityAndWeight);
               OLAddress.getContacts().add(OLAddressContact);
               OrderLevel shipmentOrderLevel = new OrderLevel();
               shipmentOrderLevel.setOrderHeader(orderHeader);
               shipmentOrderLevel.getQuantityAndWeight().add(orderQuantityAndWeight);
               shipmentOrderLevel.getCarrierInformation().add(orderLevelCarrierInformation);
               shipmentOrderLevel.getAddress().add(OLAddress);
               shipmentOrderLevel.getPackLevel().add(SOPacklevel);
               Meta meta = new Meta();
               Summary summary = new Summary();
               Shipment ship = new Shipment();
               ship.setMeta(meta);
               ship.setSummary(summary);
               ship.setHeader(header);
               ship.getOrderLevel().add(shipmentOrderLevel);
               Shipments shipments = new Shipments();
               shipments.getShipment().add(ship);
               JAXBContext jaxbContext = JAXBContext.newInstance(Shipments.class);
               Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
               jaxbMarshaller.setProperty("jaxb.formatted.output", true);
               LocalDateTime currentDateTime = LocalDateTime.now();
               DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
               // FIX #9: formatted result was discarded; store it and include in filename to avoid collisions
               String timestamp = currentDateTime.format(formatter);
               String outputFilePath = System.getProperty("user.dir") + "/integrationHome/fileprocessing/edi856/generatedOutput/" + OBDIid + "_" + timestamp + ".xml";
               jaxbMarshaller.marshal(shipments, new File(outputFilePath));
            }
         }
      } catch (PropertyException var49) {
         Logger.getLogger(EDI856ResponseXMLFile.class.getName()).log(Level.SEVERE, (String)null, var49);
      } catch (JAXBException var50) {
         Logger.getLogger(EDI856ResponseXMLFile.class.getName()).log(Level.SEVERE, (String)null, var50);
      } catch (NumberFormatException var51) {
         date = new Date();
         formatter = new SimpleDateFormat("dd-MM-yyyy-HH-mm-ss");
         String filename = "EDI856 Exception" + formatter.format(date);
         String headerMessage = "Exception Number format exception" + OBDIid;
         LogWriter.writeTextFile(headerMessage, filename, System.getProperty("user.dir") + "/integrationHome/fileprocessing/edi856/log/" + filename + ".txt");
      }

   }
}
