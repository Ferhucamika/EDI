/* Decompiler 40ms, total 240ms, lines 127 */
package com.erplogic.sps.common.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

public class CommonUtillities {
   static String dir;

   public static String getCurrentDateTime() {
      DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
      Date date = new Date();
      System.out.println(dateFormat.format(date));
      return dateFormat.format(date);
   }

   public static String removeWhiteSpace(String str) {
      return str.replaceAll("\\s", "");
   }

   public static File[] validateFileInFolder(String folderNameOrPath) {
      File folder = new File(folderNameOrPath);
      File[] listOfFiles = folder.listFiles();
      if (listOfFiles.length <= 0) {
         System.exit(0);
      }

      return listOfFiles;
   }

   public static void moveFileFromOneFolderToAnother(String fileFromLocation, String fileToLocation) {
      FileInputStream instream = null;
      FileOutputStream outstream = null;
      dir = System.getProperty("user.dir");

      try {
         File infile = new File(dir + fileFromLocation);
         File outfile = new File(dir + fileToLocation);
         instream = new FileInputStream(infile);
         outstream = new FileOutputStream(outfile);
         byte[] buffer = new byte[1024];

         int length;
         while((length = instream.read(buffer)) > 0) {
            outstream.write(buffer, 0, length);
         }

         instream.close();
         outstream.close();
         System.gc();
         System.out.println("File copied successfully!!");
      } catch (IOException var8) {
         var8.printStackTrace();
      }

   }

   public static void deleteFile(String filePath) {
      dir = System.getProperty("user.dir");

      try {
         System.out.println(dir + filePath);
         File file = new File(dir + filePath);
         if (Files.deleteIfExists(file.toPath())) {
            System.out.println(file.getName() + " is deleted!");
         } else {
            System.out.println("Delete operation is failed.");
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }

   }

   public void createFileIn_NIO(List<String> lines, String filePath) throws IOException {
      Files.write(Paths.get(filePath), lines, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
   }

   public static Date stringToDate(String dateVlaue) {
      Date date = null;
      SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

      try {
         date = formatter.parse(dateVlaue);
      } catch (ParseException var4) {
         var4.printStackTrace();
      }

      return date;
   }

   public static XMLGregorianCalendar StringToXmlGregorianCalendar(String value) throws DatatypeConfigurationException {
      String formatStyle = "yyyy-MM-dd";
      DateFormat format = new SimpleDateFormat(formatStyle);
      XMLGregorianCalendar date = DatatypeFactory.newInstance().newXMLGregorianCalendar(format.format(stringToDate(value)));
      return date;
   }

   public static String dateCalculate(String dateString, int days) {
      Calendar cal = Calendar.getInstance();
      SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");

      try {
         cal.setTime(s.parse(dateString));
      } catch (ParseException var5) {
         var5.printStackTrace();
      }

      cal.add(5, days);
      return s.format(cal.getTime());
   }
}
