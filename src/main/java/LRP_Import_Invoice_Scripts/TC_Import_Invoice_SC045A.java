package LRP_Import_Invoice_Scripts;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import commonMethods.Keywords;



public class TC_Import_Invoice_SC045A extends Keywords {
	public void Import_Invoice_SC045A(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Import_Invoice_SC045A";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String Receipt_Module = Excel_data.get("Receipt_Module");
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
		String cheque_Number = Excel_data.get("cheque_Number");
		String payment_Mode = Excel_data.get("PaymentMode");
		String currencyCode = Excel_data.get("CurrencyCode");
		String amount = Excel_data.get("Amount");
		String Customer_Search_Filter_Type = Excel_data.get("Customer_Search_Filter_Type");
		String Invoice_Module = Excel_data.get("Invoice_Module");
		String Invoice_Mode_Option = Excel_data.get("Invoice_Mode_Option");
		String Reciept_Mode = Excel_data.get("Reciept_Mode");
		String payAt_Value = Excel_data.get("payAt_Value");
		String receiptSavedPopup = Excel_data.get("receiptSavedPopup");
		String Reciept_By = Excel_data.get("Reciept_By");
		String customer_Statement_Report_Module = Excel_data.get("customer_Statement_Report_Module");
		String Invoice_type_Input_Select = Excel_data.get("Invoice_type_Input_Select");
		String charge_type_Input_Select = Excel_data.get("charge_type_Input_Select");
		String scope_type_Input_Select = Excel_data.get("scope_type_Input_Select");
		String condition_Filter = Excel_data.get("condition_Filter");
		String Code_Input = Excel_data.get("Code_Input");
		String radio_Button_By_Input = Excel_data.get("radio_Button_By_Input");
		String customer_group_Input = Excel_data.get("customer_group_Input");
		String BL_Condition = Excel_data.get("BL_Condition");
		String customer_Search_Filter = Excel_data.get("customer_Search_Filter");
		String Service_Code_Input = Excel_data.get("Service_Code_Input");
		String Vessel_Code_Input = Excel_data.get("Vessel_Code_Input");
		String Voyage_Code_Input = Excel_data.get("Voyage_Code_Input");
		String port_Code_Input = Excel_data.get("port_Code_Input");
		String customer_name_Search_Filter = Excel_data.get("customer_name_Search_Filter");
		String customer_name_Input = Excel_data.get("customer_name_Input");
		String BL_Search_Filter = Excel_data.get("BL_Search_Filter");
		String From_date = Excel_data.get("From_date");
		String date_Picker = Excel_data.get("date_Picker");
		String To_date = Excel_data.get("To_date");
		String Input_Select_Radio_Button = Excel_data.get("Input_Select_Radio_Button");
		String checkBox_Aging_Bucket = Excel_data.get("checkBox_Aging_Bucket");
		String checkBox_Summary = Excel_data.get("checkBox_Summary");
		String no_Record_Popup = Excel_data.get("no_Record_Popup");

		String ServiceHeader = Excel_data.get("ServiceHeader");
		String VesselHeader = Excel_data.get("VesselHeader");
		String Voyage_Header = Excel_data.get("Voyage_Header");
		String PortHeader = Excel_data.get("PortHeader");
		String Region_Code_Header = Excel_data.get("Region_Code_Header");

		String Charge_Code_Header = Excel_data.get("Charge_Code_Header");
		String Currency_Code_Header = Excel_data.get("Currency_Code_Header");
		String Base_Rate_Unit_Header = Excel_data.get("Base_Rate_Unit_Header");
		String Container_Num_Header = Excel_data.get("Container_Num_Header");

		String Bank_Name_Header = Excel_data.get("Bank_Name_Header");
		String Currency_Value_Code_Header = Excel_data.get("Currency_Value_Code_Header");

		String Table_Headers = Excel_data.get("Table_Headers");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		LRP_Login(driver, Username, Password);
		verifyMainMenu(driver);

		SwitchProfile(driver, AgencyUser);
		Extent_call(test, test1, "Open Invoice Module");
		moduleNavigate(driver, Invoice_Module);

		Step_Start(1,
				"Select Agency Corrector Invoice/Cross/Manifest Corrector Invoice/Miscellaneous Invoice/Slot Invoice",
				test, test1);
		waitForElement(driver, invoice_Mode);
		click(driver, invoice_Mode);
		String invoice_Option = String.format(DropDown_Select, Invoice_Mode_Option);
		waitForElement(driver, invoice_Option);
		click(driver, invoice_Option);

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

			globalValueSearchWindow(driver, BL_Condition, customer_Code, customer_Code_Input, "", "", "", "");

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

				globalValueSearchWindow(driver, BL_Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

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

				waitForElement(driver, In_customer_Search_Button);
				click(driver, In_customer_Search_Button);
				Step_End(7, "before click the customer field", test, test1);
				Step_Start(8, "Enter the Customer From Test Data and Load It", test, test1);

				globalValueSearchWindow(driver, BL_Condition, Customer_Filter_Type, customer_Code_Input, "", "", "",
						"");

				Step_End(8, "Enter the Customer From Test Data and Load It", test, test1);
				Step_Start(9, "Click on show BL Button", test, test1);

				waitForElement(driver, In_Show_BL_Button);
				click(driver, In_Show_BL_Button);
				Step_End(9, "Click on show BL Button", test, test1);

			} else if (BL_Retrive_Option.equalsIgnoreCase("By BL") || BL_Retrive_Option.equalsIgnoreCase("By Book")) {
				Extent_call(test, test1,
						"Miscellaneous Invoice/Slot Invoice. selected user Can go by BOOK NO or By BL NO or Customer Options,(Provide these option From Test data)");
				String retrival_Option = String.format(In_by_Select_Option, BL_Retrive_Option);
				waitForElement(driver, retrival_Option);
				click(driver, retrival_Option);
				Step_Start(1, "Click on BL NO Search and Paste the BL in the search and then load the BL", test, test1);
				waitForElement(driver, In_bl_Search_Button);
				click(driver, In_bl_Search_Button);

				globalValueSearchWindow(driver, BL_Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

				Step_End(1, "Click on BL NO Search and Paste the BL in the search and then load the BL", test, test1);
				Extent_call(test, test1, "If the Customer Details loaded in the Grid go and follow Common Steps");
				waitForElement(driver, Actual_Cust_All);
				String customer_Value = getAttribute(driver, Actual_Cust_All, "value");
				if (customer_Value.equals("")) {
					Extent_call(test, test1, "If the customer Details not loade");
					Step_Start(1, "Click on Customer Search Fields", test, test1);
					waitForElement(driver, In_customer_Search_Button);
					click(driver, In_customer_Search_Button);
					Step_End(1, "Click on Customer Search Fields", test, test1);
					Step_Start(2, "Enter the Customer via test Data and load it", test, test1);

					globalValueSearchWindow(driver, BL_Condition, customer_Code, customer_Code_Input, "", "", "", "");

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
			List<String> currency = splitAndExpand(currencies, ",");
			List<String> base_rate_data = splitAndExpand(base_rate_unit, ",");
			List<String> remarks_datas = splitAndExpand(remarks_data, ",");
			List<String> quantity_data = splitAndExpand(quantity, ",");
			List<String> rate = splitAndExpand(rates, ",");
			List<String> container = splitAndExpand(containers, ",");
			String container_add = container.get(i);

			String charges_value = charges_to_select.get(i);
			String currency_data = currency.get(i);
			String base_rate = base_rate_data.get(i);
			String remarks = remarks_datas.get(i);
			String quantity_add = quantity_data.get(i);
			String rate_select = rate.get(i);
			// 2
			Step_Start(2,
					"Enter the Charge Code Currency, Base Rate, Rate(Rate Can be a Positive /Negative), QTY and Container NO (Optional)",
					test, test1);
			waitForElement(driver, invoice_Charge_Search_Button);
			click(driver, invoice_Charge_Search_Button);

			twoColumnSearchWindow(driver, Charge_Code_Header, condition_Filter, charges_value);

			// 3
			waitForElement(driver, invoice_Currency_Roe_Search_Button);
			click(driver, invoice_Currency_Roe_Search_Button);
			twoColumnSearchWindow(driver, Currency_Code_Header, condition_Filter, currency_data);

			// 4
			waitForElement(driver, invoice_Base_Rate_Search_Button);
			click(driver, invoice_Base_Rate_Search_Button);
			twoColumnSearchWindow(driver, Base_Rate_Unit_Header, condition_Filter, base_rate);

			// 5
			waitForElement(driver, invoice_Quantity_Text_Field);
			clear(driver, invoice_Quantity_Text_Field);
			sendKeys(driver, invoice_Quantity_Text_Field, quantity_add);
			// 6
			waitForElement(driver, invoice_Rate_Text_Field);
			click(driver, invoice_Rate_Text_Field);

			waitForElement(driver, invoice_Rate_Text_Field);
			clearAndType(driver, invoice_Rate_Text_Field, rate_select);
			click(driver, invoice_Rate_Text_Field);
			if (!container_add.equals("")) {
				waitForElement(driver, invoice_Container_Search_Button);
				click(driver, invoice_Container_Search_Button);
				twoColumnSearchWindow(driver, Container_Num_Header, condition_Filter, container_add);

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

		waitForElement(driver, invoice_Table_Headers);
		List<Map<String, String>> invoice_Table_Data = getTableData(driver, invoice_Table_Headers, invoice_Table_Rows);
		String inv_number = getFirstValueByHeader(invoice_Table_Data, "Inv Number");
		String inv_Amount = getFirstValueByHeader(invoice_Table_Data, "Amount");
		String inv_Date = getFirstValueByHeader(invoice_Table_Data, "Inv Date");

		moduleNavigate(driver, Receipt_Module);

		// Receipt
		Extent_cal(test, test1, Receipt_Module);

		Step_End(2, "open the receipt module", test, test1);
		Step_Start(3, "click the new button", test, test1);
		newButton(driver);
		Step_End(3, "click the new button", test, test1);

		Step_Start(4, "select the advance receipt module", test, test1);
		waitForElement(driver, againstInvoice_Button);
		String actualStatus = getAttribute(driver, againstInvoice_Button, "class");
		if (actualStatus.contains(buttonStatus)) {
			System.out.println(
					"Pass || Expected result is : Receipt mode should automatically selected agains invoice option || Actual : Receipt mode is automatically selected against invoice option");
			Extent_pass(driver,
					"Pass || Expected result is : Receipt mode should automatically selected agains invoice option || Actual : Receipt mode is automatically selected against invoice optionn",
					test, test1);
		} else {
			String mode_Of_Receipt = String.format(receipt_Mode_Button, Reciept_Mode);
			waitForElement(driver, mode_Of_Receipt);
			click(driver, mode_Of_Receipt);
		}
		String Reciept_By_Mode = String.format(receipt_Mode_Button, Reciept_By);
		waitForElement(driver, Reciept_By_Mode);
		click(driver, Reciept_By_Mode);
		Step_End(4, "select the advance receipt module", test, test1);
		Step_Start(5, "select the  customer in customer name field-------customername or code given in excel", test,
				test1);

		waitForElement(driver, receipt_Customer_Name_SearchBtn);
		click(driver, receipt_Customer_Name_SearchBtn);

		globalValueSearchWindow(driver, BL_Condition, Customer_Search_Filter_Type, inv_number, "", "", "", "");

		Step_End(5, "select the  customer in customer name field-------customername or code given in excel", test,
				test1);
		Step_Start(6,
				"once selected the customer ,customer name , address,payercode  and payername  has to be shown. from customer  master",
				test, test1);
		waitForElement(driver, receipt_Show_Button);
		click(driver, receipt_Show_Button);
		waitForElement(driver, payer_InputField);
		waitForElement(driver, payerName_InputField);
		String actualPayer = getAttribute(driver, payer_InputField, "value");
		String actualPayerName = getAttribute(driver, payerName_InputField, "value");

		Step_Start(7, "go to the payment details", test, test1);
		waitForElement(driver, paymentDetails_Tab);
		click(driver, paymentDetails_Tab);

		Step_End(7, "go to the payment details", test, test1);
		Step_Start(8, "select the cheque mode in mode dropdownfield", test, test1);
		waitForElement(driver, paymentMode_Dropdown);
		click(driver, paymentMode_Dropdown);
		String select_Mode = String.format(paymentMode, payment_Mode);
		waitForDisplay(driver, select_Mode);
		click(driver, select_Mode);

		Step_End(8, "select the cheque mode in mode dropdownfield", test, test1);

		Step_Start(9, "enter the number in number field", test, test1);
		waitForElement(driver, number_Txtfield);
		sendKeys(driver, number_Txtfield, cheque_Number);
		Step_End(9, "enter the number in number field", test, test1);
		Step_Start(10, "select the payable at", test, test1);
		if (!payAt_Value.equals("")) {
			waitForElement(driver, payAt_Field);
			click(driver, payAt_Field);
			String select_payAt = String.format(payAt_Option, payAt_Value);
			waitForDisplay(driver, select_payAt);
			click(driver, select_payAt);
		}
		Step_End(10, "select the payable at", test, test1);
		Step_Start(11, "select the bank name in bank name search field", test, test1);

		waitForElement(driver, bank_Search_Icon);
		click(driver, bank_Search_Icon);
		twoColumnSearchWindow(driver, Bank_Name_Header, condition_Filter, bankname);

		Step_End(11, "select the bank name in bank name search field", test, test1);

		Step_Start(13, "select the currency", test, test1);

		waitForElement(driver, currency_SearchButton);
		click(driver, currency_SearchButton);
		twoColumnSearchWindow(driver, Currency_Value_Code_Header, condition_Filter, currencyCode);

		Step_End(13, "select the currency", test, test1);
		Step_Start(14, "once select the currency roe field roe has automatically fetched", test, test1);

		waitForElement(driver, roe_Textfield);
		String actual_ROE = getAttribute(driver, roe_Textfield, "value");
		if (!actual_ROE.equals("")) {
			System.out.println(
					"Expected : Selected ROE Value should be displayed || Actual : Selected ROE Value was displayed || The selected ROE Was "
							+ actual_ROE);
			Extent_pass(driver,
					"Expected : Selected ROE Value should be displayed || Actual : Selected ROE Value was displayed || The selected ROE Was "
							+ actual_ROE,
					test, test1);
		} else {
			System.out.println(
					"Expected : Selected ROE Value should be displayed || Actual : Selected ROE Value was not displayed|| The selected ROE Was "
							+ actual_ROE);
			Extent_fail(driver,
					"Expected : Selected ROE Value should be displayed || Actual : Selected ROE Value was not displayed || The selected ROE Was "
							+ actual_ROE,
					test, test1);
		}

		Step_End(14, "once select the currency roe field roe has automatically fetched", test, test1);
		Step_Start(15, "amount field value has shown , automatically amount fected based on amount * roe", test, test1);

		// Amount * ROE

		String act_Amount = getAttribute(driver, amountAED_Textfield, "value");
		String actual_Amount = act_Amount.replace(",", "");
		String actualAmount = getAttribute(driver, amount_Textfield, "value");
		String actualROE = getAttribute(driver, roe_Textfield, "value");

		double actAmount = getNumberValue(actualAmount);
		double actROE = getNumberValue(actualROE);
		System.out.println("actAmount : " + actAmount);
		System.out.println("actROE : " + actROE);

		double exp_Amount = actAmount * actROE;

		System.out.println("exp_Amount : " + exp_Amount);

		BigDecimal bigDecimal = new BigDecimal(exp_Amount).setScale(2, RoundingMode.HALF_UP);
		String expected_Amount = bigDecimal.toString();
		System.out.println(expected_Amount);

		if (actual_Amount.equals(expected_Amount)) {
			System.out.println("Matched || Automatically amount fected based on amount * roe || Expected Amount : "
					+ expected_Amount + " || Actual Amount : " + actual_Amount);
			Extent_pass(driver, "Matched || Automatically amount fected based on amount * roe || Expected Amount : "
					+ expected_Amount + " || Actual Amount : " + actual_Amount, test, test1);
		} else {
			System.out.println(
					"Not Matched || Automatically amount not fected based on amount * roe || Expected Amount : "
							+ expected_Amount + " || Actual Amount : " + actual_Amount);
			Extent_fail(driver,
					"Not Matched || Automatically amount not fected based on amount * roe || Expected Amount : "
							+ expected_Amount + " || Actual Amount : " + actual_Amount,
					test, test1);
		}

		Step_End(15, "amount field value has shown , automatically amount fected based on amount * roe", test, test1);
		Step_Start(12, "enter the amount", test, test1);
		waitForElement(driver, amount_Textfield);
		click(driver, amount_Textfield);
		waitForElement(driver, amount_Textfield);
		clearAndType(driver, amount_Textfield, amount);
		waitForElement(driver, amount_Textfield);
		click(driver, amount_Textfield);

		Step_End(12, "enter the amount", test, test1);
		Step_Start(16, "click the add button ", test, test1);

		waitForElement(driver, paymentDetails_Add_Button);
		click(driver, paymentDetails_Add_Button);

		Step_End(16, "click the add button ", test, test1);
		Step_Start(17, "once added the payment,below grid value has shown.", test, test1);

		waitForElement(driver, invoiceAndReceipt_Tab);
		click(driver, invoiceAndReceipt_Tab);
		Step_End(14, "go to the invoice and receipts column", test, test1);
		Step_Start(15, "click the select all button", test, test1);
		waitForElement(driver, invoice_and_Payment_Select_all_Checkbox);
		Step_End(15, "click the select all button", test, test1);

		Step_Start(16, "select the allocate button ", test, test1);
		waitForElement(driver, allocate_Btn);
		click(driver, allocate_Btn);
		Step_End(17, "once added the payment,below grid value has shown.", test, test1);
		Step_Start(18, "click the save button in tool bar", test, test1);
		scrollTop(driver);

		waitForElement(driver, SaveButton_ToolBar);
		jsClick(driver, SaveButton_ToolBar);

		Step_End(18, "click the save button in tool bar", test, test1);

		Step_Start(19, "system has validate --Receipt saved\r\n Ok", test, test1);

		waitForDisplay(driver, reciept_Popup_Yes);
		if (isdisplayed(driver, reciept_Popup_Yes)) {
			click(driver, reciept_Popup_Yes);
		}

		waitForPopup(driver, popup_Message, receiptSavedPopup);

		String actualSavedPopup = getText(driver, popup_Message);

		if (actualSavedPopup.equals(receiptSavedPopup)) {
			System.out.println(
					"Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : " + actualSavedPopup);
			Extent_pass(driver,
					"Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : " + actualSavedPopup, test,
					test1);
			click(driver, reciept_Popup_Ok);
		} else {
			System.out.println(
					"Not Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : " + actualSavedPopup);
			Extent_fail(driver,
					"Not Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : " + actualSavedPopup,
					test, test1);
		}
		waitForElement(driver, receipt_Num_field);
		String Generated_Receipt_No = getAttribute(driver, receipt_Num_field, "value");
		System.out.println("New receipt number generated :" + Generated_Receipt_No);
//			
		moduleNavigate(driver, customer_Statement_Report_Module);

		newButton(driver);

		if (!Invoice_type_Input_Select.equals("")) {
			waitForElement(driver, customer_Statement_Invoice_Type_Dropdown);
			click(driver, customer_Statement_Invoice_Type_Dropdown);
			String Invoice_Type_Select = String.format(DropDown_Select, Invoice_type_Input_Select);
			waitForElement(driver, Invoice_Type_Select);
			click(driver, Invoice_Type_Select);
		}

		if (!charge_type_Input_Select.equals("")) {
			waitForElement(driver, customer_statement_Charge_Type_Dropdown);
			click(driver, customer_statement_Charge_Type_Dropdown);
			String charge_Type_Select = String.format(DropDown_Select, charge_type_Input_Select);
			waitForElement(driver, charge_Type_Select);
			click(driver, charge_Type_Select);
		}

		if (!scope_type_Input_Select.equals("")) {
			waitForElement(driver, customer_statement_Scope_Select);
			click(driver, customer_statement_Scope_Select);
			String scope_Type_Select = String.format(DropDown_Select, scope_type_Input_Select);
			waitForElement(driver, scope_Type_Select);
			click(driver, scope_Type_Select);
		}

		if (radio_Button_By_Input.equalsIgnoreCase("By Group")) {
			String by_Group_click = String.format(customer_Statement_Radio_Button, radio_Button_By_Input);
			waitForElement(driver, by_Group_click);
			click(driver, by_Group_click);

			waitForElement(driver, customer_Group_Name_Search_Button);
			click(driver, customer_Group_Name_Search_Button);

			globalValueSearchWindow(driver, BL_Condition, customer_Search_Filter, customer_group_Input, "", "", "", "");

			waitForElement(driver, customer_Group_Plus_button);
			click(driver, customer_Group_Plus_button);
		}

		if (radio_Button_By_Input.equalsIgnoreCase("By Customer")) {
			String by_Customer_click = String.format(customer_Statement_Radio_Button, radio_Button_By_Input);
			waitForElement(driver, by_Customer_click);
			click(driver, by_Customer_click);

			globalValueSearchWindow(driver, BL_Condition, customer_name_Search_Filter, customer_name_Input, "", "", "",
					"");

			waitForElement(driver, customer_Group_Plus_button);
			click(driver, customer_Group_Plus_button);

		}

		if (radio_Button_By_Input.equalsIgnoreCase("By Service")) {
			String by_Customer_click = String.format(customer_Statement_Radio_Button, radio_Button_By_Input);
			waitForElement(driver, by_Customer_click);
			click(driver, by_Customer_click);

			if (!Service_Code_Input.equals("")) {
				waitForElement(driver, Service_Search_Button);
				click(driver, Service_Search_Button);

				twoColumnSearchWindow(driver, ServiceHeader, condition_Filter, Service_Code_Input);
			}

			if (!Vessel_Code_Input.equals("")) {
				waitForElement(driver, Vessel_Search_Button);
				click(driver, Vessel_Search_Button);

				twoColumnSearchWindow(driver, VesselHeader, condition_Filter, Vessel_Code_Input);
			}

			if (!Voyage_Code_Input.equals("")) {
				waitForElement(driver, Voyage_Search_Button);
				click(driver, Voyage_Search_Button);

				twoColumnSearchWindow(driver, Voyage_Header, condition_Filter, Voyage_Code_Input);
			}

			if (!port_Code_Input.equals("")) {
				waitForElement(driver, port_Search_Button);
				click(driver, port_Search_Button);

				twoColumnSearchWindow(driver, PortHeader, condition_Filter, port_Code_Input);

			}
		}

		if (radio_Button_By_Input.equalsIgnoreCase("By BL")) {
			String by_Customer_click = String.format(customer_Statement_Radio_Button, radio_Button_By_Input);
			waitForElement(driver, by_Customer_click);
			click(driver, by_Customer_click);
			waitForElement(driver, BL_Plus_Button);
			click(driver, BL_Plus_Button);

			globalValueSearchWindow(driver, BL_Condition, BL_Search_Filter, BL_Number_input, "", "", "", "");

		}

		if (radio_Button_By_Input.equalsIgnoreCase("By Date")) {
			String by_Customer_click = String.format(customer_Statement_Radio_Button, radio_Button_By_Input);
			waitForElement(driver, by_Customer_click);
			click(driver, by_Customer_click);
		}

		if (!Code_Input.equals("")) {
			waitForElement(driver, customer_Statement_Report_Scope_Plus_Button);
			click(driver, customer_Statement_Report_Scope_Plus_Button);

			twoColumnSearchWindow(driver, Region_Code_Header, condition_Filter, Code_Input);

		}

		if (!From_date.equals("")) {
			waitForElement(driver, customer_Statement_From_Date);
			if (date_Picker.equalsIgnoreCase("Yes")) {
				selectDatePicker(driver, customer_Statement_From_Date, From_date);
			} else {
				waitForElement(driver, customer_Statement_From_Date);
				clearAndType(driver, customer_Statement_From_Date, From_date);
			}
		}

		if (!To_date.equals("")) {
			waitForElement(driver, customer_Statement_To_Date);
			if (date_Picker.equalsIgnoreCase("Yes")) {
				selectDatePicker(driver, customer_Statement_To_Date, To_date);
			} else {
				waitForElement(driver, customer_Statement_To_Date);
				clearAndType(driver, customer_Statement_To_Date, To_date);
			}
		}

		String input_Radio_Btn = String.format(input_Selection_Radio_Button, Input_Select_Radio_Button);
		waitForElement(driver, input_Radio_Btn);
		click(driver, input_Radio_Btn);

		checkBox(driver, Aging_Bucket_CheckBox, checkBox_Aging_Bucket);
		checkBox(driver, summary_CheckBox, checkBox_Summary);

		waitForElement(driver, customer_Statement_show_Button);
		click(driver, customer_Statement_show_Button);
		waitForDisplay(driver, popup);
		if (isdisplayed(driver, popup)) {
			String act_Popup = getText(driver, popup);
			if (no_Record_Popup.equals(act_Popup)) {
				System.out.println("Expected result : No popup message should display || Actual result is : "
						+ act_Popup + " Pop-up is Displayed. The Inputs Are Not Valid. Kindly provide valid inputs.");
				Extent_FailNew(driver,
						"Expected result : No popup message should display || Actual result is : " + act_Popup
								+ " Pop-up is Displayed. The Inputs Are Not Valid. Kindly provide valid inputs.",
						test, test1);
			}
		} else {
			List<String> Headers = splitAndExpand(Table_Headers);

			waitForElement(driver, customer_statement_Table);

			waitForElement(driver, AG_Grid_Column);
			click(driver, AG_Grid_Column);
			waitForElement(driver, Column_Search_Input);
			click(driver, SelectAll_Column_CheckBox);

			for (String FilterHeader : Headers) {
				waitForElement(driver, Column_Search_Input);
				clear(driver, Column_Search_Input);
				waitForElement(driver, Column_Search_Input);
				sendKeys(driver, Column_Search_Input, FilterHeader);

				String checkbox = String.format(Select_Column_tableHead, FilterHeader);
				waitForElement(driver, checkbox);
				jsClick(driver, checkbox);
			}

			waitForElement(driver, AG_Grid_Column);
			click(driver, AG_Grid_Column);

			waitForElement(driver, MoreOption_Grid);
			click(driver, MoreOption_Grid);
			waitForElement(driver, condition_filter_customer_statement);
			click(driver, condition_filter_customer_statement);

			waitForElement(driver, invoice_num_TF);
			sendKeys(driver, invoice_num_TF, inv_number);
			waitForElement(driver, customer_statement_Table);
			List<Map<String, String>> customer_statement_TableData = extractTableDataByColumnWithoutScroll(driver,
					customer_statement_Table);

			System.out.println("customer_statement_TableData : " + customer_statement_TableData);
			String cust_code = getFirstValueByHeader(customer_statement_TableData, "Customer Code");
			String cust_Name = getFirstValueByHeader(customer_statement_TableData, "Customer Name");
			String invoice_Num = getFirstValueByHeader(customer_statement_TableData, "Invoice No");
			String invoice_date = getFirstValueByHeader(customer_statement_TableData, "Invoice Date");
			String invoice_Amount = getText(driver, Invoice_Amount_column_CSR);
			String receipt_No = getText(driver, Receipt_Number_Column_CSR);
			if (actualPayer.equals(cust_code)) {
				System.out.println("Matched || The Excpected Customer Code is : " + actualPayer
						+ " || The Actual Customer Code Value From the Customer Statement Report is Table is : "
						+ cust_code);
				Extent_pass(driver,
						"Matched || The Excpected Customer Code is : " + actualPayer
								+ " || The Actual Customer Code Value From the Customer Statement Report is Table is : "
								+ cust_code,
						test, test1);
			} else {
				System.out.println("Not Matched || The Excpected Customer Code is : " + actualPayer
						+ " || The Actual Customer Code Value From the Customer Statement Report is Table is : "
						+ cust_code);
				Extent_fail(driver,
						"Not Matched || The Excpected Customer Code is : " + actualPayer
								+ " || The Actual Customer Code Value From the Customer Statement Report is Table is : "
								+ cust_code,
						test, test1);
			}
			if (actualPayerName.equals(cust_Name)) {
				System.out.println("Matched || The Excpected Customer Name is : " + actualPayerName
						+ " || The Actual Customer Name Value From the Customer Statement Report is Table is : "
						+ cust_Name);
				Extent_pass(driver,
						"Matched || The Excpected Customer Name is : " + actualPayerName
								+ " || The Actual Customer Name Value From the Customer Statement Report is Table is : "
								+ cust_Name,
						test, test1);
			} else {
				System.out.println("Not Matched || The Excpected Customer Name is : " + actualPayerName
						+ " || The Actual Customer Name Value From the Customer Statement Report is Table is : "
						+ cust_Name);
				Extent_fail(driver,
						"Not Matched || The Excpected Customer Name is : " + actualPayerName
								+ " || The Actual Customer Name Value From the Customer Statement Report is Table is : "
								+ cust_Name,
						test, test1);
			}
			if (inv_number.equals(invoice_Num)) {
				System.out.println("Matched || The Excpected Invoice Number is : " + inv_number
						+ " || The Actual Invoice Number Value From the Customer Statement Report is Table is : "
						+ invoice_Num);
				Extent_pass(driver, "Matched || The Excpected Invoice Number is : " + inv_number
						+ " || The Actual Invoice Number Value From the Customer Statement Report is Table is : "
						+ invoice_Num, test, test1);
			} else {
				System.out.println("Not Matched || The Excpected Invoice Number is : " + inv_number
						+ " || The Actual Invoice Number Value From the Customer Statement Report is Table is : "
						+ invoice_Num);
				Extent_fail(driver, "Not Matched || The Excpected Invoice Number is : " + inv_number
						+ " || The Actual Invoice Number Value From the Customer Statement Report is Table is : "
						+ invoice_Num, test, test1);
			}
			if (inv_Date.equals(invoice_date)) {
				System.out.println("Matched || The Excpected Invoice Date is : " + inv_Date
						+ " || The Actual Invoice Date Value From the Customer Statement Report is Table is : "
						+ invoice_date);
				Extent_pass(driver,
						"Matched || The Excpected Invoice Date is : " + inv_Date
								+ " || The Actual Invoice Date Value From the Customer Statement Report is Table is : "
								+ invoice_date,
						test, test1);
			} else {
				System.out.println("Not Matched || The Excpected Invoice Date is : " + inv_Date
						+ " || The Actual Invoice Date Value From the Customer Statement Report is Table is : "
						+ invoice_date);
				Extent_fail(driver,
						"Not Matched || The Excpected Invoice Date is : " + inv_Date
								+ " || The Actual Invoice Date Value From the Customer Statement Report is Table is : "
								+ invoice_date,
						test, test1);
			}
			if (inv_Amount.equals(invoice_Amount)) {
				System.out.println("Matched || The Excpected Invoice Amount is : " + inv_Amount
						+ " || The Actual Invoice Amount Value From the Customer Statement Report is Table is : "
						+ invoice_Amount);
				Extent_pass(driver, "Matched || The Excpected Invoice Amount is : " + inv_Amount
						+ " || The Actual Invoice Amount Value From the Customer Statement Report is Table is : "
						+ invoice_Amount, test, test1);
			} else {
				System.out.println("Not Matched || The Excpected Invoice Amount is : " + inv_Amount
						+ " || The Actual Invoice Amount Value From the Customer Statement Report is Table is : "
						+ invoice_Amount);
				Extent_fail(driver, "Not Matched || The Excpected Invoice Amount is : " + inv_Amount
						+ " || The Actual Invoice Amount Value From the Customer Statement Report is Table is : "
						+ invoice_Amount, test, test1);
			}
			if (Generated_Receipt_No.equals(receipt_No)) {
				System.out.println("Matched || The Excpected Receipt Number is : " + Generated_Receipt_No
						+ " || The Actual Receipt Number Value From the Customer Statement Report is Table is : "
						+ receipt_No);
				Extent_pass(driver, "Matched || The Excpected Receipt Number is : " + Generated_Receipt_No
						+ " || The Actual Receipt Number Value From the Customer Statement Report is Table is : "
						+ receipt_No, test, test1);
			} else {
				System.out.println("Not Matched || The Excpected Receipt Number is : " + Generated_Receipt_No
						+ " || The Actual Receipt Number Value From the Customer Statement Report is Table is : "
						+ receipt_No);
				Extent_fail(driver, "Not Matched || The Excpected Receipt Number is : " + Generated_Receipt_No
						+ " || The Actual Receipt Number Value From the Customer Statement Report is Table is : "
						+ receipt_No, test, test1);
			}
		}

		Extent_completed(testcase_Name, test, test1);

	}
}
