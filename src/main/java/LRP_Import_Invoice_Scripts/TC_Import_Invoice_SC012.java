package LRP_Import_Invoice_Scripts;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TC_Import_Invoice_SC012 extends Keywords {

	public void Import_Invoice_SC012(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Import_Invoice_SC012";
		
		


		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser").trim();
		String Import_Invoice_Module = Excel_data.get("Import_Invoice_Module");
		String BL_Num = Excel_data.get("BL_Num");
		String Condition = Excel_data.get("Condition");
		String InvoiceReversal_Module = Excel_data.get("InvoiceReversal_Module");
		String invoiceReversalRemarks = Excel_data.get("invoiceReversalRemarks");
		String invoiceReversedPopup = Excel_data.get("invoiceReversedPopup");
		String after_Reversal_Colour = Excel_data.get("after_Reversal_Colour");
		String Global_search_Invoice_Number = Excel_data.get("Global_search_Invoice_Number");
		String Global_search_value_Bl_No = Excel_data.get("Global_search_value_Bl_No").trim();
		String Global_search_value_Bl_Number = Excel_data.get("Global_search_value_Bl_Number");
		String BL_Retrive_from_Import_invoice = Excel_data.get("BL_Retrive_from_Import_invoice");
		String service_input = Excel_data.get("service_input");
		String vessel_code_input = Excel_data.get("vessel_code_input");
		String voyage_code = Excel_data.get("voyage_code_input");
		String Bound_code_input = Excel_data.get("Bound_code_input");
		String Customer_Filter_Type = Excel_data.get("Customer_Filter_Type");
		String Customer_Filter_Condition = Excel_data.get("Customer_Filter_Condition");
		String importInvoiceSavedPopup = Excel_data.get("ImportInvoiceSavedPopup");
		String issued_Colour = Excel_data.get("Issued_Colour");
		String Invoice_Table_Headers = Excel_data.get("ID_Invoice_Table_Headers");
		String Invoice_Table_Name = Excel_data.get("Invoice_Table_Name");
		String customerCode = Excel_data.get("CustomerCode");
		String columnHeaders_BL_Details = Excel_data.get("ColumnHeaders_BL_Details");
		String BL_Details_table_Name_In = Excel_data.get("BL_Details_table_Name_In");
		String BL_Details_Tab = Excel_data.get("BL_Details_Tab");
		String columnHeaders_manifestCharges = Excel_data.get("ColumnHeaders_manifestCharges");
		String manifest_Charges_Table_Name_In = Excel_data.get("Manifest_Charges_Table_Name_In");
		String manifest_Charges_Tab = Excel_data.get("Manifest_Charges_Tab");

		String columnHeaders_nonManifestCharges = Excel_data.get("ColumnHeaders_nonManifestCharges");
		String non_Manifest_Table_Name_In = Excel_data.get("Non_Manifest_Table_Name_In");
		String non_Manifest_Charges_Tab = Excel_data.get("Non_Manifest_Charges_Tab");

		String columnHeaders_DetentionCharges = Excel_data.get("ColumnHeaders_DetentionCharges");
		String detentionCharges_Table_Name_In = Excel_data.get("DetenttionCharges_Table_Name_In");
		String detentionCharges_Tab = Excel_data.get("DetentionCharges_Tab");

		String columnHeaders_PortStorageCharges = Excel_data.get("ColumnHeaders_PortStorageCharges");
		String portStorageCharges_Table_Name_In = Excel_data.get("PortStorageCharges_Table_Name_In");
		String portStorageCharges_Tab = Excel_data.get("PortStorageCharges_Tab");
		String master_Table = Excel_data.get("Master_Table");
		String reverse_Option = Excel_data.get("reverse_Option");

		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);

		Step_Start(1, "switch to import agency", test, test1);

		SwitchProfile(driver, AgencyUser);

		verifyMainMenu(driver);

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

			Step_Start(9, "Enter the consignee customer code or name from Test Data. ", test, test1);

			waitForElement(driver, II_first_tab_inside_click);
			click(driver, II_first_tab_inside_click);

			waitForElement(driver, customer_Search_Icon);
			click(driver, customer_Search_Icon);

			globalValueSearchWindow(driver, Customer_Filter_Condition, Customer_Filter_Type, customerCode, "", "", "",
					"");

			Step_End(9, "Enter the consignee customer code or name from Test Data. ", test, test1);
			Step_Start(10, "select the customer and click the show bl button", test, test1);
		
			waitForElement(driver, BL_Show_click);
			click(driver, BL_Show_click);

			Step_End(10, "select the customer and click the show bl button", test, test1);
			
			waitForDisplay(driver, popup_Message_Ok_Button);
			if(isdisplayed(driver, popup_Message_Ok_Button)) {
				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
			}
			
			
			RemoveBLfromInvoice(driver, BL_Num, BL_Details_Tab_IN, BL_details_Tab_Row, BL_Details_Table_Row, BL_Details_BL_Select);
			

		}

		Step_Start(11, "Click on Issue Button and then click on save button", test, test1);

		scrollTop(driver);
		waitForElement(driver, issued_Button);
		click(driver, issued_Button);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(11, "Click on Issue Button and then click on save button", test, test1);
		Step_Start(12, "Import Invoice saved Msg click on ok Button", test, test1);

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

		Step_End(12, "Import Invoice saved Msg click on ok Button", test, test1);
		Step_Start(13, "Verify that Green Color Available", test, test1);

		waitForElement(driver, import_invoice_first_row);
		String issuedColourCode = getTextBackgroundColor(driver, import_invoice_first_row);
		System.out.println(issuedColourCode);

		String issuedColour = getColorName(issuedColourCode);

		if (issuedColour.equalsIgnoreCase(issued_Colour)) {

			System.out.println("Row colors are changed as expected || Expected colour : " + issued_Colour
					+ " || Actual colour : " + issuedColour);
			Extent_pass(driver, "Row colors are changed as expected || Expected colour : " + issued_Colour
					+ " || Actual colour : " + issuedColour, test, test1);

		} else {
			System.out.println("Row colors are not changed as expected || Expected colour : " + issued_Colour
					+ " || Actual colour : " + issuedColour);
			Extent_fail(driver, "Row colors are not changed as expected || Expected colour : " + issued_Colour
					+ " || Actual colour : " + issuedColour, test, test1);

		}
		Step_End(13, "Verify that Green Color Available", test, test1);
		Step_Start(14, "15A. Capture the details", test, test1);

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

		List<String> amount_All = getValuesByHeader(invoice_Tabledata, "Amount");

		ArrayList<String> amount = new ArrayList<String>();
		ArrayList<String> amount_Neg = new ArrayList<String>();

		for (int i = 0; i < amount_All.size(); i++) {
			amount.add(amount_All.get(i));
			String negative = "-" + amount_All.get(i);
			amount_Neg.add(negative);
		}
		System.out.println("Amount : " + amount);
		System.out.println("Amount Negative : " + amount_Neg);

		LocalDate currentDate = LocalDate.now();
		System.out.println("currentDate : " + currentDate);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String formattedDate = currentDate.format(formatter);
		System.out.println("formattedDate : " + formattedDate);

		List<String> invoiceDates = getValuesByHeader(invoice_Tabledata, "Inv Date");

		ArrayList<String> inv_Date = new ArrayList<String>();
		for (int i = 0; i < invoiceDates.size(); i++) {
			inv_Date.add(invoiceDates.get(i));
			if (inv_Date.get(i).equals(formattedDate)) {
				if (i == invoiceDates.size() - 1) {
					Extent_pass(driver,
							"Matched || Invoice Date : " + inv_Date.get(i) + " || Current Date : " + formattedDate,
							test, test1);
					System.out.println(
							"Matched || Invoice Date : " + inv_Date.get(i) + " || Current Date : " + formattedDate);
				}
			} else {
				System.out.println(
						"Not Matched || Invoice Date : " + inv_Date.get(i) + " || Current Date : " + formattedDate);
				Extent_fail(driver,
						"Not Matched || Invoice Date : " + inv_Date.get(i) + " || Current Date : " + formattedDate,
						test, test1);

			}
		}

		String import_Invoice_Tabledata = TableDataForReport(driver, invoice_Tabledata, Invoice_Table_Name,
				columnheaders_Invoice);

		if (isDisplayed(driver, importInvoice_Table_Row)) {

			System.out.println(
					"Matched || Expected result is : Import Invoice Table should be displayed || Actual result is : Import Invoice Table is displayed");
			Extent_pass(driver,
					"Matched || Expected result is : Import Invoice Table should be displayed || Actual result is : Import Invoice Table is displayed",
					test, test1);
			Extent_pass(driver, "The table data was : \n" + "<pre>" + import_Invoice_Tabledata + "</pre>", test, test1);
		} else {
			Extent_fail1(test, "The table data was : \n" + "<pre>" + import_Invoice_Tabledata + "</pre>");
			System.out.println(
					"Not Matched || Expected result is : Import Invoice Table should be displayed || Actual result is : Import Invoice Table is not displayed");
			Extent_fail(driver,
					"Not Matched || Expected result is : Import Invoice Table should be displayed || Actual result is : Import Invoice Table is not displayed",
					test, test1);
		}

