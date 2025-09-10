package LRP_Import_Invoice_Scripts;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC041A extends Keywords {

	public void Import_Invoice_SC041A(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Import_Invoice_SC041A";
		
		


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
		String Port_Code = Excel_data.get("Port_Code");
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
		String Verification_Columns = Excel_data.get("Verification_Columns");
		String ServiceHeader = Excel_data.get("ServiceHeader");
		String VesselHeader = Excel_data.get("VesselHeader");
		String Voyage_Header = Excel_data.get("Voyage_Header");
		String PortHeader = Excel_data.get("PortHeader");
		String Invoice_Already_Exist = Excel_data.get("Invoice_Already_Exist");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);

		LRP_Login(driver, username, pass_word);
		verifyMainMenu(driver);

		SwitchProfile(driver, AgencyUser);

		Step_Start(1,
				"Create the Import Invoice Invoice /Export Invoice/ Cross Invoice/MCN Invoice/Agency Corrector Invoice In Issued Status",
				test, test1);

		moduleNavigate(driver, Module_Name);
		waitForElement(driver, Invoice_Mode_Input_All);
		click(driver, Invoice_Mode_Input_All);

		formatLocatorClick(driver, DropDown_Select, Invoice_Mode_Option);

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
					System.out.println(
							"Expected result : No popup message should display || Actual result is : Popup Displayed When load the BL Number : "
									+ poputext_Act);
					Extent_FailNew(driver,
							"Expected result : No popup message should display || Actual result is : Popup Displayed When load the BL Number : "
									+ poputext_Act,
							test, test1);
				} else {
					System.out.println(
							"Expected result : No popup message should display || Actual result is : Popup Displayed When load the BL Number : "
									+ poputext_Act);
					Extent_fail(driver,
							"Expected result : No popup message should display || Actual result is : Popup Displayed When load the BL Number : "
									+ poputext_Act,
							test, test1);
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
			sendKeys(driver, POL_PortCode_Input, Port_Code);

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

		Step_End(1,
				"Create the Import Invoice Invoice /Export Invoice/ Cross Invoice/MCN Invoice/Agency Corrector Invoice In Issued Status",
				test, test1);

		Step_Start(2, "Copy the Invoice No (Multiple Invoice No available copy all)", test, test1);

		waitForElement(driver, INV_Number);
		String Invoice_Number = getText(driver, INV_Number);
		String Invoice_Currency = getText(driver, INV_Currency);
		String Invoice_ROE = getText(driver, INV_ROE);
		String Invoice_Date = getText(driver, INV_Date);

		double value = Double.valueOf(Invoice_ROE);
		String ExpectedROE = String.format("%.1f", value);

		String Party_Code = getAttribute(driver, Party_Codes, "value");

		String Invoice_Service = getAttribute(driver, Service_input, "value");
		String Vessel_Service = getAttribute(driver, Vessel_input, "value");
		String Invoice_Voyage = getAttribute(driver, InvoiceVoyage_input, "value");
		String Invoice_Bound = getText(driver, InvoiceBound);
		String Invoice_POL = getText(driver, InvoicePOL);
		String Invoice_POD = getText(driver, InvoicePOD);

		scrollBottom(driver);

		String BL_HBL_Number = "";

		if (BL_Retrive_Option.equalsIgnoreCase("By_BL")) {

			waitForElement(driver, HBL_Number);
			BL_HBL_Number = getText(driver, HBL_Number);

		}

		Step_End(2, "Copy the Invoice No (Multiple Invoice No available copy all)", test, test1);

		scrollTop(driver);

		Step_Start(3, "Open charge Details report", test, test1);

		moduleNavigate(driver, Field_Names2);

		Step_End(3, "Open charge Details report", test, test1);

		Step_Start(4, "Input All The Entry from Test Data", test, test1);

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

		Step_End(4, "Input All The Entry from Test Data", test, test1);

		Step_Start(5, "Click on Show Button", test, test1);

		waitForElement(driver, show_Button_CDR);
		click(driver, show_Button_CDR);

		Step_End(5, "Click on Show Button", test, test1);

		Step_Start(6,
				"filter based on Invoice Number and Compare Below and Invoices.Book No / BL No,HBL No, Invoice Type, HBL No,Invoice No,Invoice Currency,Invoice Roe,\r\n"
						+ "Invoice Party Code,Invoice Party Name Service,Vessel,Voyage,Bound,Origin,POL,and POD"
						+ "Invoice Remarks,Invoice Created User,Invoice Created Date,Invoice Updated User, and Invoice Updated Date",
				test, test1);

		waitForElement(driver, cd_filter);
		click(driver, cd_filter);

		waitForElement(driver, cd_filter_inside);
		click(driver, cd_filter_inside);

		if (BL_Retrive_Option.equalsIgnoreCase("By_BL")) {

			waitForElement(driver, bl_number_input);
			sendKeys(driver, bl_number_input, BL_Number_input);

			waitForElement(driver, BL_Row1);

			waitForElement(driver, HBL_Input);
			sendKeys(driver, HBL_Input, BL_HBL_Number);

			waitForElement(driver, Invoice_input);
			sendKeys(driver, Invoice_input, Invoice_Number);

			String Total_records = getText(driver, Total_count);

			if (Total_records.contains("of")) {
				String total_count1[] = Total_records.split("of");

				Total_records = total_count1[0].trim();
			}

			List<String> InvoiceCurrency_Grid = new ArrayList<String>();
			List<String> invoice_roe = new ArrayList<String>();
			List<String> invoice_Type = new ArrayList<String>();
			List<String> PartyCode = new ArrayList<String>();

			for (int k = 0; k < Integer.parseInt(Total_records); k++) {

				String currency_grid = String.format(Invoice_currency, k);

				mouseOverToElement(driver, currency_grid);

				String Currency_value = getText(driver, currency_grid);

				InvoiceCurrency_Grid.add(Currency_value);

				String Roe_Value = String.format(invroe, k);

				mouseOverToElement(driver, Roe_Value);

				String roe = getText(driver, Roe_Value);

				invoice_roe.add(roe);

				String inv_Type = String.format(invType, k);

				mouseOverToElement(driver, inv_Type);

				String invTypes = getText(driver, inv_Type);

				invoice_Type.add(invTypes);

				String party_Code = String.format(partyCode_grid, k);

				mouseOverToElement(driver, party_Code);

				String party_Codes = getText(driver, party_Code);

				PartyCode.add(party_Codes);

			}

			for (String currency : InvoiceCurrency_Grid) {

				if (currency.equals(Invoice_Currency)) {

					System.out.println("Report Invoice currency values are showing as expected || Expected : "
							+ Invoice_Currency + " Actual : " + currency);
					Extent_pass(driver, "Report Invoice currency values are showing as expected || Expected : "
							+ Invoice_Currency + " Actual : " + currency, test, test1);
				} else {
					System.out.println("Report Invoice currency values are showing as expected || Expected : "
							+ Invoice_Currency + " Actual : " + currency);
					Extent_fail(driver, "Report Invoice currency values are showing as expected || Expected : "
							+ Invoice_Currency + " Actual : " + currency, test, test1);
				}

			}

			for (String Roe : invoice_roe) {

				if (ExpectedROE.equals(Roe)) {

					System.out.println("Report Invoice Roe values are showing as expected || Expected : " + ExpectedROE
							+ " Actual : " + Roe);
					Extent_pass(driver, "Report Invoice Roe values are showing as expected || Expected : " + ExpectedROE
							+ " Actual : " + Roe, test, test1);
				} else {
					System.out.println("Report Invoice Roe values are showing as expected || Expected : " + ExpectedROE
							+ " Actual : " + Roe);
					Extent_fail(driver, "Report Invoice Roe values are showing as expected || Expected : " + ExpectedROE
							+ " Actual : " + Roe, test, test1);
				}

			}

			String Expected_type = Module_Name.toUpperCase().replace(" ", "");

			for (String Inv_Type : invoice_Type) {

				if (Inv_Type.equals(Expected_type)) {

					System.out.println("Report Invoice Type values are showing as expected || Expected : "
							+ Expected_type + " Actual : " + Inv_Type);
					Extent_pass(driver, "Report Invoice Type values are showing as expected || Expected : "
							+ Expected_type + " Actual : " + Inv_Type, test, test1);
				} else {
					System.out.println("Report Invoice Type values are showing as expected || Expected : "
							+ Expected_type + " Actual : " + Inv_Type);
					Extent_fail(driver, "Report Invoice Type values are showing as expected || Expected : "
							+ Expected_type + " Actual : " + Inv_Type, test, test1);
				}

			}

			for (String Partcode : PartyCode) {

				if (Partcode.equals(Party_Code)) {

					System.out.println("Report Party code values are showing as expected || Expected : " + Party_Code
							+ " Actual : " + Partcode);
					Extent_pass(driver, "Report Party code values are showing as expected || Expected : " + Party_Code
							+ " Actual : " + Partcode, test, test1);
				} else {
					System.out.println("Report Party code values are showing as expected || Expected : " + Party_Code
							+ " Actual : " + Partcode);
					Extent_fail(driver, "Report Party code values are showing as expected || Expected : " + Party_Code
							+ " Actual : " + Partcode, test, test1);
				}

			}

			List<String> Required_Columns = splitAndExpand(Verification_Columns);

			waitForElement(driver, Report_Columnfilter);
			click(driver, Report_Columnfilter);

			waitForElement(driver, Column_input);
			jsClick(driver, ReportDeselect_all);

			for (String columns : Required_Columns) {

				waitForElement(driver, Column_input);
				click(driver, Column_input);
				clear(driver, Column_input);
				waitForElement(driver, Column_input);

				sendKeys(driver, Column_input, columns);

				enter(driver);

				String expected_value = "";

				if (columns.equals("Service")) {

					expected_value = Invoice_Service;
				} else if (columns.equals("Vessel")) {

					expected_value = Vessel_Service;
				} else if (columns.equals("Voyage")) {

					expected_value = Invoice_Voyage;
				} else if (columns.equals("Bound")) {

					expected_value = Invoice_Bound;
				} else if (columns.equals("Origin")) {

					expected_value = Invoice_POL;
				} else if (columns.equals("POL")) {

					expected_value = Invoice_POL;
				} else if (columns.equals("POD")) {

					expected_value = Invoice_POD;
				} else if (columns.equals("Invoice Created User")) {

					expected_value = username.toUpperCase();
				}

				for (int k = 0; k < Integer.parseInt(Total_records); k++) {

					WebElement columnvalues = driver.findElement(
							By.xpath("(//div[@id='NMR-NMR_CDReportGrid_tbl']//div[@row-index='" + k + "'])[2]"));

					String column1 = columnvalues.getText();

					if (expected_value.equals(column1)) {

						Extent_pass(driver, columns + " values are correctly displayed in the grid Expected : "
								+ expected_value + " Actual: " + column1, test, test1);
						System.out.println(columns + " values are correctly displayed in the grid Expected : "
								+ expected_value + " Actual: " + column1);

					} else {
						Extent_fail(driver, columns + " values are not correctly displayed in the grid Expected : "
								+ expected_value + " Actual: " + column1, test, test1);
						System.out.println(columns + " values are not correctly displayed in the grid Expected : "
								+ expected_value + " Actual: " + column1);
					}

				}

				jsClick(driver, ReportDeselect_all);

			}

		} else {

			waitForElement(driver, Invoice_input);
			sendKeys(driver, Invoice_input, Invoice_Number);

			String Total_records = getText(driver, Total_count);

			if (Total_records.contains("of")) {
				String total_count1[] = Total_records.split("of");

				Total_records = total_count1[0].trim();
			}

			List<String> InvoiceCurrency_Grid = new ArrayList<String>();
			List<String> invoice_roe = new ArrayList<String>();
			List<String> invoice_Type = new ArrayList<String>();
			List<String> PartyCode = new ArrayList<String>();

			for (int k = 0; k < Integer.parseInt(Total_records); k++) {

				String currency_grid = String.format(Invoice_currency, k);

				mouseOverToElement(driver, currency_grid);

				String Currency_value = getText(driver, currency_grid);

				InvoiceCurrency_Grid.add(Currency_value);

				String Roe_Value = String.format(invroe, k);

				String roe = getText(driver, Roe_Value);

				invoice_roe.add(roe);

				String inv_Type = String.format(invType, k);

				String invTypes = getText(driver, inv_Type);

				invoice_Type.add(invTypes);

				String party_Code = String.format(partyCode_grid, k);

				String party_Codes = getText(driver, party_Code);

				PartyCode.add(party_Codes);

			}

			for (String currency : InvoiceCurrency_Grid) {

				if (currency.equals(Invoice_Currency)) {

					System.out.println("Report Invoice currency values are showing as expected || Expected : "
							+ Invoice_Currency + " Actual : " + currency);
					Extent_pass(driver, "Report Invoice currency values are showing as expected || Expected : "
							+ Invoice_Currency + " Actual : " + currency, test, test1);
				} else {
					System.out.println("Report Invoice currency values are showing as expected || Expected : "
							+ Invoice_Currency + " Actual : " + currency);
					Extent_fail(driver, "Report Invoice currency values are showing as expected || Expected : "
							+ Invoice_Currency + " Actual : " + currency, test, test1);
				}

			}

			for (String Roe : invoice_roe) {

				if (ExpectedROE.equals(Roe)) {

					System.out.println("Report Invoice Roe values are showing as expected || Expected : " + ExpectedROE
							+ " Actual : " + Roe);
					Extent_pass(driver, "Report Invoice Roe values are showing as expected || Expected : " + ExpectedROE
							+ " Actual : " + Roe, test, test1);
				} else {
					System.out.println("Report Invoice Roe values are showing as expected || Expected : " + ExpectedROE
							+ " Actual : " + Roe);
					Extent_fail(driver, "Report Invoice Roe values are showing as expected || Expected : " + ExpectedROE
							+ " Actual : " + Roe, test, test1);
				}

			}

			String Expected_type = Module_Name.toUpperCase().replace(" ", "");

			for (String Inv_Type : invoice_Type) {

				if (Inv_Type.equals(Expected_type)) {

					System.out.println("Report Invoice Type values are showing as expected || Expected : "
							+ Expected_type + " Actual : " + Inv_Type);
					Extent_pass(driver, "Report Invoice Type values are showing as expected || Expected : "
							+ Expected_type + " Actual : " + Inv_Type, test, test1);
				} else {
					System.out.println("Report Invoice Type values are showing as expected || Expected : "
							+ Expected_type + " Actual : " + Inv_Type);
					Extent_fail(driver, "Report Invoice Type values are showing as expected || Expected : "
							+ Expected_type + " Actual : " + Inv_Type, test, test1);
				}

			}

			for (String Partcode : PartyCode) {

				if (Partcode.equals(Party_Code)) {

					System.out.println("Report Party code values are showing as expected || Expected : " + Party_Code
							+ " Actual : " + Partcode);
					Extent_pass(driver, "Report Party code values are showing as expected || Expected : " + Party_Code
							+ " Actual : " + Partcode, test, test1);
				} else {
					System.out.println("Report Party code values are showing as expected || Expected : " + Party_Code
							+ " Actual : " + Partcode);
					Extent_fail(driver, "Report Party code values are showing as expected || Expected : " + Party_Code
							+ " Actual : " + Partcode, test, test1);
				}

			}

			List<String> Required_Columns = splitAndExpand(Verification_Columns);

			waitForElement(driver, Report_Columnfilter);
			click(driver, Report_Columnfilter);

			jsClick(driver, ReportDeselect_all);

			for (String columns : Required_Columns) {

				waitForElement(driver, Column_input);
				click(driver, Column_input);
				clear(driver, Column_input);
				waitForElement(driver, Column_input);

				sendKeys(driver, Column_input, columns);

				enter(driver);

				String expected_value = "";

				if (columns.equals("Service")) {

					expected_value = Invoice_Service;
				} else if (columns.equals("Vessel")) {

					expected_value = Vessel_Service;
				} else if (columns.equals("Voyage")) {

					expected_value = Invoice_Voyage;
				} else if (columns.equals("Bound")) {

					expected_value = Invoice_Bound;
				} else if (columns.equals("Origin")) {

					expected_value = Invoice_POL;
				} else if (columns.equals("POL")) {

					expected_value = Invoice_POL;
				} else if (columns.equals("POD")) {

					expected_value = Invoice_POD;
				} else if (columns.equals("Invoice Created User")) {

					expected_value = username.toUpperCase();
				} else if (columns.equals("Invoice Created Date")) {

					expected_value = Invoice_Date.toUpperCase();
				}

				VerticalTop(driver, Vertical_Scroll);

				scrollTop(driver);
				String Total_Count_Text = getText(driver, Total_count);

				if (Total_Count_Text.contains("of")) {
					String total_count1[] = Total_Count_Text.split("of");

					Total_Count_Text = total_count1[0].trim();
				}

				for (int k = 0; k < Integer.parseInt(Total_Count_Text); k++) {

					String ServiceColumn = String.format(Charge_Details_Grid_Row, String.valueOf(k));
					waitForElement(driver, ServiceColumn);
					String column1 = getText(driver, ServiceColumn);

					if (expected_value.equals(column1)) {

						Extent_pass(driver, columns + " values are correctly displayed in the grid Expected : "
								+ expected_value + " Actual: " + column1, test, test1);
						System.out.println(columns + " values are correctly displayed in the grid Expected : "
								+ expected_value + " Actual: " + column1);

					} else {
						Extent_fail(driver, columns + " values are not correctly displayed in the grid Expected : "
								+ expected_value + " Actual: " + column1, test, test1);
						System.out.println(columns + " values are not correctly displayed in the grid Expected : "
								+ expected_value + " Actual: " + column1);
					}

				}

				jsClick(driver, ReportDeselect_all);

			}

		}

		Step_End(6,
				"filter based on Invoice Number and Compare Below and Invoices.Book No / BL No,HBL No, Invoice Type, HBL No,Invoice No,Invoice Currency,Invoice Roe,\r\n"
						+ "Invoice Party Code,Invoice Party Name Service,Vessel,Voyage,Bound,Origin,POL,and POD"
						+ "Invoice Remarks,Invoice Created User,Invoice Created Date,Invoice Updated User, and Invoice Updated Date",
				test, test1);

		Step_Start(7, "Reverse the invoice", test, test1);

		if (reverse_Invoice.equalsIgnoreCase("Yes")) {
			Step_Start(16, "open the invoice reversal module ", test, test1);
			moduleNavigate(driver, InvoiceReversal_Module);
			Step_End(16, "open the invoice reversal module ", test, test1);

			Step_Start(17, "click the new button", test, test1);

			newButton(driver);
			Step_End(17, "click the new button", test, test1);

			Step_Start(19, "load thesame bl no or invoice no from import invoice in invoice reversal module", test,
					test1);

			waitForElement(driver, invoiceNo_SearchButton);
			click(driver, invoiceNo_SearchButton);

			globalValueSearchWindow(driver, Condition, search_Type_Invoice_Reversal, Invoice_Number, "", "", "", "");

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

		Step_End(7, "Reverse the invoice", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}
}
