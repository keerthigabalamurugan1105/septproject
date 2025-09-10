package LRP_Import_Invoice_Scripts;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC017C extends Keywords {

	public void Import_Invoice_SC017C(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Import_Invoice_SC017C";
		
		


		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser").trim();
		String Import_Invoice_Module = Excel_data.get("Import_Invoice_Module");
		String BL_Num = Excel_data.get("BL_Num");
		String Condition = Excel_data.get("Condition");
		String InvoiceReversal_Module = Excel_data.get("InvoiceReversal_Module");
		String invoiceReversalRemarks = Excel_data.get("invoiceReversalRemarks");
		String invoiceReversedPopup = Excel_data.get("invoiceReversedPopup");
		String Global_search_value_Bl_No = Excel_data.get("Global_search_value_Bl_No").trim();
		String Global_search_value_Bl_Number = Excel_data.get("Global_search_value_Bl_Number");
		String BL_Retrive_from_Import_invoice = Excel_data.get("BL_Retrive_from_Import_invoice");
		String service_input = Excel_data.get("service_input");
		String vessel_code_input = Excel_data.get("vessel_code_input");
		String voyage_code = Excel_data.get("voyage_code_input");
		String Bound_code_input = Excel_data.get("Bound_code_input");
		String BL_Retrive_Option_ImportDoc = Excel_data.get("BL_Retrive_Option_ImportDoc");
		String BL_Filter_Type_Import_Doc = Excel_data.get("BL_Filter_Type_Import_Doc");
		String Port_Code = Excel_data.get("Port_Code");
		String Terminal_Code = Excel_data.get("Terminal_Code");
		String Import_Doc_Customer_Type_Header = Excel_data.get("Import_Doc_Customer_Type_Header");
		String Import_Doc_Customer_TypeValue = Excel_data.get("Import_Doc_Customer_TypeValue");
		String Import_Doc_Customer_CodeHeader = Excel_data.get("Import_Doc_Customer_CodeHeader");
		String Customer_Filter_Type = Excel_data.get("Customer_Filter_Type");
		String Customer_Filter_Condition = Excel_data.get("Customer_Filter_Condition");
		String importInvoiceSavedPopup = Excel_data.get("ImportInvoiceSavedPopup");
		String ImportDocumentaion_Module = Excel_data.get("ImportDocumentaion_Module");
		String Invoice_Table_Headers = Excel_data.get("ID_Invoice_Table_Headers");
		String columnHeaders_DetentionCharges = Excel_data.get("ColumnHeaders_DetentionCharges");
		String detentionCharges_Table_Name_In = Excel_data.get("DetenttionCharges_Table_Name_In");
		String columnHeaders_PortStorageCharges = Excel_data.get("ColumnHeaders_PortStorageCharges");
		String portStorageCharges_Table_Name_In = Excel_data.get("PortStorageCharges_Table_Name_In");
		String importInvoiceUpdatedPopup = Excel_data.get("ImportInvoiceUpdatedPopup");
		String IMD_Charges_Table_Headers = Excel_data.get("IMD_Charges_Table_Headers");
		String IMD_CollectCharges_Table_Name = Excel_data.get("IMD_CollectCharges_Table_Name");
		String IMD_container_Table = Excel_data.get("IMD_container_Table");
		String IMD_container_Table_Headers = Excel_data.get("IMD_container_Table_Headers");
		String reverse_Option = Excel_data.get("reverse_Option");


		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);

		verifyMainMenu(driver);

		Step_Start(1, "switch to import agency", test, test1);

		SwitchProfile(driver, AgencyUser);

		Step_End(1, "switch to import agency", test, test1);
		Step_Start(2, ".open the import invoice module .", test, test1);

		moduleNavigate(driver, Import_Invoice_Module);

		Step_End(2, ".open the import invoice module .", test, test1);

		Step_Start(3, "click the new button", test, test1);

		newButton(driver);

		Step_End(3, "click the new button", test, test1);

		Step_Start(4, "click the by vessel/BL option", test, test1);

		if (BL_Retrive_from_Import_invoice.equals("By BL Number")) {

			Step_Start(4, " Click on BL NO Search and Paste the BL in the search and then load the BL.", test, test1);

			waitForElement(driver, import_invoice_bl_search);
			click(driver, import_invoice_bl_search);

			globalValueSearchWindow(driver, Condition, Global_search_value_Bl_Number, BL_Num, "", "", "", "");

			waitForElement(driver, import_invoice_bl);
			String BL_Numberact = getAttribute(driver, import_invoice_bl, "value");
			System.out.println(BL_Numberact);

			Step_End(4, " Click on BL NO Search and Paste the BL in the search and then load the BL.", test, test1);

		}

		if (BL_Retrive_from_Import_invoice.equals("By Vessel")) {

			Step_Start(4, "click the by vessel option", test, test1);

			waitForElement(driver, by_vessels_select);
			click(driver, by_vessels_select);

			Step_End(4, "click the by vessel option", test, test1);
			Step_Start(5, "enter the service in service field", test, test1);

			waitForElement(driver, service_text);
			sendKeys(driver, service_text, service_input);

			Step_End(5, "enter the service in service field", test, test1);
			Step_Start(6, "automatically service details has to be populated based on the given service", test, test1);

			waitForElement(driver, vessels_code_input);

			Step_End(6, "automatically service details has to be populated based on the given service", test, test1);
			Step_Start(7, "select the serive ,vessel and voyage details for that bl", test, test1);

			sendKeys(driver, vessels_code_input, vessel_code_input);
			waitForElement(driver, voyage_code_input);
			sendKeys(driver, voyage_code_input, voyage_code);
			waitForElement(driver, bounnd_code_input);
			sendKeys(driver, bounnd_code_input, Bound_code_input);

			waitForElement(driver, Select_grid);
			click(driver, Select_grid);

			Step_End(7, "select the serive ,vessel and voyage details for that bl", test, test1);
			Step_Start(8, "before click the customer field ", test, test1);

			Step_Start(9,
					"go the import documentation module retrieve the same bl and go to the customer tab --copy the consignee customer code or name ",
					test, test1);

			moduleNavigate(driver, ImportDocumentaion_Module);
			if (BL_Retrive_Option_ImportDoc.equalsIgnoreCase("By_BL")) {

				waitForElement(driver, SearchButton_Toolbar);
				click(driver, SearchButton_Toolbar);

				globalValueSearchWindow(driver, Condition, BL_Filter_Type_Import_Doc, BL_Num, "", "", "", "");

			} else if (BL_Retrive_Option_ImportDoc.equalsIgnoreCase("By_Service")) {

				newButton(driver);
				waitForElement(driver, ID_servicename);
				sendKeys(driver, ID_servicename, service_input);

				sendKeys(driver, ID_grid_vesselcode, vessel_code_input);
				sendKeys(driver, ID_grid_voyagecode, voyage_code);
				sendKeys(driver, ID_grid_bound, Bound_code_input);
				sendKeys(driver, ID_grid_portcode, Port_Code);

				horizontalscroll(driver, grid_scroll, 300);
				click(driver, ID_grid_terminal);
				sendKeys(driver, ID_grid_terminal, Terminal_Code);
				waitForElement(driver, service_grid_first_row);
				click(driver, service_grid_first_row);

				waitForElement(driver, service_select_btn);
				click(driver, service_select_btn);

				waitForElement(driver, ID_Show_Button);
				click(driver, ID_Show_Button);
			}

			scrollBottom(driver);
			waitForElement(driver, Customer_Tab);
			click(driver, Customer_Tab);

			waitForElement(driver, Customer_Table_Header);

			List<Map<String, String>> ImportDoc_Customer_Tabledata = getTableData(driver, Customer_Table_Header,
					Customer_Table_Row);
			String CustomerCode = getValueByFirstColumnAndHeader(ImportDoc_Customer_Tabledata,
					Import_Doc_Customer_Type_Header, Import_Doc_Customer_TypeValue, Import_Doc_Customer_CodeHeader);
			scrollTop(driver);

			Step_End(9,
					"go the import documentation module retrieve the same bl and go to the customer tab --copy the consignee customer code or name ",
					test, test1);

			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);

			Step_Start(10, ".click the customer field and put the CN code or name", test, test1);

			waitForElement(driver, customer_Search_Icon);
			click(driver, customer_Search_Icon);

			globalValueSearchWindow(driver, Customer_Filter_Condition, Customer_Filter_Type, CustomerCode, "", "", "",
					"");

			waitForElement(driver, BL_Show_click);
			click(driver, BL_Show_click);

			Step_End(11, "load the same Customer and click on SHow BL button", test, test1);

		}

		Step_Start(12, "select the draft and click the save button in tool bar", test, test1);

		waitForElement(driver, importInvoice_Draft_Button);
		click(driver, importInvoice_Draft_Button);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(12, "select the draft and click the save button in tool bar", test, test1);
		Step_Start(13, "system has validate import invoice saved...click ok", test, test1);

		waitForPopup(driver, popup_Message, importInvoiceSavedPopup);
		String actualPopup = getText(driver, popup_Message);
		if (actualPopup.equals(importInvoiceSavedPopup)) {

			Extent_pass(driver,
					"Matched || Expected popup : " + importInvoiceSavedPopup + " || Actual popup : " + actualPopup,
					test, test1);
			System.out.println(
					"Matched || Expected popup : " + importInvoiceSavedPopup + " || Actual popup : " + actualPopup);
			click(driver, popup_Message_Ok_Button);

		} else {
			System.out.println(
					"Not Matched || Expected popup : " + importInvoiceSavedPopup + " || Actual popup : " + actualPopup);
			Extent_fail(driver,
					"Not Matched || Expected popup : " + importInvoiceSavedPopup + " || Actual popup : " + actualPopup,
					test, test1);
		}

		Step_End(13, "system has validate import invoice saved...click ok", test, test1);
		Step_Start(14, "click the edit button in tool bar", test, test1);

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);

		Step_End(14, "click the edit button in tool bar", test, test1);
		Step_Start(15, "select the issued", test, test1);

		waitForElement(driver, issued_Button);
		click(driver, issued_Button);

		Step_End(15, "select the issued", test, test1);
		Step_Start(16, "click the save button in tool bar", test, test1);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(16, "click the save button in tool bar", test, test1);
		Step_Start(17, "system has validate import invoice updated.click ok", test, test1);

		waitForPopup(driver, popup_Message, importInvoiceUpdatedPopup);

		actualPopup = getText(driver, popup_Message);

		if (actualPopup.equals(importInvoiceUpdatedPopup)) {

			Extent_pass(driver,
					"Matched || Expected popup : " + importInvoiceUpdatedPopup + " || Actual popup : " + actualPopup,
					test, test1);
			System.out.println(
					"Matched || Expected popup : " + importInvoiceUpdatedPopup + " || Actual popup : " + actualPopup);
			click(driver, popup_Message_Ok_Button);

		} else {
			System.out.println("Not Matched || Expected popup : " + importInvoiceUpdatedPopup + " || Actual popup : "
					+ actualPopup);
			Extent_fail(driver, "Not Matched || Expected popup : " + importInvoiceUpdatedPopup + " || Actual popup : "
					+ actualPopup, test, test1);
		}

		Step_End(17, "system has validate import invoice updated.click ok", test, test1);


		List<Map<String, String>> invoice_Tabledata = getTableData(driver, importInvoice_Table_Header,
				importInvoice_Table_Row);

		List<String> columnheaders_Invoice = splitAndExpand(Invoice_Table_Headers);

		List<String> invoiceNumbers = getValuesByHeader(invoice_Tabledata, columnheaders_Invoice.get(0));

		ArrayList<String> inv_Numbers = new ArrayList<String>();
		for (int i = 0; i < invoiceNumbers.size(); i++) {
			inv_Numbers.add(invoiceNumbers.get(i));
		}

		System.out.println("inv_Numbers : " + inv_Numbers);

		String invNumber = invoiceNumbers.get(0);


		