//	BL Details

		waitForElement(driver, bl_Details_Tab_IN);
		click(driver, bl_Details_Tab_IN);
		scrollBottom(driver);

		waitForElement(driver, bl_Details_Table_Rows_IN);

		List<Map<String, String>> bl_Details_Tabledata = getTableData(driver, bl_Details_Table_Columns_IN,
				bl_Details_Table_Rows_IN);

		List<String> bl_Details_headers = splitAndExpand(columnHeaders_BL_Details);

		String BL_Details_Tabledata = TableDataForReport(driver, bl_Details_Tabledata, BL_Details_table_Name_In,
				bl_Details_headers);

		ArrayList<String> bl_Details = new ArrayList<String>();

		for (int i = 0; i < bl_Details_headers.size(); i++) {

			List<String> bl_Details_Values = getValuesByHeader(bl_Details_Tabledata, bl_Details_headers.get(i));
			System.out.println("bl_Details_Values : " + bl_Details_Values);
			bl_Details.add(bl_Details_Values.get(0));

		}

		System.out.println("bl_Details : " + bl_Details);

		if (isDisplayed(driver, bl_Details_Table_Rows_IN)) {
			System.out.println(
					"Matched || Expected result is : BL Details Table should be displayed || Actual result is : BL Details Table is displayed in Import Invoice BL Details Tab");
			Extent_pass(driver,
					"Matched || Expected result is : BL Details Table should be displayed|| Actual result is :  BL Details Table is displayed in Import Invoice BL Details Tab",
					test, test1);
			Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + BL_Details_Tabledata + "</pre>", test, test1);
		} else {
			System.out.println(
					"Not Matched || Expected result is : BL Details Table should be displayed || Actual result is : BL Details Table is not displayed in Import Invoice BL Details Tab");
			Extent_fail(driver,
					"Not Matched || Expected result is : BL Details Table should be displayed|| Actual result is :  BL Details Table is not displayed in Import Invoice BL Details Tab",
					test, test1);
		}

//	Manifest Charges Tab	

		waitForElement(driver, manifestCharges_Tab_IN);
		click(driver, manifestCharges_Tab_IN);

		waitForElement(driver, manifestCharges_Table_Rows_IN);
		List<WebElement> total_Rows = listOfElements(driver, manifestCharges_Table_Rows_IN);
		int manifestRows = total_Rows.size();

		Extent_pass(driver, "Count of Manifest Charges before reversal: " + manifestRows, test, test1);

		List<Map<String, String>> manifestCharges_Tabledata = getTableData(driver, manifestCharges_Table_Columns_IN,
				manifestCharges_Table_Rows_IN);

		List<String> manifestCharges_headers = splitAndExpand(columnHeaders_manifestCharges);

		ArrayList<String> manifest_ChargeCode = new ArrayList<String>();
		List<String> manifest_Values = getValuesByHeader(manifestCharges_Tabledata, "Charge Code");

		for (int i = 0; i < manifest_Values.size(); i++) {

			System.out.println("manifest_Values : " + manifest_Values);
			manifest_ChargeCode.add(manifest_Values.get(i));

		}

		System.out.println("manifest_ChargeCode : " + manifest_ChargeCode);

		List<String> inv_Amount = getValuesByHeader(manifestCharges_Tabledata, "Invoice Amount");

		ArrayList<String> invoice_Amount = new ArrayList<String>();
		ArrayList<String> invoice_Amount_Neg = new ArrayList<String>();

		for (int i = 0; i < inv_Amount.size(); i++) {
			invoice_Amount.add(inv_Amount.get(i));
			String negative = "-" + invoice_Amount.get(i);
			invoice_Amount_Neg.add(negative);
		}
		System.out.println("Invoice Amount : " + invoice_Amount);
		System.out.println("Invoice Amount Negative : " + invoice_Amount_Neg);

		String manifest_Charges_Tabledata = TableDataForReport(driver, manifestCharges_Tabledata,
				manifest_Charges_Table_Name_In, manifestCharges_headers);

		if (isDisplayed(driver, manifestCharges_Table_Rows_IN)) {
			System.out.println(
					"Matched || Expected result is : Manifest Charges Table should be displayed || Actual result is : Manifest Charges Table is displayed in Import Invoice Manifest Charges Tab");
			Extent_pass(driver,
					"Matched || Expected result is : Manifest Charges Table should be displayed|| Actual result is :  Manifest Charges Table is displayed in Import Invoice Manifest Charges Tab",
					test, test1);
			Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + manifest_Charges_Tabledata + "</pre>", test,
					test1);
		} else {
			System.out.println(
					"Not Matched || Expected result is : Manifest Charges Table should be displayed || Actual result is : Manifest Charges Table is not displayed in Import Invoice Manifest Charges Tab");
			Extent_fail(driver,
					"Not Matched || Expected result is : Manifest Charges Table should be displayed|| Actual result is :  Manifest Charges Table is not displayed in Import Invoice Manifest Charges Tab",
					test, test1);
		}

