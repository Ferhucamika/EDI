/* Decompiler 6ms, total 102ms, lines 36 */
package com.erplogic.sps.common.utilities;

import java.net.HttpURLConnection;
import java.net.URL;

public class ODataConnection {
   private static HttpURLConnection httpURLConnection;
   private static String finalUrl = "";
   private static String oDataConnectionStatus = "";

   public static HttpURLConnection connectToODataService(String BaseUrl, String oDataAccessKey, String filterParam, String moduleSeparatorKey) {
      if (moduleSeparatorKey.equalsIgnoreCase("EDI850_CPN")) {
         finalUrl = ODataUrlBuilder.urlForInventoryDetails(BaseUrl, filterParam);
      } else if (moduleSeparatorKey.equalsIgnoreCase("EDI850_MATERIAL_GTIN")) {
         finalUrl = ODataUrlBuilder.urlForMaterialGtin(BaseUrl, filterParam);
      }

      try {
         URL url = new URL(finalUrl);
         httpURLConnection = (HttpURLConnection)url.openConnection();
         httpURLConnection.setRequestMethod("GET");
         httpURLConnection.setRequestProperty("ACCEPT", "application/json");
         httpURLConnection.setRequestProperty("Authorization", oDataAccessKey);
         oDataConnectionStatus = "ODATA CONNECTION STATUS :: STATUS CODE ::: " + httpURLConnection.getResponseCode() + " MESSAGE ::: " + httpURLConnection.getResponseMessage();
         System.out.println(oDataConnectionStatus);
         if (httpURLConnection.getResponseCode() != 200) {
            System.exit(0);
         }
      } catch (Exception var5) {
         System.out.println(var5.getMessage());
      }

      return httpURLConnection;
   }
}
