package LRP_Import_Invoice_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;


import locators.Receipt_Locators;

public class TC_Import_Invoice_SC034 extends Keywords {

	public void Import_Invoice_SC034(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Import_Invoice_SC034";
		
		


		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String Receipt_Module = Excel_data.get("Receipt_Module");
		String Module_ImportInvoice = Excel_data.get("Module_ImportInvoice");
		String BL_Filter_Type = Excel_data.get("BL_Filter_Type");
		String BL_Condition = Excel_data.get("BL_Condition");
		String BL_Number_input = Excel_data.get("BL_Number_input");
		String Invoice_Table_Headers = Excel_data.get("Invoice_Table_Headers");
		String globalSearchFilterOption_Receipt = Excel_data.get("globalSearchFilterOption_Receipt");
		String Mode_Select = Excel_data.get("Mode_Select");
		String Number_Input = Excel_data.get("Number_Input");
		String Payable_At_Select = Excel_data.get("Payable_At_Select");
		String Bank_Name_Input = Excel_data.get("Bank_Name_Input");
		String conditionFilter = Excel_data.get("conditionFilter");
		String Amount_Input = Excel_data.get("Amount_Input");
		String currency_Value = Excel_data.get("currency_Value");
		String deposit_bank = Excel_data.get("deposit_bank");
		String Receipt_Save_Popup_Msg = Excel_data.get("Receipt_Save_Popup_Msg");
		String Cheque_module = Excel_data.get("Cheque_module");
		String Global_search_value_Receipt_No = Excel_data.get("Global_search_value_Receipt_No");
		String reset_Popup_Expected = Excel_data.get("reset_Popup_Expected").trim();
		String reversed_successful_Expected = Excel_data.get("reversed_successful_Expected").trim();
		String mode_Type = Excel_data.get("mode_Type");
		String Global_search_value_Receipt_Number = Excel_data.get("Global_search_value_Receipt_Number");
		String enter_remarks_Exp = Excel_data.get("enter_remarks_Exp");
		String delete_popup_final = Excel_data.get("delete_popup_final").trim();
		String colour_after_delete_Exp = Excel_data.get("colour_after_delete_Exp").trim();
		String receipt_remarks_data = Excel_data.get("receipt_remarks_data");
		String InvoiceReversal_Module = Excel_data.get("InvoiceReversal_Module");
		String Select_search_value_Reversal = Excel_data.get("Select_search_value_Reversal");
		String invoiceReversalRemarks = Excel_data.get("invoiceReversalRemarks");
		String invoiceReversedPopup = Excel_data.get("invoiceReversedPopup").trim();
		String Save_Receipt_issuedColour_Act = Excel_data.get("Save_Receipt_issuedColour_Act");
		String BankName_Header = Excel_data.get("BankName_Header");
		String Currency_Header = Excel_data.get("Currency_Header");
		String DepositBankName_Header = Excel_data.get("DepositBankName_Header");

		navigateUrl(driver, url);

		Extent_Start(testcase_Name, test, test1);

		// Login
		LRP_Login(driver, Username, Password);

		// Switch Agency
		verifyMainMenu(driver);

		Step_Start(1, "switch to agency ", test, test1);
		SwitchProfile(driver, AgencyUser);
		Step_End(1, "switch to agency ", test, test1);

		moduleNavigate(driver, Module_ImportInvoice);

		newButton(driver);

		waitForDisplay(driver, By_BL_Number_Btn);
		click(driver, By_BL_Number_Btn);
		waitForElement(driver, bl_Search_Button_IN);
		click(driver, bl_Search_Button_IN);

		globalValueSearchWindow(driver, BL_Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

		waitForElement(driver, issued_Button);
		click(driver, issued_Button);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		List<Map<String, String>> invoice_Tabledata = getTableData(driver, importInvoice_Table_Header,
				importInvoice_Table_Row);

		String Invoice_Number = getFirstRowValueByHeaderFromTableData(invoice_Tabledata, Invoice_Table_Headers);
		System.out.println("Invoice_Number :" + Invoice_Number);

		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);

		Step_Start(2, "open the receipt module", test, test1);

		moduleNavigate(driver, Receipt_Module);

		Step_End(2, "open the receipt module", test, test1);

		Step_Start(3, "click the new button", test, test1);

		newButton(driver);

		Step_End(3, "click the new button", test, test1);

		Step_Start(4, "select the customer in customer name field", test, test1);

		waitForElement(driver, receipt_Customer_Name_SearchBtn);
		click(driver, receipt_Customer_Name_SearchBtn);

		globalValueSearchWindow(driver, BL_Condition, globalSearchFilterOption_Receipt, Invoice_Number, "", "", "", "");

		Step_End(4, "select the customer in customer name field", test, test1);

		Step_Start(5,
				"customer details has to be shown in payer ,payername ,customer ,payer address and total outstanding balance showing in total outstanding balance",
				test, test1);

		waitForElement(driver, receipt_Customer_Name);
		String customer_Name = getAttribute(driver, receipt_Customer_Name, "value");
		System.out.println("Customer Name: " + customer_Name);

		waitForElement(driver, receipt_Address_Field);
		String Address = getText(driver, receipt_Address_Field);
		System.out.println("Address : " + Address);

		waitForElement(driver, receipt_Payer_Code);
		String Payer_code = getAttribute(driver, receipt_Payer_Code, "value");
		System.out.println("Payer code :" + Payer_code);

		waitForElement(driver, receipt_Payer_Name);
		String Payer_Name = getAttribute(driver, receipt_Payer_Name, "value");
		System.out.println("Payer Name :" + Payer_Name);

		waitForElement(driver, Total_Outstanding_Amount);
		String Total_Outstanding_amount = getAttribute(driver, Total_Outstanding_Amount, "value");
		System.out.println("Total_Outstanding_amount :" + Total_Outstanding_amount);
		Step_End(5,
				"customer details has to be shown in payer ,payername ,customer ,payer address and total outstanding balance showing in total outstanding balance",
				test, test1);

		Step_Start(6, "go to the invoice and receipts column that customer based invoice details has shown", test,
				test1);
		scrollBottom(driver);

		waitForElement(driver, InvoiceAndReceipt_Tab);
		click(driver, InvoiceAndReceipt_Tab);

		waitForElement(driver, invoice_and_Payment_Select_all_Checkbox);
		click(driver, invoice_and_Payment_Select_all_Checkbox);

		waitForElement(driver, BL_Text_Field);
		click(driver, BL_Text_Field);
		sendKeys(driver, BL_Text_Field, BL_Number_input);

		waitForElement(driver, grid_checkbox);
		click(driver, grid_checkbox);

		waitForElement(driver, remove_Button);
		click(driver, remove_Button);

		waitForPopup(driver, popup_Message, "Confirmation popup for remove");

		waitForElement(driver, popup_Message_Yes_Button);
		click(driver, popup_Message_Yes_Button);

		Step_End(6, "go to the invoice and receipts column that customer based invoice details has shown", test, test1);

		Step_Start(7, "go to the payment details", test, test1);

		waitForElement(driver, receipt_Payment_Details_Tab);
		click(driver, receipt_Payment_Details_Tab);

		Step_End(7, "go to the payment details", test, test1);

		Step_Start(8, "select the wire transfer in mode drop downfield", test, test1);

		waitForElement(driver, receipt_Mode_dropdown);
		click(driver, receipt_Mode_dropdown);
		String mode_select = String.format(Receipt_Locators.receipt_Mode_Select, Mode_Select);

		waitForElement(driver, mode_select);
		click(driver, mode_select);

		Step_End(8, "select the wire transfer in mode drop downfield", test, test1);

		Step_Start(9, "enter the number in number field", test, test1);
		waitForElement(driver, receipt_Number_TF);
		sendKeys(driver, receipt_Number_TF, Number_Input);
		Step_End(9, "enter the number in number field", test, test1);

		if (!Payable_At_Select.equals("")) {
			Step_Start(10, "select the payable at ", test, test1);

			waitForElement(driver, receipt_Payable_At_Dropdown);
			click(driver, receipt_Payable_At_Dropdown);
			String payable_at_select = String.format(Receipt_Locators.receipt_Payable_At_Select, Payable_At_Select);
			waitForElement(driver, payable_at_select);
			Step_End(10, "select the payable at ", test, test1);
		}

		if (!Bank_Name_Input.equals("")) {
			Step_Start(11, "Bank_Name_Input", test, test1);

			waitForElement(driver, receipt_Bank_Search_Button);
			click(driver, receipt_Bank_Search_Button);

			twoColumnSearchWindow(driver, BankName_Header, conditionFilter, Bank_Name_Input);

			Step_End(11, "Bank_Name_Input", test, test1);
		}

		if (!currency_Value.equals("")) {

			waitForElement(driver, receipt_Currency_Search_Button);
			click(driver, receipt_Currency_Search_Button);

			twoColumnSearchWindow(driver, Currency_Header, conditionFilter, currency_Value);
		}

		if (!Amount_Input.equals("")) {

			waitForElement(driver, receipt_Amount_TF);
			clearAndType(driver, receipt_Amount_TF, Amount_Input);
			waitForElement(driver, receipt_Amount_TF);
			click(driver, receipt_Amount_TF);

			waitForElement(driver, receipt_Roe_TF);
			String roe_Value = getAttribute(driver, receipt_Roe_TF, "value");
			System.out.println("Roe :" + roe_Value);

			click(driver, receipt_Roe_TF);

			waitForElement(driver, receipt_Amount_Fetched_TF);
			String amount_Fetched = getAttribute(driver, receipt_Amount_Fetched_TF, "value");
			System.out.println("automatically amount fected based on amount: " + amount_Fetched);

		}

		if (!deposit_bank.equals("")) {
			Step_Start(12, "select the deposit bank in deposit bank search field", test, test1);

			waitForElement(driver, deposit_Bank_Search_Icon);
			click(driver, deposit_Bank_Search_Icon);

			twoColumnSearchWindow(driver, DepositBankName_Header, conditionFilter, deposit_bank);

			Step_End(12, "select the deposit bank in deposit bank search field", test, test1);
		}

		Step_Start(13, "click the add button ", test, test1);
		waitForElement(driver, receipt_Add_Button);
		click(driver, receipt_Add_Button);
		Step_End(13, "click the add button ", test, test1);

		Step_Start(14, "go to the invoice and receipts column", test, test1);
		waitForElement(driver, invoiceAndReceipt_Tab);
		click(driver, invoiceAndReceipt_Tab);
		Step_End(14, "go to the invoice and receipts column", test, test1);
		Step_Start(15, "click the select all button", test, test1);
		waitForElement(driver, invoice_and_Payment_Select_all_Checkbox);
		Step_End(15, "click the select all button", test, test1);

		Step_Start(16, "select the allocate button ", test, test1);
		waitForElement(driver, allocate_Btn);
		click(driver, allocate_Btn);
		Step_End(16, "select the allocate button ", test, test1);

		scrollTop(driver);
		scrollTop(driver);
		Step_Start(17, "click the save button in tool bar", test, test1);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		Step_End(17, "click the save button in tool bar", test, test1);

		Step_Start(18, "receipt was saved and system has validate Auto Realization and Receipt Successfully saved",
				test, test1);

		waitForPopup(driver, popup_Message, reset_Popup_Expected);
		String save_Popup = getText(driver, popup_Message);

		if (Receipt_Save_Popup_Msg.equals(save_Popup)) {

			Extent_pass(driver,
					"Matched || Expected Popup : " + Receipt_Save_Popup_Msg + " || Actual Popup : " + save_Popup, test,
					test1);
			System.out.println(
					"Matched || Expected Popup : " + Receipt_Save_Popup_Msg + " || Actual Popup : " + save_Popup);

		} else {
			System.out.println(
					"Not Matched || Expected Popup : " + Receipt_Save_Popup_Msg + " || Actual Popup : " + save_Popup);
			Extent_fail(driver,
					"Not Matched || Expected Popup : " + Receipt_Save_Popup_Msg + " || Actual Popup : " + save_Popup,
					test, test1);
		}
		waitForElement(driver, receipt_Popup_Ok_Button);
		click(driver, receipt_Popup_Ok_Button);

		Step_End(18, "receipt was saved and system has validate Auto Realization and Receipt Successfully saved", test,
				test1);

		Step_Start(19,
				"receipt number field -newly receipt number generated and showing green color.--copy the receipt no",
				test, test1);
		waitForElement(driver, receipt_Num_field);
		String Generated_Receipt_No = getAttribute(driver, receipt_Num_field, "value");
		System.out.println("New receipt number generated :" + Generated_Receipt_No);

		waitForElement(driver, receipt_Num_field);
		String Receipt_Num_Background_Colour = getTextBackgroundColor(driver, receipt_Num_field);
		System.out.println("New receipt number generated colour :" + Receipt_Num_Background_Colour);

		String Save_Receipt_issuedColour_Exp = getColorName(Receipt_Num_Background_Colour);

		System.out.println("issuedColour_R :" + Save_Receipt_issuedColour_Exp);

		if (Save_Receipt_issuedColour_Exp.equals(Save_Receipt_issuedColour_Act)) {

			System.out.println("Newly generated receipt numbers showing in expected color || Expected color was : "
					+ Save_Receipt_issuedColour_Act + " || Actual color was : " + Save_Receipt_issuedColour_Exp);
			Extent_pass(driver,
					"Newly generated receipt numbers showing in expected color || Expected color was : "
							+ Save_Receipt_issuedColour_Act + " || Actual color was : " + Save_Receipt_issuedColour_Exp,
					test, test1);
		} else {
			System.out.println("Newly generated receipt numbers not showing in expected color || Expected color was : "
					+ Save_Receipt_issuedColour_Act + " || Actual color was : " + Save_Receipt_issuedColour_Exp);
			Extent_fail(driver,
					"Newly generated receipt numbers not showing in expected color || Expected color was : "
							+ Save_Receipt_issuedColour_Act + " || Actual color was : " + Save_Receipt_issuedColour_Exp,
					test, test1);
		}

		Step_End(19,
				"receipt number field -newly receipt number generated and showing green color.--copy the receipt no",
				test, test1);

		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);