//		Non Manifest Charges Tab	

		waitForElement(driver, nonManifestCharges_Tab_IN);
		click(driver, nonManifestCharges_Tab_IN);

		waitForElement(driver, nonManifestCharges_Table_Rows_IN);
		List<WebElement> total_Rows_Non_Manifest = listOfElements(driver, nonManifestCharges_Table_Rows_IN);
		int manifestRows_Non_Manifest = total_Rows_Non_Manifest.size();

		Extent_pass(driver, "Count of Non Manifest Charges Before reversal: " + manifestRows_Non_Manifest, test, test1);

		List<Map<String, String>> nonManifestCharges_Tabledata = getTableData(driver,
				nonManifestCharges_Table_Columns_IN, nonManifestCharges_Table_Rows_IN);

		List<String> nonManifestCharges_headers = splitAndExpand(columnHeaders_nonManifestCharges);

		String non_Manifest_Tabledata = TableDataForReport(driver, nonManifestCharges_Tabledata,
				non_Manifest_Table_Name_In, nonManifestCharges_headers);

		ArrayList<String> non_Manifest_ChargeCode = new ArrayList<String>();
		List<String> non_Manifest_Values = getValuesByHeader(nonManifestCharges_Tabledata, "Charge Code");

		for (int i = 0; i < non_Manifest_Values.size(); i++) {

			System.out.println("manifest_Values : " + non_Manifest_Values);
			non_Manifest_ChargeCode.add(non_Manifest_Values.get(i));

		}

		System.out.println("non_Manifest_ChargeCode : " + non_Manifest_ChargeCode);

		List<String> inv_Amount_Non_Manifest = getValuesByHeader(nonManifestCharges_Tabledata, "Invoice Amount");

		ArrayList<String> invoice_Amount_Non_Manifest = new ArrayList<String>();
		ArrayList<String> invoice_Amount_Neg_Non_Manifest = new ArrayList<String>();

		for (int i = 0; i < inv_Amount_Non_Manifest.size(); i++) {
			invoice_Amount_Non_Manifest.add(inv_Amount_Non_Manifest.get(i));
			String negative = "-" + invoice_Amount_Non_Manifest.get(i);
			invoice_Amount_Neg_Non_Manifest.add(negative);
		}
		System.out.println("Invoice Amount : " + invoice_Amount_Non_Manifest);
		System.out.println("Invoice Amount Negative : " + invoice_Amount_Neg_Non_Manifest);

		if (isDisplayed(driver, nonManifestCharges_Table_Rows_IN)) {
			System.out.println(
					"Matched || Expected result is : Non Manifest Charges Table should be displayed || Actual result is : Non Manifest Charges Table is displayed in Import Invoice Non Manifest Charges Tab");
			Extent_pass(driver,
					"Matched || Expected result is : Non Manifest Charges Table should be displayed|| Actual result is : Non Manifest Charges Table is displayed in Import Invoice Non Manifest Charges Tab",
					test, test1);
			Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + non_Manifest_Tabledata + "</pre>", test, test1);
		} else {
			System.out.println(
					"Not Matched || Expected result is : Non Manifest Charges Table should be displayed || Actual result is : Non Manifest Charges Table is displayed in Import Invoice Non Manifest Charges Tab");
			Extent_fail(driver,
					"Not Matched || Expected result is : Non Manifest Charges Table should be displayed|| Actual result is : Non Manifest Charges Table is displayed in Import Invoice Non Manifest Charges Tab",
					test, test1);
		}

