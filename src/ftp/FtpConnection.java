/* Decompiler 170ms, total 290ms, lines 219 */
package com.erplog.sps.ftpaccess;

import com.erplogic.sps.common.utilities.PropertyFileHandler;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;

public class FtpConnection {
   public void FTPServerConn() {
      FTPClient ftp = new FTPClient();
      String remoteDirectory = PropertyFileHandler.PROPERTY_OBJECT.getProperty("850_FTP_FOLDER_DIR");
      String localDirectory = System.getProperty("user.dir") + PropertyFileHandler.PROPERTY_OBJECT.getProperty("850_FTP_LOCAL_DIR");

      try {
         ftp.connect(PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_HOST_CONNECT"));
         boolean login = ftp.login(PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_LOGIN_USERNAME"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_LOGIN_PASSWORD"));
         if (login) {
            ftp.enterLocalPassiveMode();
            System.out.println("Remote system is " + ftp.getSystemType());
            ftp.changeWorkingDirectory(remoteDirectory);
            System.out.println("Current directory is " + ftp.printWorkingDirectory());
            FTPFile[] ftpFiles = ftp.listFiles();
            if (ftpFiles != null && ftpFiles.length > 0) {
               FTPFile[] var6 = ftpFiles;
               int var7 = ftpFiles.length;

               for(int var8 = 0; var8 < var7; ++var8) {
                  FTPFile file = var6[var8];
                  if (file.isFile()) {
                     System.out.println("File is " + file.getName());
                     OutputStream output = new FileOutputStream(localDirectory + "/" + file.getName());
                     ftp.retrieveFile(file.getName(), output);
                     output.close();
                     ftp.deleteFile(file.getName());
                  }
               }
            }

            boolean logout = ftp.logout();
            if (logout) {
               System.out.println("Connection close...");
            }
         } else {
            System.out.println("Connection fail...");
         }
      } catch (IOException var19) {
         var19.printStackTrace();
      } finally {
         try {
            ftp.disconnect();
         } catch (IOException var18) {
            var18.printStackTrace();
         }

      }

   }

   public void FtpServerConn810(String tradingPartnerId) {
      FTPClient ftp = new FTPClient();
      String remoteDirectory;
      if (tradingPartnerId.equalsIgnoreCase("529ALLEVANYCLLC")) {
         remoteDirectory = PropertyFileHandler.PROPERTY_OBJECT.getProperty("810_EVA_FTP_FOLDER_DIR");
      } else {
         remoteDirectory = PropertyFileHandler.PROPERTY_OBJECT.getProperty("810_FTP_FOLDER_DIR");
      }

      String localDirectory = System.getProperty("user.dir") + PropertyFileHandler.PROPERTY_OBJECT.getProperty("810_FTP_LOCAL_DIR");

      try {
         ftp.connect(PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_HOST_CONNECT"));
         boolean login = ftp.login(PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_LOGIN_USERNAME"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_LOGIN_PASSWORD"));
         if (login) {
            ftp.enterLocalPassiveMode();
            ftp.changeWorkingDirectory(remoteDirectory);
            File folder = new File(localDirectory);
            File[] localFiles = folder.listFiles();
            if (localFiles != null && localFiles.length > 0) {
               File[] var8 = folder.listFiles();
               int var9 = var8.length;

               for(int var10 = 0; var10 < var9; ++var10) {
                  File file = var8[var10];
                  if (file.isFile()) {
                     FileInputStream input = new FileInputStream(localDirectory + "/" + file.getName());
                     ftp.storeFile(file.getName(), input);
                     input.close();
                     file.delete();
                  }
               }
            }

            boolean logout = ftp.logout();
            if (logout) {
               System.out.println("Connection close...");
            }
         } else {
            System.out.println("Connection fail...");
         }
      } catch (IOException var21) {
         var21.printStackTrace();
      } finally {
         try {
            ftp.disconnect();
         } catch (IOException var20) {
            var20.printStackTrace();
         }

      }

   }

   public void FtpServerConn855(String accountname) {
      FTPClient ftp = new FTPClient();
      String remoteDirectory;
      if (accountname.equalsIgnoreCase("Walmart")) {
         remoteDirectory = PropertyFileHandler.PROPERTY_OBJECT.getProperty("855_EVA_FTP_FOLDER_DIR");
      } else {
         remoteDirectory = PropertyFileHandler.PROPERTY_OBJECT.getProperty("855_FTP_FOLDER_DIR");
      }

      String localDirectory = System.getProperty("user.dir") + PropertyFileHandler.PROPERTY_OBJECT.getProperty("855_FTP_LOCAL_DIR");

      try {
         ftp.connect(PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_HOST_CONNECT"));
         boolean login = ftp.login(PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_LOGIN_USERNAME"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_LOGIN_PASSWORD"));
         if (login) {
            ftp.enterLocalPassiveMode();
            ftp.changeWorkingDirectory(remoteDirectory);
            File folder = new File(localDirectory);
            File[] localFiles = folder.listFiles();
            if (localFiles != null && localFiles.length > 0) {
               File[] var8 = folder.listFiles();
               int var9 = var8.length;

               for(int var10 = 0; var10 < var9; ++var10) {
                  File file = var8[var10];
                  if (file.isFile()) {
                     FileInputStream input = new FileInputStream(localDirectory + "/" + file.getName());
                     ftp.storeFile(file.getName(), input);
                     input.close();
                     file.delete();
                  }
               }
            }

            boolean logout = ftp.logout();
            if (logout) {
               System.out.println("Connection close...");
            }
         } else {
            System.out.println("Connection fail...");
         }
      } catch (IOException var21) {
         var21.printStackTrace();
      } finally {
         try {
            ftp.disconnect();
         } catch (IOException var20) {
            var20.printStackTrace();
         }

      }

   }

   public void FtpServerConn856(String accountname) {
      FTPClient ftp = new FTPClient();
      String remoteDirectory = PropertyFileHandler.PROPERTY_OBJECT.getProperty("856_FTP_FOLDER_DIR");
      String localDirectory = System.getProperty("user.dir") + PropertyFileHandler.PROPERTY_OBJECT.getProperty("856_FTP_LOCAL_DIR");

      try {
         ftp.connect(PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_HOST_CONNECT"));
         boolean login = ftp.login(PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_LOGIN_USERNAME"), PropertyFileHandler.PROPERTY_OBJECT.getProperty("FTP_LOGIN_PASSWORD"));
         if (login) {
            ftp.enterLocalPassiveMode();
            ftp.changeWorkingDirectory(remoteDirectory);
            File folder = new File(localDirectory);
            File[] localFiles = folder.listFiles();
            if (localFiles != null && localFiles.length > 0) {
               File[] var8 = folder.listFiles();
               int var9 = var8.length;

               for(int var10 = 0; var10 < var9; ++var10) {
                  File file = var8[var10];
                  if (file.isFile()) {
                     FileInputStream input = new FileInputStream(localDirectory + "/" + file.getName());
                     ftp.storeFile(file.getName(), input);
                     input.close();
                     file.delete();
                  }
               }
            }

            boolean logout = ftp.logout();
            if (logout) {
               System.out.println("Connection close...");
            }
         } else {
            System.out.println("Connection fail...");
         }
      } catch (IOException var21) {
         var21.printStackTrace();
      } finally {
         try {
            ftp.disconnect();
         } catch (IOException var20) {
            var20.printStackTrace();
         }

      }

   }
}