		if (Mode_Select.equalsIgnoreCase(mode_Type)) {
			Step_Start(20, "open the cheque realization module", test, test1);
			moduleNavigate(driver, Cheque_module);
			Step_End(20, "open the cheque realization module", test, test1);

			Step_Start(21, "retrieve the receipt no in cheque realization module ---data fetched from receipt module",
					test, test1);
			waitForElement(driver, search_Icon_Cheque_Real);
			click(driver, search_Icon_Cheque_Real);

			globalValueSearchWindow(driver, BL_Condition, Global_search_value_Receipt_No, Generated_Receipt_No, "", "",
					"", "");

			Step_End(21, "retrieve the receipt no in cheque realization module ---data fetched from receipt module",
					test, test1);

			Step_Start(22, "-the system has automatically realized the receipt in cheque realization module.", test,
					test1);

			formatLocatorClick(driver, CR_click_Checkbox_With_Receipt_Number, Generated_Receipt_No);

			waitForElement(driver, delete_Btn_Cheque_Real);
			click(driver, delete_Btn_Cheque_Real);

			waitForPopup(driver, popup_Message, reset_Popup_Expected);
			String reset_Popup_Actual = getText(driver, popup_Message).trim();

			if (reset_Popup_Actual.equals(reset_Popup_Expected)) {

				System.out.println("MATCHED || EXPECTED RESET POPUP IS : " + reset_Popup_Expected
						+ "ACTUAL RESET POPUP IS :" + reset_Popup_Actual);
				Extent_pass(driver, "MATCHED || EXPECTED RESET POPUP IS : " + reset_Popup_Expected
						+ "ACTUAL RESET POPUP IS :" + reset_Popup_Actual, test, test1);
			} else {
				System.out.println("NOT MATCHED || EXPECTED RESET POPUP IS : " + reset_Popup_Expected
						+ " ACTUAL RESET POPUP IS :" + reset_Popup_Actual);
				Extent_fail(driver, "NOT MATCHED || EXPECTED RESET POPUP IS : " + reset_Popup_Expected
						+ " ACTUAL RESET POPUP IS :" + reset_Popup_Actual, test, test1);

			}

			waitForElement(driver, popup_Message_Yes_Button);
			click(driver, popup_Message_Yes_Button);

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

			Step_End(22, "-the system has automatically realized the receipt in cheque realization module.", test,
					test1);

			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);

		}

		Step_Start(23, "open Receipt Module", test, test1);
		moduleNavigate(driver, Receipt_Module);
		Step_End(23, "open Receipt Module", test, test1);

		Step_Start(24, "once retrieve the receipt no", test, test1);
		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);

		globalValueSearchWindow(driver, BL_Condition, Global_search_value_Receipt_Number, Generated_Receipt_No, "", "",
				"", "");

		Step_End(24, "once retrieve the receipt no", test, test1);

		Step_Start(25, "click the delete in toolbar", test, test1);

		waitForElement(driver, Delete_button_toolBar);
		click(driver, Delete_button_toolBar);

		Step_End(25, "click the delete in toolbar", test, test1);

		Step_Start(26, "system has validate -enter the remarks", test, test1);

		waitForPopup(driver, popup_Message, enter_remarks_Exp);
		String enter_Remarks_Actual = getText(driver, popup_Message).trim();

		if (enter_remarks_Exp.equals(enter_Remarks_Actual)) {

			System.out.println("MATCHED || EXPECTED REMARKS POPUP -> " + enter_remarks_Exp + "ACTUAL REMARKS POPUP -> "
					+ enter_Remarks_Actual);
			Extent_pass(driver, "MATCHED || EXPECTED REMARKS POPUP -> " + enter_remarks_Exp + "ACTUAL REMARKS POPUP -> "
					+ enter_Remarks_Actual, test, test1);

			click(driver, popup_Message_Ok_Button);

		} else {
			System.out.println("NOT MATCHED || EXPECTED REMARKS POPUP -> " + enter_remarks_Exp
					+ "ACTUAL REMARKS POPUP -> " + enter_Remarks_Actual);
			Extent_fail(driver, "NOT MATCHED || EXPECTED REMARKS POPUP -> " + enter_remarks_Exp
					+ "ACTUAL REMARKS POPUP -> " + enter_Remarks_Actual, test, test1);

		}
		Step_End(26, "system has validate -enter the remarks", test, test1);

		Step_Start(27, "enter the remarks", test, test1);

		waitForElement(driver, receipt_Remarks_Textarea);
		sendKeys(driver, receipt_Remarks_Textarea, receipt_remarks_data);

		Step_End(27, "enter the remarks", test, test1);

		Step_Start(28, "click the delete button", test, test1);

		waitForElement(driver, Delete_button_toolBar);
		click(driver, Delete_button_toolBar);
		Step_End(28, "click the delete button", test, test1);

		Step_Start(29, "system has validate - Are you sure you want to delete ?", test, test1);

		waitForPopup(driver, popup_Message, delete_popup_final);
		String delete_popup_final_actual = getText(driver, popup_Message).trim();

		if (delete_popup_final_actual.equals(delete_popup_final)) {

			System.out.println("MATCHED || EXPECTED DELETE POPUP -> " + delete_popup_final + " ACTUAL DELETE POPUP -> "
					+ delete_popup_final_actual);
			Extent_pass(driver, "MATCHED || EXPECTED DELETE POPUP -> " + delete_popup_final + " ACTUAL DELETE POPUP -> "
					+ delete_popup_final_actual, test, test1);
			click(driver, popup_Message_Yes_Button);

		} else {

			System.out.println("NOT MATCHED || EXPECTED DELETE POPUP -> " + delete_popup_final
					+ " ACTUAL DELETE POPUP -> " + delete_popup_final_actual);
			Extent_fail(driver, "NOT MATCHED || EXPECTED DELETE POPUP -> " + delete_popup_final
					+ " ACTUAL DELETE POPUP -> " + delete_popup_final_actual, test, test1);
		}
		Step_End(29, "system has validate - Are you sure you want to delete ?", test, test1);

		Step_Start(30, "click ok", test, test1);

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);
		Step_End(30, "click ok", test, test1);

		Step_Start(31, "Receipt canceled-receipt no showing red color", test, test1);

		waitForElement(driver, receipt_Num_Txtfield);
		String colour_After_Delete = getTextBackgroundColor(driver, receipt_Num_Txtfield);
		String issuedColour = getColorName(colour_After_Delete);

		System.out.println(issuedColour);

		if (issuedColour.equals(colour_after_delete_Exp)) {

			System.out.println("MATCHED || EXPECTED COLOUR AFTER DELETE  -> " + issuedColour
					+ " ACTUAL COLOUR DELETE  -> " + colour_After_Delete);
			Extent_pass(driver, "MATCHED || EXPECTED COLOUR AFTER DELETE -> " + issuedColour
					+ " ACTUAL COLOUR DELETE -> " + colour_After_Delete, test, test1);

		} else {

			System.out.println("NOT MATCHED || EXPECTED COLOUR AFTER DELETE  -> " + issuedColour
					+ " ACTUAL COLOUR DELETE  -> " + colour_After_Delete);
			Extent_fail(driver, "NOT MATCHED || EXPECTED COLOUR AFTER DELETE -> " + issuedColour
					+ " ACTUAL COLOUR DELETE -> " + colour_After_Delete, test, test1);

		}

		Step_End(31, "Receipt canceled-receipt no showing red color", test, test1);

		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);

		moduleNavigate(driver, InvoiceReversal_Module);

		newButton(driver);

		waitForElement(driver, invoiceNo_SearchButton);
		click(driver, invoiceNo_SearchButton);

		globalValueSearchWindow(driver, BL_Condition, Select_search_value_Reversal, BL_Number_input, "", "", "", "");

		waitForElement(driver, invoiceReversal_Show_Button);
		click(driver, invoiceReversal_Show_Button);

		waitForElement(driver, invoiceReversal_Table_Rows);
		click(driver, invoiceReversal_Table_Rows);
		click(driver, invoiceReversal_Remarks_TextArea);
		sendKeys(driver, invoiceReversal_Remarks_TextArea, invoiceReversalRemarks);

		scrollTop(driver);
		click(driver, SaveButton_ToolBar);

		if (isDisplayed(driver, popup_Message_Yes_Button)) {
			click(driver, popup_Message_Yes_Button);
		}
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

		Extent_completed(testcase_Name, test, test1);

	}
}