//	Detention Charges 

		waitForElement(driver, detentionCharges_Tab_IN);
		click(driver, detentionCharges_Tab_IN);

		waitForElement(driver, detentionCharges_Table_Rows_IN);
		List<WebElement> total_Rows_detention = listOfElements(driver, detentionCharges_Table_Rows_IN);
		int manifestRows_detention = total_Rows_detention.size();

		Extent_pass(driver, "Count of Detention Charges Before reversal: " + manifestRows_detention, test, test1);

		List<Map<String, String>> detentionCharges_Tabledata = getTableData(driver, detentionCharges_Table_Columns_IN,
				detentionCharges_Table_Rows_IN);

		List<String> detentionCharges_headers = splitAndExpand(columnHeaders_DetentionCharges);

		String detentionCharges_Tabledata_Report = TableDataForReport(driver, detentionCharges_Tabledata,
				detentionCharges_Table_Name_In, detentionCharges_headers);

		List<String> inv_Amount_detention = getValuesByHeader(detentionCharges_Tabledata, "Invoice Amount");

		ArrayList<String> invoice_Amount_detention = new ArrayList<String>();
		ArrayList<String> invoice_Amount_Neg_detention = new ArrayList<String>();

		for (int i = 0; i < inv_Amount_detention.size(); i++) {
			invoice_Amount_detention.add(inv_Amount_detention.get(i));
			String negative = "-" + invoice_Amount_detention.get(i);
			invoice_Amount_Neg_detention.add(negative);
		}
		System.out.println("Invoice Amount : " + invoice_Amount_detention);
		System.out.println("Invoice Amount Negative : " + invoice_Amount_Neg_detention);

		if (isDisplayed(driver, detentionCharges_Table_Rows_IN)) {
			System.out.println(
					"Matched || Expected result is : Detention Charges Table should be displayed || Actual result is : Detention Charges Table is displayed in Import Invoice Detention Charges Tab");
			Extent_pass(driver,
					"Matched || Expected result is : Detention Charges Table should be displayed|| Actual result is : Detention Charges Table is displayed in Import Invoice Detention Charges Tab",
					test, test1);
			Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + detentionCharges_Tabledata_Report + "</pre>",
					test, test1);
		} else {
			System.out.println(
					"Not Matched || Expected result is : Detention Charges Table should be displayed || Actual result is : Detention Charges Table is displayed in Import Invoice Detention Charges Tab");
			Extent_fail(driver,
					"Not Matched || Expected result is : Detention Charges Table should be displayed|| Actual result is : Detention Charges Table is displayed in Import Invoice Detention Charges Tab",
					test, test1);
		}

		waitForElement(driver, portStorageCharges_Tab_IN);
		click(driver, portStorageCharges_Tab_IN);

		waitForElement(driver, portStorageCharges_Table_Rows_IN);
		List<WebElement> total_Rows_Port_Storage = listOfElements(driver, portStorageCharges_Table_Rows_IN);
		int manifestRows_Port_Storage = total_Rows_Port_Storage.size();

		Extent_pass(driver, "Count of Port Storage Charges Before reversal: " + manifestRows_Port_Storage, test, test1);

		List<Map<String, String>> portStorageCharges_Tabledata = getTableData(driver,
				portStorageCharges_Table_Columns_IN, portStorageCharges_Table_Rows_IN);

		List<String> portStorageCharges_headers = splitAndExpand(columnHeaders_PortStorageCharges);

		String portStorageCharges_Tabledata_Report = TableDataForReport(driver, portStorageCharges_Tabledata,
				portStorageCharges_Table_Name_In, portStorageCharges_headers);

		List<String> inv_Amount_Port_Storage = getValuesByHeader(portStorageCharges_Tabledata, "Invoice Amount");

		ArrayList<String> invoice_Amount_Port_Storage = new ArrayList<String>();
		ArrayList<String> invoice_Amount_Neg_Port_Storage = new ArrayList<String>();

		for (int i = 0; i < inv_Amount_Port_Storage.size(); i++) {
			invoice_Amount_Port_Storage.add(inv_Amount_Port_Storage.get(i));
			String negative = "-" + inv_Amount_Port_Storage.get(i);
			invoice_Amount_Neg_Port_Storage.add(negative);
		}
		System.out.println("Invoice Amount : " + invoice_Amount_Port_Storage);
		System.out.println("Invoice Amount Negative : " + invoice_Amount_Neg_Port_Storage);

		if (isDisplayed(driver, portStorageCharges_Table_Rows_IN)) {
			System.out.println(
					"Matched || Expected result is : Port Storage Charges Table should be displayed || Actual result is : Port Storage Charges Table is displayed in Import Invoice Port Storage Charges Tab");
			Extent_pass(driver,
					"Matched || Expected result is : Port Storage Charges Table should be displayed|| Actual result is : Port Storage Charges Table is displayed in Import Invoice Port Storage Charges Tab",
					test, test1);
			Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + portStorageCharges_Tabledata_Report + "</pre>",
					test, test1);
		} else {
			System.out.println(
					"Not Matched || Expected result is : Port Storage Charges Table should be displayed || Actual result is : Port Storage Charges Table is not displayed in Import Invoice Port Storage Charges Tab");
			Extent_fail(driver,
					"Not Matched || Expected result is : Port Storage Charges Table should be displayed|| Actual result is : Port Storage Charges Table is not displayed in Import Invoice Port Storage Charges Tab",
					test, test1);
		}

		Step_End(14, "15A. Capture the details", test, test1);

		scrollTop(driver);

		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);

		 if(reverse_Option.equalsIgnoreCase("Yes")) {
		Step_Start(15, "open the invoice reversal module ", test, test1);

		moduleNavigate(driver, InvoiceReversal_Module);

		Step_End(15, "open the invoice reversal module ", test, test1);

		Step_Start(16, "click the new button", test, test1);

		newButton(driver);

		Step_End(16, "click the new button", test, test1);

		Step_Start(17, "load the same bl no or invoice no from import invoice in invoice reversal module", test, test1);

		Step_Start(18, "select the bl no and click the show button", test, test1);

		waitForElement(driver, invoiceNo_SearchButton);
		click(driver, invoiceNo_SearchButton);

		globalValueSearchWindow(driver, Condition, Global_search_value_Bl_No, invNumber, "", "", "", "");

		waitForElement(driver, invoiceReversal_Show_Button);
		click(driver, invoiceReversal_Show_Button);

		Step_End(17, "load the same bl no or invoice no from import invoice in invoice reversal module", test, test1);

		Step_End(18, "select the bl no and click the show button", test, test1);

		Step_Start(19, "in below grid invoice details has to be shown ", test, test1);

		waitForElement(driver, inv_Reversal_Table_Header);
		List<Map<String, String>> invoice_Details_Table = getTableData(driver, inv_Reversal_Table_Header,
				invoiceReversal_Table_Rows);

		List<String> invoice_Numbers = getValuesByHeader(invoice_Details_Table, "Invoice No");

		System.out.println("INVOICE NUMBERS SHOWN IN THE GRID ARE :" + invoice_Numbers);

		Step_End(19, "in below grid invoice details has to be shown ", test, test1);

		Step_Start(20, "select the invoice no and enter the reversal reason in below grid", test, test1);

		waitForElement(driver, invoice_Num_Txtfield);
		String invoice_Number = getAttribute(driver, invoice_Num_Txtfield, "value");

		String select_Row = String.format(import_Reversal_Confirmed_Row, invoice_Number);

		waitForElement(driver, select_Row);
		click(driver, select_Row);

		click(driver, invoiceReversal_Remarks_TextArea);
		sendKeys(driver, invoiceReversal_Remarks_TextArea, invoiceReversalRemarks);

		System.out.println("invoice number is: " + invoice_Number);

		Step_End(20, "select the invoice no and enter the reversal reason in below grid", test, test1);

		Step_Start(21, "click the save button", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(21, "click the save button", test, test1);

		Step_Start(22, "click yes", test, test1);

		waitForDisplay(driver, popup_Message_Yes_Button);
		if (isDisplayed(driver, popup_Message_Yes_Button)) {
			click(driver, popup_Message_Yes_Button);
		}

		Step_End(22, "click yes", test, test1);

		Step_Start(23, "system has validate the invoice reversed.", test, test1);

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

		Step_End(23, "system has validate the invoice reversed.", test, test1);
		Step_Start(24, "Capture Details,", test, test1);

		List<Map<String, String>> reversal_Tabledata = getTableData(driver, import_Reversal_Columns,
				import_Reversal_Rows);

		String firstColumn_Header = "Invoice No";
		String firstColumn_Value = invoice_Number;

		String reversal_Number = getValueByFirstColumnAndHeader(reversal_Tabledata, firstColumn_Header,
				firstColumn_Value, "Invoice Reversal No");
		System.out.println("reversal_Number : " + reversal_Number);

		Step_End(24, "Capture Details,", test, test1);

		Extent_cal(test, test1, Import_Invoice_Module);

		moduleNavigate(driver, Import_Invoice_Module);

		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);

		globalValueSearchWindow(driver, Condition, Global_search_Invoice_Number, reversal_Number, "", "", "", "");

		Extent_call(test, test1,
				"verify that system has allow to reverse the issued import invoice and system has automatically created credit invoice  (pink color)\r\n"
						+ "for eg : invoicenumber001 -amount is( 100)\r\n" + "if reversed the invoicenumber1\r\n"
						+ "system is automatically created the  -invoicenumber002 and the amount is( -100)");

		waitForElement(driver, import_invoice_first_row);
		String after_Reversal_ColourCode = getTextBackgroundColor(driver, import_invoice_first_row);

		System.out.println(after_Reversal_ColourCode);

		String after_Reversal = getColorName(after_Reversal_ColourCode);

		if (after_Reversal.equalsIgnoreCase(after_Reversal_Colour)) {

			System.out.println("MATCHED || EXPECTED COLOUR OF THE ROW AFTER REVERSAL : " + after_Reversal_Colour
					+ " ACTUAL COLOUR OF THE ROW AFTER REVERSAL : " + after_Reversal);
			Extent_pass(driver, "MATCHED || EXPECTED COLOUR OF THE ROW AFTER REVERSAL : " + after_Reversal_Colour
					+ " ACTUAL COLOUR OF THE ROW AFTER REVERSAL : " + after_Reversal, test, test1);
		} else {

			System.out.println("NOT MATCHED || EXPECTED COLOUR OF THE ROW AFTER REVERSAL : " + after_Reversal_Colour
					+ " ACTUAL COLOUR OF THE ROW AFTER REVERSAL : " + after_Reversal);
			Extent_fail(driver, "NOT MATCHED || EXPECTED COLOUR OF THE ROW AFTER REVERSAL : " + after_Reversal_Colour
					+ " ACTUAL COLOUR OF THE ROW AFTER REVERSAL : " + after_Reversal, test, test1);

		}
		 }
		Step_Start(6, "Master tab(All the Columns)", test, test1);

		if (master_Table.equalsIgnoreCase("Yes")) {
			ArrayList<String> importInvoice_invoiceNo = new ArrayList<String>();
			List<WebElement> table_InvoiceNumbers = listOfElements(driver, importInvoice_Table_InvoiceNumbers);
			for (WebElement invoice_Num : table_InvoiceNumbers) {
				String invoiceNum = invoice_Num.getText();
				importInvoice_invoiceNo.add(invoiceNum);
			}

			List<Map<String, String>> invoice_Tabledata_After_Reverse = getTableData(driver, importInvoice_Table_Header,
					importInvoice_Table_Row);

			List<String> columnheaders_Invoice_After_Reverse = splitAndExpand(Invoice_Table_Headers);

			List<String> invoiceNumbers_After_Reverse = getValuesByHeader(invoice_Tabledata_After_Reverse,
					columnheaders_Invoice_After_Reverse.get(0));

			ArrayList<String> inv_Numbers_After_Reverse = new ArrayList<String>();
			for (int i = 0; i < invoiceNumbers_After_Reverse.size(); i++) {
				inv_Numbers_After_Reverse.add(invoiceNumbers_After_Reverse.get(i));
			}

			System.out.println("inv_Numbers : " + inv_Numbers_After_Reverse);

			List<String> amount_All_After_Reverse = getValuesByHeader(invoice_Tabledata_After_Reverse, "Amount");

			ArrayList<String> amount_After_Reverse = new ArrayList<String>();
			for (int i = 0; i < amount_All_After_Reverse.size(); i++) {
				amount_After_Reverse.add(amount_All_After_Reverse.get(i));
			}
			System.out.println("Amount : " + amount_After_Reverse);

			String import_Invoice_Tabledata_After_Reverse = TableDataForReport(driver, invoice_Tabledata_After_Reverse,
					Invoice_Table_Name, columnheaders_Invoice_After_Reverse);

			if (!inv_Numbers.equals(inv_Numbers_After_Reverse) && amount_Neg.equals(amount_After_Reverse)) {
				System.out.println(
						"Passed || Expected result is : Import Invoice Table should be displayed || Actual result is : Import Invoice Table is displayed ");
				Extent_pass(driver,
						"Passed || Expected result is : Import Invoice Table should be displayed || Actual result is : Import Invoice Table is displayed ",
						test, test1);
				Extent_pass(driver, "Passed || Before Reversal: \n" + "<pre>" + import_Invoice_Tabledata + "</pre>"
						+ "\r\n || After Reversal : \r\n" + "<pre>" + import_Invoice_Tabledata_After_Reverse + "</pre>",
						test, test1);
			} else {
				System.out.println(
						"Fail || Expected result is : Import Invoice Table should be displayed || Actual result is : Import Invoice Table is not displayed ");
				Extent_fail(driver,
						"Fail || Expected result is : Import Invoice Table should be displayed || Actual result is : Import Invoice Table is not displayed ",
						test, test1);
			}
		}
		Step_End(6, "Master tab(All the Columns).", test, test1);

		Extent_cal(test, test1,
				"Step 15A and 24 Has to capture the information as per the Test data Provided.\r\n" + "Tabs,");

		Step_Start(1, "bl details,(All the Columns)", test, test1);