//		Detention Charges 

			waitForElement(driver, detentionCharges_Tab_IN);
			click(driver, detentionCharges_Tab_IN);

			waitForElement(driver, detentionCharges_Table_Rows_IN);
			List<WebElement> total_Rows_detention = listOfElements(driver, detentionCharges_Table_Rows_IN);
			int manifestRows_detention = total_Rows_detention.size();

			Extent_pass(driver, "Count of Detention Charges in Import Invoice : " + manifestRows_detention, test, test1);

			List<Map<String, String>> detentionCharges_Tabledata = getTableData(driver, detentionCharges_Table_Columns_IN,
					detentionCharges_Table_Rows_IN);

			List<String> detentionCharges_headers = splitAndExpand(columnHeaders_DetentionCharges);

			String detentionCharges_Tabledata_Report = TableDataForReport(driver, detentionCharges_Tabledata,
					detentionCharges_Table_Name_In, detentionCharges_headers);

//				Container number		

			List<String> containerNumber_detentionCharges = getValuesByHeader(detentionCharges_Tabledata,
					"Container Number");

			ArrayList<String> invoice_containerNumber_detentionCharges = new ArrayList<String>();

			for (int i = 0; i < containerNumber_detentionCharges.size(); i++) {
				invoice_containerNumber_detentionCharges.add(containerNumber_detentionCharges.get(i));
			}
			System.out.println("Invoice Container Number : " + invoice_containerNumber_detentionCharges);

