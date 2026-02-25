/* Decompiler 19ms, total 126ms, lines 95 */
package com.erplogic.sps.common.utilities;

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

public class GmailTrigger {
   public static void triggerGmail(String attachmentFileName, String filePatth, String subject, String messageBody, String emailTos) {
      final String emailFrom = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_FROM");
      final String emailSenderPassword = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_PASSWORD");
      String to = emailTos;
      String from = emailFrom;
      String host = "smtp.gmail.com";
      Properties props = new Properties();
      props.put("mail.smtp.auth", "true");
      props.put("mail.smtp.starttls.enable", "true");
      props.put("mail.smtp.host", host);
      props.put("mail.smtp.port", "25");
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
         Log4jHandler.infoLogger("Email Sent Success....", GmailTrigger.class);
      } catch (AddressException var20) {
      } catch (MessagingException var21) {
         throw new RuntimeException(var21);
      }

   }

   public static void triggerEmailWithoutAttachment(String subject, String messageBody, String emailTos) {
      String to = emailTos;
      String from = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_FROM");
      final String username = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_FROM");
      final String password = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_PASSWORD");
      String host = "smtp.gmail.com";
      Properties props = new Properties();
      props.put("mail.smtp.auth", "true");
      props.put("mail.smtp.starttls.enable", "true");
      props.put("mail.smtp.host", host);
      props.put("mail.smtp.port", "25");
      Session session = Session.getInstance(props, new Authenticator() {
         protected PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(username, password);
         }
      });

      try {
         Message message = new MimeMessage(session);
         message.setFrom(new InternetAddress(from));
         message.setRecipients(RecipientType.TO, InternetAddress.parse(to));
         message.setSubject(subject);
         message.setText(messageBody);
         Transport.send(message);
         Log4jHandler.infoLogger("Email Sent Success....", GmailTrigger.class);
      } catch (MessagingException var11) {
         var11.printStackTrace();
      }

   }
}
