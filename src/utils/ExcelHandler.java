/* Decompiler 139ms, total 257ms, lines 364 */
package com.erplogic.sps.common.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;
import jxl.Cell;
import jxl.CellView;
import jxl.Sheet;
import jxl.Workbook;
import jxl.WorkbookSettings;
import jxl.read.biff.BiffException;
import jxl.write.Label;
import jxl.write.WritableCellFormat;
import jxl.write.WritableFont;
import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelHandler {
   private static WritableCellFormat times;

   public static File openFile(String inputFile) throws IOException {
      File file = new File(inputFile);
      file.getParentFile().mkdirs();
      if (!file.exists()) {
         file.createNewFile();
      }

      return file;
   }

   public static ArrayList readFile(File file) throws BiffException, IOException {
      ArrayList<ArrayList<String>> arrayList = new ArrayList();
      Workbook workbk = Workbook.getWorkbook(file);
      Sheet sheet = workbk.getSheet(0);
      int columns = sheet.getColumns();
      int rows = sheet.getRows();

      for(int j = 0; j < columns; ++j) {
         ArrayList<String> pcell = new ArrayList();

         for(int i = 0; i < rows; ++i) {
            Cell cell = sheet.getCell(j, i);
            pcell.add(cell.getContents());
         }

         arrayList.add(pcell);
      }

      return arrayList;
   }

   public static void writeFile(File file, ArrayList arrayList) throws IOException {
      try {
         WorkbookSettings wbSettings = new WorkbookSettings();
         wbSettings.setLocale(new Locale("en", "EN"));
         WritableWorkbook workbook = Workbook.createWorkbook(file, wbSettings);
         workbook.createSheet("Sheet", 0);
         WritableSheet sheet = workbook.getSheet(0);
         int column = arrayList.size();
         System.out.println("Number Of rows :: " + column);
         cellFormat();

         for(int j = 0; j < column; ++j) {
            ArrayList pcell = (ArrayList)arrayList.get(j);
            int rows = pcell.size();

            for(int i = 0; i < rows; ++i) {
               String str = (String)pcell.get(i);
               Label label = new Label(i, j, str, times);
               sheet.addCell(label);
            }
         }

         workbook.write();
         workbook.close();
      } catch (WriteException var12) {
         Logger.getLogger(ExcelHandler.class.getName()).log(Level.SEVERE, (String)null, var12);
      }

   }

   public static void setValueIntoCell(File file, int iColumnNumber, int iRowNumber, String strData) throws WriteException, IOException {
      WorkbookSettings wbSettings = new WorkbookSettings();
      wbSettings.setLocale(new Locale("en", "EN"));
      WritableWorkbook workbook = Workbook.createWorkbook(file, wbSettings);
      workbook.createSheet("Sheet", 0);
      WritableSheet sheet = workbook.getSheet(0);
      Label labTemp = new Label(iColumnNumber, iRowNumber, strData);

      try {
         sheet.addCell(labTemp);
      } catch (Exception var9) {
         var9.printStackTrace();
      }

   }

   public static void apendToFile(File file1, File file2, ArrayList arrayList) throws IOException, BiffException {
      try {
         Workbook workbk = Workbook.getWorkbook(file1);
         Sheet sheetPrevFile = workbk.getSheet(0);
         int columns = sheetPrevFile.getColumns();
         int rows = sheetPrevFile.getRows();
         WorkbookSettings wbSettings = new WorkbookSettings();
         wbSettings.setLocale(new Locale("en", "EN"));
         WritableWorkbook workbook = Workbook.createWorkbook(file2, wbSettings);
         workbook.createSheet("Sheet", 0);
         WritableSheet sheet = workbook.getSheet(0);
         cellFormat();
         int i = 0;

         for(int j = 0; j < columns; ++j) {
            for(i = 0; i < rows; ++i) {
               Cell cellOld = sheetPrevFile.getCell(j, i);
               Label label = new Label(j, i, cellOld.getContents(), times);
               sheet.addCell(label);
            }
         }

         for(int j = 0; j < arrayList.size(); ++j) {
            ArrayList pcell = (ArrayList)arrayList.get(j);
            int row = i + pcell.size();

            for(int k = i; k < row; ++k) {
               String str = (String)pcell.get(k - i);
               Label label = new Label(j, k, str, times);
               sheet.addCell(label);
            }
         }

         workbook.write();
         workbook.close();
         workbk.close();
      } catch (WriteException var17) {
         Logger.getLogger(ExcelHandler.class.getName()).log(Level.SEVERE, (String)null, var17);
      }

   }

   private static void cellFormat() {
      try {
         WritableFont times10pt = new WritableFont(WritableFont.TIMES, 10);
         times = new WritableCellFormat(times10pt);
         times.setWrap(true);
         WritableFont times10ptBoldUnderline = new WritableFont(WritableFont.TIMES, 10);
         times = new WritableCellFormat(times10ptBoldUnderline);
         times.setWrap(true);
         CellView cv = new CellView();
         cv.setFormat(times);
      } catch (WriteException var3) {
         Logger.getLogger(ExcelHandler.class.getName()).log(Level.SEVERE, (String)null, var3);
      }

   }

   public static void writeXlsxFile(String fileName, ArrayList arrayList) {
      String filename = System.getProperty("user.dir") + "\\integrationHome\\data\\test.xlsx";
      XSSFWorkbook book = new XSSFWorkbook();
      XSSFSheet sheet = book.createSheet("sheet1");
      int numberOfRows = arrayList.size();

      for(int r = 0; r < numberOfRows; ++r) {
         XSSFRow row = sheet.createRow(r);
         ArrayList pcell = (ArrayList)arrayList.get(r);
         int numberOfColoumn = pcell.size();

         for(int c = 0; c < numberOfColoumn; ++c) {
            XSSFCell cell = row.createCell(c);
            String str = (String)pcell.get(c);
            cell.setCellValue(str);
         }
      }

      try {
         FileOutputStream fileOut = new FileOutputStream(fileName);
         book.write(fileOut);
         fileOut.flush();
         fileOut.close();
      } catch (FileNotFoundException var13) {
         Logger.getLogger(ExcelHandler.class.getName()).log(Level.SEVERE, (String)null, var13);
      } catch (IOException var14) {
         Logger.getLogger(ExcelHandler.class.getName()).log(Level.SEVERE, (String)null, var14);
      }

   }

   public static ArrayList<HashMap<String, String>> readXlsxForTaxCalcualtion(String filePath) throws FileNotFoundException, IOException {
      ArrayList<HashMap<String, String>> inputDataList = new ArrayList();
      File myFile = new File(filePath);
      FileInputStream fis = new FileInputStream(myFile);
      XSSFWorkbook xSSFWorkbook = new XSSFWorkbook(fis);
      XSSFSheet sheet = xSSFWorkbook.getSheetAt(0);
      FormulaEvaluator formulaEvaluator = xSSFWorkbook.getCreationHelper().createFormulaEvaluator();
      Iterator var7 = sheet.iterator();

      while(var7.hasNext()) {
         Row row = (Row)var7.next();
         HashMap<String, String> coloumnData = new HashMap();
         Iterator var10 = row.iterator();

         while(var10.hasNext()) {
            org.apache.poi.ss.usermodel.Cell cell = (org.apache.poi.ss.usermodel.Cell)var10.next();
            switch(formulaEvaluator.evaluateInCell(cell).getCellType()) {
            case 0:
               System.out.print(cell.getNumericCellValue() + "\t\t");
               if (cell.getColumnIndex() == 0) {
                  coloumnData.put("TRADING_PARTNER_ID", String.valueOf(cell.getNumericCellValue()));
               }

               if (cell.getColumnIndex() == 1) {
                  coloumnData.put("BUSINESS_PARTNER_NAME", String.valueOf(cell.getNumericCellValue()));
               }

               if (cell.getColumnIndex() == 2) {
                  coloumnData.put("DISTRIBUTION_CHANNEL_CODE", String.valueOf(cell.getStringCellValue()));
               }

               if (cell.getColumnIndex() == 3) {
                  coloumnData.put("ACCOUNT_ID", String.valueOf(cell.getStringCellValue()));
               }
               break;
            case 1:
               System.out.print(cell.getStringCellValue() + "\t\t");
               if (cell.getColumnIndex() == 0) {
                  coloumnData.put("TRADING_PARTNER_ID", String.valueOf(cell.getStringCellValue()));
               }

               if (cell.getColumnIndex() == 1) {
                  coloumnData.put("BUSINESS_PARTNER_NAME", cell.getStringCellValue());
               }

               if (cell.getColumnIndex() == 2) {
                  coloumnData.put("DISTRIBUTION_CHANNEL_CODE", String.valueOf(cell.getStringCellValue()));
               }

               if (cell.getColumnIndex() == 3) {
                  coloumnData.put("ACCOUNT_ID", String.valueOf(cell.getStringCellValue()));
               }
            }
         }

         System.out.println();
         inputDataList.add(coloumnData);
      }

      return inputDataList;
   }

   public static ArrayList<HashMap<String, String>> readXlsxForPaymentMeans(String filePath) throws FileNotFoundException, IOException {
      ArrayList<HashMap<String, String>> inputDataList = new ArrayList();
      File myFile = new File(filePath);
      FileInputStream fis = new FileInputStream(myFile);
      XSSFWorkbook xSSFWorkbook = new XSSFWorkbook(fis);
      XSSFSheet sheet = xSSFWorkbook.getSheetAt(0);
      FormulaEvaluator formulaEvaluator = xSSFWorkbook.getCreationHelper().createFormulaEvaluator();
      Iterator var7 = sheet.iterator();

      while(var7.hasNext()) {
         Row row = (Row)var7.next();
         HashMap<String, String> coloumnData = new HashMap();
         Iterator var10 = row.iterator();

         while(var10.hasNext()) {
            org.apache.poi.ss.usermodel.Cell cell = (org.apache.poi.ss.usermodel.Cell)var10.next();
            switch(formulaEvaluator.evaluateInCell(cell).getCellType()) {
            case 0:
               System.out.print(cell.getNumericCellValue() + "\t\t");
               if (cell.getColumnIndex() == 0) {
                  coloumnData.put("SAP_PAYMENT_MEANS_CODE", String.valueOf(cell.getNumericCellValue()));
               }

               if (cell.getColumnIndex() == 1) {
                  coloumnData.put("DESCRIPTION", String.valueOf(cell.getNumericCellValue()));
               }

               if (cell.getColumnIndex() == 2) {
                  coloumnData.put("PEPPOL_MEANS_CODE", String.valueOf(cell.getNumericCellValue()));
               }
               break;
            case 1:
               System.out.print(cell.getStringCellValue() + "\t\t");
               if (cell.getColumnIndex() == 0) {
                  coloumnData.put("SAP_PAYMENT_MEANS_CODE", String.valueOf(cell.getStringCellValue()));
               }

               if (cell.getColumnIndex() == 1) {
                  coloumnData.put("DESCRIPTION", cell.getStringCellValue());
               }

               if (cell.getColumnIndex() == 2) {
                  coloumnData.put("PEPPOL_MEANS_CODE", String.valueOf(cell.getStringCellValue()));
               }
            }
         }

         System.out.println();
         inputDataList.add(coloumnData);
      }

      return inputDataList;
   }

   public static ArrayList<HashMap<String, String>> readXlsxForSatusCode(String filePath) throws FileNotFoundException, IOException {
      ArrayList<HashMap<String, String>> inputDataList = new ArrayList();
      File myFile = new File(filePath);
      FileInputStream fis = new FileInputStream(myFile);
      XSSFWorkbook xSSFWorkbook = new XSSFWorkbook(fis);
      XSSFSheet sheet = xSSFWorkbook.getSheetAt(0);
      FormulaEvaluator formulaEvaluator = xSSFWorkbook.getCreationHelper().createFormulaEvaluator();
      Iterator var7 = sheet.iterator();

      while(var7.hasNext()) {
         Row row = (Row)var7.next();
         HashMap<String, String> coloumnData = new HashMap();
         Iterator var10 = row.iterator();

         while(var10.hasNext()) {
            org.apache.poi.ss.usermodel.Cell cell = (org.apache.poi.ss.usermodel.Cell)var10.next();
            switch(formulaEvaluator.evaluateInCell(cell).getCellType()) {
            case 0:
               System.out.print(cell.getNumericCellValue() + "\t\t");
               if (cell.getColumnIndex() == 0) {
                  coloumnData.put("STATUS_CODE", String.valueOf((int)cell.getNumericCellValue()));
               }

               if (cell.getColumnIndex() == 1) {
                  coloumnData.put("STATUS_NAME", String.valueOf(cell.getNumericCellValue()));
               }
               break;
            case 1:
               System.out.print(cell.getStringCellValue() + "\t\t");
               if (cell.getColumnIndex() == 0) {
                  coloumnData.put("STATUS_CODE", String.valueOf(cell.getStringCellValue()));
               }

               if (cell.getColumnIndex() == 1) {
                  coloumnData.put("STATUS_NAME", cell.getStringCellValue());
               }
            }
         }

         System.out.println();
         inputDataList.add(coloumnData);
      }

      return inputDataList;
   }
}
