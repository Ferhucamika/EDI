/* Decompiler 35ms, total 172ms, lines 231 */
package com.erplogic.sps.common.utilities;

import com.sap._0025207661_one_off.y050crajy_.CustomCustomerInvocieCustomCusomerInvoiceQueryByElementsSimpleByConfirmationMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomCustomerInvocieCustomCusomerInvoiceQueryByElementsSimpleByRequestMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomCustomerInvocieCustomCusomerInvoiceUpdateConfirmationMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomCustomerInvocieCustomCusomerInvoiceUpdateRequestMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomODIService;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryQueryByElementsSimpleByConfirmationMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryQueryByElementsSimpleByRequestMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryReadByIDQueryMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryReadByIDResponseMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryUpdateConfirmationMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomOutboundDeliveryUpdateRequestMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomSalesOrderQueryByElementsSimpleByConfirmationMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomSalesOrderQueryByElementsSimpleByRequestMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomSalesOrderReadByIDQueryMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomSalesOrderReadByIDResponseMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomSalesOrderUpdateConfirmationMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomSalesOrderUpdateRequestMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomerInvoiceService;
import com.sap._0025207661_one_off.y050crajy_.CustomerInvoiceUpdateConfirmationMessageSync;
import com.sap._0025207661_one_off.y050crajy_.CustomerInvoiceUpdateRequestMessageSync;
import com.sap._0025207661_one_off.y050crajy_.ManageCustomSalesOrderService;
import com.sap._0025207661_one_off.y050crajy_.ManageCustomerInvoiceService;
import com.sap._0025207661_one_off.y050crajy_.Y050CRAJYManageCustomCustomerInvocieIn;
import com.sap._0025207661_one_off.y050crajy_.Y050CRAJYManageCustomOutboundDeliveryIn;
import com.sap._0025207661_one_off.y050crajy_.Y050CRAJYManageCustomSalesOrderIn;
import com.sap._0025207661_one_off.y050crajy_.Y050CRAJYManageCustomerInvoice;
import com.sap.xi.a1s.global.CustomerByElementsQueryMessageSync;
import com.sap.xi.a1s.global.CustomerInvoiceByElementsQueryMessageSync;
import com.sap.xi.a1s.global.CustomerInvoiceByElementsResponseMessageSync;
import com.sap.xi.a1s.global.CustomerResponseMessageSync;
import com.sap.xi.a1s.global.InvoiceService;
import com.sap.xi.a1s.global.ManageODIService;
import com.sap.xi.a1s.global.ManageODIn;
import com.sap.xi.a1s.global.ManageSalesOrderIn;
import com.sap.xi.a1s.global.ManageSalesOrderService;
import com.sap.xi.a1s.global.MaterialByElementsQueryMessageSync;
import com.sap.xi.a1s.global.MaterialByElementsResponseMessageSync;
import com.sap.xi.a1s.global.ODByIDResponseMessageSync;
import com.sap.xi.a1s.global.ODByUUIDQuerySync;
import com.sap.xi.a1s.global.QueryCustomerIn;
import com.sap.xi.a1s.global.QueryCustomerInService850;
import com.sap.xi.a1s.global.QueryCustomerInvoiceIn;
import com.sap.xi.a1s.global.QueryMaterialIn;
import com.sap.xi.a1s.global.QueryMaterialInService;
import com.sap.xi.a1s.global.QuerySaleOrderServiceIn;
import com.sap.xi.a1s.global.QuerySalesOrderIn;
import com.sap.xi.a1s.global.SalesOrderByElementsQueryMessageSync;
import com.sap.xi.a1s.global.SalesOrderByElementsResponseMessageSync;
import com.sap.xi.a1s.global.SalesOrderMaintainConfirmationBundleMessageSync;
import com.sap.xi.a1s.global.SalesOrderMaintainRequestBundleMessageSync;
import com.sap.xi.a1s.global.StandardFaultMessage;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.xml.ws.BindingProvider;

public class SoapWebServiceConnection {
   private final String webServiceUrl;
   private final String webServiceUserName;
   private final String webServicePassword;
   private final String webServiceName;
   ManageSalesOrderService service;
   ManageSalesOrderIn port;
   QuerySaleOrderServiceIn serviceQuery;
   QuerySalesOrderIn portQuery;
   InvoiceService serviceCustomerInvoice;
   QueryCustomerInvoiceIn portCustomerInvoice;
   CustomerInvoiceService serviceQueryCustomerInvoice;
   Y050CRAJYManageCustomCustomerInvocieIn portQueryCustomerInvoice;
   QueryCustomerInService850 serviceQueryCustomerIn;
   QueryCustomerIn portQueryCustomerIn;
   ManageCustomSalesOrderService serviceQueryCustomSalesOrder;
   Y050CRAJYManageCustomSalesOrderIn portQueryCustomSalesOrder;
   ManageCustomerInvoiceService serviceUpdateManageCI;
   Y050CRAJYManageCustomerInvoice portUpdateManageCI;
   QueryMaterialInService serviceQueryMaterialIn;
   QueryMaterialIn portQueryMaterial;
   CustomODIService serviceCustomODI;
   Y050CRAJYManageCustomOutboundDeliveryIn portCustomODIIn;
   ManageODIService serviceStandardODI;
   ManageODIn portStandardODIn;
   private Map<String, Object> context;

