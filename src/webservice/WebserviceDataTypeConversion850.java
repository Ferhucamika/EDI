/* Decompiler 38ms, total 148ms, lines 144 */
package com.erplogic.sps.common.utilities;

import com.sap.xi.ap.common.gdt.Amount;
import com.sap.xi.ap.common.gdt.BusinessTransactionDocumentID;
import com.sap.xi.ap.common.gdt.DistributionChannelCode;
import com.sap.xi.ap.common.gdt.LOCALNORMALISEDDateTime;
import com.sap.xi.ap.common.gdt.NOCONVERSIONProductID;
import com.sap.xi.ap.common.gdt.OrganisationName;
import com.sap.xi.ap.common.gdt.PartyID;
import com.sap.xi.ap.common.gdt.ProductInternalID;
import com.sap.xi.ap.common.gdt.Quantity;
import com.sap.xi.ap.common.gdt.Rate;
import com.sap.xi.ap.common.gdt.RegionCode;
import com.sap.xi.ap.common.gdt.TextCollectionTextTypeCode;
import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

public class WebserviceDataTypeConversion850 {
   public static BusinessTransactionDocumentID convertToBusinessTransactionDocumentID(String value) {
      BusinessTransactionDocumentID businessTransactionDocumentID = new BusinessTransactionDocumentID();
      businessTransactionDocumentID.setValue(value);
      return businessTransactionDocumentID;
   }

   public static Date convertStringToDate(String dateVlaue) {
      Date date = null;
      SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

      try {
         date = formatter.parse(dateVlaue);
         System.out.println(date.toString() + "Asdad");
      } catch (ParseException var4) {
         var4.printStackTrace();
      }

      return date;
   }

   public static XMLGregorianCalendar convertToXmlGregorianCalendar(String value) throws DatatypeConfigurationException {
      String formatStyle = "yyyy-MM-dd'T'HH:mm:ss'Z'";
      DateFormat format = new SimpleDateFormat(formatStyle);
      // FIX #19: "EST" is always UTC-5 and ignores daylight saving time;
      // "America/New_York" handles DST correctly
      format.setTimeZone(TimeZone.getTimeZone("America/New_York"));
      Date date = convertStringToDate(value);
      Calendar calendar = Calendar.getInstance();
      calendar.setTime(date);
      calendar.setTimeZone(TimeZone.getTimeZone("America/New_York"));
      calendar.set(11, 10);
      calendar.set(12, 30);
      calendar.set(13, 0);
      Date updatedDate = calendar.getTime();
      XMLGregorianCalendar date1 = DatatypeFactory.newInstance().newXMLGregorianCalendar(format.format(updatedDate));
      System.out.println(date1.toString());
      System.out.println(format.format(convertStringToDate(value)) + "format");
      return date1;
   }

   public static DistributionChannelCode convertToDistributionChannelCode(String value) {
      DistributionChannelCode distributionChannelCode = new DistributionChannelCode();
      distributionChannelCode.setValue(value);
      return distributionChannelCode;
   }

   public static PartyID convertToPartyID(String value) {
      PartyID partyId = new PartyID();
      partyId.setValue(value);
      return partyId;
   }

   public static TextCollectionTextTypeCode convertTextCollectionTextTypeCode(String value) {
      TextCollectionTextTypeCode textCollectionTextTypeCode = new TextCollectionTextTypeCode();
      textCollectionTextTypeCode.setValue(value);
      return textCollectionTextTypeCode;
   }

   public static NOCONVERSIONProductID convertToNOCONVERSIONProductID(String value) {
      NOCONVERSIONProductID nOCONVERSIONProductID = new NOCONVERSIONProductID();
      nOCONVERSIONProductID.setValue(value.replaceAll("\\s", ""));
      return nOCONVERSIONProductID;
   }

   public static Quantity convertToQuantity(String value) {
      Quantity quantity = new Quantity();
      quantity.setValue(new BigDecimal(value));
      return quantity;
   }

   public static LOCALNORMALISEDDateTime convertToLOCALNORMALISEDDateTime(String value) throws DatatypeConfigurationException {
      System.out.println(value);
      LOCALNORMALISEDDateTime localNormalisedDateTime = new LOCALNORMALISEDDateTime();
      // FIX #20: was calling convertToXmlGregorianCalendar(value) twice — store result and reuse
      XMLGregorianCalendar converted = convertToXmlGregorianCalendar(value);
      localNormalisedDateTime.setValue(converted);
      System.out.println(converted);
      return localNormalisedDateTime;
   }

   public static XMLGregorianCalendar convertDatetoStringFormat(String value) throws ParseException, DatatypeConfigurationException {
      String formatStyle = "yyyy-MM-dd";
      DateFormat format = new SimpleDateFormat(formatStyle);
      XMLGregorianCalendar date = DatatypeFactory.newInstance().newXMLGregorianCalendar(format.format(convertStringToDate(value)));
      System.out.println(date.toString());
      System.out.println(format.toString() + "format");
      return date;
   }

   public static OrganisationName convertToOrganisationName(String value) {
      OrganisationName organisationName = new OrganisationName();
      organisationName.setFirstLineName(value);
      return organisationName;
   }

   public static RegionCode convertToRegionCode(String value) {
      RegionCode regionCode = new RegionCode();
      regionCode.setValue(value);
      return regionCode;
   }

   public static Amount convertToAmount(BigDecimal value, String BuyersCurrency) {
      Amount amount = new Amount();
      amount.setValue(value);
      amount.setCurrencyCode(BuyersCurrency);
      return amount;
   }

   public static ProductInternalID ProductInternalID(String value) {
      ProductInternalID productInternalId = new ProductInternalID();
      productInternalId.setValue(value);
      return productInternalId;
   }

   public static Rate convertToRate(BigDecimal value, String BuyersCurrency) {
      Rate rate = new Rate();
      rate.setDecimalValue(value);
      rate.setCurrencyCode(BuyersCurrency);
      return rate;
   }
}
