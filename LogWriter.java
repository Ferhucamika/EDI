/* Decompiler 8ms, total 108ms, lines 40 */
package com.erplogic.sps.common.utilities;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class LogWriter {
   public static void writeTextFile(String line, String fileName, String filepath) {
      try {
         FileWriter writer = new FileWriter(filepath, true);
         BufferedWriter bufferedWriter = new BufferedWriter(writer);
         Throwable var5 = null;

         try {
            bufferedWriter.write(line);
            bufferedWriter.newLine();
         } catch (Throwable var15) {
            var5 = var15;
            throw var15;
         } finally {
            if (bufferedWriter != null) {
               if (var5 != null) {
                  try {
                     bufferedWriter.close();
                  } catch (Throwable var14) {
                     var5.addSuppressed(var14);
                  }
               } else {
                  bufferedWriter.close();
               }
            }

         }
      } catch (IOException var17) {
         var17.printStackTrace();
      }

   }
}
