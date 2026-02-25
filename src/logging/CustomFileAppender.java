/* Decompiler 21ms, total 132ms, lines 63 */
package com.erplogic.sps.common.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.log4j.FileAppender;
import org.apache.log4j.Layout;

public class CustomFileAppender extends FileAppender {
   public CustomFileAppender() {
   }

   public CustomFileAppender(Layout layout, String filename, boolean append, boolean bufferedIO, int bufferSize) throws IOException {
      super(layout, filename, append, bufferedIO, bufferSize);
   }

   public CustomFileAppender(Layout layout, String filename, boolean append) throws IOException {
      super(layout, filename, append);
   }

   public CustomFileAppender(Layout layout, String filename) throws IOException {
      super(layout, filename);
   }

   public void activateOptions() {
      if (this.fileName != null) {
         try {
            this.fileName = this.getNewLogFileName();
            this.setFile(this.fileName, this.fileAppend, this.bufferedIO, this.bufferSize);
         } catch (Exception var2) {
            this.errorHandler.error("Error while activating log options", var2, 4);
         }
      }

   }

   private String getNewLogFileName() {
      if (this.fileName != null) {
         String DOT = ".";
         String HYPHEN = "-";
         File logFile = new File(this.fileName);
         String fileName = logFile.getName();
         String newFileName = "";
         SimpleDateFormat df = new SimpleDateFormat("yyyyMMMdd");
         String formattedDate = df.format(System.currentTimeMillis());
         DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH-mm-ss");
         LocalDateTime now = LocalDateTime.now();
         int dotIndex = fileName.indexOf(".");
         if (dotIndex != -1) {
            newFileName = fileName.substring(0, dotIndex) + "-" + formattedDate + "-" + "Time" + "-" + dtf.format(now) + "." + fileName.substring(dotIndex + 1);
         } else {
            newFileName = fileName + "-" + formattedDate + "-" + "Time" + "-" + dtf.format(now);
         }

         return logFile.getParent() + File.separator + newFileName;
      } else {
         return null;
      }
   }
}
