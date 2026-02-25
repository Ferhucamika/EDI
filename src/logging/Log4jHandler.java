/* Decompiler 8ms, total 114ms, lines 33 */
package com.erplogic.sps.common.utilities;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

public class Log4jHandler {
   public static Logger soLogs;

   public static void errorLogger(String message, Class className) {
      soLogs = Logger.getLogger(className);
      soLogs.error(message);
   }

   public static void debugLogger(String message, Class className) {
      soLogs = Logger.getLogger(className);
      soLogs.debug(message);
   }

   public static void infoLogger(String message, Class className) {
      soLogs = Logger.getLogger(className);
      soLogs.info(message);
   }

   public static void exceptionLogger(String message, Class className, Throwable t) {
      soLogs = Logger.getLogger(className);
      soLogs.error(message, t);
   }

   static {
      PropertyConfigurator.configure(System.getProperty("user.dir") + "/integrationHome/config/log4j.properties");
   }
}