//	BL Details
		if (!BL_Details_Tab.equals("")) {
			waitForElement(driver, bl_Details_Tab_IN);
			click(driver, bl_Details_Tab_IN);
			scrollBottom(driver);

			waitForElement(driver, bl_Details_Table_Rows_IN);

			List<Map<String, String>> bl_Details_Tabledata1 = getTableData(driver, bl_Details_Table_Columns_IN,
					bl_Details_Table_Rows_IN);

			List<String> bl_Details_headers1 = splitAndExpand(columnHeaders_BL_Details);

			String BL_Details_Tabledata1 = TableDataForReport(driver, bl_Details_Tabledata1, BL_Details_table_Name_In,
					bl_Details_headers1);

			ArrayList<String> bl_Details1 = new ArrayList<String>();

			for (int i = 0; i < bl_Details_headers1.size(); i++) {

				List<String> bl_Details_Values = getValuesByHeader(bl_Details_Tabledata, bl_Details_headers1.get(i));

				bl_Details1.add(bl_Details_Values.get(0));

			}

			System.out.println("bl_Details : " + bl_Details1);

			if (bl_Details1.equals(bl_Details)) {

				System.out.println(
						"Matched || Expected result is : BL Details Table should be displayed in Import Invoice BL Details Tab || Actual result is : BL Details Table is displayed in Import Invoice BL Details Tab");
				Extent_pass(driver,
						"Matched || Expected result is : BL Details Table should be displayed in Import Invoice BL Details Tab || Actual result is : BL Details Table is displayed in Import Invoice BL Details Tab",
						test, test1);
				Extent_pass(driver,
						"Passed || Before Reversal: \n" + "<pre>" + BL_Details_Tabledata + "</pre>"
								+ "\r\n || After Reversal : \r\n" + "<pre>" + BL_Details_Tabledata1 + "</pre>",
						test, test1);

			} else {
				System.out.println(
						"Not Matched || Expected result is : BL Details Table should be displayed in Import Invoice BL Details Tab || Actual result is : BL Details Table is not displayed in Import Invoice BL Details Tab");
				Extent_fail(driver,
						"Not Matched || Expected result is : BL Details Table should be displayed in Import Invoice BL Details Tab || Actual result is : BL Details Table is not displayed in Import Invoice BL Details Tab",
						test, test1);
			}
		}

		Step_End(1, "bl details,(All the Columns)", test, test1);