//				Container type

			List<String> containerType_detentionCharges = getValuesByHeader(detentionCharges_Tabledata, "Container Type");

			ArrayList<String> invoice_containerType_detentionCharges = new ArrayList<String>();

			for (int i = 0; i < containerType_detentionCharges.size(); i++) {
				invoice_containerType_detentionCharges.add(containerType_detentionCharges.get(i));
			}

			System.out.println("Invoice Container Type : " + invoice_containerType_detentionCharges);

			if (isDisplayed(driver, detentionCharges_Table_Rows_IN)) {
				System.out.println(
						"Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab || Actual result is : Detention Charges Table is displayed in Import Invoice Detention Charges Tab ");
				Extent_pass(driver,
						"Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab || Actual result is : Detention Charges Table is displayed in Import Invoice Detention Charges Tab",
						test, test1);
				Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + detentionCharges_Tabledata_Report + "</pre>",
						test, test1);
			} else {
				System.out.println(
						"Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab || Actual result is : Detention Charges Table is not displayed in Import Invoice Detention Charges Tab ");
				Extent_fail(driver,
						"Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab || Actual result is : Detention Charges Table is not displayed in Import Invoice Detention Charges Tab",
						test, test1);
			}

//			 Port Storage Charges Tab	

			waitForElement(driver, portStorageCharges_Tab_IN);
			click(driver, portStorageCharges_Tab_IN);

			waitForElement(driver, portStorageCharges_Table_Rows_IN);
			List<WebElement> total_Rows_Port_Storage = listOfElements(driver, portStorageCharges_Table_Rows_IN);
			int manifestRows_Port_Storage = total_Rows_Port_Storage.size();

			Extent_pass(driver, "Count of Port Storage Charges in Import Invoice: " + manifestRows_Port_Storage, test,
					test1);

			List<Map<String, String>> portStorageCharges_Tabledata = getTableData(driver,
					portStorageCharges_Table_Columns_IN, portStorageCharges_Table_Rows_IN);

			List<String> portStorageCharges_headers = splitAndExpand(columnHeaders_PortStorageCharges);

			String portStorageCharges_Tabledata_Report = TableDataForReport(driver, portStorageCharges_Tabledata,
					portStorageCharges_Table_Name_In, portStorageCharges_headers);

