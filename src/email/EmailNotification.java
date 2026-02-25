/* Decompiler 24ms, total 131ms, lines 115 */
package com.erplogic.sps.common.utilities;

import java.io.IOException;
import java.util.Date;
import java.util.Properties;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.Authenticator;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.Message.RecipientType;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

public class EmailNotification {
   public static void sendEmailWithAttachments() throws AddressException, MessagingException {
      String host = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_HOSTNAME");
      String port = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_PORT");
      String mailFrom = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_FROM_ADDRESS");
      String mailTo = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_TO_ADDRESS");
      String subject = "EDI-Notification";
      String message = "EDI notification";
      String[] attachFiles = new String[]{"C:/Users/asus/Documents/testproject.txt"};
      Properties properties = new Properties();
      properties.put("mail.smtp.host", host);
      properties.put("mail.smtp.port", port);
      Session session = Session.getDefaultInstance(properties);
      Message msg = new MimeMessage(session);
      msg.setFrom(new InternetAddress(mailFrom));
      InternetAddress[] toAddresses = new InternetAddress[]{new InternetAddress(mailTo)};
      msg.setRecipients(RecipientType.TO, toAddresses);
      msg.setSubject(subject);
      msg.setSentDate(new Date());
      MimeBodyPart messageBodyPart = new MimeBodyPart();
      messageBodyPart.setContent(message, "text/html");
      Multipart multipart = new MimeMultipart();
      multipart.addBodyPart(messageBodyPart);
      if (attachFiles != null && attachFiles.length > 0) {
         String[] var13 = attachFiles;
         int var14 = attachFiles.length;

         for(int var15 = 0; var15 < var14; ++var15) {
            String filePath = var13[var15];
            MimeBodyPart attachPart = new MimeBodyPart();

            try {
               attachPart.attachFile(filePath);
            } catch (IOException var19) {
               var19.printStackTrace();
            }

            multipart.addBodyPart(attachPart);
         }
      }

      msg.setContent(multipart);
      Transport.send(msg);
   }

   public void triggerGmail(String attachmentFileName, String filePatth, String subject, String messageBody) {
      final String emailFrom = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_FROM_ADDRESS_GMAIL");
      String emailTo = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_TO_ADDRESS_GMAIL");
      final String emailSenderPassword = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_PASSWORD_GMAIL");
      String to = emailTo;
      String from = emailFrom;
      String host = "smtp.gmail.com";
      Properties props = new Properties();
      props.put("mail.smtp.auth", "true");
      props.put("mail.smtp.starttls.enable", "true");
      props.put("mail.smtp.host", host);
      props.put("mail.smtp.port", "465");
      props.put("mail.smtp.socketFactory.port", "465");
      props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
      props.put("mail.smtp.ssl.trust", host);
      props.put("mail.smtp.socketFactory.fallback", "false");
      Session session = Session.getInstance(props, new Authenticator() {
         protected PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(emailFrom, emailSenderPassword);
         }
      });

      try {
         Message message = new MimeMessage(session);
         message.setFrom(new InternetAddress(from));
         message.setRecipients(RecipientType.TO, InternetAddress.parse(to));
         message.setSubject(subject);
         BodyPart messageBodyPart = new MimeBodyPart();
         messageBodyPart.setText(messageBody);
         Multipart multipart = new MimeMultipart();
         multipart.addBodyPart(messageBodyPart);
         messageBodyPart = new MimeBodyPart();
         DataSource source = new FileDataSource(filePatth);
         messageBodyPart.setDataHandler(new DataHandler(source));
         messageBodyPart.setFileName(attachmentFileName);
         multipart.addBodyPart(messageBodyPart);
         message.setContent(multipart);
         Transport.send(message);
         System.out.println("Email Sent Success....from gmail");
      } catch (AddressException var20) {
      } catch (MessagingException var21) {
         throw new RuntimeException(var21);
      }

   }
}
