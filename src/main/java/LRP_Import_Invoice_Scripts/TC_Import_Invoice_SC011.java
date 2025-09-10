package LRP_Import_Invoice_Scripts;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;
import java.util.Date;
import commonMethods.Keywords;


import locators.Import_Invoice_Locators;

public class TC_Import_Invoice_SC011 extends Keywords {

	public void Import_Invoice_SC011(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws ParseException {

		String testcase_Name = "TC_Import_Invoice_SC011";
		
		


		String username = Excel_data.get("Username");
		String pass_word = Excel_data.get("Password");
		String Field_Names = Excel_data.get("Field_Names");
		String Field_Names1 = Excel_data.get("Field_Names1");
		String BL_Condition = Excel_data.get("BL_Condition");
		String AgencyUser = Excel_data.get("AgencyUser");
		String Select_search_value = Excel_data.get("Select_search_value");
		String BL_Num = Excel_data.get("BL_Num");
		String Draft_saved_pop = Excel_data.get("Draft_saved_pop");
		String BL_Retrive_from_Import_invoice = Excel_data.get("BL_Retrive_from_Import_invoice");
		String service_input = Excel_data.get("service_input");
		String vesselss_code_input = Excel_data.get("vesselss_code_input");
		String voyagee_code_input = Excel_data.get("voyagee_code_input");
		String Bound_code_input = Excel_data.get("Bound_code_input");
		String headers = Excel_data.get("headers");
		String Row_Number = Excel_data.get("Row_Number");
		String Print_reason = Excel_data.get("Print_reason");
		String Delete_Perform = Excel_data.get("Delete_Perform");
		String Invoice_save_Perform = Excel_data.get("Invoice_save_Perform");
		String Field_Names_R = Excel_data.get("Field_Names_R");
		String Select_search_value_Reversal = Excel_data.get("Select_search_value_Reversal");
		String invoiceReversalRemarks = Excel_data.get("invoiceReversalRemarks");
		String invoiceReversedPopup = Excel_data.get("invoiceReversedPopup");
		String Date_Headers = Excel_data.get("Date_Headers");
		String colour = Excel_data.get("colour");
		String Import_Doc_Customer_Type_Header = Excel_data.get("Import_Doc_Customer_Type_Header");
		String Import_Doc_Customer_TypeValue = Excel_data.get("Import_Doc_Customer_TypeValue");
		String Import_Doc_Customer_CodeHeader = Excel_data.get("Import_Doc_Customer_CodeHeader");
		String reverse_Option = Excel_data.get("reverse_Option");

		navigateUrl(driver, url);

		LRP_Login(driver, username, pass_word);

		Step_Start(1, "switch to import agency", test, test1);

		SwitchProfile(driver, AgencyUser);

		verifyMainMenu(driver);

		Step_End(1, "switch to import agency", test, test1);

		Step_Start(2, "open the import invoice module", test, test1);

		moduleNavigate(driver, Field_Names);
		Step_End(2, "open the import invoice module", test, test1);

		if (BL_Retrive_from_Import_invoice.equals("By_bl_Number")) {

			Extent_call(test, test1, "If like to Go By BL follow below step,");

			Step_Start(3, "click the new button", test, test1);

			newButton(driver);

			Step_End(3, "click the new button", test, test1);

			Step_Start(4, "Click on BL NO Search and Paste the BL in the search and then load the BL.", test, test1);

			waitForElement(driver, import_invoice_bl_search);
			click(driver, import_invoice_bl_search);

			globalValueSearchWindow(driver, BL_Condition, Select_search_value, BL_Num, "", "", "", "");

			Step_End(4, "Click on BL NO Search and Paste the BL in the search and then load the BL.", test, test1);

			waitForElement(driver, import_invoice_bl);
			String BL_Numberact = getAttribute(driver, import_invoice_bl, "value");

			System.out.println(BL_Numberact);

			if (BL_Num.equals(BL_Numberact)) {
				System.out.println(
						"Matched || Expected BL_Number : " + BL_Num + " || Actual BL_Number : " + BL_Numberact);

				Extent_pass(driver,
						"Matched || Expected BL_Number : " + BL_Num + " || Actual BL_Number : " + BL_Numberact, test,
						test1);

			} else {
				System.out.println(
						"Not Matched || Expected BL_Number : " + BL_Num + " || Actual BL_Number : " + BL_Numberact);
				Extent_fail(driver,
						"Not Matched || Expected BL_Number : " + BL_Num + " || Actual BL_Number : " + BL_Numberact,
						test, test1);

			}
		}

		if (BL_Retrive_from_Import_invoice.equals("By_Vessels")) {

			Extent_call(test, test1, "If like to Go By Vessel follow below steps");

			Step_Start(3, "click the new button", test, test1);

			newButton(driver);

			Step_End(3, "click the new button", test, test1);

			Step_Start(4, "If like to Go By Vessel follow below steps", test, test1);

			waitForElement(driver, by_vessels_select);
			click(driver, by_vessels_select);

			Step_End(4, "If like to Go By Vessel follow below steps", test, test1);

			Step_Start(5, "enter the service in service field", test, test1);

			waitForElement(driver, service_text);
			sendKeys(driver, service_text, service_input);

			Step_End(5, "enter the service in service field", test, test1);

			Step_Start(6, "automatically service details has to be populated based on the given service", test, test1);

			Step_Start(7, "select the serive ,vessel and voyage details for that bl", test, test1);

			waitForElement(driver, vessels_code_input);
			sendKeys(driver, vessels_code_input, vesselss_code_input);
			waitForElement(driver, voyage_code_input);
			sendKeys(driver, voyage_code_input, voyagee_code_input);
			waitForElement(driver, bounnd_code_input);
			sendKeys(driver, bounnd_code_input, Bound_code_input);

			Step_Start(7, "select the serive ,vessel and voyage details for that bl", test, test1);

			Step_End(6, "automatically service details has to be populated based on the given service", test, test1);

			waitForElement(driver, Select_grid);
			click(driver, Select_grid);
			Step_Start(8, "before click the customer field", test, test1);

			Step_End(8, "before click the customer field", test, test1);

			Step_Start(9,
					"go the import documentation module retrieve the same bl and go to the customer tab --copy the consignee customer code or name",
					test, test1);

			moduleNavigate(driver, Field_Names1);

			scrollTop(driver);

			newButton(driver);

			waitForElement(driver, ID_servicename);
			sendKeys(driver, ID_servicename, service_input);

			sendKeys(driver, ID_grid_vesselcode, vesselss_code_input);
			sendKeys(driver, ID_grid_voyagecode, voyagee_code_input);
			sendKeys(driver, ID_grid_bound, Bound_code_input);

			waitForElement(driver, service_grid_first_row);
			click(driver, service_grid_first_row);

			waitForElement(driver, service_select_btn);
			click(driver, service_select_btn);

			waitForElement(driver, ID_Show_Button);
			click(driver, ID_Show_Button);

			scrollBottom(driver);

			waitForElement(driver, Issue_BLNo);

			waitForElement(driver, Customer_Tab);
			click(driver, Customer_Tab);

			waitForElement(driver, Customer_Table_Header);

			List<Map<String, String>> ImportDoc_Customer_Tabledata = getTableData(driver, Customer_Table_Header,
					Customer_Table_Row);

			String CustomerCode = getValueByFirstColumnAndHeader(ImportDoc_Customer_Tabledata,
					Import_Doc_Customer_Type_Header, Import_Doc_Customer_TypeValue, Import_Doc_Customer_CodeHeader);

			scrollTop(driver);

			Step_End(7,
					"before click the customer field go the import documentation module retrieve the same bl and go to the customer tab --copy the consignee customer code or name ",
					test, test1);

			waitForElement(driver, II_first_tab_inside_click);
			click(driver, II_first_tab_inside_click);

			Step_Start(8, "click the customer field and put the CN code or name", test, test1);

			waitForElement(driver, customer_Search_Icon);
			click(driver, customer_Search_Icon);

			globalValueSearchWindow1(driver, BL_Condition, Import_Doc_Customer_CodeHeader, CustomerCode, "", "", "",
					"");

			waitForElement(driver, SystemCode_FilterInput);
			sendKeys(driver, SystemCode_FilterInput, "CN");

			Step_End(8, "click the customer field and put the CN code or name", test, test1);

			Step_Start(9, "load the same Customer and click on SHow BL button", test, test1);

			waitForElement(driver, retrivedGlobalValue);
			click(driver, retrivedGlobalValue);
			waitForElement(driver, SelectButton);
			click(driver, SelectButton);

			waitForElement(driver, BL_Show_click);
			click(driver, BL_Show_click);

			Step_End(11, "select the customer and click the show bl button ", test, test1);

		
		waitForDisplay(driver, popup_Message_Ok_Button);
		if(isdisplayed(driver, popup_Message_Ok_Button)) {
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);
		}
		
		
		RemoveBLfromInvoice(driver, BL_Num, BL_Details_Tab_IN, BL_details_Tab_Row, BL_Details_Table_Row, BL_Details_BL_Select);
		}
		Step_Start(12,
				"In the BL details tab, the system has displayed only the saved BLs from the import documentation module in the import invoice module.",
				test, test1);

		if (BL_Retrive_from_Import_invoice.equals("By_bl_Number")) {

			waitForElement(driver, Billing_number_filter);
			waitForElement(driver, Billing_number_filter);
			sendKeys(driver, Billing_number_filter, BL_Num);
			waitForElement(driver, Billing_number_filter_select);
			click(driver, Billing_number_filter_select);

		}

		Step_End(12,
				"In the BL details tab, the system has displayed only the saved BLs from the import documentation module in the import invoice module.",
				test, test1);

		Step_Start(13, "click on save button ", test, test1);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		if (Invoice_save_Perform.equalsIgnoreCase("Draft")) {
			Extent_call(test, test1, "For Verify Draft Invoice");
			waitForElement(driver, import_invoice_draft_button);
			click(driver, import_invoice_draft_button);
		}
		if (Invoice_save_Perform.equalsIgnoreCase("Issued")) {
			waitForElement(driver, import_Invoice_Issued_Button);
			click(driver, import_Invoice_Issued_Button);
		}
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(13, "click on save button ", test, test1);

		waitForPopup(driver, popup_Message, Draft_saved_pop);

		String import_saved_act = getText(driver, popup_Message);
		System.out.println(import_saved_act);

		if (Draft_saved_pop.equals(import_saved_act)) {
			System.out.println(
					"Matched || Expected Popup : " + Draft_saved_pop + " || Actual Popup : " + import_saved_act);
			Extent_pass(driver,
					"Matched || Expected Popup : " + Draft_saved_pop + " || Actual Popup : " + import_saved_act, test,
					test1);

		} else {
			System.out.println(
					"Not Matched || Expected Popup : " + Draft_saved_pop + " || Actual Popup : " + import_saved_act);

			Extent_fail(driver,
					"Not Matched || Expected Popup : " + Draft_saved_pop + " || Actual Popup : " + import_saved_act,
					test, test1);

		}
		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		waitForElement(driver, import_invoice_first_row);
		String draftcolouract = getTextBackgroundColor(driver, import_invoice_first_row);
		System.out.println(draftcolouract);
		String draftcolouract1 = getColorName(draftcolouract);
		System.out.println(draftcolouract1);

		if (colour.equalsIgnoreCase(draftcolouract1)) {

			System.out.println("Row colors are changed as expected || Expected colour : " + colour
					+ " || Actual colour : " + draftcolouract1);
			Extent_pass(driver, "Row colors are changed as expected || Expected colour : " + colour
					+ " || Actual colour : " + draftcolouract1, test, test1);

		} else {
			System.out.println("Row colors are not changed as expected || Expected colour : " + colour
					+ " || Actual colour : " + draftcolouract1);
			Extent_fail(driver, "Row colors are not changed as expected || Expected colour : " + colour
					+ " || Actual colour : " + draftcolouract1, test, test1);

		}

		Step_Start(14, "capture the values showing in girs gien in test data ", test, test1);
		String str = Row_Number;
		int number = Integer.parseInt(str);

		List<String> Gird_hearders = splitAndExpand(headers);
		List<Map<String, String>> ImportInvoice_Tabledata1 = getTableData(driver, import_Invoice_header,
				import_Invoice_row);
		Map<String, String> address_Grid = getValueByRowAndHeaders(ImportInvoice_Tabledata1, number, Gird_hearders);
		for (String Grid_header : Gird_hearders) {
			String value = address_Grid.get(Grid_header);
			System.out.println(Grid_header + " : " + value);

		}

		List<String> datee_hearders = splitAndExpand(Date_Headers);
		List<Map<String, String>> ImportInvoice_date = getTableData(driver, import_Invoice_header, import_Invoice_row);
		Map<String, String> date_Grid = getValueByRowAndHeaders(ImportInvoice_date, number, datee_hearders);
		for (String Grid_header : datee_hearders) {
			String value = date_Grid.get(Grid_header);
			System.out.println(Grid_header + " : " + value);

			// Define the original date format and the new desired format
			SimpleDateFormat originalFormat = new SimpleDateFormat("dd/MM/yyyy"); // Input format
			SimpleDateFormat targetFormat = new SimpleDateFormat("dd-MMM-yyyy"); // Desired format

			// Parse the original date string to Date object
			java.util.Date date = originalFormat.parse(value);

			// Format the Date object into the new format
			String formattedDate = targetFormat.format(date);

			// Print the formatted date
			System.out.println(Grid_header + " : " + formattedDate); // Output will be 23-Dec-2025

		}
		Step_End(14, "capture the values showing in girs gien in test data ", test, test1);

		String row_select_print = String.format(Import_Invoice_Locators.row_click, Row_Number);
		waitForElement(driver, row_select_print);
		click(driver, row_select_print);

		scrollTop(driver);

		Step_Start(15, " Click on Print Button, ", test, test1);

		waitForElement(driver, import_invoice_print_button);
		click(driver, import_invoice_print_button);

		Step_End(15, " Click on Print Button, ", test, test1);

		Step_Start(16,
				"  System will open Invoice printout Dialoge Box User has to select any one of the option as per User Wish ",
				test, test1);
		String print_select = String.format(Import_Invoice_Locators.import_invoice_print_dialogue, Print_reason);
		waitForElement(driver, print_select);
		click(driver, print_select);

		waitForElement(driver, print_contnr_numbr_chckbx);
		click(driver, print_contnr_numbr_chckbx);

		waitForElement(driver, import_invoice_print_box_inside);
		click(driver, import_invoice_print_box_inside);

		Step_End(16,
				"  System will open Invoice printout Dialoge Box User has to select any one of the option as per User Wish ",
				test, test1);

		wait(driver, "5");

		waitForDisplay(driver, jsp_Iframe);
		switchToFrame(driver, jsp_Iframe);

		Step_Start(17, "  Verify the values given data in equal in print", test, test1);

		for (String Grid_header1 : Gird_hearders) {
			String value1 = address_Grid.get(Grid_header1);

			String container_name_p = String.format(container_name_print1, value1);
			waitForElement(driver, container_name_p);
			String container_print_text = getText(driver, container_name_p);
			mouseOverToElement(driver, container_name_p);

			if (value1.trim().equalsIgnoreCase(container_print_text.trim())) {
				System.out.println("Matched || Expected value in application gird : " + value1
						+ " || Actual value in print : " + container_print_text);
				Extent_pass(driver, "Matched || Expected value in application gird : " + value1
						+ " || Actual value in print : " + container_print_text, test, test1);

			} else {

				System.out.println("Not Matched || Expected value in application gird : " + value1
						+ " || Actual value in print : " + container_print_text);
				Extent_fail(driver, "Not Matched || Expected value in application gird : " + value1
						+ " || Actual value in print : " + container_print_text, test, test1);

			}

		}

		for (String Grid_header : datee_hearders) {
			String value = date_Grid.get(Grid_header);
			System.out.println(Grid_header + " : " + value);

			// Define the original date format and the new desired format
			SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yy");
			dateFormat.setLenient(false); // Ensures strict parsing

			// Parse the string to Date object
			Date date = dateFormat.parse(value);

			// Format the Date object back to string
			String formattedDate = dateFormat.format(date);

			// Print the formatted date
			System.out.println(Grid_header + " : " + formattedDate); // Output will be 23-Dec-2025

			for (String Grid_header1 : datee_hearders) {
				String value1 = date_Grid.get(Grid_header1);
				String container_name_p = String.format(Import_Invoice_Locators.container_name_print1, formattedDate);
				waitForElement(driver, container_name_p);
				String container_print_text = getText(driver, container_name_p);
				mouseOverToElement(driver, container_name_p);

				if (formattedDate.trim().equalsIgnoreCase(container_print_text.trim())) {
					System.out.println("Matched || Expected value in application gird : " + value1
							+ " || Actual value in print : " + container_print_text);
					Extent_pass(driver, "Matched || Expected value in application gird : " + value1
							+ " ||Actual value in print : " + container_print_text, test, test1);

				} else {

					System.out.println("Not Matched || Expected value in application gird : " + value1
							+ " || Actual value in print : " + container_print_text);
					Extent_fail(driver, "Not Matched || Expected value in application gird : " + value1
							+ " || Actual value in print : " + container_print_text, test, test1);

				}
			}

		}
		Step_End(17, "  Verify the values given data in equal in print", test, test1);

		driver.switchTo().defaultContent();
		waitForElement(driver, import_Invoice_print_close);
		click(driver, import_Invoice_print_close);

		if (Invoice_save_Perform.equalsIgnoreCase("Draft")) {
			if (Delete_Perform.equalsIgnoreCase("YES")) {

				waitForElement(driver, Delete_button_toolBar);
				click(driver, Delete_button_toolBar);
				waitForElement(driver, popup_Message_Yes_Button);
				click(driver, popup_Message_Yes_Button);
				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);

			}

		}

