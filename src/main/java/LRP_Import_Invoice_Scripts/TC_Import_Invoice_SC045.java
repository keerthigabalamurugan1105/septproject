package LRP_Import_Invoice_Scripts;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC045 extends Keywords {

	public void Import_Invoice_SC045(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testCaseName = "TC_Import_Invoice_SC045";
		// Get data from test data
		

		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
		String agencyUser = Excel_data.get("AgencyUser");
		String module_Receipt = Excel_data.get("Module_Receipt");
		String dropdownCondition = Excel_data.get("GlobalSearchDropdownCondition");
		String globalSearch_Value_1 = Excel_data.get("GlobalSearch_Value_1");
		String globalSearch_Value_2 = Excel_data.get("GlobalSearch_Value_2");
		String globalSearchFilterOption_1 = Excel_data.get("GlobalSearchFilterOption_1");
		String globalSearchFilterOption_2 = Excel_data.get("GlobalSearchFilterOption_2");
		String payment_Mode = Excel_data.get("PaymentMode");
		String currencyCode = Excel_data.get("CurrencyCode");
		String amount = Excel_data.get("Amount");
		String paymentDetail_Columns = Excel_data.get("PaymentDetail_Columns");
		String paymentDetails_Table_Name = Excel_data.get("PaymentDetails_Table_Name");
		String receiptSavedPopup = Excel_data.get("ReceiptSavedPopup");
		String greenColorCode = Excel_data.get("GreenColorCode");
		String bankname = Excel_data.get("bankname");
		String Reciept_Mode = Excel_data.get("Reciept_Mode");
		String cheque_Number = Excel_data.get("cheque_Number");
		String payAt_Value = Excel_data.get("payAt_Value");
		String delete_Receipt = Excel_data.get("delete_Receipt");
		String condition = Excel_data.get("condition");
		String customer_statement_module = Excel_data.get("customer_statement_module");
		String invoice_drpdwn_click = Excel_data.get("invoice_drpdwn_click");
		String charge_type_option = Excel_data.get("charge_type_option");
		String scope_drpdwn_option2 = Excel_data.get("scope_drpdwn_option");
		String radio_btn_click = Excel_data.get("radio_btn_click");
		String search_by_cust_name = Excel_data.get("search_by_cust_name");
		String customer_statement_report_headers = Excel_data.get("customer_statement_report_headers");

		String Bank_Name_Header = Excel_data.get("Bank_Name_Header");
		String Currency_Code_Header = Excel_data.get("Currency_Code_Header");

		String ReceiptRemark = Excel_data.get("ReceiptRemark");


		Extent_Start(testCaseName, test, test1);
		navigateUrl(driver, url);
		// Login

		LRP_Login(driver, username, password);
		verifyMainMenu(driver);

		// Switch Agency
		Step_Start(1, "Switch to agency", test, test1);
		if (!agencyUser.equalsIgnoreCase("line")) {
			SwitchProfile(driver, agencyUser);
		} else {
			ResetProfile(driver);
		}

		Step_End(1, "Switch to agency", test, test1);
		Step_Start(2, "open the receipt module", test, test1);
		moduleNavigate(driver, module_Receipt);

		// Receipt
		Extent_cal(test, test1, module_Receipt);

		waitForElement(driver, reciept_Module);
		if (isDisplayed(driver, reciept_Module)) {
			Extent_pass(driver,
					"Expected : Receipt module should be opened || Actual : " + module_Receipt + "  module is opened",
					test, test1);
			System.out.println(
					"Expected : Receipt module should be opened || Actual : " + module_Receipt + "  module is opened");
		} else {
			System.out.println("Expected : Receipt module should be opened || Actual : " + module_Receipt
					+ " module is not opened");
			Extent_fail(driver, "Expected : Receipt module should be opened || Actual : " + module_Receipt
					+ "  module is not opened", test, test1);
		}

		Step_End(2, "open the receipt module", test, test1);
		Step_Start(3, "click the new button", test, test1);
		newButton(driver);
		Step_End(3, "click the new button", test, test1);

		Step_Start(4, "select the advance receipt module", test, test1);
		String mode_Of_Receipt = String.format(receipt_Mode_Button, Reciept_Mode);
		waitForElement(driver, mode_Of_Receipt);
		click(driver, mode_Of_Receipt);
		Step_End(4, "select the advance receipt module", test, test1);
		Step_Start(5, "select the  customer in customer name field-------customername or code given in excel", test,
				test1);

		waitForElement(driver, receipt_Customer_Name_SearchBtn);
		click(driver, receipt_Customer_Name_SearchBtn);

		globalValueSearchWindow(driver, dropdownCondition, globalSearchFilterOption_1, globalSearch_Value_1,
				globalSearchFilterOption_2, globalSearch_Value_2, "", "");

		Step_End(5, "select the  customer in customer name field-------customername or code given in excel", test,
				test1);

		Step_Start(6,
				"once selected the customer ,customer name , address,payercode  and payername  has to be shown. from customer  master",
				test, test1);

		waitForElement(driver, payer_InputField);
		waitForElement(driver, payerName_InputField);
		String actualPayer = getAttribute(driver, payer_InputField, "value");
		String actualPayerName = getAttribute(driver, payerName_InputField, "value");
		String actualCustomer = getAttribute(driver, customer_InputField, "value");
		String actualPayerAddress = getText(driver, payerAddress_InputField);
		String actualCustomer_Name = getAttribute(driver, receipt_Customer_Name, "value");

		if (!actualPayer.equals("")) {
			System.out.println(
					"Expected result is : After selected the customer, payer details should shown || Actual result is : After selected the customer, payer details are shown || Actual Payer is : "
							+ actualPayer);
			Extent_pass(driver,
					"Expected result is : After selected the customer, payer details should shown || Actual result is : After selected the customer, payer details are shown || Actual Payer is : "
							+ actualPayer,
					test, test1);
		} else {
			System.out.println(
					"Expected result is : After selected the customer, payer details should shown || Actual result is : After selected the customer, payer details are not shown || Actual Payer is : "
							+ actualPayer);
			Extent_fail(driver,
					"Expected result is : After selected the customer, payer details should shown || Actual result is : After selected the customer, payer details are not shown || Actual Payer : "
							+ actualPayer,
					test, test1);
		}

		if (!actualPayerName.equals("")) {
			System.out.println(
					"Expected result is : After selected the customer, customer, payer Name should shown || Actual result is : After selected the customer, payer Name is shown || Actual Payer Name : "
							+ actualPayerName);
			Extent_pass(driver,
					"Expected result is : After selected the customer, customer, payer Name should shown || Actual result is : After selected the customer, payer Name is shown || Actual Payer Name : "
							+ actualPayerName,
					test, test1);
		} else {
			System.out.println(
					"Expected result is : After selected the customer, customer, payer Name should shown || Actual result is : After selected the customer, payer Name is not shown || Actual Payer Name : "
							+ actualPayerName);
			Extent_fail(driver,
					"Expected result is : After selected the customer, customer, payer Name should shown || Actual result is : After selected the customer, payer Name is not shown || Actual Payer Name : "
							+ actualPayerName,
					test, test1);
		}

		if (!actualCustomer.equals("")) {
			System.out.println(
					"Expected result is : After selected the customer, customer, Customer code should shown || Actual result is : After selected the customer, Customer code was shown || Actual Customer : "
							+ actualCustomer);
			Extent_pass(driver,
					"Expected result is : After selected the customer, customer, Customer code should shown || Actual result is : After selected the customer, Customer code was shown || Actual Customer : "
							+ actualCustomer,
					test, test1);
		} else {
			System.out.println(
					"Expected result is : After selected the customer, customer, Customer code should shown || Actual result is : After selected the customer, Customer code was not shown || Actual Customer Code : "
							+ actualCustomer);
			Extent_fail(driver,
					"Expected result is : After selected the customer, customer, Customer code should shown || Actual result is : After selected the customer, Customer code was not shown || Actual Customer Code : "
							+ actualCustomer,
					test, test1);
		}

		if (!actualPayerAddress.equals("")) {
			System.out.println(
					"Expected result is : After selected the customer, customer, Payer address should shown || Actual result is : After selected the customer, Payer address was shown || Actual Payer Addrress : "
							+ actualPayerAddress);
			Extent_pass(driver,
					"Expected result is : After selected the customer, customer, Payer address should shown || Actual result is : After selected the customer, Payer address was shown || Actual Payer Addrress : "
							+ actualPayerAddress,
					test, test1);
		} else {
			System.out.println(
					"Expected result is : After selected the customer, customer, Payer address should shown || Actual result is : After selected the customer, Payer address was not shown|| Actual Payer Addrress : "
							+ actualPayerAddress);
			Extent_fail(driver,
					"Expected result is : After selected the customer, customer, Payer address should shown || Actual result is : After selected the customer, Payer address was not shown || Actual Payer Addrress : "
							+ actualPayerAddress,
					test, test1);
		}

		if (!actualCustomer_Name.equals("")) {
			System.out.println(
					"Expected result is : After selected the customer, customer, Customer name should shown || Actual result is : After selected the customer, Customer name was shown || Actual Customer Name : "
							+ actualCustomer_Name);
			Extent_pass(driver,
					"Expected result is : After selected the customer, customer, Customer name should shown || Actual result is : After selected the customer, Customer name was shown || Actual Customer Name : "
							+ actualCustomer_Name,
					test, test1);
		} else {
			System.out.println(
					"Expected result is : After selected the customer, customer, Customer name should shown || Actual result is : After selected the customer, Customer name was not shown || Actual Customer Name : "
							+ actualCustomer_Name);
			Extent_fail(driver,
					"Expected result is : After selected the customer, customer, Customer name should shown || Actual result is : After selected the customer, Customer name was not shown || Actual Customer Name : "
							+ actualCustomer_Name,
					test, test1);
		}

		Step_End(6,
				"once selected the customer ,customer name , address,payercode  and payername  has to be shown. from customer  master",
				test, test1);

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
		waitForElement(driver, payAt_Field);
		click(driver, payAt_Field);
		String select_payAt = String.format(payAt_Option, payAt_Value);
		waitForDisplay(driver, select_payAt);
		click(driver, select_payAt);
		Step_End(10, "select the payable at", test, test1);
		Step_Start(11, "select the bank name in bank name search field", test, test1);

		waitForElement(driver, bank_Search_Icon);
		click(driver, bank_Search_Icon);
		twoColumnSearchWindow(driver, Bank_Name_Header, condition, bankname);
		Step_End(11, "select the bank name in bank name search field", test, test1);

		Step_Start(13, "select the currency", test, test1);

		waitForElement(driver, currency_SearchButton);
		click(driver, currency_SearchButton);
		twoColumnSearchWindow(driver, Currency_Code_Header, condition, currencyCode);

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
		double Amount_Act = getNumberValue(actual_Amount);
		System.out.println("exp_Amount : " + exp_Amount);

		BigDecimal bigDecimal = new BigDecimal(exp_Amount).setScale(2, RoundingMode.HALF_UP);
		String expected_Amount = bigDecimal.toString();
		System.out.println(expected_Amount);

		if (Amount_Act == exp_Amount) {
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

		waitForElement(driver, paymentDetails_Table_Rows);

		List<Map<String, String>> paymentDetails_Table = getTableData(driver, paymentDetails_Table_Columns,
				paymentDetails_Table_Rows);

		List<String> paymentDetailsColumnHeaders = splitAndExpand(paymentDetail_Columns);

		String paymentDetails_Table_data = TableDataForReport(driver, paymentDetails_Table, paymentDetails_Table_Name,
				paymentDetailsColumnHeaders);

		if (isDisplayed(driver, paymentDetails_Table_Rows)) {

			System.out.println(
					"Pass || Expected result was : Once added the payment, Values should show in the grid || Actual result is : Once added the payment, Values are showing in the grid");
			Extent_pass(driver,
					"Pass || Expected result was : Once added the payment, Values should show in the grid || Actual result is : Once added the payment, Values are showing in the grid",
					test, test1);
			Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + paymentDetails_Table_data + "</pre>", test,
					test1);
		} else {
			System.out.println(
					"Fail || Expected result was : Once added the payment, Values should show in the grid || Actual result is : Once added the payment, Values are showing in the grid");
			Extent_fail(driver,
					"Fail || Expected result was : Once added the payment, Values should show in the grid || Actual result is : Once added the payment, Values are not showing in the grid",
					test, test1);

		}

		Step_End(17, "once added the payment,below grid value has shown.", test, test1);
		Step_Start(18, "click the save button in tool bar", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		jsClick(driver, SaveButton_ToolBar);

		Step_End(18, "click the save button in tool bar", test, test1);

		Step_Start(19, "system has validate --Receipt saved\r\n Ok", test, test1);

		waitForDisplay(driver, popup_Message_Yes_Button);
		if (isdisplayed(driver, popup_Message_Yes_Button)) {
			click(driver, popup_Message_Yes_Button);
			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);
		}

		waitForPopup(driver, popup_Message, receiptSavedPopup);

		String actualSavedPopup = getText(driver, popup_Message);

		if (actualSavedPopup.equals(receiptSavedPopup)) {
			System.out.println(
					"Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : " + actualSavedPopup);
			Extent_pass(driver,
					"Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : " + actualSavedPopup, test,
					test1);
			click(driver, popup_Message_Ok_Button);
		} else {
			System.out.println(
					"Not Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : " + actualSavedPopup);
			Extent_fail(driver,
					"Not Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : " + actualSavedPopup,
					test, test1);
		}

		Step_End(19, "system has validate --Receipt saved\r\n Ok", test, test1);

		Extent_call(test, test1, "-------------------verify------------------------");
		Step_Start(20, "Receipt number field -newly receipt number generated and showing green color", test, test1);

		waitForElement(driver, recieptNo_Textfield);
		String actual_Receipt_number = getAttribute(driver, recieptNo_Textfield, "value");
		String actualColor = getTextBackgroundColor(driver, recieptNo_Textfield);
		String amount_in_receipt_module = getText(driver, total_amount_in_receipt);

		if (!actual_Receipt_number.equals("")) {
			System.out.println(
					"Matched || Expected : Receipt number should be generated || Actual : Receipt number generated || Generated Receipt Number : "
							+ actual_Receipt_number);
			Extent_pass(driver,
					"Matched || Expected : Receipt number should be generated || Actual :  Receipt number generated || Generated Receipt Number : "
							+ actual_Receipt_number,
					test, test1);
		} else {
			System.out.println(
					"Not Matched || Expected : Receipt number should be generated || Actual :  Receipt number not generated || Generated Receipt Number : "
							+ actual_Receipt_number);
			Extent_fail(driver,
					"Not Matched || Expected : Receipt number should be generated || Actual :  Receipt number not generated || Generated Receipt Number : "
							+ actual_Receipt_number,
					test, test1);
		}

		String Act_ColorName = getColorName(actualColor);

		if (Act_ColorName.equalsIgnoreCase(greenColorCode)) {
			System.out.println("Newly generated receipt numbers showing in expected color || Expected color was : "
					+ greenColorCode + " || Actual color was : " + Act_ColorName);
			Extent_pass(driver, "Newly generated receipt numbers showing in expected color || Expected color was : "
					+ greenColorCode + " || Actual color was : " + Act_ColorName, test, test1);
		} else {
			System.out.println(
					"Newly generated receipt numbers are not showing in expected color || Expected color was : "
							+ greenColorCode + " || Actual color was : " + Act_ColorName);
			Extent_fail(driver,
					"Newly generated receipt numbers are not showing in expected color || Expected color was : "
							+ greenColorCode + " || Actual color was : " + Act_ColorName,
					test, test1);

		}

		Step_End(20, "Receipt number field -newly receipt number generated and showing green color", test, test1);

		Step_Start(21, "once saved the receipt ,tool bar delete button has enable.", test, test1);

		if (isElementAccessible(driver, Delete_button_toolBar)) {
			System.out.println(
					"Pass || Expected result is : once saved the receipt ,tool bar delete button should be enable || Actual result is : once saved the receipt ,tool bar delete button is enabled");
			Extent_pass(driver,
					"Pass || Expected result is : once saved the receipt ,tool bar delete button should be enable || Actual result is : once saved the receipt ,tool bar delete button is enabled",
					test, test1);
		} else {
			System.out.println(
					"Pass || Expected result is : once saved the receipt ,tool bar delete button should be enable || Actual result is : once saved the receipt ,tool bar delete button is enabled");
			Extent_fail(driver,
					"Pass || Expected result is : once saved the receipt ,tool bar delete button should be enable || Actual result is : once saved the receipt ,tool bar delete button is disabled",
					test, test1);
		}

		Step_End(21, "once saved the receipt ,tool bar delete button has enable.", test, test1);

		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);

		// customer collection report

		moduleNavigate(driver, customer_statement_module);

		newButton(driver);

		waitForElement(driver, invoice_type_drpdwn);
		click(driver, invoice_type_drpdwn);

		String inv_dd = String.format(invoice_type_drpdwn_options, invoice_drpdwn_click);
		waitForElement(driver, inv_dd);
		click(driver, inv_dd);

		waitForElement(driver, charge_type_csr);
		click(driver, charge_type_csr);

		String charge_type_dd = String.format(charge_type_csr_options, charge_type_option);
		waitForElement(driver, charge_type_dd);
		click(driver, charge_type_dd);

		// scope

		waitForElement(driver, scope_csr);
		click(driver, scope_csr);

		String scope_drpdwn_option1 = String.format(scope_drpdwn_option, scope_drpdwn_option2);
		waitForElement(driver, scope_drpdwn_option1);
		click(driver, scope_drpdwn_option1);

		if (radio_btn_click.equalsIgnoreCase("By Customer")) {

			waitForElement(driver, by_customer_radio_button);
			click(driver, by_customer_radio_button);

			waitForElement(driver, customer_name_search_icon_csr);
			click(driver, customer_name_search_icon_csr);

			globalValueSearchWindow(driver, dropdownCondition, search_by_cust_name, actualCustomer_Name, "", "", "",
					"");

			waitForElement(driver, customer_add_btn_csr);
			click(driver, customer_add_btn_csr);

			waitForElement(driver, advance_receipt_radio_btn);
			click(driver, advance_receipt_radio_btn);

			waitForElement(driver, show_btn_csr);
			click(driver, show_btn_csr);

			waitForElement(driver, csr_table);

			List<String> FilterHeadersName = splitAndExpand(customer_statement_report_headers);

			waitForElement(driver, AG_Grid_Column);
			click(driver, AG_Grid_Column);
			waitForElement(driver, Column_Search_Input);
			click(driver, SelectAll_Column_CheckBox);

			for (String FilterHeader : FilterHeadersName) {
				waitForElement(driver, Column_Search_Input);
				clear(driver, Column_Search_Input);
				sendKeys(driver, Column_Search_Input, FilterHeader);

				click(driver, SelectAll_Column_CheckBox);
			}

			waitForElement(driver, csr_table);
			List<Map<String, String>> csr_total_table1 = extractTableDataByColumnWithoutScroll(driver, csr_table);

			String receipt_amount_in_csr_module = getValueByFirstColumnAndHeader(csr_total_table1, "Receipt No",
					actual_Receipt_number, "Receipt Amount");

			List<String> receipt_in_csr_module = getValuesByHeader(csr_total_table1, "Receipt No");

			double receiptAmount_csr_module = getNumberValue(receipt_amount_in_csr_module);
			double amountInReceipt = getNumberValue(amount_in_receipt_module);

			// Take the absolute values of both amounts
			double absReceiptAmount = Math.abs(receiptAmount_csr_module);
			double absAmountInReceipt = Math.abs(amountInReceipt);

			// Compare the two values
			if (absReceiptAmount == absAmountInReceipt) {
				System.out.println("Matched || Amount present in the receipt module : " + amountInReceipt
						+ "|| Amount present in the csr module " + receiptAmount_csr_module);
				Extent_pass(driver, "Matched || Amount present in the receipt module : " + amountInReceipt
						+ "|| Amount present in the csr module " + receiptAmount_csr_module, test, test1);

			} else {
				System.out.println("Not Matched || Amount present in the receipt module : " + amountInReceipt
						+ "|| Amount present in the csr module " + receiptAmount_csr_module);
				Extent_fail(driver, "Not Matched || Amount present in the receipt module : " + amountInReceipt
						+ "|| Amount present in the csr module " + receiptAmount_csr_module, test, test1);
			}

			if (receipt_in_csr_module.contains(actual_Receipt_number)) {
				System.out.println("Matched || Receipt number present in the receipt module : " + actual_Receipt_number
						+ "|| Receipt number present in the csr module " + receipt_in_csr_module);
				Extent_pass(driver, "Matched || Receipt number present in the receipt module : " + actual_Receipt_number
						+ "|| Receipt number present in the csr module " + receipt_in_csr_module, test, test1);
			} else {

				System.out.println(
						"Not Matched || Receipt number present in the receipt module : " + actual_Receipt_number
								+ "|| Receipt number present in the csr module " + receipt_in_csr_module);
				Extent_fail(driver,
						"Not Matched || Receipt number present in the receipt module : " + actual_Receipt_number
								+ "|| Receipt number present in the csr module " + receipt_in_csr_module,
						test, test1);
			}
		}

		if (delete_Receipt.equalsIgnoreCase("yes")) {
			moduleNavigate(driver, module_Receipt);

			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);

			globalValueSearchWindow(driver, dropdownCondition, globalSearchFilterOption_1, globalSearch_Value_1,
					globalSearchFilterOption_2, globalSearch_Value_2, "", "");

			waitForElement(driver, receipt_Remarks_Textarea);
			sendKeys(driver, receipt_Remarks_Textarea, ReceiptRemark);

			waitForElement(driver, Delete_button_toolBar);
			click(driver, Delete_button_toolBar);

		}

		Extent_completed(testCaseName, test, test1);
	}

}
