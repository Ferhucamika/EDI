/* Decompiler 10ms, total 120ms, lines 67 */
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

public class EmailTrigger {
   public static void triggerMail(String attachmentFileName, String filePatth, String subject, String messageBody, String emailTos) {
      final String emailFrom = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_FROM");
      final String emailSenderPassword = PropertyFileHandler.PROPERTY_OBJECT.getProperty("EMAIL_PASSWORD");
      System.out.println(emailFrom);
      System.out.println(emailTos);
      String to = emailTos;
      String from = emailFrom;
      String host = "mail.smtp2go.com";
      Properties props = new Properties();
      props.put("mail.smtp.auth", "true");
      props.put("mail.smtp.starttls.enable", "true");
      props.put("mail.smtp.host", host);
      props.put("mail.smtp.port", "2525");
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
         System.out.println("Email Sent successfully....");
      } catch (AddressException var20) {
         var20.printStackTrace();
      } catch (MessagingException var21) {
         throw new RuntimeException(var21);
      }

   }
}
