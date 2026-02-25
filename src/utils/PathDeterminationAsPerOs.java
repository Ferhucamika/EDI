/* Decompiler 9ms, total 107ms, lines 52 */
package com.erplogic.sps.common.utilities;

public class PathDeterminationAsPerOs {
   public static String pathDetermination(String fileName, String moduleName) {
      String absoluteFilePath = "";
      String workingDir = System.getProperty("user.dir");
      String your_os = System.getProperty("os.name").toLowerCase();
      if (your_os.contains("win")) {
         if (moduleName.equalsIgnoreCase("SALES_ORDER")) {
            absoluteFilePath = workingDir + PropertyFileHandler.PROPERTY_OBJECT.getProperty("SALES_ORDER_LOG_PATH_WINDOWS") + fileName;
         }

         if (moduleName.equalsIgnoreCase("DELIVERY")) {
            absoluteFilePath = workingDir + PropertyFileHandler.PROPERTY_OBJECT.getProperty("DELIVERY_LOG_PATH_WINDOWS") + fileName;
         }

         if (moduleName.equalsIgnoreCase("INVENDORY")) {
            absoluteFilePath = workingDir + PropertyFileHandler.PROPERTY_OBJECT.getProperty("INVENORY_LOG_PATH_WINDOWS") + fileName;
         }

         if (moduleName.equalsIgnoreCase("MAPPING")) {
            absoluteFilePath = workingDir + PropertyFileHandler.PROPERTY_OBJECT.getProperty("SALES_ORDER_MAPPING_PATH_WINDOWS") + fileName;
         }

         System.out.println("WINDOWS :: " + absoluteFilePath);
      } else if (!your_os.contains("mac") && !your_os.contains("nix") && !your_os.contains("nux")) {
         absoluteFilePath = workingDir + System.getProperty("file.separator") + fileName;
         System.out.println("OTHER :: " + absoluteFilePath);
      } else {
         if (moduleName.equalsIgnoreCase("SALES_ORDER")) {
            absoluteFilePath = workingDir + PropertyFileHandler.PROPERTY_OBJECT.getProperty("SALES_ORDER_LOG_PATH_LINUX") + fileName;
         }

         if (moduleName.equalsIgnoreCase("DELIVERY")) {
            absoluteFilePath = workingDir + PropertyFileHandler.PROPERTY_OBJECT.getProperty("SALES_ORDER_LOG_PATH_LINUX") + fileName;
         }

         if (moduleName.equalsIgnoreCase("INVENDORY")) {
            absoluteFilePath = workingDir + PropertyFileHandler.PROPERTY_OBJECT.getProperty("INVENORY_LOG_PATH_LINUX") + fileName;
         }

         if (moduleName.equalsIgnoreCase("MAPPING")) {
            absoluteFilePath = workingDir + PropertyFileHandler.PROPERTY_OBJECT.getProperty("SALES_ORDER_MAPPING_PATH_LINUX") + fileName;
         }

         System.out.println("MAC OR UNIX OR LINUX :: " + absoluteFilePath);
      }

      return absoluteFilePath;
   }
}