   public SoapWebServiceConnection(String webServiceUrl, String webServiceUserName, String webServicePassword, String webServiceName) {
      this.webServiceUrl = webServiceUrl;
      this.webServiceUserName = webServiceUserName;
      this.webServicePassword = webServicePassword;
      this.webServiceName = webServiceName;
      if (this.webServiceName.equalsIgnoreCase("EDI_850")) {
         this.service = new ManageSalesOrderService();
         this.port = this.service.getBinding();
         this.context = ((BindingProvider)this.port).getRequestContext();
      }

      if (this.webServiceName.equalsIgnoreCase("EDI_850_QUERY")) {
         this.serviceQuery = new QuerySaleOrderServiceIn();
         this.portQuery = this.serviceQuery.getBinding();
         this.context = ((BindingProvider)this.portQuery).getRequestContext();
      }

      if (this.webServiceName.equalsIgnoreCase("EDI_810")) {
         this.serviceCustomerInvoice = new InvoiceService();
         this.portCustomerInvoice = this.serviceCustomerInvoice.getBinding();
         this.context = ((BindingProvider)this.portCustomerInvoice).getRequestContext();
      }

      if (this.webServiceName.equalsIgnoreCase("EDI_810_QUERY")) {
         this.serviceQueryCustomerInvoice = new CustomerInvoiceService();
         this.portQueryCustomerInvoice = this.serviceQueryCustomerInvoice.getBinding();
         this.context = ((BindingProvider)this.portQueryCustomerInvoice).getRequestContext();
      }

      if (this.webServiceName.equalsIgnoreCase("EDI_850_Query_Customer")) {
         this.serviceQueryCustomerIn = new QueryCustomerInService850();
         this.portQueryCustomerIn = this.serviceQueryCustomerIn.getBinding();
         this.context = ((BindingProvider)this.portQueryCustomerIn).getRequestContext();
      }

      if (this.webServiceName.equalsIgnoreCase("EDI_855_CUSTOM_SALESORDER_QUERY")) {
         this.serviceQueryCustomSalesOrder = new ManageCustomSalesOrderService();
         this.portQueryCustomSalesOrder = this.serviceQueryCustomSalesOrder.getBinding();
         this.context = ((BindingProvider)this.portQueryCustomSalesOrder).getRequestContext();
      }

      if (this.webServiceName.equalsIgnoreCase("EDI_810_MANAGE_CI_UPDATE")) {
         this.serviceUpdateManageCI = new ManageCustomerInvoiceService();
         this.portUpdateManageCI = this.serviceUpdateManageCI.getBinding();
         this.context = ((BindingProvider)this.portUpdateManageCI).getRequestContext();
      }

      if (this.webServiceName.equalsIgnoreCase("EDI_850_QUERY_MATERIAL")) {
         this.serviceQueryMaterialIn = new QueryMaterialInService();
         this.portQueryMaterial = this.serviceQueryMaterialIn.getBinding();
         this.context = ((BindingProvider)this.portQueryMaterial).getRequestContext();
      }

      if (this.webServiceName.equalsIgnoreCase("EDI_856_CUSTOM_QUERY_ODI")) {
         this.serviceCustomODI = new CustomODIService();
         this.portCustomODIIn = this.serviceCustomODI.getBinding();
         this.context = ((BindingProvider)this.portCustomODIIn).getRequestContext();
      }

      if (this.webServiceName.equalsIgnoreCase("EDI_856_STANDARD_READ_ODI")) {
         this.serviceStandardODI = new ManageODIService();
         this.portStandardODIn = this.serviceStandardODI.getBinding();
         this.context = ((BindingProvider)this.portStandardODIn).getRequestContext();
      }

      this.context.put("javax.xml.ws.service.endpoint.address", this.webServiceUrl);
      this.context.put("javax.xml.ws.security.auth.username", this.webServiceUserName);
      this.context.put("javax.xml.ws.security.auth.password", this.webServicePassword);

      try {
         SSLContext sSLContext = SSLContext.getInstance("SSL");
         TrustManager[] trustAllCerts = null;
         sSLContext.init((KeyManager[])null, (TrustManager[])trustAllCerts, new SecureRandom());
         HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
      } catch (KeyManagementException | NoSuchAlgorithmException var7) {
         Log4jHandler.exceptionLogger("Exception", SoapWebServiceConnection.class, var7);
      }

   }

