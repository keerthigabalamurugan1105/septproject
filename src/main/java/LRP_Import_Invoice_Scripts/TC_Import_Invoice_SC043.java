package LRP_Import_Invoice_Scripts;

import java.awt.AWTException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import commonMethods.Keywords;


import locators.Import_Invoice_Locators;

public class TC_Import_Invoice_SC043 extends Keywords {

	public void Import_Invoice_SC043(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws AWTException {

		String testcase_Name = "TC_Import_Invoice_SC043";
		
		


		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String Receipt_Module = Excel_data.get("Receipt_Module");
		String Condition = Excel_data.get("Condition");
		String customer_Code_Input = Excel_data.get("customer_Code_Input");
		String customer_Code = Excel_data.get("customer_Code");
		String buttonStatus = Excel_data.get("buttonStatus");
		String BL_Retrive_Option = Excel_data.get("BL_Retrive_Option");
		String BL_Filter_Type = Excel_data.get("BL_Filter_Type");
		String BL_Number_input = Excel_data.get("BL_Number_input");
		String Service_Code = Excel_data.get("Service_Code");
		String Vessel_Code = Excel_data.get("Vessel_Code");
		String Voyage_Number = Excel_data.get("Voyage_Number");
		String Bound_Input = Excel_data.get("Bound_Input");
		String Port_Code = Excel_data.get("Port_Code");
		String Terminal_Code = Excel_data.get("Terminal_Code");
		String Customer_Filter_Type = Excel_data.get("Customer_Filter_Type");
		String charges_to_add = Excel_data.get("charges_to_add");
		String currencies = Excel_data.get("currencies");
		String base_rate_unit = Excel_data.get("base_rate_unit_data");
		String containers = Excel_data.get("containers_to_add");
		String rates = Excel_data.get("rate_data");
		String quantity = Excel_data.get("quantity_data");
		String remarks_data = Excel_data.get("remarks_data");
		String saved_pop = Excel_data.get("saved_pop");
		String bankname = Excel_data.get("bankname");
		String payment_Mode = Excel_data.get("PaymentMode");
		String currencyCode = Excel_data.get("CurrencyCode");
		String amount = Excel_data.get("Amount");
		String globalSearchFilterOption_2 = Excel_data.get("globalSearchFilterOption_2");
		String Invoice_Module = Excel_data.get("Invoice_Module");
		String Invoice_Mode_Option = Excel_data.get("Invoice_Mode_Option");
		String InvoiceColumns = Excel_data.get("InvoiceColumns");
		String Receipt_Table_Name1 = Excel_data.get("Receipt_Table_Name1");
		String receiptSavedPopup = Excel_data.get("ReceiptSavedPopup");
		String deposit_bank = Excel_data.get("deposit_bank");
		String number_data = Excel_data.get("number_data");
		String roe_diff_data = Excel_data.get("roe_diff_data");
		String roe_cny_data = Excel_data.get("roe_cny_data");
		String date_Picker = Excel_data.get("date_Picker");
		String To_date = Excel_data.get("To_date");
		String From_date = Excel_data.get("From_date");
		String Collection_Report_Module = Excel_data.get("Collection_Report_Module");
		String Report_By_Select_Input = Excel_data.get("Report_By_Select_Input");
		String Report_Charge_Type_Select = Excel_data.get("Report_Charge_Type_Select");
		String scope_Select = Excel_data.get("scope_Select");
		String scope_Input = Excel_data.get("scope_Input");
		String condition_Filter = Excel_data.get("condition_Filter");
		String Report_Charge_Category_Type_Select = Excel_data.get("Report_Charge_Category_Type_Select");
		String exclude_Adv_Receipt_CheckBox = Excel_data.get("exclude_Adv_Receipt_CheckBox");
		String Agency_Master_Filter_type = Excel_data.get("Agency_Master_Filter_type");
		String Agency_Master_Module = Excel_data.get("Agency_Master_Module");
		String collection_report_headers = Excel_data.get("collection_report_headers");

		String Charge_Code_Header = Excel_data.get("Charge_Code_Header");
		String Currency_Code_Header = Excel_data.get("Currency_Code_Header");
		String Base_Rate_Unit_Header = Excel_data.get("Base_Rate_Unit_Header");
		String Container_Num_Header = Excel_data.get("Container_Num_Header");

		String Bank_Name_Header = Excel_data.get("Bank_Name_Header");
		String Deposit_Bank_Name_Header = Excel_data.get("Deposit_Bank_Name_Header");

		String Region_Code_Header = Excel_data.get("Region_Code_Header");

		List<String> numbers = new ArrayList<String>();
		List<String> amounts = new ArrayList<String>();

		// int number_Of_Invoices = Integer.parseInt(Invoice_Numbers);
		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);
		LRP_Login(driver, Username, Password);
		verifyMainMenu(driver);

		Step_Start(1, "Switch to Agency", test, test1);

		SwitchProfile(driver, AgencyUser);
		Extent_call(test, test1, "Open Invoice Module");
		moduleNavigate(driver, Invoice_Module);

		Step_End(1, "Switch to Agency", test, test1);

		Step_Start(1,
				"Select Agency Corrector Invoice/Cross/Manifest Corrector Invoice/Miscellaneous Invoice/Slot Invoice",
				test, test1);

		waitForElement(driver, invoice_Mode);
		click(driver, invoice_Mode);

		formatLocatorClick(driver, DropDown_Select, Invoice_Mode_Option);

		Step_End(1,
				"Select Agency Corrector Invoice/Cross/Manifest Corrector Invoice/Miscellaneous Invoice/Slot Invoice",
				test, test1);

		Extent_call(test, test1, "If New button Not Available Skip 2nd Step");
		Step_Start(2, "Click on New Button", test, test1);

		newButton(driver);
		Step_End(2, "Click on New Button", test, test1);

		if (BL_Retrive_Option.equalsIgnoreCase("By Customer")) {

			waitForElement(driver, In_customer_Search_Button);
			click(driver, In_customer_Search_Button);

			globalValueSearchWindow(driver, Condition, customer_Code, customer_Code_Input, "", "", "", "");

			waitForElement(driver, In_Show_BL_Button);
			click(driver, In_Show_BL_Button);
		} else {
			if (BL_Retrive_Option.equalsIgnoreCase("By BL Number")) {
				String retrival_Option = String.format(In_by_Select_Option, BL_Retrive_Option);
				waitForElement(driver, retrival_Option);
				click(driver, retrival_Option);
				Extent_call(test, test1,
						"If Agency Corrector Invoice/Cross/Manifest Corrector Invoice option Selected  user Can Able to select BY Vessel/ By BL option");
				Extent_call(test, test1, "If Selected BY Vessel Follow Below Steps");
				waitForElement(driver, In_bl_Search_Button);
				click(driver, In_bl_Search_Button);

				globalValueSearchWindow(driver, Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

			} else if (BL_Retrive_Option.equalsIgnoreCase("By Vessel")) {
				Extent_call(test, test1,
						"If Agency Corrector Invoice/Cross/Manifest Corrector Invoice option Selected  user Can Able to select BY Vessel/ By BL option");
				Step_Start(3, "click the by vessel option", test, test1);
				String retrival_Option = String.format(In_by_Select_Option, BL_Retrive_Option);
				waitForElement(driver, retrival_Option);
				click(driver, retrival_Option);
				Step_End(3, "click the by vessel option", test, test1);
				Step_Start(4, "enter the service in service field", test, test1);
				waitForElement(driver, invoice_Service_Text_Field);
				sendKeys(driver, invoice_Service_Text_Field, Service_Code);
				Step_End(4, "enter the service in service field", test, test1);
				Step_Start(5, "automatically service details has to be populated based on the given service", test,
						test1);

				Step_Start(6, "select the service ,vessel and voyage details for that bl", test, test1);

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

				waitForElement(driver, service_select_btn);
				click(driver, service_select_btn);
				Step_End(5, "automatically service details has to be populated based on the given service", test,
						test1);
				Step_End(6, "select the service ,vessel and voyage details for that bl", test, test1);
				Step_Start(7, "before click the customer field", test, test1);

				waitForElement(driver, customer_Search_Icon);
				click(driver, customer_Search_Icon);
				Step_End(7, "before click the customer field", test, test1);
				Step_Start(8, "Enter the Customer From Test Data and Load It", test, test1);

				globalValueSearchWindow(driver, Condition, Customer_Filter_Type, customer_Code, "", "", "", "");

				Step_End(8, "Enter the Customer From Test Data and Load It", test, test1);
				Step_Start(9, "Click on show BL Button", test, test1);

				waitForElement(driver, In_Show_BL_Button);
				click(driver, In_Show_BL_Button);
				Step_End(9, "Click on show BL Button", test, test1);

			} else if (BL_Retrive_Option.equalsIgnoreCase("By BL") || BL_Retrive_Option.equalsIgnoreCase("By Book")) {
				Extent_call(test, test1,
						"Miscellaneous Invoice/Slot Invoice. selected user Can go by BOOK NO or By BL NO or Customer Options,(Provide these option From Test data)");
				String retrival_Option = String.format(In_by_Select_Option, Invoice_Mode_Option);
				waitForElement(driver, retrival_Option);
				click(driver, retrival_Option);
				Step_Start(1, "Click on BL NO Search and Paste the BL in the search and then load the BL", test, test1);
				waitForElement(driver, In_bl_Search_Button);
				click(driver, In_bl_Search_Button);

				globalValueSearchWindow(driver, Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

				Step_End(1, "Click on BL NO Search and Paste the BL in the search and then load the BL", test, test1);
				Extent_call(test, test1, "If the Customer Details loaded in the Grid go and follow Common Steps");
				waitForElement(driver, invoice_Customer_Text_Field);
				String customer_Value = getAttribute(driver, invoice_Customer_Text_Field, "value");
				if (customer_Value.equals("")) {
					Extent_call(test, test1, "If the customer Details not loade");
					Step_Start(1, "Click on Customer Search Fields", test, test1);
					waitForElement(driver, In_customer_Search_Button);
					click(driver, In_customer_Search_Button);
					Step_End(1, "Click on Customer Search Fields", test, test1);
					Step_Start(2, "Enter the Customer via test Data and load it", test, test1);

					globalValueSearchWindow(driver, Condition, customer_Code, customer_Code_Input, "", "", "", "");

					Step_End(2, "Enter the Customer via test Data and load it", test, test1);
					Step_Start(3, "Click on SHOW BL button", test, test1);
					waitForElement(driver, In_Show_BL_Button);
					click(driver, In_Show_BL_Button);
					Step_Start(3, "Click on SHOW BL button", test, test1);

				}
			}

		}

		Extent_call(test, test1, "Common Steps : ");

		Step_Start(1, "Go to charges tab", test, test1);
		waitForElement(driver, invoice_Addtional_Charges_Tab);
		click(driver, invoice_Addtional_Charges_Tab);
		Step_End(1, "Go to charges tab", test, test1);
		List<String> charges_to_select = splitAndExpand(charges_to_add, "/");

		for (int i = 0; i < charges_to_select.size(); i++) {
			List<String> currency = splitAndExpand(currencies, "/");
			List<String> base_rate_data = splitAndExpand(base_rate_unit, "/");
			List<String> remarks_datas = splitAndExpand(remarks_data, "/");
			List<String> quantity_data = splitAndExpand(quantity, "/");
			List<String> rate = splitAndExpand(rates, "/");
			List<String> containers_Value = splitAndExpand(containers, "/");

			String charges_value = charges_to_select.get(i);
			String currency_data = currency.get(i);
			String base_rate = base_rate_data.get(i);
			String remarks = remarks_datas.get(i);
			String quantity_add = quantity_data.get(i);
			String rate_select = rate.get(i);
			amounts.add(rate_select);
			// 2
			Step_Start(2,
					"Enter the Charge Code Currency, Base Rate, Rate(Rate Can be a Positive /Negative), QTY and Container NO (Optional)",
					test, test1);
			waitForElement(driver, invoice_Charge_Search_Button);
			click(driver, invoice_Charge_Search_Button);

			twoColumnSearchWindow(driver, Charge_Code_Header, Condition, charges_value);

			// 3
			waitForElement(driver, invoice_Currency_Roe_Search_Button);
			click(driver, invoice_Currency_Roe_Search_Button);
			twoColumnSearchWindow(driver, Currency_Code_Header, Condition, currency_data);

			// 4
			waitForElement(driver, invoice_Base_Rate_Search_Button);
			click(driver, invoice_Base_Rate_Search_Button);
			twoColumnSearchWindow(driver, Base_Rate_Unit_Header, Condition, base_rate);

			// 5
			waitForElement(driver, invoice_Quantity_Text_Field);
			clear(driver, invoice_Quantity_Text_Field);
			sendKeys(driver, invoice_Quantity_Text_Field, quantity_add);
			// 6
			//

			waitForElement(driver, invoice_Rate_Text_Field);
			click(driver, invoice_Rate_Text_Field);
			waitForElement(driver, invoice_Rate_Text_Field);
			clear(driver, invoice_Rate_Text_Field);
			waitForElement(driver, invoice_Rate_Text_Field);
			click(driver, invoice_Rate_Text_Field);
			waitForElement(driver, invoice_Rate_Text_Field);
			sendKeysUsingRobot(rate_select);

			if (!containers_Value.get(i).equals("")) {
				List<String> container = splitAndExpand(containers_Value.get(i), ",");
				String container_add = container.get(i);
				waitForElement(driver, invoice_Container_Search_Button);
				click(driver, invoice_Container_Search_Button);
				twoColumnSearchWindow(driver, Container_Num_Header, Condition, container_add);
			}

			waitForElement(driver, invoice_Remarks_Text_Field);
			click(driver, invoice_Remarks_Text_Field);
			sendKeys(driver, invoice_Remarks_Text_Field, remarks);
			Step_End(2,
					"Enter the Charge Code Currency, Base Rate, Rate(Rate Can be a Positive /Negative), QTY and Container NO (Optional)",
					test, test1);

			Step_Start(3, "Click on Add Button", test, test1);
			waitForElement(driver, invoice_Addtinal_Charges_Add_Button);
			click(driver, invoice_Addtinal_Charges_Add_Button);
			Step_End(3, "Click on Add Button", test, test1);

		}

		Step_Start(4, "Click on Issue Button", test, test1);

		scrollTop(driver);
		waitForElement(driver, import_Invoice_Issued_Button);
		click1(driver, import_Invoice_Issued_Button);

		Step_End(4, "Click on Issue Button", test, test1);

		Step_Start(5, "Click on save Button", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click1(driver, SaveButton_ToolBar);

		Step_End(5, "Click on save Button", test, test1);

		Step_Start(6, "Msg 'Invoice saved' then Click on ok", test, test1);

		waitForPopup(driver, popup_Message, saved_pop);

		String import_saved_act = getText(driver, popup_Message);
		System.out.println(import_saved_act);

		if (saved_pop.equals(import_saved_act)) {
			Extent_pass(driver,
					"Matched || Expected Draft Popup : " + saved_pop + " || Actual Draft Popup : " + import_saved_act,
					test, test1);
			System.out.println(
					"Matched || Expected Draft Popup : " + saved_pop + " || Actual Draft Popup : " + import_saved_act);
		} else {
			System.out.println("Not Matched || Expected Draft Popup : " + saved_pop + " || Actual Draft Popup : "
					+ import_saved_act);
			Extent_fail(driver, "Not Matched || Expected Draft Popup : " + saved_pop + " || Actual Draft Popup : "
					+ import_saved_act, test, test1);
		}
		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);
		Step_End(6, "Msg 'Invoice saved' then Click on ok", test, test1);
		List<Map<String, String>> invoice_Table_Data = getTableData(driver, invoice_Table_Headers, invoice_Table_Rows);
		String inv_number = getFirstValueByHeader(invoice_Table_Data, "Inv Number");

		numbers.add(inv_number);
		String customer_code_value = getAttribute(driver, actual_customer_invoice_module, "value");

		System.out.println("customer code value is :" + customer_code_value);

		Extent_call(test, test1, "Then Follow All Steps again with Different BLs");

		// Receipt
		Step_Start(1, "open the receipt module", test, test1);
		moduleNavigate(driver, Receipt_Module);
		Step_End(1, "open the receipt module", test, test1);

		newButton(driver);

		waitForElement(driver, againstInvoice_Button);
		String actualStatus = getAttribute(driver, againstInvoice_Button, "class");

		if (actualStatus.contains(buttonStatus)) {
			System.out.println(
					"Pass || Expected result is : Receipt mode should automatically selected || Actual result is : Receipt mode automatically selected against invoice option");
			Extent_pass(driver,
					"Pass || Expected result is : Receipt mode should automatically selected || Actual result is : Receipt mode automatically selected against invoice option",
					test, test1);
		} else {
			System.out.println(
					"Fail || Expected result is : Receipt mode should automatically selected || Actual result is : Receipt mode not automatically selected against invoice option");
			Extent_fail(driver,
					"Fail || Expected result is : Receipt mode should automatically selected || Actual result is : Receipt mode not automatically selected against invoice option",
					test, test1);
		}

		waitForDisplay(driver, selectedInvoice_Button);
		click(driver, selectedInvoice_Button);

		waitForElement(driver, receipt_Customer_Name_SearchBtn);
		click(driver, receipt_Customer_Name_SearchBtn);

		globalValueSearchWindow(driver, Condition, globalSearchFilterOption_2, inv_number, "", "", "", "");

		waitForElement(driver, selectedInvoice_Show_Button);
		click(driver, selectedInvoice_Show_Button);

		waitForElement(driver, InvoiceAndReceipt_Tab);
		click(driver, InvoiceAndReceipt_Tab);

		waitForElement(driver, reciept_Table_Row);

		List<Map<String, String>> invoicesAndReceipt_Table = getTableData(driver, reciept_Table_Column,
				reciept_Table_Row);

		List<String> invoiceColumnHeaders = splitAndExpand(InvoiceColumns);

		String receipt_Table_data = TableDataForReport(driver, invoicesAndReceipt_Table, Receipt_Table_Name1,
				invoiceColumnHeaders);

		if (isDisplayed(driver, reciept_Table_Row)) {
			System.out.println(
					"Pass : Expected result is : Receipt data's should displayed in the grid|| Actual result is : Receipt data's are displayed in the grid");
			Extent_pass(driver,
					"Pass : Expected result is : Receipt data's should displayed in the grid|| Actual result is : Receipt data's are displayed in the grid",
					test, test1);

			Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + receipt_Table_data + "</pre>", test, test1);
		} else {
			System.out.println(
					"Fail : Expected result is : Receipt data's should displayed in the grid|| Actual result is : Receipt data's are not displayed in the grid");
			Extent_fail(driver,
					"Fail : Expected result is : Receipt data's should displayed in the grid|| Actual result is : Receipt data's are not displayed in the grid",
					test, test1);

		}

		waitForElement(driver, paymentDetails_Tab);
		click(driver, paymentDetails_Tab);

		waitForElement(driver, paymentMode_Dropdown);
		click(driver, paymentMode_Dropdown);
		String select_Mode = String.format(paymentMode, payment_Mode);
		waitForDisplay(driver, select_Mode);
		click(driver, select_Mode);

		Step_Start(3, "Input All The Entry from Test Data", test, test1);

		// currency
		if (!currencyCode.equals("")) {
			click(driver, currency_SearchButton);
			waitForElement(driver, currencyCode_Filter);
			sendKeys(driver, currencyCode_Filter, currencyCode);
			String filteredCurrencyCode = String.format(filtered_Value_IN, currencyCode);
			waitForElement(driver, filteredCurrencyCode);
			click(driver, filteredCurrencyCode);
			click(driver, panel_select_receipt);
		}

		if (!amount.equals("")) {
			waitForElement(driver, amount_Textfield);
			click(driver, amount_Textfield);
			waitForElement(driver, amount_Textfield);
			clearAndType(driver, amount_Textfield, amount);
			waitForElement(driver, amount_Textfield);
			click(driver, payerAddress_InputField);

		}

		// number data

		if (!number_data.equals("")) {
			waitForElement(driver, number_data_txtfld);
			click(driver, number_data_txtfld);
			waitForElement(driver, number_data_txtfld);
			clearAndType(driver, number_data_txtfld, number_data);

		}

		// deposit bank
		if (!deposit_bank.equals("")) {
			// deposit bank
			click(driver, deposit_Bank_Search_Icon);
			waitForElement(driver, deposit_Bank_Txtfield);

			twoColumnSearchWindow(driver, Deposit_Bank_Name_Header, Condition, deposit_bank);
		}

		// bank

		if (!bankname.equals("")) {
			waitForElement(driver, bank_Search_Icon);
			click(driver, bank_Search_Icon);

			twoColumnSearchWindow(driver, Bank_Name_Header, Condition, bankname);

		}

		// roe diff
		if (!roe_diff_data.equals("")) {

			waitForElement(driver, roe_diff_txtfld);
			sendKeys(driver, roe_diff_txtfld, roe_diff_data);
		}

		// roe cny
		if (!roe_cny_data.equals("")) {

			waitForElement(driver, roe_charges_in_cny);
			sendKeys(driver, roe_charges_in_cny, roe_cny_data);
		}

		Step_End(3, "Input All The Entry from Test Data", test, test1);

		waitForElement(driver, paymentDetails_Add_Button);
		click(driver, paymentDetails_Add_Button);

		waitForElement(driver, InvoiceAndReceipt_Tab);
		click(driver, InvoiceAndReceipt_Tab);

		waitForElement(driver, invoicesAndReceipts_SelectAll_Checkbox);
		checkBox(driver, invoicesAndReceipts_SelectAll_Checkbox, "Yes");

		waitForElement(driver, allocate_Button);
		click(driver, allocate_Button);

		scrollTop(driver);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForDisplay(driver, popup_Message_Yes_Button);
		if (isdisplayed(driver, popup_Message_Yes_Button)) {
			click(driver, popup_Message_Yes_Button);
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);
		}

		waitForDisplay(driver, popup_Message);

		if (isdisplayed(driver, popup_Message)) {
			String actualSavedPopup = getText(driver, popup_Message);
			if (actualSavedPopup.equals(receiptSavedPopup)) {
				System.out.println(
						"Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : " + actualSavedPopup);
				Extent_pass(driver,
						"Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : " + actualSavedPopup,
						test, test1);
				click(driver, popup_Message_Ok_Button);
			} else {
				System.out.println("Not Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : "
						+ actualSavedPopup);
				Extent_fail(driver, "Not Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : "
						+ actualSavedPopup, test, test1);
			}
		}

		String retrieved_Receipt_Number = getAttribute(driver, receipt_Num_Txtfield, "value");
		Extent_cal(test, test1, retrieved_Receipt_Number);
		String amount_In_Receipt = getText(driver, total_Amount_In_Receipt);
		String roe_Amount_In_Receipt = getAttribute(driver, receipt_Roe_TF, "value");

		System.out.println("the retrieved receipt number is : " + retrieved_Receipt_Number);
		System.out.println("amount created in receipt is :" + amount_In_Receipt);
		System.out.println("Roe amount present in receipt is :" + roe_Amount_In_Receipt);

		//

		// navigate to agency master module

		moduleNavigate(driver, Agency_Master_Module);
		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);

