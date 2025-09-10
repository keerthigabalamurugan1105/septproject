package LRP_Import_Invoice_Scripts;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC033 extends Keywords {

	public void Import_Invoice_SC033(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Import_Invoice_SC033";
		
		


		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String import_invoice_module_search = Excel_data.get("import_invoice_module_search");
		String Global_search_value_Bl_Number = Excel_data.get("Global_search_value_Bl_Number");
		String BL_Num = Excel_data.get("BL_Num");
		String Customer_Filter_Condition = Excel_data.get("Customer_Filter_Condition");
		String Module_Receipt = Excel_data.get("Module_Receipt");
		String buttonStatus = Excel_data.get("buttonStatus");
		String globalSearchFilterOption_1 = Excel_data.get("GlobalSearchFilterOption_1");
		String globalSearchFilterOption_2 = Excel_data.get("GlobalSearchFilterOption_2");
		String globalSearchFilterOption_3 = Excel_data.get("GlobalSearchFilterOption_3");
		String GlobalSearchDropdownCondition = Excel_data.get("GlobalSearchDropdownCondition");
		String InvoiceColumns = Excel_data.get("InvoiceColumns");
		String Receipt_Table_Name1 = Excel_data.get("Receipt_Table_Name1");
		String payment_Mode = Excel_data.get("PaymentMode");
		String currencyCode = Excel_data.get("CurrencyCode");
		String amount = Excel_data.get("Amount");
		String paymentDetail_Columns = Excel_data.get("PaymentDetail_Columns");
		String paymentDetails_Table_Name = Excel_data.get("PaymentDetails_Table_Name");
		String receiptSavedPopup = Excel_data.get("ReceiptSavedPopup");
		String greenColorCode = Excel_data.get("GreenColorCode");
		String enterRemarksPopup = Excel_data.get("EnterRemarksPopup");
		String receiptRemark = Excel_data.get("ReceiptRemark");
		String wantToDeletePopup = Excel_data.get("WantToDeletePopup");
		String cancelledPopup = Excel_data.get("CancelledPopup");
		String redColorCode = Excel_data.get("RedColorCode");
		String Cheque_module = Excel_data.get("Cheque_module");
		String Global_search_value_Receipt_No = Excel_data.get("Global_search_value_Receipt_No");
		String Condition = Excel_data.get("Condition");
		String Global_search_value_Receipt_Number = Excel_data.get("Global_search_value_Receipt_Number");
		String delete_popup_final = Excel_data.get("delete_popup_final").trim();
		String reset_Popup_Expected = Excel_data.get("Reset_Popup").trim();
		String reversed_successful_Expected = Excel_data.get("reversed_successful_Popup").trim();
		String enter_remarks_Exp = Excel_data.get("enter_remarks_Exp").trim();
		String receipt_remarks_data = Excel_data.get("receipt_remarks_data");
		String deposit_bank = Excel_data.get("deposit_bank");
		String number_data = Excel_data.get("number_data");
		String bankname = Excel_data.get("bankname");
		String roe_diff_data = Excel_data.get("roe_diff_data");
		String roe_cny_data = Excel_data.get("roe_cny_data");
		String BankName_Header = Excel_data.get("BankName_Header");
		String Currency_Header = Excel_data.get("Currency_Header");
		String DepositBankName_Header = Excel_data.get("DepositBankName_Header");

		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);

		// Switch Agency
		verifyMainMenu(driver);
		Step_Start(1, "switch to import agency", test, test1);

		SwitchProfile(driver, AgencyUser);
		Step_End(1, "switch to import agency", test, test1);

		Step_Start(2, ".open the import invoice module .", test, test1);

		moduleNavigate(driver, import_invoice_module_search);

		Step_End(2, ".open the import invoice module .", test, test1);

		Step_Start(3, "click the new button", test, test1);

		newButton(driver);

		Step_End(3, "click the new button", test, test1);

		Extent_call(test, test1, "creating the invoice starts");
		waitForDisplay(driver, By_BL_Number_Btn);
		click(driver, By_BL_Number_Btn);
		waitForElement(driver, bl_Search_Button_IN);
		click(driver, bl_Search_Button_IN);

		globalValueSearchWindow(driver, Customer_Filter_Condition, Global_search_value_Bl_Number, BL_Num, "", "", "",
				"");

		waitForElement(driver, issued_Button);
		click(driver, issued_Button);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		String customer_code_imp = getAttribute(driver, cust_code_field, "value");
		String customer_name_field = getAttribute(driver, cust_code_name_field, "value");

		System.out.println("the customer code is: " + customer_code_imp);
		System.out.println("the customer name is: " + customer_name_field);

		moduleNavigate(driver, Module_Receipt);

//		Receipt
		Extent_cal(test, test1, Module_Receipt);
		Step_Start(3, "click the new button", test, test1);

		newButton(driver);

		Step_End(3, "click the new button", test, test1);

		Step_Start(4, "receipt mode automatically selected against invoice option", test, test1);

		waitForElement(driver, againstInvoice_Button);
		String actualStatus = getAttribute(driver, againstInvoice_Button, "class");

		if (actualStatus.contains(buttonStatus)) {
			System.out.println(
					"Matched || Expected result is : Receipt mode should be automatically selected || Actual result is : Receipt mode automatically selected against invoice option");
			Extent_pass(driver,
					"Matched || Expected result is : Receipt mode should be automatically selected || Actual result is : Receipt mode automatically selected against invoice option",
					test, test1);
		} else {
			System.out.println(
					"Not Matched || Expected result is : Receipt mode should be automatically selected || Actual result is : Receipt mode not automatically selected against invoice option");
			Extent_fail(driver,
					"Not Matched || Expected result is : Receipt mode should be automatically selected || Actual result is : Receipt mode not automatically selected against invoice option",
					test, test1);
		}

		Step_End(4, "receipt mode automatically selected against invoice option", test, test1);

		Step_Start(5, "select the select invoice option in receipt by", test, test1);

		waitForDisplay(driver, selectedInvoice_Button);
		click(driver, selectedInvoice_Button);

		Step_End(5, "select the select invoice option in receipt by", test, test1);
		Step_Start(6, "once selected the selected invoice option\r\n add ,remove and show button has enable ", test,
				test1);

		waitForDisplay(driver, selectedInvoice_Add_Button);
		if (isElementAccessible(driver, selectedInvoice_Add_Button)) {
			System.out.println(
					"Pass || Expected result is : Once selected the selected invoice option, Add button should be enabled || Actual result is : Once selected the selected invoice option, Add button is enabled");
			Extent_pass(driver,
					"Pass || Expected result is : Once selected the selected invoice option, Add button should be enabled || Actual result is : Once selected the selected invoice option, Add button is enabled",
					test, test1);
		} else {
			System.out.println(
					"Fail || Expected result is : Once selected the selected invoice option, Add button should be enabled || Actual result is : Once selected the selected invoice option, Add button is disabled");
			Extent_fail(driver,
					"Fail || Expected result is : Once selected the selected invoice option, Add button should be enabled || Actual result is : Once selected the selected invoice option, Add button is disabled",
					test, test1);
		}

		if (isElementAccessible(driver, selectedInvoice_Remove_Button)) {
			System.out.println(
					"Pass || Expected result is : Once selected the selected invoice option, Remove button should be enabled || Actual result is : Once selected the selected invoice option, Remove button is enabled");
			Extent_pass(driver,
					"Pass || Expected result is : Once selected the selected invoice option, Remove button should be enabled || Actual result is : Once selected the selected invoice option, Remove button is enabled",
					test, test1);
		} else {
			System.out.println(
					"Fail || Expected result is : Once selected the selected invoice option, Remove button should be enabled || Actual result is : Once selected the selected invoice option, Remove button is disabled");
			Extent_fail(driver,
					"Fail || Expected result is : Once selected the selected invoice option, Remove button should be enabled || Actual result is : Once selected the selected invoice option, Remove button is disabled",
					test, test1);
		}

		if (isElementAccessible(driver, selectedInvoice_Show_Button)) {
			System.out.println(
					"Pass || Expected result is : Once selected the selected invoice option, Show button should be enabled || Actual result is : Once selected the selected invoice option, Show button is enabled");
			Extent_pass(driver,
					"Pass || Expected result is : Once selected the selected invoice option, Show button should be enabled || Actual result is : Once selected the selected invoice option, Show button is enabled",
					test, test1);
		} else {
			System.out.println(
					"Fail || Expected result is : Once selected the selected invoice option, Show button should be enabled || Actual result is : Once selected the selected invoice option, Show button is disabled");
			Extent_fail(driver,
					"Fail || Expected result is : Once selected the selected invoice option, Show button should be enabled || Actual result is : Once selected the selected invoice option, Show button is disabled",
					test, test1);
		}

		Step_End(6, "once selected the selected invoice option\r\n add ,remove and show button has enable ", test,
				test1);
		Step_Start(7, "select the customer in customer name field", test, test1);

		waitForElement(driver, receipt_Customer_Name_SearchBtn);
		click(driver, receipt_Customer_Name_SearchBtn);

		globalValueSearchWindow(driver, GlobalSearchDropdownCondition, globalSearchFilterOption_1, customer_name_field,
				globalSearchFilterOption_2, customer_code_imp, globalSearchFilterOption_3, "");

		Step_End(7, "select the customer in customer name field", test, test1);

		Step_Start(8, "invoice number field automatically fetched invoice number based on customer", test, test1);

		waitForElement(driver, invoiceNumber_InputField);

		Step_End(8, "invoice number field automatically fetched invoice number based on customer", test, test1);

		Step_Start(9, "click the show button", test, test1);

		waitForElement(driver, selectedInvoice_Show_Button);
		click(driver, selectedInvoice_Show_Button);

		Step_End(9, "click the show button", test, test1);
		Step_Start(10,
				"customer details has to be shown in payer ,payername ,customer ,payer address and total outstanding balance showing in total outstanding balance.",
				test, test1);

		waitForElement(driver, payer_InputField);

		String actualPayer = getAttribute(driver, payer_InputField, "value");
		String actualPayerName = getAttribute(driver, payerName_InputField, "value");
		String actualCustomer = getAttribute(driver, customer_InputField, "value");
		String actualPayerAddress = getText(driver, payerAddress_InputField);
		String actualTotalOutstanding = getAttribute(driver, totalOutstandingBalance_InputField, "value");

		if (!actualPayer.equals("")) {
			System.out.println(
					" Expected result is :  After selected the customer, payer details should be shown || Actual result is : After selected the customer, payer details are shown || Actual Payer is : "
							+ actualPayer);
			Extent_pass(driver,
					" Expected result is :  After selected the customer, payer details should be shown || Actual result is : After selected the customer, payer details are shown || Actual Payer is : "
							+ actualPayer,
					test, test1);
		} else {
			System.out.println(
					" Expected result is :  After selected the customer, payer details should be shown || Actual result is : After selected the customer, payer details are not shown || Actual Payer is : "
							+ actualPayer);
			Extent_fail(driver,
					" Expected result is :  After selected the customer, payer details should be shown || Actual result is : After selected the customer, payer details are not shown || Actual Payer is : "
							+ actualPayer,
					test, test1);
		}

		if (!actualPayerName.equals("")) {
			System.out.println(
					"Expected result is :  After selected the customer, payer name should be shown || Actual result is : After selected the customer, payer Name is shown || Actual Payer Name : "
							+ actualPayerName);
			Extent_pass(driver,
					"Expected result is :  After selected the customer, payer name should be shown || Actual result is : After selected the customer, payer Name is shown || Actual Payer Name : "
							+ actualPayerName,
					test, test1);
		} else {
			System.out.println(
					"Expected result is :  After selected the customer, payer name should be shown || Actual result is : After selected the customer, payer Name is not shown || Actual Payer Name : "
							+ actualPayerName);
			Extent_fail(driver,
					"Expected result is :  After selected the customer, payer name should be shown || Actual result is : After selected the customer, payer Name is not shown || Actual Payer Name : "
							+ actualPayerName,
					test, test1);
		}

		if (!actualCustomer.equals("")) {
			System.out.println(
					"Expected result is :  After selected the customer, customer code should be shown || Actual result is :  After selected the customer, Customer code was shown || Actual Customer : "
							+ actualCustomer);
			Extent_pass(driver,
					"Expected result is :  After selected the customer, customer code should be shown || Actual result is :  After selected the customer, Customer code was shown || Actual Customer : "
							+ actualCustomer,
					test, test1);
		} else {
			System.out.println(
					"Expected result is :  After selected the customer, customer code should be shown || Actual result is :  After selected the customer, Customer code was not shown || Actual Customer : "
							+ actualCustomer);
			Extent_fail(driver,
					"Expected result is :  After selected the customer, customer code should be shown || Actual result is :  After selected the customer, Customer code was not shown || Actual Customer : "
							+ actualCustomer,
					test, test1);
		}

		if (!actualPayerAddress.equals("")) {
			System.out.println(
					"Expected result is :  After selected the customer, payer address should be shown || Actual result is : After selected the customer, Payer address was shown || Actual Payer Addrress : "
							+ actualPayerAddress);
			Extent_pass(driver,
					"Expected result is :  After selected the customer, payer address should be shown || Actual result is : After selected the customer, Payer address was shown || Actual Payer Addrress : "
							+ actualPayerAddress,
					test, test1);
		} else {
			System.out.println(
					"Expected result is :  After selected the customer, payer address should be shown || Actual result is : After selected the customer, Payer address was not shown || Actual Payer Addrress : "
							+ actualPayerAddress);
			Extent_fail(driver,
					"Expected result is :  After selected the customer, payer address should be shown || Actual result is : After selected the customer, Payer address was not shown || Actual Payer Addrress : "
							+ actualPayerAddress,
					test, test1);
		}

		if (!actualTotalOutstanding.equals("")) {
			System.out.println(
					"Expected result is :  After selected the customer,Total outstanding should be shown || Actual result is : After selected the customer, Total outstanding was shown || Actual Total outstanding : "
							+ actualTotalOutstanding);
			Extent_pass(driver,
					"Expected result is :  After selected the customer,Total outstanding should be shown || Actual result is : After selected the customer, Total outstanding was shown || Actual Total outstanding : "
							+ actualTotalOutstanding,
					test, test1);
		} else {
			System.out.println(
					"Expected result is :  After selected the customer,Total outstanding should be shown || Actual result is : After selected the customer, Total outstanding was not shown || Actual Total outstanding : "
							+ actualTotalOutstanding);
			Extent_fail(driver,
					"Expected result is :  After selected the customer,Total outstanding should be shown || Actual result is : After selected the customer, Total outstanding was not shown || Actual Total outstanding : "
							+ actualTotalOutstanding,
					test, test1);
		}

		Step_End(10,
				"customer details has to be shown in payer ,payername ,customer ,payer address and total outstanding balance showing in total outstanding balance.",
				test, test1);
		Step_Start(11, "go to the invoice and receipts column that customer based invoice details has shown", test,
				test1);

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
					"Pass || Expected result is : Invoice details should show in the Invoice and receipts column || Actual result is : Invoice details are shown in the Invoice and receipts column");
			Extent_pass(driver,
					"Pass || Expected result is : Invoice details should show in the Invoice and receipts column || Actual result is : Invoice details are shown in the Invoice and receipts column",
					test, test1);
			Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + receipt_Table_data + "</pre>", test, test1);
		} else {
			System.out.println(
					"Fail || Expected result is : Invoice details should show in the Invoice and receipts column || Actual result is : Invoice details are not shown in the Invoice and receipts column");
			Extent_fail(driver,
					"Fail || Expected result is : Invoice details should show in the Invoice and receipts column || Actual result is : Invoice details are not shown in the Invoice and receipts column",
					test, test1);

		}

		Step_End(11, "go to the invoice and receipts column that customer based invoice details has shown", test,
				test1);
		Step_Start(12, "go to the payment details", test, test1);

		waitForElement(driver, paymentDetails_Tab);
		click(driver, paymentDetails_Tab);

		Step_End(12, "go to the payment details", test, test1);
		Step_Start(13, "select the cash mode in dropdownfield", test, test1);

		waitForElement(driver, paymentMode_Dropdown);
		click(driver, paymentMode_Dropdown);
		String select_Mode = String.format(paymentMode, payment_Mode);
		waitForDisplay(driver, select_Mode);
		click(driver, select_Mode);

		Step_End(13, "select the cash mode in dropdownfield", test, test1);
		Step_Start(14, "other field are disable except following fields", test, test1);

		waitForElement(driver, amount_Textfield);
		if (isElementAccessible(driver, amount_Textfield)) {
			System.out.println(
					"Pass || Expected result is : After select the cash mode, Amount field should be enabled || Actual result is : After select the cash mode, Amount field is enabled");
			Extent_pass(driver,
					"Pass || Expected result is : After select the cash mode, Amount field should be enabled || Actual result is : After select the cash mode, Amount field is enabled",
					test, test1);
		} else {
			System.out.println(
					"Fail || Expected result is : After select the cash mode, Amount field should be enabled || Actual result is : After select the cash mode, Amount field is not enabled");
			Extent_fail(driver,
					"Fail || Expected result is : After select the cash mode, Amount field should be enabled || Actual result is : After select the cash mode, Amount field is not enabled",
					test, test1);
		}

		if (isElementAccessible(driver, currency_SearchButton)) {
			System.out.println(
					"Pass || Expected result is : After select the cash mode, Currency search button should be enabled || Actual result is : After select the cash mode, Currency search button is enabled");
			Extent_pass(driver,
					"Pass || Expected result is : After select the cash mode, Currency search button should be enabled || Actual result is : After select the cash mode, Currency search button is enabled",
					test, test1);
		} else {
			System.out.println(
					"Fail || Expected result is : After select the cash mode, Currency search button should be enabled || Actual result is : After select the cash mode, Currency search button is not enabled");
			Extent_fail(driver,
					"Fail || Expected result is : After select the cash mode, Currency search button should be enabled || Actual result is : After select the cash mode, Currency search button is not enabled",
					test, test1);
		}

		Step_End(14, "other field are disable except following fields", test, test1);
		Step_Start(15, "select the currency", test, test1);
		// currency
		if (!currencyCode.equals(" ")) {
			click(driver, currency_SearchButton);

			twoColumnSearchWindow(driver, Currency_Header, Condition, currencyCode);

		}
		Step_End(15, "select the currency", test, test1);

		// amount
		Step_Start(16, "enter the amount", test, test1);

		if (!amount.equals(" ")) {
			waitForElement(driver, amount_Textfield);
			click(driver, amount_Textfield);
			waitForElement(driver, amount_Textfield);
			clearAndType(driver, amount_Textfield, amount);
			waitForElement(driver, amount_Textfield);
			click(driver, payerAddress_InputField);

		}

		// number data

		if (!number_data.equals(" ")) {
			waitForElement(driver, number_data_txtfld);
			click(driver, number_data_txtfld);
			waitForElement(driver, number_data_txtfld);
			clearAndType(driver, number_data_txtfld, number_data);

		}

		// deposit bank
		if (!deposit_bank.equals(" ")) {
			// deposit bank
			click(driver, deposit_Bank_Search_Icon);
			waitForElement(driver, deposit_Bank_Txtfield);

			twoColumnSearchWindow(driver, DepositBankName_Header, Condition, deposit_bank);

		}

		// bank

		if (!bankname.equals(" ")) {
			click(driver, bank_Search_Icon);

			twoColumnSearchWindow(driver,BankName_Header , Condition, bankname);
		}

		// roe diff
		if (!roe_diff_data.equals(" ")) {

			waitForElement(driver, roe_diff_txtfld);
			sendKeys(driver, roe_diff_txtfld, roe_diff_data);
		}

		// roe cny
		if (!roe_cny_data.equals(" ")) {

			waitForElement(driver, roe_charges_in_cny);
			sendKeys(driver, roe_charges_in_cny, roe_cny_data);
		}

		Step_End(16, "enter the amount", test, test1);
		Step_Start(17, "once select the currency roe field roe has automatically fetched", test, test1);

		waitForElement(driver, roe_Textfield);
		String actual_ROE = getAttribute(driver, roe_Textfield, "value");
		if (!actual_ROE.equals("")) {
			System.out.println(
					"Pass || Expected result is : After select the cash mode, ROE Text field should be enabled || Actual result is : After select the cash mode, ROE Text field is enabled");
			Extent_pass(driver,
					"Pass || Expected result is : After select the cash mode, ROE Text field should be enabled || Actual result is : After select the cash mode, ROE Text field is enabled",
					test, test1);
		} else {
			System.out.println(
					"Fail || Expected result is : After select the cash mode, ROE Text field should be enabled || Actual result is : After select the cash mode, ROE Text field is not enabled");
			Extent_fail(driver,
					"Fail || Expected result is : After select the cash mode, ROE Text field should be enabled || Actual result is : After select the cash mode, ROE Text field is not enabled",
					test, test1);
		}

		Step_End(17, "once select the currency roe field roe has automatically fetched", test, test1);
		Step_Start(18, "amount field value has shown , automatically amount fetced based on amount * roe", test, test1);