//			Container number

			List<String> containerNumber_Port_Storage = getValuesByHeader(portStorageCharges_Tabledata, "Container Number");

			ArrayList<String> invoice_containerNumber_Port_Storage = new ArrayList<String>();

			for (int i = 0; i < containerNumber_Port_Storage.size(); i++) {
				invoice_containerNumber_Port_Storage.add(containerNumber_Port_Storage.get(i));
			}
			System.out.println("Invoice Container Number : " + invoice_containerNumber_Port_Storage);

//			Container type

			List<String> containerType_Port_Storage = getValuesByHeader(portStorageCharges_Tabledata, "Container Type");

			ArrayList<String> invoice_containerType_Port_Storage = new ArrayList<String>();

			for (int i = 0; i < containerType_Port_Storage.size(); i++) {
				invoice_containerType_Port_Storage.add(containerType_Port_Storage.get(i));
			}

			System.out.println("Invoice Container Type : " + invoice_containerType_Port_Storage);

			if (isDisplayed(driver, portStorageCharges_Table_Rows_IN)) {
				System.out.println(
						"Matched || Expected result is : Port storage Charges Table should be displayed in Import Invoice Port storage Charges Tab || Actual result is : Port storage Charges Table is displayed in Import Invoice Port storage Charges Tab ");
				Extent_pass(driver,
						"Matched || Expected result is : Port storage Charges Table should be displayed in Import Invoice Port storage Charges Tab || Actual result is : Port storage Charges Table is displayed in Import Invoice Port storage Charges Tab",
						test, test1);
				Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + portStorageCharges_Tabledata_Report + "</pre>",
						test, test1);
			} else {
				System.out.println(
						"Not Matched || Expected result is : Port storage Charges Table should be displayed in Import Invoice Port storage Charges Tab || Actual result is : Port storage Charges Table is not displayed in Import Invoice Port storage Charges Tab");
				Extent_fail(driver,
						"Not Matched || Expected result is : Port storage Charges Table should be displayed in Import Invoice Port storage Charges Tab || Actual result is : Port storage Charges Table is not displayed in Import Invoice Port storage Charges Tab",
						test, test1);
			}

			Step_End(18, "Go to Manifest Tab/Non Manifest Tab,Detention Tab,Storage Tab,\r\n"
					+ "If Manifest/Non Manifest follow below Steps,", test, test1);
			Step_End(19,
					"click on Manifest/Non Manifest Tab as per Test Data and CaptureValues (system has to refer only Charge details not for the tax related rows.)",
					test, test1);

		
			scrollTop(driver);
			
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
			
			
//			Import Documentation

			Step_Start(20, "Open Import Doc and load the same BL,", test, test1);

			moduleNavigate(driver, ImportDocumentaion_Module);

			Step_End(20, "Open Import Doc and load the same BL,", test, test1);
			Step_Start(21,
					" Go to charges tab if it is Manifest system has to Capture type as Manifest charges and Compare if it is non Manifest system has to capture type as Agency tab and Compare Capture Value,",
					test, test1);

			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);

			globalValueSearchWindow(driver, Condition, BL_Filter_Type_Import_Doc, BL_Num, "", "", "", "");

			
			waitForElement(driver, Collect_Charges_Tab);
			click(driver, Collect_Charges_Tab);

			Extent_call(test, test1,
					"Capture the Charge Code,Currency, Qty, Rate, and Amount Import Invoice and Compare in Import Documentation Module");

			scrollBottom(driver);
			waitForElement(driver, collectChargersTab_Rows);

			List<Map<String, String>> collect_Chareges_Tabledata = getTableData(driver, collectChargersTab_Coloumns,
					collectChargersTab_Rows);

			List<String> columnheaders = splitAndExpand(IMD_Charges_Table_Headers);
			String Charges_Tabledata = TableDataForReport(driver, collect_Chareges_Tabledata, IMD_CollectCharges_Table_Name,
					columnheaders);
			String firstcolumnHeader = "Type";
