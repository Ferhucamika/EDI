/* Decompiler 9ms, total 116ms, lines 64 */
package com.erplogic.sps.common.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import org.apache.commons.net.PrintCommandListener;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPReply;

public class FTPFileupload {
   FTPClient ftp = null;

   public FTPFileupload(String host, String user, String pwd) throws Exception {
      this.ftp = new FTPClient();
      this.ftp.addProtocolCommandListener(new PrintCommandListener(new PrintWriter(System.out)));
      this.ftp.connect(host);
      int reply = this.ftp.getReplyCode();
      if (!FTPReply.isPositiveCompletion(reply)) {
         this.ftp.disconnect();
         throw new Exception("Exception in connecting to FTP Server");
      } else {
         this.ftp.login(user, pwd);
         this.ftp.setFileType(2);
         this.ftp.enterLocalPassiveMode();
      }
   }

   public void uploadFile(String localFileFullName, String fileName, String hostDir) throws Exception {
      InputStream input = new FileInputStream(new File(localFileFullName));
      Throwable var5 = null;

      try {
         this.ftp.storeFile(hostDir + fileName, input);
      } catch (Throwable var14) {
         var5 = var14;
         throw var14;
      } finally {
         if (input != null) {
            if (var5 != null) {
               try {
                  input.close();
               } catch (Throwable var13) {
                  var5.addSuppressed(var13);
               }
            } else {
               input.close();
            }
         }

      }

   }

   public void disconnect() throws IOException {
      if (this.ftp.isConnected()) {
         this.ftp.logout();
         this.ftp.disconnect();
      }

   }
}