//	Amount * ROE

		String act_Amount = getAttribute(driver, amountAED_Textfield, "value");
		String actual_Amount = act_Amount.replace(",", "");
		String actualAmount = getAttribute(driver, amount_Textfield, "value");
		String actualROE = getAttribute(driver, roe_Textfield, "value");

		double actAmount = Double.parseDouble(actualAmount);
		double actROE = Double.parseDouble(actualROE);
		System.out.println("actAmount : " + actAmount);
		System.out.println("actROE : " + actROE);

		double exp_Amount = actAmount * actROE;

		System.out.println("exp_Amount : " + exp_Amount);

		BigDecimal bigDecimal = new BigDecimal(exp_Amount).setScale(2, RoundingMode.HALF_UP);
		String expected_Amount = bigDecimal.toString();
		System.out.println(expected_Amount);

		if (actual_Amount.equals(expected_Amount)) {
			System.out.println("Matched || Automatically amount fetced based on amount * roe || Expected Amount : "
					+ expected_Amount + " || Actual Amount : " + actual_Amount);
			Extent_pass(driver, "Matched || Automatically amount fetced based on amount * roe || Expected Amount : "
					+ expected_Amount + " || Actual Amount : " + actual_Amount, test, test1);
		} else {
			System.out.println(
					"Not Matched || Automatically amount not fetced based on amount * roe || Expected Amount : "
							+ expected_Amount + " || Actual Amount : " + actual_Amount);
			Extent_fail(driver,
					"Not Matched || Automatically amount not fetced based on amount * roe || Expected Amount : "
							+ expected_Amount + " || Actual Amount : " + actual_Amount,
					test, test1);
		}

		Step_End(18, "amount field value has shown , automatically amount fetced based on amount * roe", test, test1);
		Step_Start(19, "click the add button ", test, test1);

		waitForElement(driver, paymentDetails_Add_Button);
		click(driver, paymentDetails_Add_Button);

		Step_End(19, "click the add button ", test, test1);
		Step_Start(20, "once added the payment,below grid value has shown.", test, test1);

		waitForElement(driver, paymentDetails_Table_Rows);

		List<Map<String, String>> paymentDetails_Table = getTableData(driver, paymentDetails_Table_Columns,
				paymentDetails_Table_Rows);

		List<String> paymentDetailsColumnHeaders = splitAndExpand(paymentDetail_Columns);

		String paymentDetails_Table_data = TableDataForReport(driver, paymentDetails_Table, paymentDetails_Table_Name,
				paymentDetailsColumnHeaders);

		if (isDisplayed(driver, paymentDetails_Table_Rows)) {
			System.out.println(
					"Pass || Expected result is : once added the payment, Payment details should show in the grid || Actual result is : once added the payment, Payment details are showing in the grid");
			Extent_pass(driver,
					"Pass || Expected result is : once added the payment, Payment details should show in the grid || Actual result is : once added the payment, Payment details are showing in the grid",
					test, test1);
			Extent_pass(driver, "Matched || Expected : \n" + "<pre>" + paymentDetails_Table_data + "</pre>", test,
					test1);
		} else {
			System.out.println(
					"Fail || Expected result is : once added the payment, Payment details should show in the grid || Actual result is : once added the payment, Payment details are not showing in the grid");
			Extent_fail(driver,
					"Fail || Expected result is : once added the payment, Payment details should show in the grid || Actual result is : once added the payment, Payment details are not showing in the grid",
					test, test1);

		}

		Step_End(20, "once added the payment,below grid value has shown.", test, test1);
		Step_Start(21, ".go to the invoice and receipts column", test, test1);

		waitForElement(driver, InvoiceAndReceipt_Tab);
		click(driver, InvoiceAndReceipt_Tab);

		Step_End(21, ".go to the invoice and receipts column", test, test1);
		Step_Start(22, "click the select all button", test, test1);

		waitForElement(driver, invoicesAndReceipts_SelectAll_Checkbox);
		checkBox(driver, invoicesAndReceipts_SelectAll_Checkbox, "Yes");

		Step_End(22, "click the select all button", test, test1);
		Step_Start(23, "select the allocate buttton ", test, test1);

		waitForElement(driver, allocate_Button);
		click(driver, allocate_Button);

		Step_End(23, "select the allocate buttton ", test, test1);
		Step_Start(24, "click the save button in tool bar", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(24, "click the save button in tool bar", test, test1);

		Step_Start(25, "system has validate --Receipt saved\r\n Ok", test, test1);

		waitForDisplay(driver, reciept_Popup_Yes);
		if (isDisplayed(driver, reciept_Popup_Yes)) {
			click(driver, reciept_Popup_Yes);
			waitForElement(driver, reciept_Popup_Ok);
			click(driver, reciept_Popup_Ok);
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
				click(driver, reciept_Popup_Ok);
			} else {
				System.out.println("Not Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : "
						+ actualSavedPopup);
				Extent_fail(driver, "Not Matched || Expected Popup : " + receiptSavedPopup + " || Actual Popup : "
						+ actualSavedPopup, test, test1);
			}
		}

		Step_End(25, "system has validate --Receipt saved\r\n Ok", test, test1);

		Extent_call(test, test1, "-------------------verify------------------------");
		Step_Start(26, "Receipt number field -newly receipt number generated and showing green color", test, test1);

		waitForElement(driver, recieptNo_Textfield);
		String actual_Receipt = getAttribute(driver, recieptNo_Textfield, "value");
		String actualColor_hex = getTextBackgroundColor(driver, recieptNo_Textfield);

		if (!actual_Receipt.equals("")) {
			System.out.println(
					"Matched || Expected result is || Receipt number should be generated || Actual result is : Receipt number generated || Generated Receipt Number : "
							+ actual_Receipt);
			Extent_pass(driver,
					"Matched || Expected result is || Receipt number should be generated || Actual result is : Receipt number generated || Generated Receipt Number : "
							+ actual_Receipt,
					test, test1);
		} else {
			System.out.println(
					"Not Matched || Expected result is || Receipt number should be generated || Actual result is : Receipt number not generated || Generated Receipt Number : "
							+ actual_Receipt);
			Extent_fail(driver,
					"Not Matched || Expected result is || Receipt number should be generated || Actual result is : Receipt number not generated || Generated Receipt Number : "
							+ actual_Receipt,
					test, test1);
		}

		String color_actual = getColorName(actualColor_hex);

		if (color_actual.equalsIgnoreCase(greenColorCode)) {
			System.out.println("Newly generated receipt numbers showing in expected color || Expected color was : "
					+ greenColorCode + " || Actual color was : " + color_actual);
			Extent_pass(driver, "Newly generated receipt numbers showing in expected color || Expected color was : "
					+ greenColorCode + " || Actual color was : " + color_actual, test, test1);
		} else {
			System.out.println(
					"Newly generated receipt numbers are not showing in expected color || Expected color was : "
							+ greenColorCode + " || Actual color was : " + color_actual);
			Extent_fail(driver,
					"Newly generated receipt numbers are not showing in expected color || Expected color was : "
							+ greenColorCode + " || Actual color was : " + color_actual,
					test, test1);
		}

		Step_End(26, "Receipt number field -newly receipt number generated and showing green color", test, test1);
		String retrieved_Receipt_Number = getAttribute(driver, receipt_Num_Txtfield, "value");

		Step_Start(27, "once saved the receipt ,tool bar delete button has enable.", test, test1);

		if (!payment_Mode.equals("Wire Transfer")) {
			if (isElementAccessible(driver, Delete_button_toolBar)) {
				System.out.println(
						"Pass || Expected result is : once saved the receipt ,tool bar delete button should be enabled || Actual result is : once saved the receipt ,tool bar delete button is enabled");
				Extent_pass(driver,
						"Pass || Expected result is : once saved the receipt ,tool bar delete button should be enabled || Actual result is : once saved the receipt ,tool bar delete button is enabled",
						test, test1);
			} else {
				System.out.println(
						"Fail || Expected result is : once saved the receipt ,tool bar delete button should be enabled || Actual result is : once saved the receipt ,tool bar delete button is enabled");
				Extent_fail(driver,
						"Fail || Expected result is : once saved the receipt ,tool bar delete button should be enabled || Actual result is : once saved the receipt ,tool bar delete button is enabled",
						test, test1);
			}
			Step_End(27, "once saved the receipt ,tool bar delete button has enable.", test, test1);
			Step_Start(28, "click the delete button -system has validate -enter the remarks", test, test1);

			click(driver, Delete_button_toolBar);

			waitForPopup(driver, popup_Message, enterRemarksPopup);

			String actEnterRemarks_popup = getText(driver, popup_Message);

			if (actEnterRemarks_popup.equals(enterRemarksPopup)) {
				Extent_pass(driver, "Matched || Expected Popup : " + enterRemarksPopup + " || Actual popup : "
						+ actEnterRemarks_popup, test, test1);
				System.out.println("Matched || Expected Popup : " + enterRemarksPopup + " || Actual popup : "
						+ actEnterRemarks_popup);

				Step_End(28, "click the delete button -system has validate -enter the remarks", test, test1);
				Step_Start(29, "click ok", test, test1);

				click(driver, reciept_Popup_Ok);

				Step_End(29, "click ok", test, test1);
			} else {
				System.out.println("Not Matched || Expected Popup : " + enterRemarksPopup + " || Actual popup : "
						+ actEnterRemarks_popup);
				Extent_fail(driver, "Not Matched || Expected Popup : " + enterRemarksPopup + " || Actual popup : "
						+ actEnterRemarks_popup, test, test1);

			}

			Step_Start(30, "enter the remarks ", test, test1);

			waitForElement(driver, reciept_remarks_TextArea);
			sendKeys(driver, reciept_remarks_TextArea, receiptRemark);

			Step_End(30, "enter the remarks ", test, test1);
			Step_Start(31, "click the delete buton", test, test1);

			waitForElement(driver, Delete_button_toolBar);
			click(driver, Delete_button_toolBar);

			Step_End(31, "click the delete buton", test, test1);
			Step_Start(32, "system has validate - Are you sure you want to delete ? \r\n No Yes", test, test1);

			waitForPopup(driver, popup_Message, wantToDeletePopup);

			String actWantToDelete_popup = getText(driver, popup_Message);
			if (actWantToDelete_popup.equals(wantToDeletePopup)) {
				Extent_pass(driver, "Matched || Expected Popup : " + wantToDeletePopup + " || Actual popup : "
						+ actWantToDelete_popup, test, test1);
				System.out.println("Matched || Expected Popup : " + wantToDeletePopup + " || Actual popup : "
						+ actWantToDelete_popup);

				Step_End(32, "system has validate - Are you sure you want to delete ? \r\n No Yes", test, test1);
				Step_Start(33, "click the yes button", test, test1);

				click(driver, reciept_Popup_Yes);

				Step_End(33, "click the yes button", test, test1);

			} else {
				System.out.println("Not Matched || Expected Popup : " + wantToDeletePopup + " || Actual popup : "
						+ actWantToDelete_popup);
				Extent_fail(driver, "Not Matched || Expected Popup : " + wantToDeletePopup + " || Actual popup : "
						+ actWantToDelete_popup, test, test1);

			}

			Step_Start(34, "Receipt cancelled-receipt no showing red color", test, test1);

			waitForPopup(driver, popup_Message, cancelledPopup);

			String actDeleted_popup = getText(driver, popup_Message);
			if (actDeleted_popup.equals(cancelledPopup)) {
				Extent_pass(driver,
						"Matched || Expected Popup : " + cancelledPopup + " || Actual popup : " + actDeleted_popup,
						test, test1);
				System.out.println(
						"Matched || Expected Popup : " + cancelledPopup + " || Actual popup : " + actDeleted_popup);
				click(driver, reciept_Popup_Ok);
			} else {
				System.out.println(
						"Not Matched || Expected Popup : " + cancelledPopup + " || Actual popup : " + actDeleted_popup);
				Extent_fail(driver,
						"Not Matched || Expected Popup : " + cancelledPopup + " || Actual popup : " + actDeleted_popup,
						test, test1);

			}

			waitForElement(driver, recieptNo_Textfield);
			String actualCancelledColor = getTextBackgroundColor(driver, recieptNo_Textfield);

			String actual_cancel_color = getColorName(actualCancelledColor);

			String actual_cancel_colour = getColorName(actual_cancel_color);
			if (actual_cancel_colour.equalsIgnoreCase(redColorCode)) {
				System.out.println("Canceled receipt numbers showing in expected color || Expected color was : "
						+ redColorCode + " || Actual color was : " + actual_cancel_colour);
				Extent_pass(driver, "Canceled receipt numbers showing in expected color || Expected color was : "
						+ redColorCode + " || Actual color was : " + actual_cancel_colour, test, test1);
			} else {
				System.out.println("Canceled receipt numbers are not showing as expected color || Expected color was : "
						+ redColorCode + " || Actual color was : " + actual_cancel_colour);
				Extent_fail(driver,
						"Canceled receipt numbers are not showing as expected color || Expected color was : "
								+ redColorCode + " || Actual color was : " + actual_cancel_colour,
						test, test1);
			}

			Step_End(34, "Receipt cancelled-receipt no showing red color", test, test1);

		}

		if (payment_Mode.equals("Wire Transfer")) {

			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
			moduleNavigate(driver, Cheque_module);
			Step_End(22, "open the cheque realisation module", test, test1);

			waitForElement(driver, search_Icon_Cheque_Real);
			click(driver, search_Icon_Cheque_Real);

			Step_Start(23, "once retrive the receipt no in cheque realization module", test, test1);

			globalValueSearchWindow(driver, GlobalSearchDropdownCondition, Global_search_value_Receipt_No,
					retrieved_Receipt_Number, "", "", "", "");

			Step_End(23, "once retrive the receipt no in cheque realization module", test, test1);

			Step_Start(24, "select  the row  in below grid", test, test1);

			formatLocatorClick(driver, CR_click_Checkbox_With_Receipt_Number, retrieved_Receipt_Number);

			Step_End(24, "select  the row  in below grid", test, test1);

			Step_Start(25, "clcik the delete in toolbar.", test, test1);

			waitForElement(driver, delete_Btn_Cheque_Real);
			click(driver, delete_Btn_Cheque_Real);

			Step_End(25, "clcik the delete in toolbar.", test, test1);

			Step_Start(26, "Do you want to Reset? YES or NO", test, test1);

			waitForPopup(driver, popup_Message, reset_Popup_Expected);
			String reset_Popup_Actual = getText(driver, popup_Message).trim();

			if (reset_Popup_Actual.equals(reset_Popup_Expected)) {

				System.out.println("MATCHED || EXPECTED RESET POPUP IS : " + reset_Popup_Expected
						+ "ACTUAL RESET POPUP IS :" + reset_Popup_Actual);
				Extent_pass(driver, "MATCHED || EXPECTED RESET POPUP IS : " + reset_Popup_Expected
						+ "ACTUAL RESET POPUP IS :" + reset_Popup_Actual, test, test1);
			} else {
				System.out.println("NOT MATCHED || EXPECTED RESET POPUP IS : " + reset_Popup_Expected
						+ "ACTUAL RESET POPUP IS :" + reset_Popup_Actual);
				Extent_fail(driver, "NOT MATCHED || EXPECTED RESET POPUP IS : " + reset_Popup_Expected
						+ "ACTUAL RESET POPUP IS :" + reset_Popup_Actual, test, test1);

			}

			Step_End(26, "Do you want to Reset? YES or NO", test, test1);

			Step_Start(27, "Click the yes", test, test1);

			waitForElement(driver, popup_Message_Yes_Button);
			click(driver, popup_Message_Yes_Button);

			Step_End(27, "Click the yes", test, test1);

			Step_Start(28, "system has validate -Reversed Sucessfully.", test, test1);

			waitForPopup(driver, popup_Message, reversed_successful_Expected);
			String reversed_Success_Actual = getText(driver, popup_Message).trim();

			if (reversed_Success_Actual.equals(reversed_successful_Expected)) {

				System.out.println("MATCHED || EXPECTED REVERSED SUCCESS POPUP " + reversed_successful_Expected
						+ " ACTUAL REVERSED SUCCESS POPUP " + reversed_Success_Actual);
				Extent_pass(driver, "MATCHED || EXPECTED REVERSED SUCCESS POPUP " + reversed_successful_Expected
						+ " ACTUAL REVERSED SUCCESS POPUP " + reversed_Success_Actual, test, test1);
			} else {
				System.out.println("Not MATCHED || EXPECTED REVERSED SUCCESS POPUP " + reversed_successful_Expected
						+ " ACTUAL REVERSED SUCCESS POPUP " + reversed_Success_Actual);
				Extent_fail(driver, "Not MATCHED || EXPECTED REVERSED SUCCESS POPUP " + reversed_successful_Expected
						+ " ACTUAL REVERSED SUCCESS POPUP " + reversed_Success_Actual, test, test1);

			}
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);

			Step_End(28, "system has validate -Reversed Sucessfully.", test, test1);

			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);

			// switch to receipt module

			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);

			scrollTop(driver);
			moduleNavigate(driver, Module_Receipt);

			Step_Start(29, "retrive the receipt no in receipt module", test, test1);

			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);

			globalValueSearchWindow(driver, GlobalSearchDropdownCondition, Global_search_value_Receipt_Number, retrieved_Receipt_Number, "",
					"", "", "");

			Step_End(29, "retrive the receipt no in receipt module", test, test1);

			Step_Start(30,
					"tool bar delete button has enableii.click the delete button -system has validate -enter the remarks iii.click ok || "
							+ " || iv.enter the remarks ||" + "|| v.click the delete buton || "
							+ "|| vi.system has validate - Are you sure you want to delete ? ||" + "|| No Yes || "
							+ "|| vii.click the yes button ||"
							+ "|| viii.Receipt cancelled-receipt no showing red color ||",
					test, test1);

			Step_Start(31, "click the delete button", test, test1);

			waitForElement(driver, Delete_button_toolBar);
			click(driver, Delete_button_toolBar);

			Step_End(31, "click the delete button", test, test1);

			Step_Start(32, "system has validate -enter the remarks", test, test1);

			waitForPopup(driver, popup_Message, enter_remarks_Exp);
			String enter_Remarks_Actual = getText(driver, popup_Message).trim();

			if (enter_remarks_Exp.equals(enter_Remarks_Actual)) {

				System.out.println("MATCHED || EXPECTED REMARKS POPUP -> " + enter_remarks_Exp
						+ "ACTUAL REMARKS POPUP -> " + enter_Remarks_Actual);
				Extent_pass(driver, "MATCHED || EXPECTED REMARKS POPUP -> " + enter_remarks_Exp
						+ "ACTUAL REMARKS POPUP -> " + enter_Remarks_Actual, test, test1);
				Step_Start(33, "click ok", test, test1);

				click(driver, popup_Message_Ok_Button);

				Step_End(33, "click ok", test, test1);

			} else {
				System.out.println("NOT MATCHED || EXPECTED REMARKS POPUP -> " + enter_remarks_Exp
						+ "ACTUAL REMARKS POPUP -> " + enter_Remarks_Actual);
				Extent_fail(driver, "NOT MATCHED || EXPECTED REMARKS POPUP -> " + enter_remarks_Exp
						+ "ACTUAL REMARKS POPUP -> " + enter_Remarks_Actual, test, test1);

			}

			Step_End(32, "system has validate -enter the remarks", test, test1);

			Step_Start(34, "enter the remarks ", test, test1);

			waitForElement(driver, receipt_Remarks_Textarea);
			sendKeys(driver, receipt_Remarks_Textarea, receipt_remarks_data);

			Step_End(34, "enter the remarks ", test, test1);

			Step_Start(35, "click the delete buton ", test, test1);

			waitForElement(driver, Delete_button_toolBar);
			click(driver, Delete_button_toolBar);

			Step_End(35, "click the delete buton ", test, test1);

			Step_Start(36, "system has validate - Are you sure you want to delete ? ", test, test1);

			waitForPopup(driver, popup_Message, delete_popup_final);
			String delete_popup_final_actual = getText(driver, popup_Message).trim();

			if (delete_popup_final_actual.equals(delete_popup_final)) {

				System.out.println("MATCHED || EXPECTED DELETE POPUP -> " + delete_popup_final
						+ "ACTUAL DELETE POPUP -> " + delete_popup_final_actual);
				Extent_pass(driver, "MATCHED || EXPECTED DELETE POPUP -> " + delete_popup_final
						+ "ACTUAL DELETE POPUP -> " + delete_popup_final_actual, test, test1);
				click(driver, popup_Message_Yes_Button);

			} else {

				System.out.println("NOT MATCHED || EXPECTED DELETE POPUP -> " + delete_popup_final
						+ "ACTUAL DELETE POPUP -> " + delete_popup_final_actual);
				Extent_fail(driver, "NOT MATCHED || EXPECTED DELETE POPUP -> " + delete_popup_final
						+ "ACTUAL DELETE POPUP -> " + delete_popup_final_actual, test, test1);
			}

			Step_End(36, "system has validate - Are you sure you want to delete ? ", test, test1);

			Step_Start(37, "click the yes button ", test, test1);

			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);

			Step_End(37, "click the yes button ", test, test1);

			Step_Start(38, "Receipt cancelled-receipt no showing red color ", test, test1);

			waitForElement(driver, receipt_Num_Txtfield);
			String colour_After_Delete = getTextBackgroundColor(driver, receipt_Num_Txtfield);

			String actual_colour_delete = getColorName(colour_After_Delete).trim();

			if (actual_colour_delete.equals(redColorCode)) {

				System.out.println("MATCHED || EXPECTED COLOUR AFTER DELETE  -> " + redColorCode
						+ " ACTUAL COLOUR DELETE  -> " + actual_colour_delete);
				Extent_pass(driver, "MATCHED || EXPECTED COLOUR AFTER DELETE -> " + redColorCode
						+ " ACTUAL COLOUR DELETE -> " + actual_colour_delete, test, test1);

			} else {

				System.out.println("NOT MATCHED || EXPECTED COLOUR AFTER DELETE  -> " + redColorCode
						+ " ACTUAL COLOUR DELETE  -> " + actual_colour_delete);
				Extent_fail(driver, "NOT MATCHED || EXPECTED COLOUR AFTER DELETE -> " + redColorCode
						+ " ACTUAL COLOUR DELETE -> " + actual_colour_delete, test, test1);

			}
			Step_End(38, "Receipt cancelled-receipt no showing red color ", test, test1);

			Step_End(30,
					"\"tool bar delete button has enableii.click the delete button -system has validate -enter the remarks iii.click ok || \" +\" || iv.enter the remarks ||\"+ \"|| v.click the delete buton || \"+ \"|| vi.system has validate - Are you sure you want to delete ? ||\"+ \"|| No Yes || \"+ \"|| vii.click the yes button ||\"+ \"|| viii.Receipt cancelled-receipt no showing red color ||\"",
					test, test1);

			Extent_completed(testcase_Name, test, test1);

		}

	}

}
