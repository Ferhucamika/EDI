/* Decompiler 5ms, total 108ms, lines 29 */
package com.erplogic.sps.common.utilities;

public class ODataUrlBuilder {
   private static final String RESPONSE_FORMAT = "&$format=json&$top=50000";
   private static final String FILTER = "&$filter=";
   private static final String OPEN_BRACKET = "(";
   private static final String CLOSE_BRACKET = ")";
   private static final String AND_OPERATOR = "and";
   private static final String OR_OPERATOR = "or";
   private static final String QUESTION_OPERATOR = "?";
   private static String completeUrl = "";

   public static String urlForInventoryDetails(String baseUrl, String CustomerParNumber) {
      String SELECTION_PARAMETER_FOR_MATERIAL = "$select=CPRD_CUST_ID,CPRD_UUID";
      String FILTER_PARAMETER_CUSTOMER_PART_NUMBER = "CPRD_CUST_ID%20eq";
      completeUrl = baseUrl + "?" + SELECTION_PARAMETER_FOR_MATERIAL + "&$filter=" + FILTER_PARAMETER_CUSTOMER_PART_NUMBER + "%20%27" + CustomerParNumber + "%27%20" + "&$format=json&$top=50000";
      System.out.println(completeUrl);
      return completeUrl;
   }

   public static String urlForMaterialGtin(String baseUrl, String GTINNumber) {
      String SELECTION_PARAMETER_FOR_MATERIAL = "$select=CGTIN,CMATR_INT_ID";
      String FILTER_PARAMETER_GTIN = "CGTIN%20eq";
      completeUrl = baseUrl + "?" + SELECTION_PARAMETER_FOR_MATERIAL + "&$filter=" + FILTER_PARAMETER_GTIN + "%20%27" + GTINNumber + "%27%20" + "&$format=json&$top=50000";
      System.out.println(completeUrl);
      return completeUrl;
   }
}
