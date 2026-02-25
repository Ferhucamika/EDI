/* Decompiler 4ms, total 117ms, lines 26 */
package com.erplogic.sps.common.utilities;

import java.io.File;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

public class MarshallAndUnMarshall {
   public static Unmarshaller marshallXmlFile(Class classobj) {
      Unmarshaller jaxbUnmarshaller = null;

      try {
         JAXBContext jaxbContext = JAXBContext.newInstance(classobj);
         jaxbUnmarshaller = jaxbContext.createUnmarshaller();
      } catch (Exception var3) {
         Log4jHandler.infoLogger(var3.toString(), MarshallAndUnMarshall.class);
      }

      return jaxbUnmarshaller;
   }

   public static File getInputFile(String filePath) {
      File file = new File(System.getProperty("user.dir") + filePath);
      return file;
   }
}
