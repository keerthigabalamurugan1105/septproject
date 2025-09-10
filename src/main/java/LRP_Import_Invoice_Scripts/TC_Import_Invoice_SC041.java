package LRP_Import_Invoice_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC041 extends Keywords {

	public void Import_Invoice_SC041(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Import_Invoice_SC041";
		
		


		String username = Excel_data.get("Username");
		String pass_word = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String Module_Name = Excel_data.get("Module_Name");
		String Invoice_Mode_Option = Excel_data.get("Invoice_Mode_Option");
		String BL_Retrive_Option = Excel_data.get("BL_Retrive_Option");
		String Condition = Excel_data.get("Condition");
		String customer_Name_Input = Excel_data.get("customer_Name_Input");
		String customer_Code = Excel_data.get("customer_Code");
		String customer_Code_Input = Excel_data.get("customer_Code_Input");
		String BL_Filter_Type = Excel_data.get("BL_Filter_Type");
		String BL_Number_input = Excel_data.get("BL_Number_input");
		String Service_Code = Excel_data.get("Service_Code");
		String Vessel_Code = Excel_data.get("Vessel_Code");
		String Voyage_Number = Excel_data.get("Voyage_Number");
		String Bound_Input = Excel_data.get("Bound_Input");
		String Port_Code_Value = Excel_data.get("Port_Code_Value");
		String Terminal_Code = Excel_data.get("Terminal_Code");
		String Expected_Popup = Excel_data.get("Expected_Popup");
		String reverse_Invoice = Excel_data.get("reverse_Invoice");
		String InvoiceReversal_Module = Excel_data.get("InvoiceReversal_Module");
		String invoiceReversalRemarks = Excel_data.get("invoiceReversalRemarks");
		String invoiceReversedPopup = Excel_data.get("invoiceReversedPopup");
		String search_Type_Invoice_Reversal = Excel_data.get("search_Type_Invoice_Reversal");
		String Field_Names2 = Excel_data.get("ChargeDetailReport_Module");
		String Report_Type = Excel_data.get("ReportType");
		String chargeType = Excel_data.get("ChargeType");
		String shipment = Excel_data.get("Shipment");
		String chargeCategory = Excel_data.get("ChargeCategory");
		String reportType = Excel_data.get("ReportType");
		String fromDate = Excel_data.get("FromDate");
		String scope = Excel_data.get("Scope");
		String toDate = Excel_data.get("ToDate");
		String vessel_code_input = Excel_data.get("vessel_code_input");
		String voyage_code = Excel_data.get("voyage_code_input");
		String both_RadioButton = Excel_data.get("Both_RadioButton");
		String collect_RadioButton = Excel_data.get("Collect_RadioButton");
		String outstanding_RadioButton = Excel_data.get("Outstanding_RadioButton");
		String exclude_Checkbox = Excel_data.get("Exclude_Checkbox");
		String supressZeroAmount_Checkbox = Excel_data.get("SupressZeroAmount_Checkbox");
		String datePicker = Excel_data.get("DatePicker");
		String service_input = Excel_data.get("service_input");
		String Port_Code = Excel_data.get("Port_Code");
		String ServiceHeader = Excel_data.get("ServiceHeader");
		String VesselHeader = Excel_data.get("VesselHeader");
		String Voyage_Header = Excel_data.get("Voyage_Header");
		String PortHeader = Excel_data.get("PortHeader");
		String Invoice_Already_Exist = Excel_data.get("Invoice_Already_Exist");

		//
		String select_Option = String.format(DropDown_Select, Invoice_Mode_Option);

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		// Login

		LRP_Login(driver, username, pass_word);
		verifyMainMenu(driver);

		SwitchProfile(driver, AgencyUser);
		moduleNavigate(driver, Module_Name);
		waitForElement(driver, Invoice_Mode_Input_All);
		click(driver, Invoice_Mode_Input_All);
		waitForElement(driver, select_Option);
		click(driver, select_Option);
		newButton(driver);

		if (BL_Retrive_Option.equalsIgnoreCase("By_BL") || BL_Retrive_Option.equalsIgnoreCase("By_Book")) {
			// button click
			if (BL_Retrive_Option.equalsIgnoreCase("By_BL")) {
				waitForElement(driver, By_BL_NumberBtn_All);
				click(driver, By_BL_NumberBtn_All);
			} else {
				waitForElement(driver, By_Book_Button_All);
				click(driver, By_Book_Button_All);
			}

			waitForElement(driver, In_bl_Search_Button);
			click(driver, In_bl_Search_Button);

			globalValueSearchWindow(driver, Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

			if (isDisplayed(driver, popup_Message)) {
				String poputext_Act = getText(driver, popup_Message);
				if (poputext_Act.equals(Invoice_Already_Exist)) {
					System.out.println("Popup Displayed When load the BL Number . popup : " + poputext_Act);
					Extent_FailNew(driver, "Popup Displayed When load the BL Number . popup : " + poputext_Act, test,
							test1);
				} else {
					System.out.println("Popup Displayed When load the BL Number . popup : " + poputext_Act);
					Extent_fail(driver, "Popup Displayed When load the BL Number . popup : " + poputext_Act, test,
							test1);
				}
			}

			waitForElement(driver, invoice_Customer_Text_Field);
			String customer_Value = getAttribute(driver, Actual_Cust_All, "value");
			if (customer_Value.equals("")) {
				waitForElement(driver, In_customer_Search_Button);
				click(driver, In_customer_Search_Button);

				globalValueSearchWindow(driver, Condition, customer_Code, customer_Code_Input, "", "", "", "");

				waitForElement(driver, In_Show_BL_Button);
				click(driver, In_Show_BL_Button);
			}
		} else if (BL_Retrive_Option.equalsIgnoreCase("By_Vessel")) {
			waitForElement(driver, By_Vessel_Button_All);
			click(driver, By_Vessel_Button_All);
			waitForElement(driver, invoice_Service_Text_Field);
			sendKeys(driver, invoice_Service_Text_Field, Service_Code);
			waitForElement(driver, vessels_code_input);
			sendKeys(driver, vessels_code_input, Vessel_Code);

			waitForElement(driver, voyage_code_input);
			sendKeys(driver, voyage_code_input, Voyage_Number);

			waitForElement(driver, bounnd_code_input);
			sendKeys(driver, bounnd_code_input, Bound_Input);

			waitForElement(driver, POL_PortCode_Input);
			sendKeys(driver, POL_PortCode_Input, Port_Code_Value);

			horizontalscroll(driver, InvoiceGridScroll, 300);
			click(driver, POL_PortTerminal_Input);

			sendKeys(driver, POL_PortTerminal_Input, Terminal_Code);
			waitForElement(driver, service_grid_first_row);
			click(driver, service_grid_first_row);
			waitForElement(driver, service_select_btn);
			click(driver, service_select_btn);

			waitForElement(driver, In_customer_Search_Button);
			click(driver, In_customer_Search_Button);

			globalValueSearchWindow(driver, Condition, customer_Code, customer_Code_Input, "", "", "", "");

			waitForElement(driver, In_Show_BL_Button);
			click(driver, In_Show_BL_Button);
		} else if (BL_Retrive_Option.equalsIgnoreCase("By_Customer")) {
			waitForElement(driver, In_customer_Search_Button);
			click(driver, In_customer_Search_Button);

			globalValueSearchWindow(driver, Condition, customer_Name_Input, customer_Code_Input, "", "", "", "");

			waitForElement(driver, In_Show_BL_Button);
			click(driver, In_Show_BL_Button);
		}

		scrollTop(driver);

		waitForElement(driver, In_Issued_Button);
		click(driver, In_Issued_Button);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForPopup(driver, popup_Message, Expected_Popup);
		String import_saved_act = getText(driver, popup_Message);
		System.out.println(import_saved_act);
		if (Expected_Popup.equals(import_saved_act)) {
			System.out.println(
					"Matched || Expected Popup : " + Expected_Popup + " || Actual Popup : " + import_saved_act);
			Extent_pass(driver,
					"Matched || Expected Popup : " + Expected_Popup + " || Actual Popup : " + import_saved_act, test,
					test1);

		} else {
			System.out.println(
					"Not Matched || Expected Popup : " + Expected_Popup + " || Actual Popup : " + import_saved_act);

			Extent_fail(driver,
					"Not Matched || Expected Popup : " + Expected_Popup + " || Actual Popup : " + import_saved_act,
					test, test1);

		}
		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		waitForElement(driver, Invoice_Table_Header_All);
		List<Map<String, String>> TabledataFull = getTableData(driver, Invoice_Table_Header_All, Invoice_Table_Row_All);
		List<String> Invoices = getValuesByHeader(TabledataFull, "Inv Number");

		scrollBottom(driver);

		int detailed_row_counts = 0;

		if (Module_Name.equals("Import Invoice")) {

			List<WebElement> datas = listOfElements(driver, Import_Invoice_Headers);

			int i = 1;
			while (i <= datas.size()) {
				String tabCount = String.valueOf(i);

				if (!tabCount.equals("1")) {
					String ele = String.format(import_invoice_Tabs, tabCount);
					waitForElement(driver, ele);
					click(driver, ele);

				

					String row_counts = String.format(Import_Invoice_girs_size, tabCount);

					if (isdisplayed(driver, row_counts)) {
						List<WebElement> elements = listOfElements(driver, row_counts);

						if (elements.size() > 0) {
							System.out.println("Number of rows: " + elements.size());
							int row_size = elements.size();

							detailed_row_counts = detailed_row_counts + row_size;

							System.out.println(row_size);
						} else {
							System.out.println("No elements found.");
						}
					}
				}

				i++;

			}

		} else if (Module_Name.equals("Export Invoice")) {

			List<WebElement> datas = listOfElements(driver, Export_Invoice_Headers);

			int i = 1;
			while (i <= datas.size()) {
				String tabCount = String.valueOf(i);

				if (!tabCount.equals("1")) {

					String ele = String.format(Export_invoice_Tabs, tabCount);
					waitForElement(driver, ele);
					click(driver, ele);


					String row_counts = String.format(Export_Invoice_girs_size, tabCount);

					if (isdisplayed(driver, row_counts)) {
						List<WebElement> elements = listOfElements(driver, row_counts);

						if (elements.size() > 0) {
							System.out.println("Number of rows: " + elements.size());
							int row_size = elements.size();

							detailed_row_counts = detailed_row_counts + row_size;

							System.out.println(row_size);
						} else {
							System.out.println("No elements found.");
						}
					}

				}

				i++;

			}

		} else if (Module_Name.equals("Invoice")) {

			List<WebElement> datas = listOfElements(driver, Invoice_Headers);

			int i = 1;
			while (i <= datas.size()) {
				String tabCount = String.valueOf(i);

				if (!tabCount.equals("1")) {
					String ele = String.format(import_invoice_Tabs, tabCount);
					waitForElement(driver, ele);
					click(driver, ele);


					String row_counts = String.format(Import_Invoice_girs_size, tabCount);

					if (isdisplayed(driver, row_counts)) {
						List<WebElement> elements = listOfElements(driver, row_counts);

						if (elements.size() > 0) {
							System.out.println("Number of rows: " + elements.size());
							int row_size = elements.size();

							detailed_row_counts = detailed_row_counts + row_size;

							System.out.println(row_size);
						} else {
							System.out.println("No elements found.");
						}
					}

				}

				i++;

			}

		}

		String allCounts = String.valueOf(detailed_row_counts);

		System.out.println("All the column counts : " + allCounts);

		scrollTop(driver);

		moduleNavigate(driver, Field_Names2);

		newButton(driver);

		waitForElement(driver, In_reportType_Dropdown);
		click(driver, In_reportType_Dropdown);

		String select_ReportType = String.format(In_reportType_Dropdown_Options, Report_Type);
		waitForElement(driver, select_ReportType);
		click(driver, select_ReportType);

		waitForElement(driver, Shipment_Charge_Detail);
		click(driver, Shipment_Charge_Detail);

		String select_Shipment = String.format(shipment_Dropdown_Options, shipment);
		waitForElement(driver, select_Shipment);
		click(driver, select_Shipment);

		waitForElement(driver, chargeCategory_Dropdown);
		click(driver, chargeCategory_Dropdown);

		String select_ChargeCategory = String.format(chargeCategory_Dropdown_Options, chargeCategory);
		waitForElement(driver, select_ChargeCategory);
		click(driver, select_ChargeCategory);

		waitForElement(driver, chargeType_Dropdown);
		click(driver, chargeType_Dropdown);

		String select_ChargeType = String.format(chargeType_Dropdown_Options, chargeType);
		waitForElement(driver, select_ChargeType);
		click(driver, select_ChargeType);

		if (datePicker.equalsIgnoreCase("Yes")) {
			selectDatePicker(driver, fromDate_CDR, fromDate);

			selectDatePicker(driver, toDate_CDR, toDate);
		}

		waitForElement(driver, scope_Dropdown);
		click(driver, scope_Dropdown);

		String select_Scope = String.format(scope_Dropdown_Options, scope);
		waitForElement(driver, select_Scope);
		click(driver, select_Scope);

		if (reportType.equalsIgnoreCase("BY VESSEL")) {

			waitForElement(driver, service_Search_CDR);
			click(driver, service_Search_CDR);

			twoColumnSearchWindow(driver, ServiceHeader, Condition, service_input);

			waitForElement(driver, vessel_Search_CDR);
			click(driver, vessel_Search_CDR);
			twoColumnSearchWindow(driver, VesselHeader, Condition, vessel_code_input);

			waitForElement(driver, voyage_Search_CDR);
			click(driver, voyage_Search_CDR);
			twoColumnSearchWindow(driver, Voyage_Header, Condition, voyage_code);

			if (!Port_Code.equals("")) {
				waitForElement(driver, port_Search_CDR);
				click(driver, port_Search_CDR);
				twoColumnSearchWindow(driver, PortHeader, Condition, Port_Code);
			}

		}

		if (both_RadioButton.equalsIgnoreCase("Yes")) {
			waitForElement(driver, both_RadioButton_CDR);
			click(driver, both_RadioButton_CDR);
		} else if (collect_RadioButton.equalsIgnoreCase("Yes")) {
			waitForElement(driver, collect_RadioButton_CDR);
			click(driver, collect_RadioButton_CDR);
		} else if (outstanding_RadioButton.equalsIgnoreCase("Yes")) {
			waitForElement(driver, outstanding_RadioButton_CDR);
			click(driver, outstanding_RadioButton_CDR);
		}

		if (exclude_Checkbox.equalsIgnoreCase("Yes")) {
			waitForElement(driver, exclude_Reversal_Checkbox);
			click(driver, exclude_Reversal_Checkbox);
		}
		if (supressZeroAmount_Checkbox.equalsIgnoreCase("Yes")) {
			waitForElement(driver, supress_ZeroAmount);
			click(driver, supress_ZeroAmount);
		}
		Step_End(3, "Input All The Entry from Test Data", test, test1);
		Step_Start(4, "Click on Show Button", test, test1);

		waitForElement(driver, show_Button_CDR);
		click(driver, show_Button_CDR);

		waitForElement(driver, cd_filter);
		click(driver, cd_filter);

		waitForElement(driver, cd_filter_inside);
		click(driver, cd_filter_inside);

		waitForElement(driver, BL_Row1);

		int total_filters = 0;

		for (String Invoice_Number : Invoices) {

			waitForElement(driver, Invoice_input);
			clear(driver, Invoice_input);
			sendKeys(driver, Invoice_input, Invoice_Number);

			String Total_records = getText(driver, Total_count);

			String total_count[] = Total_records.split("of");

			String report_count = total_count[0].trim();

			int counts = Integer.parseInt(report_count);

			total_filters = total_filters + counts;

			System.out.println("report_count : " + report_count);

		}

		String report_count = String.valueOf(total_filters);

		if (report_count.equals(allCounts)) {

			System.out.println("BL Number coulmn values are correctly showing || Expected " + allCounts + " Actual : "
					+ report_count);
			Extent_pass(driver, "BL Number coulmn values are correctly showing || Expected " + allCounts + " Actual : "
					+ report_count, test, test1);
		} else {
			System.out.println("BL Number coulmn values are not correctly showing  || Expected " + allCounts
					+ " Actual : " + report_count);
			Extent_fail(driver, "BL Number coulmn values are not correctly showing  || Expected " + allCounts
					+ " Actual : " + report_count, test, test1);
		}

		if (reverse_Invoice.equalsIgnoreCase("Yes")) {
			Step_Start(16, "open the invoice reversal module ", test, test1);
			moduleNavigate(driver, InvoiceReversal_Module);
			Step_End(16, "open the invoice reversal module ", test, test1);

			Step_Start(17, "click the new button", test, test1);

			waitForElement(driver, NewButton_ToolBar);
			click(driver, NewButton_ToolBar);
			Step_End(17, "click the new button", test, test1);

			Step_Start(18, "load thesame bl no or invoice no from import invoice in invoice reversal module", test,
					test1);

			waitForElement(driver, invoiceNo_SearchButton);
			click(driver, invoiceNo_SearchButton);

			globalValueSearchWindow(driver, Condition, search_Type_Invoice_Reversal, Invoices.get(0), "", "", "", "");

			Step_End(18, "load thesame bl no or invoice no from import invoice in invoice reversal module", test,
					test1);
			Step_Start(19, "select the bl no and click the show button", test, test1);

			waitForElement(driver, invoiceReversal_Show_Button);
			click(driver, invoiceReversal_Show_Button);
			Step_End(19, "select the bl no and click the show button", test, test1);
			Step_Start(20, "in below grid invoice details has to be shown", test, test1);

			waitForElement(driver, inv_Reversal_Table_Header);
			List<Map<String, String>> invoice_Details_Table = getTableData(driver, inv_Reversal_Table_Header,
					invoiceReversal_Table_Rows);

			List<String> invoice_Numbers = getValuesByHeader(invoice_Details_Table, "Invoice No");

			System.out.println("INVOICE NUMBERS SHOWN IN THE GRID ARE :" + invoice_Numbers);
			Step_End(20, "in below grid invoice details has to be shown", test, test1);

			Step_Start(21, "select the invoice no and enter the reversal reason in below grid.", test, test1);

			waitForElement(driver, invoiceReversal_Table_Rows);
			click(driver, invoiceReversal_Table_Rows);
			click(driver, invoiceReversal_Remarks_TextArea);
			sendKeys(driver, invoiceReversal_Remarks_TextArea, invoiceReversalRemarks);

			Step_End(21, "select the invoice no and enter the reversal reason in below grid.", test, test1);

			Step_Start(22, "click the save button", test, test1);
			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			Step_End(22, "click the save button", test, test1);

			Step_Start(23, "click yes", test, test1);

			waitForDisplay(driver, popup_Message_Yes_Button);
			if (isdisplayed(driver, popup_Message_Yes_Button)) {
				click(driver, popup_Message_Yes_Button);
			}

			Step_End(23, "click yes", test, test1);

			Step_Start(24, "system has validate the invoice reversed", test, test1);

			waitForPopup(driver, popup_Message, invoiceReversedPopup);

			String actualReversedPopup = getText(driver, popup_Message);

			if (actualReversedPopup.equals(invoiceReversedPopup)) {
				Extent_pass(driver, "Matched || Expected Reveresed Popup : " + invoiceReversedPopup
						+ " Actual Reveresed Popup : " + actualReversedPopup, test, test1);
				System.out.println("Matched || Expected Reveresed Popup : " + invoiceReversedPopup
						+ " Actual Reveresed Popup : " + actualReversedPopup);
				click(driver, popup_Message_Ok_Button);
			} else {
				System.out.println("Not Matched || Expected Reveresed Popup : " + invoiceReversedPopup
						+ " Actual Reveresed Popup : " + actualReversedPopup);
				Extent_fail(driver, "Not Matched || Expected Reveresed Popup : " + invoiceReversedPopup
						+ " Actual Reveresed Popup : " + actualReversedPopup, test, test1);
			}
		}

		Step_End(24, "system has validate the invoice reversed", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}
}
