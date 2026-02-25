/* Decompiler 6ms, total 125ms, lines 47 */
package com.erplogic.sps.common.utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

public class PropertyFileHandler {
   public static final Properties PROPERTY_OBJECT = new Properties();
   static String dir;

   public static void updateDateTime(String Key, String value) {
      try {
         OutputStream output = null;
         output = new FileOutputStream(dir + "/integrationHome/config/infra.properties");
         PROPERTY_OBJECT.setProperty(Key, value);
         PROPERTY_OBJECT.store(output, (String)null);
      } catch (Exception var3) {
      }

   }

   static {
      InputStream input = null;
      dir = System.getProperty("user.dir");

      try {
         input = new FileInputStream(dir + "/integrationHome/config/infra.properties");
         PROPERTY_OBJECT.load(input);
      } catch (IOException var10) {
         Log4jHandler.infoLogger("IOException in Class PropertyFileInitiator in method static (Common Library)", PropertyFileHandler.class);
      } finally {
         if (input != null) {
            try {
               input.close();
            } catch (IOException var9) {
               Log4jHandler.infoLogger("IOException in Class PropertyFileInitiator in Method finally (Common Library)", PropertyFileHandler.class);
            }
         }

      }

   }
}
