package LRP_Import_Documentation_Scripts;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Documentation_SC072 extends Keywords {

	public void Import_Documentation_SC072(WebDriver driver, ExtentTest test, ExtentTest test1,
			String selected_dataset,Map<String, String> Excel_data,String url) {
		String testcase_Name = "TC_Import_Documentation_SC072";
		
		


		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String ImportDocumentationModule = Excel_data.get("ImportDocumentationModule");
		String BL_Condition = Excel_data.get("BL_Condition");
		String BL_Num = Excel_data.get("BL_Num");
		String Delivery_saved_Popup_Value = Excel_data.get("Delivery_saved_Popup_Value");
		String Terminal = Excel_data.get("Terminal");
		String Label_Select_1 = Excel_data.get("Label_Select_1");
		String Label_Select_2 = Excel_data.get("Label_Select_2");
		String Local_Check_Box_Select = Excel_data.get("Local_Check_Box_Select");
		String Transhipment_Check_Box_Select = Excel_data.get("Transhipment_Check_Box_Select");
		String BL_Retrive_Option = Excel_data.get("BL_Retrive_Option");
		String Port = Excel_data.get("Port");
		String Service = Excel_data.get("Service");
		String Vessel = Excel_data.get("Vessel");
		String Voyage = Excel_data.get("Voyage");
		String Bound = Excel_data.get("Bound");
		String DO_Date_Input = Excel_data.get("DO_Date_Input");
		String NewImportDocumentationPopup = Excel_data.get("NewImportDocumentationPopup");
		String Select_Search_Type_Import_Doc = Excel_data.get("Select_Search_Type_Import_Doc");
		String pol_Value = Excel_data.get("pol_Value");
		String Delete_perform = Excel_data.get("Delete_perform");
		String Delivery_saved_Validation1 = Excel_data.get("Delivery_saved_Validation1");
		String Condition_Filter = Excel_data.get("Condition_Filter");
		String Pol_Header = Excel_data.get("Pol_Header");
		String BLNumber_Header = Excel_data.get("BLNumber_Header");
		String Vessel_Name_Input = Excel_data.get("Vessel_Name_Input");
		String Vessel_Name_Search = Excel_data.get("Vessel_Name_Search");
		String Vessel_Code_Input = Excel_data.get("Vessel_Code_Input");
		String Vessel_Code_Search = Excel_data.get("Vessel_Code_Search");
		String Delivery_saved_Validation = Excel_data.get("Delivery_saved_Validation");
		String Issued_colour = Excel_data.get("Issued_colour");
		String Issue_updated = Excel_data.get("Issue_updated");
		String bankname = Excel_data.get("bankname");
		String deposit_bank = Excel_data.get("deposit_bank");
		String Reciept_Search_Type = Excel_data.get("Reciept_Search_Type");
		String payment_Mode = Excel_data.get("Payment_Mode");
		String dropdownCondition = Excel_data.get("GlobalSearchDropdownCondition");
		String Reciept_Search_Currency_Code_Column_Header = Excel_data.get("Reciept_Search_Currency_Code_Column_Header");
		String number_data = Excel_data.get("number_data");
		String Search_Bank_Name_Column_Header = Excel_data.get("Search_Bank_Name_Column_Header");
		String Deposite_Bank_Name_Column_Header = Excel_data.get("Deposite_Bank_Name_Column_Header");
		String Module_Receipt = Excel_data.get("Module_Receipt");
		String Date_Validation = Excel_data.get("Date_Validation");
		String OR_Number_input = Excel_data.get("OR_Number_input");
		String delete_popup_expected = Excel_data.get("delete_popup_expected");
		String deleted_expected = Excel_data.get("deleted_expected");
		String module_Receipt = Excel_data.get("Module_Receipt");
		String receiptRemark = Excel_data.get("ReceiptRemark");
		String module_InvoiceReversal = Excel_data.get("Module_InvoiceReversal");
		String invoiceReversalRemarks = Excel_data.get("InvoiceReversalRemarks");
		String issuedInvoiceColor = Excel_data.get("IssuedInvoiceColor");
		String globalSearchFilterOption_InvoiceReversal = Excel_data.get("GlobalSearchFilterOption_InvoiceReversal");
		String globalSearchFilterOption_Receipt2 = Excel_data.get("GlobalSearchFilterOption_Receipt2");
		String receipt_Status_Filer_Data = Excel_data.get("Receipt_Status_Filer_Data");
		String globalSearchFilterOption_ChequeRealization = Excel_data.get("GlobalSearchFilterOption_ChequeRealization");
		String module_ChequeRealization = Excel_data.get("Module_ChequeRealization");
		String select_Option_1 = String.format(DropDown_Select, Label_Select_1);
		String select_Option_2 = String.format(DropDown_Select, Label_Select_2);

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);
		verifyMainMenu(driver);
//		Switch the Profile
		Step_Start(1, "Switch to agency.", test, test1);
		SwitchProfile(driver, AgencyUser);
		Step_End(1, "Switch to agency.", test, test1);

		Extent_cal(test, test1, "Import Documentation");
		Step_Start(2, "Open the import documentation module.", test, test1);
		Extent_cal(test, test1, " module_ImportDocumentation");

		moduleNavigate(driver, ImportDocumentationModule);

		Step_End(2, "Open the import documentation module.", test, test1);

		if (BL_Retrive_Option.equalsIgnoreCase("By_BL")) {

			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);
			Step_Start(3, "Load the BL in search field ", test, test1);

			globalValueSearchWindow(driver, BL_Condition, Select_Search_Type_Import_Doc, BL_Num, Vessel_Code_Search,
					Vessel_Code_Input, Vessel_Name_Search, Vessel_Name_Input);

			Step_End(2, "Open the import documentation module click on search field and enter the BL no", test, test1);

			Step_End(3, "Load the BL in search field ", test, test1);
			Step_Start(4, "All datas has to be shown ", test, test1);

			waitForDisplay(driver, BL_status_IMP_DOC);
			String BL_Value = getText(driver, BL_status_IMP_DOC);
			if (!BL_Value.equalsIgnoreCase("NEW")) {
				System.out.println("bl was already saved");
			} else {
				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);

				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
			}
			waitForElement(driver, Edit_Button_toolBar);
			if (isClickable(driver, Edit_Button_toolBar)) {
				click(driver, Edit_Button_toolBar);
			}

		} else if (BL_Retrive_Option.equalsIgnoreCase("By_Service")) {
			waitForDisplay(driver, NewButton_ToolBar);
			if (IsElementEnabled(driver, NewButton_ToolBar)) {
				click(driver, NewButton_ToolBar);
				waitForPopup(driver, popup_Message, NewImportDocumentationPopup);
				String NewImportDocumentation = getText(driver, popup_Message).trim();
				if (NewImportDocumentationPopup.equals(NewImportDocumentation)) {
					System.out.println("Matched || Expected Popup was : " + NewImportDocumentationPopup
							+ " || Actual Popup was : " + NewImportDocumentation);
					Extent_pass(driver, "Matched || Expected Popup was : " + NewImportDocumentationPopup
							+ " || Actual Popup was : " + NewImportDocumentation, test, test1);
					safeclick(driver, popup_Message_Yes_Button);
				} else {
					System.out.println("NotMatched || Expected Popup was : " + NewImportDocumentationPopup
							+ " || Actual Popup was : " + NewImportDocumentation);
					Extent_fail(driver, "NotMatched || Expected Popup was : " + NewImportDocumentationPopup
							+ " || Actual Popup was : " + NewImportDocumentation, test, test1);
				}
			}
			waitForElement(driver, ServiceInput_IMD);
			sendKeys(driver, ServiceInput_IMD, Service);

			if (!Vessel.equals("")) {
				waitForElement(driver, grid_vesselcode_IMP_DOC);
				sendKeys(driver, grid_vesselcode_IMP_DOC, Vessel);
			}
			if (!Voyage.equals("")) {
				waitForElement(driver, grid_voyagecode_IMP_DOC);
				sendKeys(driver, grid_voyagecode_IMP_DOC, Voyage);
			}
			if (!Bound.equals("")) {
				waitForElement(driver, grid_bound_IMP_DOC);
				sendKeys(driver, grid_bound_IMP_DOC, Bound);
			}
			if (!Port.equals("")) {
				scrollUsingElement(driver, grid_scroll);
				horizontalscroll(driver, grid_scroll, 100);
				waitForElement(driver, grid_portcodeIMP_DOC);
				sendKeys(driver, grid_portcodeIMP_DOC, Port);
			}
			if (!Terminal.equals("")) {
				waitForElement(driver, grid_scroll);
				scrollUsingElement(driver, grid_scroll);
				horizontalscroll(driver, grid_scroll, 500);
				click1(driver, grid_terminal_IMP_DOC);
				sendKeys(driver, grid_terminal_IMP_DOC, Terminal);
			}
			waitForElement(driver, Select_Service_Details);
			click(driver, Select_Service_Details);

			waitForElement(driver, grid_selectbtn_IMP_DOC);
			click(driver, grid_selectbtn_IMP_DOC);

			scrollTop(driver);
			if (!pol_Value.equals("")) {
				waitForElement(driver, POLSearch);
				click(driver, POLSearch);
				twoColumnSearchWindow(driver, Pol_Header, Condition_Filter, pol_Value);

			}

			waitForElement(driver, slection_Label_1);
			click(driver, slection_Label_1);
			click(driver, select_Option_1);
			click(driver, slection_Label_2);
			click(driver, select_Option_2);
			click(driver, Show_BL_Button);

			waitForElement(driver, Local_Check_Box);
			checkBox(driver, Local_Check_Box, Local_Check_Box_Select);
			waitForElement(driver, Transhipment_Check_Box);
			checkBox(driver, Transhipment_Check_Box, Transhipment_Check_Box_Select);

			waitForElement(driver, BL_SearchButton_IMP_DOC);
			click(driver, BL_SearchButton_IMP_DOC);
			twoColumnSearchWindow(driver, BLNumber_Header, Condition_Filter, BL_Num);

			waitForDisplay(driver, BL_status_IMP_DOC);
			String BL_Value = getText(driver, BL_status_IMP_DOC);
			if (!BL_Value.equalsIgnoreCase("NEW")) {
				System.out.println("bl was already saved");
			} else {
				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);

				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
			}
			waitForElement(driver, Edit_Button_toolBar);
			if (isClickable(driver, Edit_Button_toolBar)) {
				click(driver, Edit_Button_toolBar);
			}

		}

		Step_End(1, "open the import documentation and  retrieve the bill using tool bar search", test, test1);

		Step_Start(2,
				"click the save button - bl has saved in import documentation system has validate import documentation is saved",
				test, test1);

		Step_End(2,
				"click the save button - bl has saved in import documentation system has validate import documentation is saved",
				test, test1);
		Step_Start(3, "once saved the import documentation navigate to the delivery order", test, test1);

		List<String> OR_Number_value = splitAndExpand(OR_Number_input, "/");
		List<String> deposit_banks = splitAndExpand(deposit_bank, "/");
		List<String> banknames = splitAndExpand(bankname, "/");
		List<String> Invoice_Numbers = new ArrayList<>();
		List<String> Inv_Currencys = new ArrayList<>();
		List<String> Inv_Balances = new ArrayList<>();
		List<String> BL_Recipt_Numbers = new ArrayList<>();
		List<String> BL_Invoice_Numbers = new ArrayList<>();

		waitForElement(driver, Delivery_Order_Button);
		click(driver, Delivery_Order_Button);
		Step_End(3, "once saved the import documentation navigate to the delivery order", test, test1);

		Step_Start(4, "open the delivery order module and saved the delivery order.", test, test1);
		// scrollBottom(driver);
		waitForElement(driver, Delivery_Order_SelectALL_checkBox);
		click(driver, Delivery_Order_SelectALL_checkBox);
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForDisplay(driver, Popup_Message);
		String Delivery_Saved_Popup = getText(driver, Popup_Message);
		if (Delivery_Saved_Popup.equals(Delivery_saved_Validation)) {
			waitForPopup(driver, Popup_Message, Delivery_saved_Validation);
			if (Delivery_saved_Validation.equals(Delivery_Saved_Popup)) {
				System.out.println("Matched || Expected Popup was : " + Delivery_saved_Validation
						+ " || Actual Popup was : " + Delivery_Saved_Popup);
				System.out.println("***Delivery Order Saved***");
				Extent_pass(driver, "Matched || Expected Popup was : " + Delivery_saved_Validation
						+ " || Actual Popup was : " + Delivery_Saved_Popup, test, test1);

			} else {
				System.out.println("NotMatched || Expected Popup was : " + Delivery_saved_Validation
						+ " || Actual Popup was : " + Delivery_Saved_Popup);
				Extent_fail(driver, "NotMatched || Expected Popup was : " + Delivery_saved_Validation
						+ " || Actual Popup was : " + Delivery_Saved_Popup, test, test1);
			}

			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);

			waitForElement(driver, Invoice_Button);
			click(driver, Invoice_Button);

			waitForElement(driver, import_invoice_draft_button);
			click(driver, import_invoice_draft_button);

			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			Step_End(7, "in tool bar save button has enable  ", test, test1);
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);
			waitForElement(driver, Edit_Button_toolBar);
			click(driver, Edit_Button_toolBar);
			waitForElement(driver, import_Invoice_Issued_Button);
			click(driver, import_Invoice_Issued_Button);

			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			waitForPopup(driver, popup_Message, Issue_updated);

			String import_saved_act2 = getText(driver, popup_Message);
			System.out.println(import_saved_act2);

			if (Issue_updated.equals(import_saved_act2)) {

				System.out.println(
						"Matched || Expected Popup : " + Issue_updated + " || Actual Popup : " + import_saved_act2);
				Extent_pass(driver,
						"Matched || Expected Popup : " + Issue_updated + " || Actual Popup : " + import_saved_act2,
						test, test1);

			} else {
				System.out.println(
						"Not Matched || Expected Popup : " + Issue_updated + " || Actual Popup : " + import_saved_act2);

				Extent_fail(driver,
						"Not Matched || Expected Popup : " + Issue_updated + " || Actual Popup : " + import_saved_act2,
						test, test1);

			}

			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);

			Step_End(12, "Click on Save Button", test, test1);

			Step_Start(13, "above rows showing Green Color", test, test1);

			waitForElement(driver, import_invoice_first_row);
			String get_color1 = getTextBackgroundColor(driver, import_invoice_first_row);

			String Issue_color = getColorName(get_color1);
			System.out.println(Issue_color);

			if (Issued_colour.equals(Issue_color)) {

				Extent_pass(driver, "Row colors are changed as expected || Expected colour : " + Issued_colour
						+ " || Actual colour : " + Issue_color, test, test1);
				System.out.println("Row colors are changed as expected || Expected colour : " + Issued_colour
						+ " || Actual colour : " + Issue_color);

			} else {
				System.out.println("Row colors are not changed as expected || Expected colour : " + Issued_colour
						+ " || Actual colour : " + Issue_color);
				Extent_fail(driver, "Row colors are not changed as expected || Expected colour : " + Issued_colour
						+ " || Actual colour : " + Issue_color, test, test1);

			}

			Step_End(13, "above rows showing Green Color", test, test1);

			List<Map<String, String>> invoice_Table_Data = getTableData(driver, importInvoice_Table_Header,
					importInvoice_Table_Row);
			BL_Invoice_Numbers.addAll(getValuesByHeader(invoice_Table_Data, "Inv Number"));
			Inv_Currencys = getValuesByHeader(invoice_Table_Data, "Inv Currency");
			System.out.println(Inv_Currencys);
			Inv_Balances = getValuesByHeader(invoice_Table_Data, "Balance");
			System.out.println(Inv_Balances);

			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);

			waitForElement(driver, Delivery_Order_Button);
			click(driver, Delivery_Order_Button);
			Step_End(3, "once saved the import documentation navigate to the delivery order", test, test1);

			Step_Start(4, "open the delivery order module and saved the delivery order.", test, test1);
			// //scrollBottom(driver);
			waitForElement(driver, Delivery_Order_SelectALL_checkBox);
			click(driver, Delivery_Order_SelectALL_checkBox);
			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			waitForDisplay(driver, Popup_Message);
			String Delivery_Saved_Popup1 = getText(driver, Popup_Message);
			System.out.println(Delivery_Saved_Popup1);
			if (Delivery_saved_Validation1.contains(Delivery_Saved_Popup1)) {
				if (Delivery_saved_Validation1.contains(Delivery_Saved_Popup1)) {

					System.out.println("Matched || Expected Popup was : " + Delivery_saved_Validation
							+ " || Actual Popup was : " + Delivery_Saved_Popup1);
					System.out.println("***Delivery Order Saved***");
					Extent_pass(driver, "Matched || Expected Popup was : " + Delivery_saved_Validation
							+ " || Actual Popup was : " + Delivery_Saved_Popup1, test, test1);

				} else {
					System.out.println("NotMatched || Expected Popup was : " + Delivery_saved_Validation
							+ " || Actual Popup was : " + Delivery_Saved_Popup1);
					Extent_fail(driver, "NotMatched || Expected Popup was : " + Delivery_saved_Validation
							+ " || Actual Popup was : " + Delivery_Saved_Popup1, test, test1);
				}

				waitForElement(driver, Close_Current_tab);
				click(driver, Close_Current_tab);

				moduleNavigate(driver, Module_Receipt);

				List<Double> doubleList = convertStringListToDoubleList(driver, Inv_Balances);
				for (int j = 0; j < doubleList.size(); j++) {
					if (doubleList.get(j) != 0.0) {
						Step_Start(15, "Click new and click customer search field ", test, test1);
						newButton(driver);

						List<String> d_Banks = splitAndExpand(deposit_banks, ",");
						List<String> or_numberr = splitAndExpand(OR_Number_value, ",");
						List<String> Bank = splitAndExpand(banknames, ",");
						waitForElement(driver, Invoice_currency_search_Button);
						click(driver, Invoice_currency_search_Button);
						twoColumnSearchWindow(driver, Reciept_Search_Currency_Code_Column_Header, dropdownCondition,
								Inv_Currencys.get(j));
						waitForElement(driver, receipt_Customer_Name_SearchBtn);
						click(driver, receipt_Customer_Name_SearchBtn);
						Step_End(15, "Click new and click customer search field ", test, test1);
						Step_Start(16, "Paste the invoice number ", test, test1);
						Step_Start(17, "click search and fetch the record", test, test1);
						globalValueSearchWindow1(driver, dropdownCondition, Reciept_Search_Type,
								BL_Invoice_Numbers.get(j), "", "", "", "");
						Step_End(16, "Paste the invoice number ", test, test1);
						Step_End(17, "click search and fetch the record", test, test1);
						waitForDisplay(driver, retrivedGlobalValue);
						if (isdisplayed(driver, retrivedGlobalValue)) {
							click(driver, retrivedGlobalValue);
							waitForElement(driver, SelectButton);
							click(driver, SelectButton);
							Step_Start(18, "Select the payment mode dropdown ", test, test1);
							waitForElement(driver, paymentMode_Dropdown);
							click(driver, paymentMode_Dropdown);
							Step_End(18, "Select the payment mode dropdown ", test, test1);
							Step_Start(19, "Select Wire transfer option", test, test1);
							formatLocatorClick(driver, paymentMode, payment_Mode);
							Step_End(19, "Select Wire transfer option", test, test1);
							Step_Start(20, "Enter the reference number ", test, test1);
							waitForElement(driver, number_Txtfield);
							sendKeys(driver, number_Txtfield, number_data);
							Step_End(20, "Enter the reference number ", test, test1);
							Step_Start(21, "click the bank name search field and select the bank ", test, test1);
							waitForElement(driver, bank_Search_Icon);
							click(driver, bank_Search_Icon);
							twoColumnSearchWindow(driver, Search_Bank_Name_Column_Header, dropdownCondition,
									Bank.get(j));
							Step_End(21, "click the bank name search field and select the bank ", test, test1);
							Step_Start(22, "click the deposit bank name search field and select the bank ", test,
									test1);
							// deposit bank
							waitForElement(driver, deposit_Bank_Search_Icon);
							click(driver, deposit_Bank_Search_Icon);
							twoColumnSearchWindow(driver, Deposite_Bank_Name_Column_Header, dropdownCondition,
									d_Banks.get(j));
							Step_End(22, "click the deposit bank name search field and select the bank ", test, test1);
							Step_Start(23, "Click add button ", test, test1);

							waitForElement(driver, OR_Number);
							sendKeys(driver, OR_Number, or_numberr.get(j));
							waitForElement(driver, add_Payment_Details);
							click(driver, add_Payment_Details);
							Step_End(23, "Click add button ", test, test1);
							Step_Start(24, "Go to invoices and receipts tab", test, test1);
							waitForElement(driver, InvoiceAndReceipt_Tab);
							click(driver, InvoiceAndReceipt_Tab);
							Step_End(24, "Go to invoices and receipts tab", test, test1);
							Step_Start(25, "Select  the row (same invoice number)", test, test1);
							waitForElement(driver, invoicesAndReceipts_SelectAll_Checkbox);
							checkBox(driver, invoicesAndReceipts_SelectAll_Checkbox, "No");
							String checkBox = String.format(invoicesAndReceipts_Checkbox, BL_Invoice_Numbers.get(j));
							waitForElement(driver, checkBox);
							checkBox(driver, checkBox, "Yes");
							Step_End(25, "Select  the row (same invoice number)", test, test1);
							Step_Start(26, "Click allocate button", test, test1);
							waitForElement(driver, allocate_Button);
							click(driver, allocate_Button);
							Step_End(26, "Click allocate button", test, test1);
							Step_Start(27, "Click Saved button", test, test1);
							waitForElement(driver, SaveButton_ToolBar);
							click(driver, SaveButton_ToolBar);
							waitForDisplay(driver, popup_Message_Yes_Button);
							if (isdisplayed(driver, popup_Message_Yes_Button)) {
								click(driver, popup_Message_Yes_Button);
//								if(isElementAccessible(driver, SaveButton_ToolBar)) {
//								waitForElement(driver, SaveButton_ToolBar);
//								click(driver, SaveButton_ToolBar);
							}
							Step_End(27, "Click Saved button", test, test1);
							Step_Start(28, "Make sure receipt saved (Receipt number generated)", test, test1);
							waitForElement(driver, popup_Message_Ok_Button);
							click(driver, popup_Message_Ok_Button);

							Invoice_Numbers.addAll(BL_Invoice_Numbers);

							waitForElement(driver, recieptNo_Textfield);
							String actual_Receipt_No = getAttribute(driver, recieptNo_Textfield, "value");
							BL_Recipt_Numbers.add(actual_Receipt_No);

						}
					}
				}
			}

		} else {

			waitForPopup(driver, Deliver_Order_Saved_Popup, Delivery_saved_Popup_Value);
			String Delivery_Saved_Popup11 = getText(driver, Deliver_Order_Saved_Popup);
			if (Delivery_saved_Popup_Value.equals(Delivery_Saved_Popup11)) {
				System.out.println("Matched || Expected Popup was : " + Delivery_saved_Popup_Value
						+ " || Actual Popup was : " + Delivery_Saved_Popup11);
				System.out.println("***Delivery Order Saved***");
				Extent_pass(driver, "Matched || Expected Popup was : " + Delivery_saved_Popup_Value
						+ " || Actual Popup was : " + Delivery_Saved_Popup11, test, test1);

			} else {
				System.out.println("NotMatched || Expected Popup was : " + Delivery_saved_Popup_Value
						+ " || Actual Popup was : " + Delivery_Saved_Popup11);
				Extent_fail(driver, "NotMatched || Expected Popup was : " + Delivery_saved_Popup_Value
						+ " || Actual Popup was : " + Delivery_Saved_Popup11, test, test1);
			}
			Step_End(4, "open the delivery order module and saved the delivery order.", test, test1);
			String Deliver_Oder = getAttribute(driver, Deliver_Order_No, "value");
			System.out.println(Deliver_Oder);

			if (Delete_perform.equalsIgnoreCase("Yes")) {

				scrollTop(driver);
				waitForElement(driver, Delete_button_toolBar);
				jsClick(driver, Delete_button_toolBar);
				Step_End(14, "Click the Delete button", test, test1);
				waitForPopup(driver, popup_Message, delete_popup_expected);
				String delete_Msg_Actual = getText(driver, popup_Message).trim();
				if (delete_Msg_Actual.equals(delete_popup_expected.trim())) {
					System.out.println("MATCHED || EXPECTED DELETE Pop-up value is :" + delete_popup_expected
							+ " || ACTUAL DELETE Pop-up value is :" + delete_Msg_Actual);
					Extent_pass(driver, "MATCHED || EXPECTED DELETE Pop-up value is :" + delete_popup_expected
							+ " || ACTUAL DELETE Pop-up value is :" + delete_Msg_Actual, test, test1);
				} else {

					System.out.println("NOT MATCHED || EXPECTED DELETE Pop-up value is :" + delete_popup_expected
							+ " || ACTUAL DELETE Pop-up value is :" + delete_Msg_Actual);
					Extent_fail(driver, "NOT MATCHED || EXPECTED DELETE Pop-up value is :" + delete_popup_expected
							+ " || ACTUAL DELETE Pop-up value is :" + delete_Msg_Actual, test, test1);
				}
				Step_Start(15, "Click Yes", test, test1);
				waitForElement(driver, popup_Message_Yes_Button);
				click(driver, popup_Message_Yes_Button);
				Step_End(15, "Click Yes", test, test1);
				Step_Start(16, "Ensure system validated as 'Delivery order deleted'", test, test1);
				waitForPopup(driver, Popup_Message, deleted_expected);
				String do_Deleted_Actual = getText(driver, Popup_Message);
				if (deleted_expected.equals(do_Deleted_Actual)) {
					System.out.println("MATCHED || EXPECTED Pop-up value is AFTER DELETE : " + deleted_expected
							+ "  || ACTUAL Pop-up value is AFTER DELETE " + do_Deleted_Actual);
					Extent_pass(driver, "MATCHED || EXPECTED Pop-up value is AFTER DELETE : " + deleted_expected
							+ "  || ACTUAL Pop-up value is AFTER DELETE " + do_Deleted_Actual, test, test1);
				} else {
					System.out.println("NOT MATCHED || EXPECTED Pop-up value is AFTER DELETE : " + deleted_expected
							+ "  || ACTUAL Pop-up value is AFTER DELETE " + do_Deleted_Actual);
					Extent_fail(driver, "NOT MATCHED || EXPECTED Pop-up value is AFTER DELETE : " + deleted_expected
							+ "  || ACTUAL Pop-up value is AFTER DELETE " + do_Deleted_Actual, test, test1);
				}
			}

		}

		if (Delivery_Saved_Popup.equals(Delivery_saved_Validation)) {
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);

			waitForElement(driver, Delivery_Order_Button);
			click(driver, Delivery_Order_Button);
			Step_End(3, "once saved the import documentation navigate to the delivery order", test, test1);

			Step_Start(4, "open the delivery order module and saved the delivery order.", test, test1);
			// //scrollBottom(driver);
			waitForElement(driver, Delivery_Order_SelectALL_checkBox);
			click(driver, Delivery_Order_SelectALL_checkBox);
			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			waitForDisplay(driver, Popup_Message);
			String Delivery_Saved_Popup1 = getText(driver, Popup_Message);
			System.out.println(Delivery_Saved_Popup1);
			if (Date_Validation.contains(Delivery_Saved_Popup1)) {
				if (Date_Validation.contains(Delivery_Saved_Popup1)) {

					System.out.println("Matched || Expected Popup was : " + Date_Validation + " || Actual Popup was : "
							+ Delivery_Saved_Popup1);
					System.out.println("***Delivery Order Saved***");
					Extent_pass(driver, "Matched || Expected Popup was : " + Date_Validation + " || Actual Popup was : "
							+ Delivery_Saved_Popup1, test, test1);

				} else {
					System.out.println("NotMatched || Expected Popup was : " + Date_Validation
							+ " || Actual Popup was : " + Delivery_Saved_Popup1);
					Extent_fail(driver, "NotMatched || Expected Popup was : " + Date_Validation
							+ " || Actual Popup was : " + Delivery_Saved_Popup1, test, test1);
				}

				waitForElement(driver, DO_Date);
				selectDatePicker(driver, DO_Date, DO_Date_Input);
				waitForElement(driver, DO_Date);
				clearAndType(driver, DO_Date, DO_Date_Input);

				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);

			} else {
				waitForPopup(driver, Deliver_Order_Saved_Popup, Delivery_saved_Popup_Value);
				String Delivery_Saved_Popup11 = getText(driver, Deliver_Order_Saved_Popup);
				if (Delivery_saved_Popup_Value.equals(Delivery_Saved_Popup11)) {
					System.out.println("Matched || Expected Popup was : " + Delivery_saved_Popup_Value
							+ " || Actual Popup was : " + Delivery_Saved_Popup11);
					System.out.println("***Delivery Order Saved***");
					Extent_pass(driver, "Matched || Expected Popup was : " + Delivery_saved_Popup_Value
							+ " || Actual Popup was : " + Delivery_Saved_Popup11, test, test1);

				} else {
					System.out.println("NotMatched || Expected Popup was : " + Delivery_saved_Popup_Value
							+ " || Actual Popup was : " + Delivery_Saved_Popup11);
					Extent_fail(driver, "NotMatched || Expected Popup was : " + Delivery_saved_Popup_Value
							+ " || Actual Popup was : " + Delivery_Saved_Popup11, test, test1);
				}
				Step_End(4, "open the delivery order module and saved the delivery order.", test, test1);
				String Deliver_Oder = getAttribute(driver, Deliver_Order_No, "value");
				System.out.println(Deliver_Oder);
			}

			if (Delete_perform.equalsIgnoreCase("Yes")) {

				scrollTop(driver);
				waitForElement(driver, Delete_button_toolBar);
				jsClick(driver, Delete_button_toolBar);
				Step_End(14, "Click the Delete button", test, test1);
				waitForPopup(driver, popup_Message, delete_popup_expected);
				String delete_Msg_Actual = getText(driver, popup_Message).trim();
				if (delete_Msg_Actual.equals(delete_popup_expected.trim())) {
					System.out.println("MATCHED || EXPECTED DELETE Pop-up value is :" + delete_popup_expected
							+ " || ACTUAL DELETE Pop-up value is :" + delete_Msg_Actual);
					Extent_pass(driver, "MATCHED || EXPECTED DELETE Pop-up value is :" + delete_popup_expected
							+ " || ACTUAL DELETE Pop-up value is :" + delete_Msg_Actual, test, test1);
				} else {

					System.out.println("NOT MATCHED || EXPECTED DELETE Pop-up value is :" + delete_popup_expected
							+ " || ACTUAL DELETE Pop-up value is :" + delete_Msg_Actual);
					Extent_fail(driver, "NOT MATCHED || EXPECTED DELETE Pop-up value is :" + delete_popup_expected
							+ " || ACTUAL DELETE Pop-up value is :" + delete_Msg_Actual, test, test1);
				}
				Step_Start(15, "Click Yes", test, test1);
				waitForElement(driver, popup_Message_Yes_Button);
				click(driver, popup_Message_Yes_Button);
				Step_End(15, "Click Yes", test, test1);
				Step_Start(16, "Ensure system validated as 'Delivery order deleted'", test, test1);
				waitForPopup(driver, Popup_Message, deleted_expected);
				String do_Deleted_Actual = getText(driver, Popup_Message);
				if (deleted_expected.equals(do_Deleted_Actual)) {
					System.out.println("MATCHED || EXPECTED Pop-up value is AFTER DELETE : " + deleted_expected
							+ "  || ACTUAL Pop-up value is AFTER DELETE " + do_Deleted_Actual);
					Extent_pass(driver, "MATCHED || EXPECTED Pop-up value is AFTER DELETE : " + deleted_expected
							+ "  || ACTUAL Pop-up value is AFTER DELETE " + do_Deleted_Actual, test, test1);
				} else {
					System.out.println("NOT MATCHED || EXPECTED Pop-up value is AFTER DELETE : " + deleted_expected
							+ "  || ACTUAL Pop-up value is AFTER DELETE " + do_Deleted_Actual);
					Extent_fail(driver, "NOT MATCHED || EXPECTED Pop-up value is AFTER DELETE : " + deleted_expected
							+ "  || ACTUAL Pop-up value is AFTER DELETE " + do_Deleted_Actual, test, test1);
				}
				waitForElement(driver, Module_Close);
				click(driver, Module_Close);
				// Cheque Realization
				Extent_cal(test, test1, module_ChequeRealization);
				moduleNavigate(driver, module_ChequeRealization);
				scrollTop(driver);
				waitForElement(driver, SearchButton_Toolbar);
				for (int i = 0; i < BL_Recipt_Numbers.size(); i++) {
					click(driver, SearchButton_Toolbar);
					globalValueSearchWindow1(driver, dropdownCondition, globalSearchFilterOption_ChequeRealization,
							BL_Recipt_Numbers.get(i), "", "", "", "");
					waitForDisplay(driver, retrivedGlobalValue);
					if (isdisplayed(driver, retrivedGlobalValue)) {
						waitForElement(driver, retrivedGlobalValue);
						click(driver, retrivedGlobalValue);
						waitForElement(driver, SelectButton);
						click(driver, SelectButton);
						waitForElement(driver, CR_CheckBox);
						click(driver, CR_CheckBox);
						scrollTop(driver);
						waitForElement(driver, Delete_button_toolBar);
						jsClick(driver, Delete_button_toolBar);
						waitForDisplay(driver, Cheque_Realizaation_Ok_Button);
						if (isdisplayed(driver, Cheque_Realizaation_Ok_Button)) {
							click(driver, Cheque_Realizaation_Ok_Button);
						}
						waitForDisplay(driver, popup_Message_Yes_Button);
						if (isdisplayed(driver, popup_Message_Yes_Button)) {
							click(driver, popup_Message_Yes_Button);
						}
						waitForElement(driver, popup_Message_Ok_Button);
						click(driver, popup_Message_Ok_Button);
					} else {
						waitForElement(driver, globalSearchCloseIcon_L);
						click(driver, globalSearchCloseIcon_L);
					}
				}
				waitForElement(driver, Module_Close);
				click(driver, Module_Close);
				moduleNavigate(driver, module_Receipt);
				for (int i = 0; i < BL_Recipt_Numbers.size(); i++) {
					// Receipt
					Extent_cal(test, test1, module_Receipt);
					scrollTop(driver);
					waitForElement(driver, SearchButton_Toolbar);
					jsClick(driver, SearchButton_Toolbar);
					globalValueSearchWindow1(driver, dropdownCondition, globalSearchFilterOption_Receipt2,
							BL_Recipt_Numbers.get(i), "", "", "", "");
					waitForDisplay(driver, DO_horizontal_Scroll);
					if (isdisplayed(driver, DO_horizontal_Scroll)) {
						waitForElement(driver, DO_horizontal_Scroll);
						horizontalscroll(driver, DO_horizontal_Scroll, 2500);
						waitForElement(driver, receipt_Status_Filter);
						sendKeys(driver, receipt_Status_Filter, receipt_Status_Filer_Data);
						if (isdisplayed(driver, retrivedGlobalValue)) {
							waitForElement(driver, retrivedGlobalValue);
							click(driver, retrivedGlobalValue);
							waitForElement(driver, SelectButton);
							click(driver, SelectButton);
							scrollTop(driver);
							waitForDisplay(driver, Delete_button_toolBar);
							if (isdisplayed(driver, Delete_button_toolBar)) {
								waitForElement(driver, reciept_remarks_TextArea);
								sendKeys(driver, reciept_remarks_TextArea, receiptRemark);
								click(driver, Delete_button_toolBar);
								waitForElement(driver, popup_Message_Yes_Button);
								click(driver, popup_Message_Yes_Button);
								waitForElement(driver, popup_Message_Ok_Button);
								click(driver, popup_Message_Ok_Button);
							} else {
								waitForElement(driver, globalSearchCloseIcon_L);
								click(driver, globalSearchCloseIcon_L);
							}
						} else {
							waitForElement(driver, globalSearchCloseIcon_L);
							click(driver, globalSearchCloseIcon_L);
						}
					} else {
						waitForElement(driver, globalSearchCloseIcon_L);
						click(driver, globalSearchCloseIcon_L);
					}
				}
				// Invoice Reversal
				Extent_cal(test, test1, module_InvoiceReversal);
				moduleNavigate(driver, module_InvoiceReversal);
				for (int i = 0; i < Invoice_Numbers.size(); i++) {
					newButton(driver);
					waitForElement(driver, invoiceNo_SearchButton);
					click(driver, invoiceNo_SearchButton);
					globalValueSearchWindow1(driver, dropdownCondition, globalSearchFilterOption_InvoiceReversal,
							Invoice_Numbers.get(i), "", "", "", "");
					if (isdisplayed(driver, retrivedGlobalValue)) {
						waitForElement(driver, retrivedGlobalValue);
						click(driver, retrivedGlobalValue);
						waitForElement(driver, SelectButton);
						click(driver, SelectButton);
						waitForElement(driver, invoiceReversal_Show_Button);
						click(driver, invoiceReversal_Show_Button);
						formatLocatorClick(driver, issuedInvoice_Row, issuedInvoiceColor);
						waitForElement(driver, invoiceReversal_Remarks_TextArea);
						click(driver, invoiceReversal_Remarks_TextArea);
						sendKeys(driver, invoiceReversal_Remarks_TextArea, invoiceReversalRemarks);
						scrollTop(driver);
						waitForElement(driver, SaveButton_ToolBar);
						click(driver, SaveButton_ToolBar);
						waitForDisplay(driver, popup_Message_Yes_Button);
						if (isdisplayed(driver, popup_Message_Yes_Button)) {
							click(driver, popup_Message_Yes_Button);
						}
						waitForElement(driver, popup_Message_Ok_Button);
						click(driver, popup_Message_Ok_Button);
						waitForElement(driver, cancel_Common_btn);
						click(driver, cancel_Common_btn);
					} else {
						waitForElement(driver, globalSearchCloseIcon_L);
						click(driver, globalSearchCloseIcon_L);
					}
				}
			}
		}

	}

}