//Manifest Charges Tab	

		Step_Start(2, "manifest charge(All the Columns)", test, test1);

		if (!manifest_Charges_Tab.equals("")) {

			waitForElement(driver, manifestCharges_Tab_IN);
			click(driver, manifestCharges_Tab_IN);

			waitForElement(driver, manifestCharges_Table_Rows_IN);
			List<WebElement> total_Rows1 = listOfElements(driver, manifestCharges_Table_Rows_IN);
			int manifestRows1 = total_Rows1.size();

			Extent_pass(driver, "Count of Manifest Charges After reversal: " + manifestRows1, test, test1);

			List<Map<String, String>> manifestCharges_Tabledata1 = getTableData(driver,
					manifestCharges_Table_Columns_IN, manifestCharges_Table_Rows_IN);

			List<String> manifestCharges_headers1 = splitAndExpand(columnHeaders_manifestCharges);

			ArrayList<String> manifest_ChargeCode1 = new ArrayList<String>();
			List<String> manifest_Values1 = getValuesByHeader(manifestCharges_Tabledata1, "Charge Code");

			for (int i = 0; i < manifest_Values1.size(); i++) {

				System.out.println("manifest_Values : " + manifest_Values1);
				manifest_ChargeCode1.add(manifest_Values1.get(i));

			}

			System.out.println("manifest_ChargeCode : " + manifest_ChargeCode1);

			List<String> inv_Amount1 = getValuesByHeader(manifestCharges_Tabledata1, "Invoice Amount");

			ArrayList<String> invoice_Amount1 = new ArrayList<String>();

			for (int i = 0; i < inv_Amount1.size(); i++) {
				invoice_Amount1.add(inv_Amount1.get(i));
			}
			System.out.println("Invoice Amount : " + invoice_Amount1);

			String manifest_Charges_Tabledata1 = TableDataForReport(driver, manifestCharges_Tabledata1,
					manifest_Charges_Table_Name_In, manifestCharges_headers1);

			if (manifestRows == manifestRows1) {
				System.out.println("Matched || Charge code count before reversal : " + manifestRows
						+ " || Charge code count after reversal : " + manifestRows1);
				Extent_pass(driver, "Matched || Charge code count before reversal : " + manifestRows
						+ " || Charge code count after reversal : " + manifestRows1, test, test1);
			} else {
				System.out.println("Not Matched || Charge code count before reversal : " + manifestRows
						+ " || Charge code count after reversal : " + manifestRows1);
				Extent_fail(driver, "Not Matched || Charge code count before reversal : " + manifestRows
						+ " || Charge code count after reversal : " + manifestRows1, test, test1);
			}

			boolean pass = false;
			for (int i = 0; i < manifestRows; i++) {
				if (invoice_Amount1.contains(invoice_Amount_Neg.get(i))
						&& manifest_ChargeCode1.contains(manifest_ChargeCode.get(i))) {
					pass = true;
				} else {
					pass = false;
				}

			}

			if (pass == true) {
				System.out.println(
						"Matched || Expected result is : Manifest Charges Table should be displayed in Import Invoice Manifest Charges Tab ||  Manifest Charges Table is displayed in Import Invoice Manifest Charges Tab");
				Extent_pass(driver,
						"Matched || Expected result is : Manifest Charges Table should be displayed in Import Invoice Manifest Charges Tab ||  Manifest Charges Table is displayed in Import Invoice Manifest Charges Tab",
						test, test1);
				Extent_pass(driver,
						"Matched || Before Reversal: \n" + "<pre>" + manifest_Charges_Tabledata + "</pre>"
								+ "\r\n || After Reversal : \r\n" + "<pre>" + manifest_Charges_Tabledata1 + "</pre>",
						test, test1);
			} else {
				System.out.println(
						"Not Matched || Expected result is : Manifest Charges Table should be displayed in Import Invoice Manifest Charges Tab ||  Manifest Charges Table is not displayed in Import Invoice Manifest Charges Tab");
				Extent_fail(driver,
						"Not Matched || Expected result is : Manifest Charges Table should be displayed in Import Invoice Manifest Charges Tab ||  Manifest Charges Table is not displayed in Import Invoice Manifest Charges Tab",
						test, test1);
			}

		}
		Step_End(2, "manifest charge(All the Columns)", test, test1);