//			String firstColumnValue = "Manifest";
//			List<String> chargeCode_IMD = getValuesByFirstColumnAndHeader(collect_Chareges_Tabledata, firstcolumnHeader,
//					firstColumnValue, "Charge Code");
			scrollTop(driver);

//			int manifestCount_IMD = 0;
//
//			ArrayList<String> manifest_ChargeCodes_IMD = new ArrayList<String>();
//			for (int i = 0; i < chargeCode_IMD.size(); i++) {
//				manifest_ChargeCodes_IMD.add(chargeCode_IMD.get(i));
////				manifestCount_IMD++;
//			}

//			System.out.println("manifest_ChargeCodes_IMD : " + manifest_ChargeCodes_IMD);

			String firstColumnValue1 = "Agency";
			List<String> agencychargeCode_IMD = getValuesByFirstColumnAndHeader(collect_Chareges_Tabledata,
					firstcolumnHeader, firstColumnValue1, "Charge Code");
			scrollTop(driver);

//			int agencyCount_IMD = 0;
			ArrayList<String> agency_ChargeCodes_IMD = new ArrayList<String>();
			for (int i = 0; i < agencychargeCode_IMD.size(); i++) {
				agency_ChargeCodes_IMD.add(agencychargeCode_IMD.get(i));
//				agencyCount_IMD++;
			}

			System.out.println("manifest_ChargeCodes_IMD : " + agency_ChargeCodes_IMD);

		
			
		
			if (isDisplayed(driver, collectChargersTab_Manifest_Rows)) {
				System.out.println(
						"Passed || Expected result is : Collect Charges Table should be displayed in Import Documentation Collect Storage Charges Tab || Actual result is : Collect Charges Table is displayed in Import Documentation Collect Storage Charges Tab");
				Extent_pass(driver,
						"Passed || Expected result is : Collect Charges Table should be displayed in Import Documentation Collect Storage Charges Tab || Actual result is : Collect Charges Table is displayed in Import Documentation Collect Storage Charges Tab",
						test, test1);
				Extent_pass(driver, "Passed ||  Collect Charges Table : \n" + "<pre>" + Charges_Tabledata + "</pre>", test,
						test1);
			} else {
				System.out.println(
						"Fail || Expected result is : Collect Charges Table should be displayed in Import Documentation Collect Storage Charges Tab || Actual result is : Collect Charges Table is not displayed in Import Documentation Collect Storage Charges Tab");
				Extent_fail(driver,
						"Fail || Expected result is : Collect Charges Table should be displayed in Import Documentation Collect Storage Charges Tab || Actual result is : Collect Charges Table is not displayed in Import Documentation Collect Storage Charges Tab",
						test, test1);
			}

			Step_End(21,
					" Go to charges tab if it is Manifest system has to Capture type as Manifest charges and Compare if it is non Manifest system has to capture type as Agency tab and Compare Capture Value,",
					test, test1);
			Step_Start(22, "click on Detention/Storage Tab as per Test Data and CaptureValues", test, test1);

			waitForElement(driver, Container_Tab);
			click(driver, Container_Tab);

			scrollBottom(driver);

			// Locate the headers table
			List<String> container_headers = splitAndExpand(IMD_container_Table_Headers);
			waitForElement(driver, Container_Table_Row);
			List<Map<String, String>> container_data = getTableDatawithscroll(driver, Container_Table_Header,
					Container_Table_Row, Container_Table_Scroll, 80, -3600);
			String container_Tabledata = TableDataForReport(driver, container_data, IMD_container_Table, container_headers);

			ArrayList<String> eqpNumber_IMD = new ArrayList<String>();
			ArrayList<String> eqpType_IMD = new ArrayList<String>();

			List<String> importDocumentation_Eqp_ID = getValuesByHeader(container_data, "Equipment Id");
			List<String> importDocumentation_Eqp_Type = getValuesByHeader(container_data, "Equipment Type");

			for (int i = 0; i < importDocumentation_Eqp_ID.size(); i++) {
				eqpNumber_IMD.add(importDocumentation_Eqp_ID.get(i));
			}
			System.out.println("eqpNumber_IMD : " + eqpNumber_IMD);

			for (int i = 0; i < importDocumentation_Eqp_Type.size(); i++) {
				eqpType_IMD.add(importDocumentation_Eqp_Type.get(i));
			}
			System.out.println("eqpType_IMD : " + eqpType_IMD);

			Step_End(22, "click on Detention/Storage Tab as per Test Data and CaptureValues", test, test1);

			Extent_call(test, test1, "-------verify--------\r\n" + "\r\n"
					+ "Capture the Equipment id, Equipment Type and Compare in Import Documentation Container tab.");

			for (int i = 0; i < eqpNumber_IMD.size(); i++) {

				if (eqpNumber_IMD.contains(invoice_containerNumber_detentionCharges.get(i))) {
					if (i == eqpNumber_IMD.size() - 1) {
						System.out.println("Matched || Container ID in Import invoice Detention charges tab : "
								+ invoice_containerNumber_detentionCharges + " || Equipment ID in Import Documentation : "
								+ eqpNumber_IMD);
						Extent_pass(driver,
								"Matched || Container ID in Import invoice Detention charges tab : "
										+ invoice_containerNumber_detentionCharges
										+ " || Equipment ID in Import Documentation : " + eqpNumber_IMD,
								test, test1);
					}
				} else {
					System.out.println("Not Matched || Container ID in Import invoice Detention charges tab : "
							+ invoice_containerNumber_detentionCharges + " || Equipment ID in Import Documentation : "
							+ eqpNumber_IMD);
					Extent_fail(driver,
							"Not Matched || Container ID in Import invoice Detention charges tab : "
									+ invoice_containerNumber_detentionCharges
									+ " || Equipment ID in Import Documentation : " + eqpNumber_IMD,
							test, test1);

				}
			}
			for (int i = 0; i < eqpType_IMD.size(); i++) {

				if (eqpType_IMD.contains(invoice_containerType_detentionCharges.get(i))) {
					if (i == eqpType_IMD.size() - 1) {
						System.out.println("Matched || Container Type in Import invoice Detention charges tab : "
								+ invoice_containerType_detentionCharges + " || Equipment Type in Import Documentation : "
								+ eqpType_IMD);
						Extent_pass(driver,
								"Matched || Container Type in Import invoice Detention charges tab : "
										+ invoice_containerType_detentionCharges
										+ " || Equipment Type in Import Documentation : " + eqpType_IMD,
								test, test1);
					}
				} else {
					System.out.println("Not Matched || Container Type in Import invoice Detention charges tab : "
							+ invoice_containerType_detentionCharges + " || Equipment Type in Import Documentation : "
							+ eqpType_IMD);
					Extent_fail(driver,
							"Not Matched || Container Type in Import invoice Detention charges tab : "
									+ invoice_containerType_detentionCharges
									+ " || Equipment Type in Import Documentation : " + eqpType_IMD,
							test, test1);

				}
			}

			for (int i = 0; i < eqpNumber_IMD.size(); i++) {

				if (eqpNumber_IMD.contains(invoice_containerNumber_Port_Storage.get(i))) {
					if (i == eqpNumber_IMD.size() - 1) {
						System.out.println("Matched || Container ID in Import invoice Port Storage charges tab : "
								+ invoice_containerNumber_Port_Storage + " || Equipment ID in Import Documentation : "
								+ eqpNumber_IMD);
						Extent_pass(driver,
								"Matched || Container ID in Import invoice Port Storage charges tab : "
										+ invoice_containerNumber_Port_Storage
										+ " || Equipment ID in Import Documentation : " + eqpNumber_IMD,
								test, test1);
					}
				} else {
					System.out.println("Not Matched || Container ID in Import invoice Port Storage charges tab : "
							+ invoice_containerNumber_Port_Storage + " || Equipment ID in Import Documentation : "
							+ eqpNumber_IMD);
					Extent_fail(driver,
							"Not Matched || Container ID in Import invoice Port Storage charges tab : "
									+ invoice_containerNumber_Port_Storage + " || Equipment ID in Import Documentation : "
									+ eqpNumber_IMD,
							test, test1);

				}
			}
			for (int i = 0; i < eqpType_IMD.size(); i++) {

				if (eqpType_IMD.contains(invoice_containerType_Port_Storage.get(i))) {
					if (i == eqpType_IMD.size() - 1) {
						System.out.println("Matched || Container Type in Import invoice Port Storage charges tab : "
								+ invoice_containerType_Port_Storage + " || Equipment Type in Import Documentation : "
								+ eqpType_IMD);
						Extent_pass(driver,
								"Matched || Container Type in Import invoice Port Storage charges tab : "
										+ invoice_containerType_Port_Storage
										+ " || Equipment Type in Import Documentation : " + eqpType_IMD,
								test, test1);
					}
				} else {
					System.out.println("Not Matched || Container Type in Import invoice Port Storage charges tab : "
							+ invoice_containerType_Port_Storage + " || Equipment Type in Import Documentation : "
							+ eqpType_IMD);
					Extent_fail(driver,
							"Not Matched || Container Type in Import invoice Port Storage charges tab : "
									+ invoice_containerType_Port_Storage + " || Equipment Type in Import Documentation : "
									+ eqpType_IMD,
							test, test1);

				}
			}

			if (isDisplayed(driver, Container_Table_Row)) {
				System.out.println(
						"Passed || Expected result is : Container Table should be displayed || Actual result is : Container Table is displayed");
				Extent_pass(driver, "Passed ||  Container Table : \n" + "<pre>" + container_Tabledata + "</pre>", test,
						test1);
			} else {
				System.out.println(
						"Failed || Expected result is : Container Table should be displayed || Actual result is : Container Table is not displayed");
				Extent_fail(driver,
						"Failed || Expected result is : Container Table should be displayed || Actual result is : Container Table is not displayed",
						test, test1);
			}

			Step_End(22, "click on Detention/Storage Tab as per Test Data and CaptureValues", test, test1);