   public SalesOrderMaintainConfirmationBundleMessageSync maintainBundle(SalesOrderMaintainRequestBundleMessageSync salesOrderBundleMaintainRequestSync) throws StandardFaultMessage {
      return this.port.maintainBundle(salesOrderBundleMaintainRequestSync);
   }

   public SalesOrderByElementsResponseMessageSync findByElements(SalesOrderByElementsQueryMessageSync salesOrderByElementsQuerySync) throws StandardFaultMessage {
      return this.portQuery.findByElements(salesOrderByElementsQuerySync);
   }

   public CustomerInvoiceByElementsResponseMessageSync CIfindByElements(CustomerInvoiceByElementsQueryMessageSync customerInvoiceByElementsQuerySync) throws StandardFaultMessage {
      return this.portCustomerInvoice.findByElements(customerInvoiceByElementsQuerySync);
   }

   public CustomCustomerInvocieCustomCusomerInvoiceQueryByElementsSimpleByConfirmationMessageSync CIQueryByElements(CustomCustomerInvocieCustomCusomerInvoiceQueryByElementsSimpleByRequestMessageSync CustomCustomerInvocieQueryByElements) throws com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage {
      return this.portQueryCustomerInvoice.queryByElements(CustomCustomerInvocieQueryByElements);
   }

   public CustomCustomerInvocieCustomCusomerInvoiceUpdateConfirmationMessageSync CIUpdate(CustomCustomerInvocieCustomCusomerInvoiceUpdateRequestMessageSync CIIsprocesssedUpdate) throws com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage {
      return this.portQueryCustomerInvoice.update(CIIsprocesssedUpdate);
   }

   public CustomerResponseMessageSync QueryCustomerIn(CustomerByElementsQueryMessageSync customerByElementsQueryMessageSync) throws StandardFaultMessage {
      return this.portQueryCustomerIn.findByElements(customerByElementsQueryMessageSync);
   }

   public CustomSalesOrderQueryByElementsSimpleByConfirmationMessageSync QueryCustomSalesOrder(CustomSalesOrderQueryByElementsSimpleByRequestMessageSync customSalesOrderQueryByElementsSimpleByRequestMessageSync) throws com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage {
      return this.portQueryCustomSalesOrder.queryByElements(customSalesOrderQueryByElementsSimpleByRequestMessageSync);
   }

   public CustomSalesOrderReadByIDResponseMessageSync ReadCustomSalesOrder(CustomSalesOrderReadByIDQueryMessageSync customSalesOrderReadByIDQueryMessageSync) throws com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage {
      return this.portQueryCustomSalesOrder.read(customSalesOrderReadByIDQueryMessageSync);
   }

   public CustomSalesOrderUpdateConfirmationMessageSync UpdateCustomSalesOrder(CustomSalesOrderUpdateRequestMessageSync customSalesOrderUpdateRequestMessageSync) throws com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage {
      return this.portQueryCustomSalesOrder.update(customSalesOrderUpdateRequestMessageSync);
   }

   public CustomerInvoiceUpdateConfirmationMessageSync UpdateManageCI(CustomerInvoiceUpdateRequestMessageSync customerInvoiceUpdateRequestMessageSync) throws com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage {
      return this.portUpdateManageCI.update(customerInvoiceUpdateRequestMessageSync);
   }

   public MaterialByElementsResponseMessageSync QueryMaterial(MaterialByElementsQueryMessageSync materialByElementsQueryMessageSync) throws StandardFaultMessage {
      return this.portQueryMaterial.findByElements(materialByElementsQueryMessageSync);
   }

   public CustomOutboundDeliveryQueryByElementsSimpleByConfirmationMessageSync CustomQueryODI(CustomOutboundDeliveryQueryByElementsSimpleByRequestMessageSync customOutboundDeliveryQueryByElementsSimpleByRequestMessageSync) throws com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage, com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage {
      return this.portCustomODIIn.queryByElements(customOutboundDeliveryQueryByElementsSimpleByRequestMessageSync);
   }

   public CustomOutboundDeliveryReadByIDResponseMessageSync CustomReadODI(CustomOutboundDeliveryReadByIDQueryMessageSync readRequest) throws com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage, com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage {
      return this.portCustomODIIn.read(readRequest);
   }

   public CustomOutboundDeliveryUpdateConfirmationMessageSync CustomUpadeODI(CustomOutboundDeliveryUpdateRequestMessageSync updateRequest) throws com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage, com.sap._0025207661_one_off.y050crajy_.StandardFaultMessage {
      return this.portCustomODIIn.update(updateRequest);
   }

   public ODByIDResponseMessageSync StandardReadODI(ODByUUIDQuerySync oDByUUIDQuerySync) throws StandardFaultMessage {
      return this.portStandardODIn.read(oDByUUIDQuerySync);
   }
}