//	Non Manifest Charges Tab	

		Step_Start(3, "non manifest charge(All the Columns)", test, test1);

		if (!non_Manifest_Charges_Tab.equals("")) {

			waitForElement(driver, nonManifestCharges_Tab_IN);
			click(driver, nonManifestCharges_Tab_IN);

			waitForElement(driver, nonManifestCharges_Table_Rows_IN);
			List<WebElement> total_Rows_Non_Manifest1 = listOfElements(driver, nonManifestCharges_Table_Rows_IN);
			int manifestRows_Non_Manifest1 = total_Rows_Non_Manifest1.size();

			Extent_pass(driver, "Count of Non Manifest Charges After reversal: " + manifestRows_Non_Manifest1, test,
					test1);
			List<Map<String, String>> nonManifestCharges_Tabledata1 = getTableData(driver,
					nonManifestCharges_Table_Columns_IN, nonManifestCharges_Table_Rows_IN);

			List<String> nonManifestCharges_headers1 = splitAndExpand(columnHeaders_nonManifestCharges);

			String non_Manifest_Tabledata1 = TableDataForReport(driver, nonManifestCharges_Tabledata1,
					non_Manifest_Table_Name_In, nonManifestCharges_headers1);

			ArrayList<String> non_Manifest_ChargeCode1 = new ArrayList<String>();
			List<String> non_Manifest_Values1 = getValuesByHeader(nonManifestCharges_Tabledata1, "Charge Code");

			for (int i = 0; i < non_Manifest_Values1.size(); i++) {

				System.out.println("manifest_Values : " + non_Manifest_Values1);
				non_Manifest_ChargeCode1.add(non_Manifest_Values1.get(i));

			}

			System.out.println("non_Manifest_ChargeCode : " + non_Manifest_ChargeCode1);

			List<String> inv_Amount_Non_Manifest1 = getValuesByHeader(nonManifestCharges_Tabledata1, "Invoice Amount");

			ArrayList<String> invoice_Amount_Non_Manifest1 = new ArrayList<String>();

			for (int i = 0; i < inv_Amount_Non_Manifest1.size(); i++) {
				invoice_Amount_Non_Manifest1.add(inv_Amount_Non_Manifest1.get(i));
			}
			System.out.println("Invoice Amount : " + inv_Amount_Non_Manifest1);

			if (manifestRows_Non_Manifest == manifestRows_Non_Manifest1) {
				System.out.println("Matched || Charge code count before reversal : " + manifestRows_Non_Manifest
						+ " || Charge code count after reversal : " + manifestRows_Non_Manifest1);
				Extent_pass(driver, "Matched || Charge code count before reversal : " + manifestRows_Non_Manifest
						+ " || Charge code count after reversal : " + manifestRows_Non_Manifest1, test, test1);
			} else {
				System.out.println("Not Matched || Charge code count before reversal : " + manifestRows_Non_Manifest
						+ " || Charge code count after reversal : " + manifestRows_Non_Manifest1);
				Extent_fail(driver, "Not Matched || Charge code count before reversal : " + manifestRows_Non_Manifest
						+ " || Charge code count after reversal : " + manifestRows_Non_Manifest1, test, test1);
			}

			boolean pass1 = false;
			for (int i = 0; i < manifestRows_Non_Manifest; i++) {
				if (inv_Amount_Non_Manifest1.contains(invoice_Amount_Neg_Non_Manifest.get(i))
						&& non_Manifest_ChargeCode1.contains(non_Manifest_ChargeCode.get(i))) {
					pass1 = true;
				} else {
					pass1 = false;
				}

			}

			if (pass1 == true) {
				System.out.println(
						"Matched || Expected result is : Non Manifest Charges Table should be displayed in Import Invoice Non Manifest Charges Tab || Non Manifest Charges Table is displayed in Import Invoice Non Manifest Charges Tab");
				Extent_pass(driver,
						"Matched || Expected result is : Non Manifest Charges Table should be displayed in Import Invoice Non Manifest Charges Tab || Non Manifest Charges Table is displayed in Import Invoice Non Manifest Charges Tab",
						test, test1);
				Extent_pass(driver,
						"Matched || Before Reversal: \n" + "<pre>" + non_Manifest_Tabledata + "</pre>"
								+ "\r\n || After Reversal : \r\n" + "<pre>" + non_Manifest_Tabledata1 + "</pre>",
						test, test1);
			} else {
				System.out.println(
						"Not Matched || Expected result is : Non Manifest Charges Table should be displayed in Import Invoice Non Manifest Charges Tab || Non Manifest Charges Table is not displayed in Import Invoice Non Manifest Charges Tab");
				Extent_fail(driver,
						"Not Matched || Expected result is : Non Manifest Charges Table should be displayed in Import Invoice Non Manifest Charges Tab || Non Manifest Charges Table is not displayed in Import Invoice Non Manifest Charges Tab",
						test, test1);
			}

		}

		Step_End(3, "non manifest charge(All the Columns)", test, test1);