scrollTop(driver);
			
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
			
			if(reverse_Option.equalsIgnoreCase("Yes")) {
				
				Step_Start(23, "once saved the import issued invoice.open the invoice reversal module ", test, test1);

				moduleNavigate(driver, InvoiceReversal_Module);

				Step_End(23, "once saved the import issued invoice.open the invoice reversal module ", test, test1);

				Step_Start(24, "click the new button", test, test1);

				newButton(driver);

				Step_End(24, "click the new button", test, test1);

				Step_Start(25, "load the same bl no or invoice no from import invoice in invoice reversal module", test, test1);

				Step_Start(26, "select the bl no and click the show button", test, test1);

				waitForElement(driver, invoiceNo_SearchButton);
				click(driver, invoiceNo_SearchButton);

				globalValueSearchWindow(driver, Condition, Global_search_value_Bl_No, invNumber, "", "", "", "");

				waitForElement(driver, invoiceReversal_Show_Button);
				click(driver, invoiceReversal_Show_Button);

				Step_End(25, "load the same bl no or invoice no from import invoice in invoice reversal module", test, test1);

				Step_End(26, "select the bl no and click the show button", test, test1);

				Step_Start(27, "in below grid invoice details has to be shown ", test, test1);

				waitForElement(driver, inv_Reversal_Table_Header);
				List<Map<String, String>> invoice_Details_Table = getTableData(driver, inv_Reversal_Table_Header,
						invoiceReversal_Table_Rows);

				List<String> invoice_Numbers = getValuesByHeader(invoice_Details_Table, "Invoice No");

				System.out.println("INVOICE NUMBERS SHOWN IN THE GRID ARE :" + invoice_Numbers);

				Step_End(27, "in below grid invoice details has to be shown ", test, test1);

				Step_Start(28, "select the invoice no and enter the reversal reason in below grid", test, test1);

				waitForElement(driver, invoice_Num_Txtfield);
				String invoice_Number = getAttribute(driver, invoice_Num_Txtfield, "value");

				String select_Row = String.format(import_Reversal_Confirmed_Row, invoice_Number);

				waitForElement(driver, select_Row);
				click(driver, select_Row);

				click(driver, invoiceReversal_Remarks_TextArea);
				sendKeys(driver, invoiceReversal_Remarks_TextArea, invoiceReversalRemarks);

				System.out.println("invoice number is: " + invoice_Number);

				Step_End(28, "select the invoice no and enter the reversal reason in below grid", test, test1);

				Step_Start(29, "click the save button", test, test1);

				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);

				Step_End(29, "click the save button", test, test1);

				Step_Start(30, "click yes", test, test1);

				waitForDisplay(driver, popup_Message_Yes_Button);
				if (isDisplayed(driver, popup_Message_Yes_Button)) {
					click(driver, popup_Message_Yes_Button);
				}

				Step_End(30, "click yes", test, test1);

				Step_Start(31, "system has validate the invoice reversed.", test, test1);

				waitForPopup(driver, popup_Message, invoiceReversedPopup);
				String actualReversedPopup = getText(driver, popup_Message);

				if (actualReversedPopup.equals(invoiceReversedPopup)) {
					Extent_pass(driver,
							"Matched || Expected Popup : " + invoiceReversedPopup + " Actual Popup : " + actualReversedPopup,
							test, test1);
					System.out.println(
							"Matched || Expected Popup : " + invoiceReversedPopup + " Actual Popup : " + actualReversedPopup);
					click(driver, popup_Message_Ok_Button);
				} else {
					System.out.println("Not Matched || Expected Popup : " + invoiceReversedPopup + " Actual Popup : "
							+ actualReversedPopup);
					Extent_fail(driver, "Not Matched || Expected Popup : " + invoiceReversedPopup + " Actual Popup : "
							+ actualReversedPopup, test, test1);
				}

				Step_End(31, "system has validate the invoice reversed.", test, test1);
				
				}
				Extent_completed(testcase_Name, test, test1);
				
			
			
	}

}