		if (Invoice_save_Perform.equalsIgnoreCase("Issued")) {
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
			
			
			 if(reverse_Option.equalsIgnoreCase("Yes")) {
			Step_Start(1, " open the invoice reversal module", test, test1);

			moduleNavigate(driver, Field_Names_R);

			Step_End(1, " open the invoice reversal module", test, test1);

			Step_Start(2, " click the new button", test, test1);

			newButton(driver);

			Step_End(2, " click the new button", test, test1);

			Step_Start(3, "load the same bl no or invoice no from import invoice in invoice reversal module", test,
					test1);

			Step_Start(4, "select the bl no and click the show button", test, test1);

			waitForElement(driver, invoiceNo_SearchButton);
			click(driver, invoiceNo_SearchButton);

			globalValueSearchWindow(driver, BL_Condition, Select_search_value_Reversal, BL_Num, "", "", "", "");

			waitForElement(driver, invoiceReversal_Show_Button);
			click(driver, invoiceReversal_Show_Button);

			Step_End(3, "load the same bl no or invoice no from import invoice in invoice reversal module", test,
					test1);

			Step_End(4, "select the bl no and click the show button", test, test1);

			Step_Start(5, "select the invoice no and enter the reversal reason in below grid.", test, test1);

			String Invoice_number_reversal = getAttribute(driver, invoice_Num_Txtfield, "value");
			System.out.println(Invoice_number_reversal);

			waitForElement(driver, invoiceReversal_Table_Rows1);
			click(driver, invoiceReversal_Table_Rows1);

			click(driver, invoiceReversal_Remarks_TextArea);

			sendKeys(driver, invoiceReversal_Remarks_TextArea, invoiceReversalRemarks);

			Step_End(5, "select the invoice no and enter the reversal reason in below grid.", test, test1);

			scrollTop(driver);

			Step_Start(6, "click the save button ", test, test1);

			click(driver, SaveButton_ToolBar);

			Step_End(6, "click the save button ", test, test1);

			waitForDisplay(driver, popup_Message_Yes_Button);

			if (isDisplayed(driver, popup_Message_Yes_Button)) {
				Step_Start(7, "click yes ", test, test1);
				click(driver, popup_Message_Yes_Button);
				Step_End(7, "click yes ", test, test1);
			}

			Step_Start(8, "system has validate the invoice reversed ", test, test1);

			waitForPopup(driver, popup_Message, invoiceReversedPopup);
			String actualReversedPopup = getText(driver, popup_Message);

			if (actualReversedPopup.equals(invoiceReversedPopup)) {
				Extent_pass(driver, "Matched || Expected Popup : " + invoiceReversedPopup + " Actual Popup : "
						+ actualReversedPopup, test, test1);
				System.out.println("Matched || Expected Popup : " + invoiceReversedPopup + " Actual Popup : "
						+ actualReversedPopup);
				click(driver, popup_Message_Ok_Button);
			} else {
				System.out.println("Not Matched || Expected Popup : " + invoiceReversedPopup + " Actual Popup : "
						+ actualReversedPopup);
				Extent_fail(driver, "Not Matched || Expected Popup : " + invoiceReversedPopup + " Actual Popup : "
						+ actualReversedPopup, test, test1);
			}
			Step_End(8, "system has validate the invoice reversed ", test, test1);

			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
		}

		}
		Extent_completed(testcase_Name, test, test1);

	}
}