//		Detention Charges 

		Step_Start(4, "detention charge(All the Columns)", test, test1);

		if (!detentionCharges_Tab.equals("")) {

			waitForElement(driver, detentionCharges_Tab_IN);
			click(driver, detentionCharges_Tab_IN);

			waitForElement(driver, detentionCharges_Table_Rows_IN);
			List<WebElement> total_Rows_detention1 = listOfElements(driver, detentionCharges_Table_Rows_IN);
			int manifestRows_detention1 = total_Rows_detention1.size();

			Extent_pass(driver, "Count of Detention Charges After reversal: " + manifestRows_detention1, test, test1);

			List<Map<String, String>> detentionCharges_Tabledata1 = getTableData(driver,
					detentionCharges_Table_Columns_IN, detentionCharges_Table_Rows_IN);

			List<String> detentionCharges_headers1 = splitAndExpand(columnHeaders_DetentionCharges);

			String detentionCharges_Tabledata_Report1 = TableDataForReport(driver, detentionCharges_Tabledata1,
					detentionCharges_Table_Name_In, detentionCharges_headers1);

			List<String> inv_Amount_detention1 = getValuesByHeader(detentionCharges_Tabledata1, "Invoice Amount");

			ArrayList<String> invoice_Amount_detention1 = new ArrayList<String>();

			for (int i = 0; i < inv_Amount_detention1.size(); i++) {
				invoice_Amount_detention1.add(inv_Amount_detention1.get(i));
			}
			System.out.println("Invoice Amount : " + invoice_Amount_detention1);

			if (isDisplayed(driver, detentionCharges_Table_Rows_IN)) {
				System.out.println(
						"Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab ||  Detention Charges Table is displayed in Import Invoice Detention Charges Tab");
				Extent_pass(driver,
						"Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab ||  Detention Charges Table is displayed in Import Invoice Detention Charges Tab",
						test, test1);
				Extent_pass(driver,
						"Matched || Expected : \n" + "<pre>" + detentionCharges_Tabledata_Report1 + "</pre>", test,
						test1);
			} else {
				System.out.println(
						"Not Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab ||  Detention Charges Table is displayed in Import Invoice Detention Charges Tab");
				Extent_fail(driver,
						"Not Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab ||  Detention Charges Table is displayed in Import Invoice Detention Charges Tab",
						test, test1);
			}

			if (manifestRows_detention == manifestRows_detention1) {
				System.out.println("Matched || Charge code count before reversal : " + manifestRows_detention
						+ " || Charge code count after reversal : " + manifestRows_detention1);
				Extent_pass(driver, "Matched || Charge code count before reversal : " + manifestRows_detention
						+ " || Charge code count after reversal : " + manifestRows_detention1, test, test1);
			} else {
				System.out.println("Not Matched || Charge code count before reversal : " + manifestRows_detention
						+ " || Charge code count after reversal : " + manifestRows_detention1);
				Extent_fail(driver, "Not Matched || Charge code count before reversal : " + manifestRows_detention
						+ " || Charge code count after reversal : " + manifestRows_detention1, test, test1);
			}

			boolean pass1 = false;
			for (int i = 0; i < manifestRows_detention; i++) {
				if (invoice_Amount_detention1.contains(invoice_Amount_Neg_detention.get(i))) {
					pass1 = true;
				} else {
					pass1 = false;
				}

			}

			if (pass1 == true) {
				System.out.println(
						"Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab ||  Detention Charges Table is displayed in Import Invoice Detention Charges Tab");
				Extent_pass(driver,
						"Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab ||  Detention Charges Table is displayed in Import Invoice Detention Charges Tab",
						test, test1);
				Extent_pass(driver,
						"Matched || Before Reversal: \n" + "<pre>" + detentionCharges_Tabledata_Report + "</pre>"
								+ "\r\n || After Reversal : \r\n" + "<pre>" + detentionCharges_Tabledata_Report1
								+ "</pre>",
						test, test1);
			} else {
				System.out.println(
						"Not Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab ||  Detention Charges Table is not displayed in Import Invoice Detention Charges Tab");
				Extent_fail(driver,
						"Not Matched || Expected result is : Detention Charges Table should be displayed in Import Invoice Detention Charges Tab ||  Detention Charges Table is not displayed in Import Invoice Detention Charges Tab",
						test, test1);
			}

		}

		Step_End(4, "detention charge(All the Columns)", test, test1);

		Step_Start(5, "storage charge(All the Columns)", test, test1);

		if (!portStorageCharges_Tab.equals("")) {

			waitForElement(driver, portStorageCharges_Tab_IN);
			click(driver, portStorageCharges_Tab_IN);

			waitForElement(driver, portStorageCharges_Table_Rows_IN);
			List<WebElement> total_Rows_Port_Storage1 = listOfElements(driver, portStorageCharges_Table_Rows_IN);
			int manifestRows_Port_Storage1 = total_Rows_Port_Storage1.size();

			Extent_pass(driver, "Count of Port Storage Charges After reversal: " + manifestRows_Port_Storage1, test,
					test1);

			List<Map<String, String>> portStorageCharges_Tabledata1 = getTableData(driver,
					portStorageCharges_Table_Columns_IN, portStorageCharges_Table_Rows_IN);

			List<String> portStorageCharges_headers1 = splitAndExpand(columnHeaders_PortStorageCharges);

			String portStorageCharges_Tabledata_Report1 = TableDataForReport(driver, portStorageCharges_Tabledata1,
					portStorageCharges_Table_Name_In, portStorageCharges_headers1);

			List<String> inv_Amount_Port_Storage1 = getValuesByHeader(portStorageCharges_Tabledata1, "Invoice Amount");

			ArrayList<String> invoice_Amount_Port_Storage1 = new ArrayList<String>();

			for (int i = 0; i < inv_Amount_Port_Storage1.size(); i++) {
				invoice_Amount_Port_Storage1.add(inv_Amount_Port_Storage1.get(i));
			}

			System.out.println("Invoice Amount : " + invoice_Amount_Port_Storage1);

			if (isDisplayed(driver, portStorageCharges_Table_Rows_IN)) {
				System.out.println(
						"Matched || Expected result is : Port Storage Charges Table should be displayed in Import Invoice Port Storage Charges Tab ||  Port Storage Charges Table is displayed in Import Invoice Port Storage Charges Tab");
				Extent_pass(driver,
						"Matched || Expected result is : Port Storage Charges Table should be displayed in Import Invoice Port Storage Charges Tab ||  Port Storage Charges Table is displayed in Import Invoice Port Storage Charges Tab",
						test, test1);
				Extent_pass(driver,
						"Matched || Expected : \n" + "<pre>" + portStorageCharges_Tabledata_Report1 + "</pre>", test,
						test1);
			} else {
				System.out.println(
						"Not Matched || Expected result is : Port Storage Charges Table should be displayed in Import Invoice Port Storage Charges Tab ||  Port Storage Charges Table is not displayed in Import Invoice Port Storage Charges Tab");
				Extent_fail(driver,
						"Not Matched || Expected result is : Port Storage Charges Table should be displayed in Import Invoice Port Storage Charges Tab ||  Port Storage Charges Table is not displayed in Import Invoice Port Storage Charges Tab",
						test, test1);
			}

			if (manifestRows_Port_Storage == manifestRows_Port_Storage1) {
				System.out.println("Matched || Charge code count before reversal : " + manifestRows_Port_Storage
						+ " || Charge code count after reversal : " + manifestRows_Port_Storage1);
				Extent_pass(driver, "Matched || Charge code count before reversal : " + manifestRows_Port_Storage
						+ " || Charge code count after reversal : " + manifestRows_Port_Storage1, test, test1);
			} else {
				System.out.println("Not Matched || Charge code count before reversal : " + manifestRows_Port_Storage
						+ " || Charge code count after reversal : " + manifestRows_Port_Storage1);
				Extent_fail(driver, "Not Matched || Charge code count before reversal : " + manifestRows_Port_Storage
						+ " || Charge code count after reversal : " + manifestRows_Port_Storage1, test, test1);
			}

			boolean pass1 = false;
			for (int i = 0; i < manifestRows_Port_Storage1; i++) {
				if (invoice_Amount_Port_Storage1.contains(invoice_Amount_Neg_Port_Storage.get(i))) {
					pass1 = true;
				} else {
					pass1 = false;
				}

			}

			if (pass1 == true) {
				System.out.println(
						"Matched || Expected result is : Port Storage Charges Table should be displayed in Import Invoice Port Storage Charges Tab ||  Port Storage Charges Table is displayed in Import Invoice Port Storage Charges Tab");
				Extent_pass(driver,
						"Matched || Expected result is : Port Storage Charges Table should be displayed in Import Invoice Port Storage Charges Tab ||  Port Storage Charges Table is displayed in Import Invoice Port Storage Charges Tab",
						test, test1);
				Extent_pass(driver,
						"Matched || Before Reversal: \n" + "<pre>" + portStorageCharges_Tabledata_Report + "</pre>"
								+ "\r\n || After Reversal : \r\n" + "<pre>" + portStorageCharges_Tabledata_Report1
								+ "</pre>",
						test, test1);
			} else {
				System.out.println(
						"Not Matched || Expected result is : Port Storage Charges Table should be displayed in Import Invoice Port Storage Charges Tab ||  Port Storage Charges Table is not displayed in Import Invoice Port Storage Charges Tab");
				Extent_fail(driver,
						"Not Matched || Expected result is : Port Storage Charges Table should be displayed in Import Invoice Port Storage Charges Tab ||  Port Storage Charges Table is not displayed in Import Invoice Port Storage Charges Tab",
						test, test1);
			}

		}

		Step_End(5, "storage charge(All the Columns)", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}

}
