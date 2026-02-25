/* Decompiler 11ms, total 113ms, lines 28 */
package com.erplogic.sps.common.utilities;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;

public class JaxbToXml {
   public static <T> void jaxbObjectToXML(T o, Class<T> clazz, String pacakage) {
      try {
         OutputStream os = new ByteArrayOutputStream();
         JAXBContext jaxbContext = JAXBContext.newInstance(clazz);
         Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
         jaxbMarshaller.setProperty("jaxb.formatted.output", Boolean.TRUE);
         JAXBElement<T> jaxbElement = new JAXBElement(new QName("", pacakage), clazz, o);
         System.out.println(jaxbElement.getValue().toString());
         jaxbMarshaller.marshal(jaxbElement, os);
         System.out.println(os.toString());
      } catch (JAXBException var7) {
         var7.printStackTrace();
      }

   }
}