		globalValueSearchWindow(driver, Condition, Agency_Master_Filter_type, AgencyUser, "", "", "", "");

		waitForElement(driver, CurrencyCode_AgencyMaster);
		String Agency_ROE_ValueExp = getAttribute(driver, CurrencyCode_AgencyMaster, "value");

		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);

		// navigating to collection report in detail

		Step_Start(2, "Open Collection Report in Details module", test, test1);

		moduleNavigate(driver, Collection_Report_Module);

		Step_End(2, "Open Collection Report in Details module", test, test1);

		newButton(driver);

		waitForElement(driver, collection_Report_From_Date);
		if (date_Picker.equalsIgnoreCase("Yes")) {
			selectDatePicker(driver, collection_Report_From_Date, From_date);
		} else {
			waitForElement(driver, collection_Report_From_Date);
			clearAndType(driver, collection_Report_From_Date, From_date);
		}

		waitForElement(driver, collection_Report_To_Date);
		if (date_Picker.equalsIgnoreCase("Yes")) {
			selectDatePicker(driver, collection_Report_To_Date, To_date);
		} else {
			waitForElement(driver, collection_Report_To_Date);
			clearAndType(driver, collection_Report_To_Date, To_date);
		}

		if (!Report_By_Select_Input.equals("")) {
			waitForElement(driver, collection_Report_By_Dropdown);
			click(driver, collection_Report_By_Dropdown);
			String Report_By_Select = String.format(Import_Invoice_Locators.collection_Report_By_Select,
					Report_By_Select_Input);
			waitForElement(driver, Report_By_Select);
			click(driver, Report_By_Select);
		}

		if (Report_By_Select_Input.equalsIgnoreCase("Charges")) {

			if (!Report_Charge_Type_Select.equals("")) {
				waitForElement(driver, collection_Report_Charge_Type_Dropdown);
				click(driver, collection_Report_Charge_Type_Dropdown);
				String Report_Charge_Select = String.format(Import_Invoice_Locators.collection_Report_Charge_Select,
						Report_Charge_Type_Select);
				waitForElement(driver, Report_Charge_Select);
				click(driver, Report_Charge_Select);
			}

			if (!scope_Select.equals("")) {
				waitForElement(driver, collection_Report_Scope_Dropdown);
				click(driver, collection_Report_Scope_Dropdown);
				String Report_Charge_Category_Select = String
						.format(Import_Invoice_Locators.collection_Report_Scope_Select, scope_Select);
				waitForElement(driver, Report_Charge_Category_Select);
				click(driver, Report_Charge_Category_Select);
			}

			if (!scope_Input.equals("")) {
				waitForElement(driver, collection_Report_Scope_Plus_Button);
				click(driver, collection_Report_Scope_Plus_Button);

				twoColumnSearchWindow(driver, Region_Code_Header, condition_Filter, scope_Input);
			}

			if (!Report_Charge_Category_Type_Select.equals("")) {
				waitForElement(driver, collection_Report_Charge_Category_Dropdown);
				click(driver, collection_Report_Charge_Category_Dropdown);
				String Report_Charge_Category_Select = String.format(
						Import_Invoice_Locators.collection_Report_Charge_Category_Select,
						Report_Charge_Category_Type_Select);
				waitForElement(driver, Report_Charge_Category_Select);
				click(driver, Report_Charge_Category_Select);
			}

			checkBox(driver, Exclude_Advance_Receipt_CheckBox, exclude_Adv_Receipt_CheckBox);

		}

		Step_Start(4, "Click on Show Button", test, test1);

		waitForElement(driver, collection_Report_Show_Button);
		click(driver, collection_Report_Show_Button);

		Step_End(4, "Click on Show Button", test, test1);

		Step_Start(5, "Filter the same BL Number/Receipt number Wise", test, test1);

		List<String> FilterHeadersName = splitAndExpand(collection_report_headers);

		waitForElement(driver, AG_Grid_Column);
		click(driver, AG_Grid_Column);
		waitForElement(driver, Column_Search_Input);
		click(driver, SelectAll_Column_CheckBox);

		for (String FilterHeader : FilterHeadersName) {
			waitForElement(driver, Column_Search_Input);
			clear(driver, Column_Search_Input);
			sendKeys(driver, Column_Search_Input, FilterHeader);

			String checkbox = String.format(Select_Column_tableHead, FilterHeader);
			waitForElement(driver, checkbox);
			jsClick(driver, checkbox);
		}

		Step_End(5, "Filter the same BL Number/Receipt number Wise", test, test1);

		Step_Start(6, "And verify that below Values", test, test1);
		waitForElement(driver, AG_Grid_Column);
		click(driver, AG_Grid_Column);

		waitForElement(driver, MoreOption_Grid);
		click(driver, MoreOption_Grid);

		waitForElement(driver, FilterOption_Menu);
		click(driver, FilterOption_Menu);

		waitForElement(driver, bl_Number_Filter_Collection_report);
		sendKeys(driver, bl_Number_Filter_Collection_report, BL_Number_input);

		List<Map<String, String>> collection_report_table = extractTableDataByColumnWithoutScroll(driver,
				collection_module_table);

		String receipt_currency = getFirstValueByHeader(collection_report_table, "Receipt Currency");
		String receipt_amount_in_table = getValueByFirstColumnAndHeader(collection_report_table, "BL Number",
				BL_Number_input, "Receipt Amount");
		String receipt_amount_home_in_table = getValueByFirstColumnAndHeader(collection_report_table, "BL Number",
				BL_Number_input, "Receipt Amount In Home");

		double receipt_amount_in_table_double = getNumberValue(receipt_amount_in_table);// Double.parseDouble(receipt_amount_in_table);
		double receipt_amount_home_in_table_double = getNumberValue(receipt_amount_home_in_table);// Double.parseDouble(receipt_amount_home_in_table);

		// receipt amount in home

		if (receipt_currency.equals(Agency_ROE_ValueExp)) {

			System.out.println("Matched || currency in collection report " + receipt_currency
					+ "|| currency in agency master" + Agency_ROE_ValueExp);
			Extent_pass(driver, "Matched || currency in collection report " + receipt_currency
					+ "|| currency in agency master" + Agency_ROE_ValueExp, test, test1);
			if (receipt_amount_in_table_double == receipt_amount_home_in_table_double) {

				System.out.println("Matched || Both receipt amount and receipt amount home are equal");
				Extent_pass(driver, "Matched || Both receipt amount and receipt amount home are equal", test, test1);
			}

		} else {

			System.out.println("Not Matched || currency in collection report " + receipt_currency
					+ "|| currency in agency master" + Agency_ROE_ValueExp);
			Extent_fail(driver, "Not Matched || currency in collection report " + receipt_currency
					+ "|| currency in agency master" + Agency_ROE_ValueExp, test, test1);

		}

		Step_End(6, "And verify that below Values", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}

}
