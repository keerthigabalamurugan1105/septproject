package LRP_Delivery_Order_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Delivery_Order_TS_050 extends Keywords{
	public void Delivery_Order_TS_050(WebDriver driver, ExtentTest test, ExtentTest test1,String selected_dataset,Map<String, String> Excel_data,String url) throws Throwable{

		String testcase_Name="TC_Delivery_Order_TS_050";
		
		


		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String AgencyConfigurationModule = Excel_data.get("AgencyConfigurationModule");
		String attribute = Excel_data.get("Attribute");
		String description = Excel_data.get("description");
		String value = Excel_data.get("value");
		String configuration_Reset = Excel_data.get("configuration_Reset");
		String module_Delivery_Order = Excel_data.get("module_Delivery_Order");
		String dropdownCondition = Excel_data.get("GlobalSearchDropdownCondition");
		String DO_POP_EXP = Excel_data.get("DO_POP_EXP");
		String ImportDocumentationModule = Excel_data.get("ImportDocumentationModule");
		String status_exp = Excel_data.get("status_exp");
		String Import_checkbox_status = Excel_data.get("Import_checkbox_status");
		String payment_Mode = Excel_data.get("Payment_Mode");
		String number_data = Excel_data.get("number_data");
		String deposit_bank = Excel_data.get("deposit_bank");
		String globalSearchFilterdelivery = Excel_data.get("globalSearchFilterdelivery");
		String globalSearchFilterimport = Excel_data.get("globalSearchFilterimport");
		String module_Receipt = Excel_data.get("Module_Receipt");
		String receiptRemark = Excel_data.get("ReceiptRemark");
		String module_InvoiceReversal = Excel_data.get("Module_InvoiceReversal");
		String invoiceReversalRemarks = Excel_data.get("InvoiceReversalRemarks");
		String issuedInvoiceColor = Excel_data.get("IssuedInvoiceColor");
		String globalSearchFilterOption_Receipt = Excel_data.get("GlobalSearchFilterOption_Receipt");
		String GlobalSearchFilterOption_Cash_Deposit = Excel_data.get("GlobalSearchFilterOption_Cash_Deposit");
		String globalSearchFilterOption_InvoiceReversal = Excel_data.get("GlobalSearchFilterOption_InvoiceReversal");
		String globalSearchFilterOption_Receipt2 = Excel_data.get("GlobalSearchFilterOption_Receipt2");
		String globalSearch_Number = Excel_data.get("GlobalSearch_Number");
		String Module_Cash_Deposit = Excel_data.get("Module_Cash_Deposit");
		String receipt_Status_Filer_Data = Excel_data.get("Receipt_Status_Filer_Data");
		String HBL_Number = Excel_data.get("HBL_Number");
		String Currency_Type = Excel_data.get("Currency_Type");
		String De_Stuff_Dock_Check_Box_Option = Excel_data.get("De_Stuff_Dock_Check_Box_Option");
		String De_Stuff_Dock_Factory_Box_Option = Excel_data.get("De_Stuff_Dock_Factory_Box_Option");
		String Agency_Search_Column_Header = Excel_data.get("Agency_Search_Column_Header");
		String Attribute_Search_Column_Header = Excel_data.get("Attribute_Search_Column_Header");
		String Set_As_Default = Excel_data.get("Set_As_Default");
		String Deposite_Bank_Name_Column_Header = Excel_data.get("Deposite_Bank_Name_Column_Header");
		String Reset_Option = Excel_data.get("Reset_Option");
		String Import_Invoice_Search_Type1 = Excel_data.get("Import_Invoice_Search_Type1");
		String Module_Import_Invoice = Excel_data.get("Module_Import_Invoice");
		String BL_Invoice_Numbers= "";
		String Inv_Currency = "";
		String Reciept_Search_Currency_Code_Column_Header = Excel_data.get("Reciept_Search_Currency_Code_Column_Header");
		String Condition = Excel_data.get("Condition");
		String Reciept_Search_Type = Excel_data.get("Reciept_Search_Type");
		
		navigateUrl(driver, url);
		Extent_Start(testcase_Name, test, test1);
		LRP_Login(driver, Username, Password);
		Step_Start(1, "Switch the agency", test, test1);
		SwitchProfile(driver, AgencyUser);
		Step_End(1, "Switch the agency", test, test1);
		// Agency Configuration
		List<Boolean> newlyadded = setAgencyConfiguration(driver, AgencyConfigurationModule, Agency_Search_Column_Header,Attribute_Search_Column_Header,Condition, AgencyUser, attribute, description, value);
		// Import documentation
		Step_Start(5, "Open import documentation module ", test, test1);
		moduleNavigate(driver, ImportDocumentationModule);
		Step_End(5, "Open import documentation module ", test, test1);
		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);
		globalValueSearchWindow(driver,dropdownCondition,globalSearchFilterimport,globalSearch_Number, "", "", "", "");
		waitForElement(driver, BL_Status_Value_IMP_DOC);
		String status_act = getText(driver, BL_Status_Value_IMP_DOC);
		if (status_exp.equals(status_act)) {
			System.out.println("Matched || Expected Status value was : " + status_exp + " || Actual Status value was : " + status_act);
			Extent_pass(driver,"Matched || Expected Status value was : " + status_exp + " || Actual Status value was : " + status_act, test,test1);
		} else {
			System.out.println("NotMatched || Expected Status value was : " + status_exp + " || Actual Status value was : " + status_act);
			Extent_fail(driver,"NotMatched || Expected Status value was : " + status_exp + " || Actual Status value was : " + status_act,test, test1);
		}
		waitForElement(driver, importDoc_RemarksTab);
		click(driver, importDoc_RemarksTab);
		Step_Start(6, "Make sure both house bl having manifest charges in collect charges tab", test, test1);
		waitForElement(driver, HBL_Num_click);
		click(driver, HBL_Num_click);
		waitForElement(driver, HBL_Num_click1);
		click(driver, HBL_Num_click1);
		waitForElement(driver, Collect_Charges_Tab);
		click(driver, Collect_Charges_Tab);
		String HBL_Num_click_1 ="";
		HBL_Num_click_1 = getText(driver, HBL_Num_click);
		if(isdisplayed(driver, Manifest_check)) {
			Extent_pass(driver, "Expected Result is : "+HBL_Num_click_1+" Manifeast charges Should be pressent || ACtual Result is : "+HBL_Num_click_1+" Manifeast charges are pressent", test, test1);
			System.out.println("Expected Result is : "+HBL_Num_click_1+" Manifeast charges Should be pressent || ACtual Result is : "+HBL_Num_click_1+" Manifeast charges are pressent");
		}else {
			System.out.println("Expected Result is : "+HBL_Num_click_1+" Manifeast charges Should be pressent || ACtual Result is : "+HBL_Num_click_1+" Manifeast charges are Not pressent");
			Extent_fail(driver,"Expected Result is : "+HBL_Num_click_1+" Manifeast charges Should be pressent || ACtual Result is : "+HBL_Num_click_1+" Manifeast charges are Not pressent", test, test1);
		}
		waitForElement(driver, HBL_Num_click);
		click(driver, HBL_Num_click);
		waitForElement(driver, HBL_Num_click1);
		click(driver, HBL_Num_click1);
		waitForElement(driver, Collect_Charges_Tab);
		click(driver, Collect_Charges_Tab);
		HBL_Num_click_1 = getText(driver, HBL_Num_click);
		if(isdisplayed(driver, Manifest_check)) {
			Extent_pass(driver, "Expected Result is : "+HBL_Num_click_1+" Manifeast charges Should be pressent || ACtual Result is : "+HBL_Num_click_1+" Manifeast charges are pressent", test, test1);
			System.out.println("Expected Result is : "+HBL_Num_click_1+" Manifeast charges Should be pressent || ACtual Result is : "+HBL_Num_click_1+" Manifeast charges are pressent");
		}else {
			System.out.println("Expected Result is : "+HBL_Num_click_1+" Manifeast charges Should be pressent || ACtual Result is : "+HBL_Num_click_1+" Manifeast charges are Not pressent");
			Extent_fail(driver,"Expected Result is : "+HBL_Num_click_1+" Manifeast charges Should be pressent || ACtual Result is : "+HBL_Num_click_1+" Manifeast charges are Not pressent", test, test1);
		}
		Step_End(6, "Make sure both house bl having manifest charges in collect charges tab", test, test1);
		waitForElement(driver, HBL_Num_click);
		click(driver, HBL_Num_click);
		String HBL_Option = String.format(HBL_Select, HBL_Number);
		waitForElement(driver, HBL_Option);
		click(driver, HBL_Option);
		String status_check_receipt="";
		String status_check_import ="";
		waitForElement(driver, importDoc_RemarksTab);
		click(driver, importDoc_RemarksTab);
		waitForElement(driver, Import_receipt_Checkbox);
		status_check_receipt = getAttribute(driver, Import_receipt_Checkbox,"class");
		System.out.println(status_check_receipt);
		status_check_import = getAttribute(driver, Import_Invoice_Checkbox,"class");
		System.out.println(status_check_import);
		List<Map<String, String>> remarksTableData = getTableData(driver, Remarks_Tab_Column_Header,Remarks_Tab_Column_Row);
		BL_Invoice_Numbers=getValueByFirstColumnAndHeader(remarksTableData, "Reference Type", "Import Invoice", "Reference Value");
		
		Step_Start(7, "Navigate to import invoice ( Import Invoice saving steps needs to follow)", test, test1);
		String part_Value="";
		if (status_check_import.contains(Import_checkbox_status)) {
			Extent_call(test, test1, "****Import checkbox was  active ***");
		} else {
			Extent_call(test, test1, "****Import checkbox was not  active ***");
			moduleNavigate(driver, Module_Import_Invoice);
			newButton(driver);
			waitForElement(driver, bl_Search_Button_IN);
			click(driver, bl_Search_Button_IN);
			globalValueSearchWindow(driver, dropdownCondition, Import_Invoice_Search_Type1, HBL_Number, "", "", "", "");
			Step_End(7, "Navigate to import invoice ( Import Invoice saving steps needs to follow)", test, test1);
			Step_Start(8, "Go to manifest charges tab", test, test1);
			waitForElement(driver, manifestCharges_Tab_IN);
			click(driver, manifestCharges_Tab_IN);	
			Step_Start(8, "Go to manifest charges tab", test, test1);
			Step_End(9, "Select the Row and right click", test, test1);
			formatRightClick(driver, Invoice_Manifest_Row, HBL_Number);
			Step_End(9, "Select the Row and right click", test, test1);
			Step_Start(10, "Select MYR currency  (Allocate both Invoice categories into Same currency)", test, test1);
			formatLocatorClick(driver, Select_Currency, Currency_Type);
			Step_End(10, "Select MYR currency  (Allocate both Invoice categories into Same currency)", test, test1);
			Step_Start(11, "Select the 0 amount Row in invoice grid", test, test1);
			waitForElement(driver, zero_Amount_Row);
			click(driver, zero_Amount_Row);
			Step_End(11, "Select the 0 amount Row in invoice grid", test, test1);
			Step_Start(12, "Click the minus (-) button near show bl", test, test1);
			waitForElement(driver,IIV_remove_Button);
			click(driver, IIV_remove_Button);
			Step_End(12, "Click the minus (-) button near show bl", test, test1);
			Step_Start(13, "Click yes (row  deleted)", test, test1);
			waitForElement(driver, popup_Message_Yes_Button);
			click(driver, popup_Message_Yes_Button);
			Step_End(13, "Click yes (row  deleted)", test, test1);
			Step_Start(14, "Select the issued button and click save", test, test1);
			waitForElement(driver, De_Stuff_Dock_Check_Box);
			checkBox(driver, De_Stuff_Dock_Check_Box, De_Stuff_Dock_Check_Box_Option);
			checkBox(driver, De_Stuff_Dock_Factory_Box, De_Stuff_Dock_Factory_Box_Option);
			waitForElement(driver, import_Invoice_Issued_Button);
			click(driver,import_Invoice_Issued_Button);
			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			jsClick(driver,SaveButton_ToolBar);
			waitForElement(driver,popup_Message_Ok_Button);
			click(driver,popup_Message_Ok_Button);
			
			Step_End(14, "Select the issued button and click save", test, test1);
			Step_Start(15, "Make sure import invoice saved and invoice number generated. ( Import Invoice saving steps to be followed )", test, test1);
			List<Map<String, String>> invoice_Table_Data = getTableData(driver, importInvoice_Table_Header, importInvoice_Table_Row);
			List<String> invoice_Numbers = getValuesByHeader(invoice_Table_Data, "Inv Number");
			BL_Invoice_Numbers=getFirstRowValueByHeaderFromTableData(invoice_Table_Data, "Inv Number");
			Inv_Currency = getFirstRowValueByHeaderFromTableData(invoice_Table_Data, "Inv Currency");
			
			System.out.println("The Newly Generated Invoice Number is : "+invoice_Numbers);
			Extent_pass(driver, "The Newly Generated Invoice Number is : "+invoice_Numbers, test, test1);
			String balance_Amount = getFirstValueByHeader(invoice_Table_Data, "Balance");
			if(balance_Amount.contains(",")) {
				balance_Amount=balance_Amount.replace(",", "");
			}
			double balance = Double.parseDouble(balance_Amount);
			double part_Amount = balance/2;
			part_Value=Double.toString(part_Amount);;
			Step_End(15, "Make sure import invoice saved and invoice number generated. ( Import Invoice saving steps to be followed )", test, test1);
			Step_Start(16, "Select the  invoice grid and navigate to receipt screen (Receipt saving steps needs to follow)", test, test1);
			waitForElement(driver, Module_Close);
			click(driver, Module_Close);
		}
		String actual_Receipt_No="";
		if (status_check_receipt.contains(Import_checkbox_status)) {
			Extent_call(test, test1, "****receipt checkbox was  active ****");
		} else {
			Extent_call(test, test1, "****receipt checkbox was not active****");
			moduleNavigate(driver, module_Receipt);
			newButton(driver);
			waitForElement(driver, Invoice_currency_search_Button);
			click(driver, Invoice_currency_search_Button);
			twoColumnSearchWindow(driver, Reciept_Search_Currency_Code_Column_Header, Condition, Inv_Currency);
			waitForElement(driver, receipt_Customer_Name_SearchBtn);
			click(driver, receipt_Customer_Name_SearchBtn);
			globalValueSearchWindow(driver, dropdownCondition, Reciept_Search_Type, BL_Invoice_Numbers, "", "", "", "");
			Step_End(16, "Select the  invoice grid and navigate to receipt screen (Receipt saving steps needs to follow)", test, test1);
			Step_Start(17, "Select the payment mode as \"Cash \" and pay only half of the Invoice amount ( Ex- Invoice is total 1000 USD, in receipt pay only 500 USD)", test, test1);
			waitForElement(driver, paymentMode_Dropdown);
			click(driver, paymentMode_Dropdown);
			formatLocatorClick(driver, paymentMode, payment_Mode);

			Step_End(17, "Select the payment mode as \"Cash \" and pay only half of the Invoice amount ( Ex- Invoice is total 1000 USD, in receipt pay only 500 USD)", test, test1);
			waitForElement(driver, number_Txtfield);
			sendKeys(driver, number_Txtfield, number_data);
			waitForElement(driver, amount_Textfield);
			clearAndType(driver, amount_Textfield, part_Value);
			//deposit bank
			waitForElement(driver, deposit_Bank_Search_Icon);
			click(driver, deposit_Bank_Search_Icon);
			twoColumnSearchWindow(driver, Deposite_Bank_Name_Column_Header, dropdownCondition, deposit_bank);
			waitForElement(driver, add_Payment_Details);
			click(driver, add_Payment_Details);
			waitForElement(driver, InvoiceAndReceipt_Tab);
			click(driver, InvoiceAndReceipt_Tab);
			waitForElement(driver, invoicesAndReceipts_SelectAll_Checkbox);
			checkBox(driver, invoicesAndReceipts_SelectAll_Checkbox,"No");
			String checkBox = String.format(invoicesAndReceipts_Checkbox, BL_Invoice_Numbers);
			waitForElement(driver, checkBox);
			checkBox(driver, checkBox,"Yes");
			waitForElement(driver, allocate_Button);
			click(driver, allocate_Button);
			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			jsClick(driver, SaveButton_ToolBar);
			waitForDisplay(driver, popup_Message_Yes_Button);
			if(isdisplayed(driver, popup_Message_Yes_Button)) {
				click(driver, popup_Message_Yes_Button);
//				waitForElement(driver, SaveButton_ToolBar);
//				click(driver, SaveButton_ToolBar);
			}
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);
			waitForElement(driver, recieptNo_Textfield);
			actual_Receipt_No=getAttribute(driver, recieptNo_Textfield, "value");
			System.out.println("The Newly Generated Reciept Number is : "+actual_Receipt_No);
			Extent_pass(driver, "The Newly Generated Reciept Number is : "+actual_Receipt_No, test, test1);
			Step_End(17, "Select the payment mode as \"Cash \" and pay only half of the Invoice amount ( Ex- Invoice is total 1000 USD, in receipt pay only 500 USD)", test, test1);
			Step_Start(18, "Go to invoice screen", test, test1);
			waitForElement(driver, first_tab_inside_click);
			click(driver, first_tab_inside_click);
			Step_End(18, "Go to invoice screen", test, test1);
			Step_Start(19, "Fetch the bl number  in search option", test, test1);
			waitForElement(driver, importInvoice_Button);
			doubleClick(driver, importInvoice_Button);
			Step_End(19, "Fetch the bl number  in search option", test, test1);
			Step_Start(20, "Make sure only one receipt done (Balance amount in Import Invoice will show 0 for Invoice 1, but Invoice 2 will have outstanding) )", test, test1);
			waitForElement(driver, importInvoice_Table_Header);
			List<Map<String, String>> invoice_Table_Data = getTableData(driver, importInvoice_Table_Header, importInvoice_Table_Row);
			String invoice_balance = getFirstValueByHeader(invoice_Table_Data, "Balance");
			double balance_value = Double.parseDouble(invoice_balance);
			if(balance_value==0.0) {
				System.out.println("Matched || The Expected Result is : The First Invoce Number's Balance Should be '0' || The Actual Result is : First Invoce Number's Balance Value is : "+balance_value);
				Extent_pass(driver,"Matched || The Expected Result is : The First Invoce Number's Balance Should be '0' || The Actual Result is : First Invoce Number's Balance Value is : "+balance_value, test, test1);
			}else {
				System.out.println("Not Matched || The Expected Result is : The First Invoce Number's Balance Should be '0' || The Actual Result is : First Invoce Number's Balance Value is : "+balance_value);
				Extent_fail(driver,"Not Matched || The Expected Result is : The First Invoce Number's Balance Should be '0' || The Actual Result is : First Invoce Number's Balance Value is : "+balance_value, test, test1);
			}
			Step_End(20, "Make sure only one receipt done (Balance amount in Import Invoice will show 0 for Invoice 1, but Invoice 2 will have outstanding) )", test, test1);
			
			waitForElement(driver, Module_Close);
			click(driver, Module_Close);
		}
		waitForElement(driver, first_tab_inside_click);
		click(driver, first_tab_inside_click);
		waitForElement(driver, Module_Close);
		click(driver, Module_Close);
		// DELIVERY MODULE
		Step_Start(21, "Open Delivery order module", test, test1);
		moduleNavigate(driver, module_Delivery_Order);
		Step_End(21, "Open Delivery order module", test, test1);
		Step_Start(22, "Click new button ", test, test1);
		newButton(driver);
		Step_End(22, "Click new button ", test, test1);
		Step_Start(23, "Click the \" ADD \" Button", test, test1);
		waitForElement(driver, DO_Add_Button);
		click(driver, DO_Add_Button);
		Step_End(23, "Click the \" ADD \" Button", test, test1);
		Step_Start(24, "Paste the  BL number, click search  and fetch the record", test, test1);
		globalValueSearchWindow1(driver,dropdownCondition,globalSearchFilterdelivery,globalSearch_Number, "", "", "", "");
		waitForElement(driver, HBL_Num);
		sendKeys(driver, HBL_Num, HBL_Number);
		waitForElement(driver, retrivedGlobalValue);
		click(driver, retrivedGlobalValue);
		waitForElement(driver, SelectButton);
		click(driver, SelectButton);
		Step_End(24, "Paste the  BL number, click search  and fetch the record", test, test1);
		Step_Start(25, "Click the SHOW button", test, test1);
		waitForElement(driver, DO_show);
		doubleClick(driver, DO_show);
		Step_End(25, "Click the SHOW button", test, test1);
		Step_Start(26, "Select the container details in below grid", test, test1);
		waitForElement(driver, select_All_Checkbox_DO);
		click(driver, select_All_Checkbox_DO);
		Step_End(26, "Select the container details in below grid", test, test1);
		Step_Start(27, "Click the Save button", test, test1);
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		jsClick(driver, SaveButton_ToolBar);
		Step_End(27, "Click the Save button", test, test1);
		Step_Start(28, "Ensure system validated as \"Master/House BL Invoice(s) is not fully collected\"", test, test1);
		waitForPopup(driver,Popup_Message,DO_POP_EXP);
		String DO_POP_ACT = getText(driver, Popup_Message);
		if (DO_POP_EXP.equals(DO_POP_ACT)) {
			System.out.println("Matched || Expected Pop-up value is : " + DO_POP_EXP + " || Actual Pop-up value is : " + DO_POP_ACT);
			Extent_pass(driver,"Matched || Expected Pop-up value is : " + DO_POP_EXP + " || Actual Pop-up value is : " + DO_POP_ACT, test,test1);
			Extent_call(test, test1, DO_POP_ACT);
		} else {
			System.out.println("NotMatched || Expected Pop-up value is : " + DO_POP_EXP + " || Actual Pop-up value is : " + DO_POP_ACT);
			Extent_fail(driver,"NotMatched || Expected Pop-up value is : " + DO_POP_EXP + " || Actual Pop-up value is : " + DO_POP_ACT,test, test1);
		}
		Step_End(28, "Ensure system validated as \"Master/House BL Invoice(s) is not fully collected\"", test, test1);
		if(Reset_Option.equalsIgnoreCase("Yes")) {
			Extent_cal(test, test1, module_Receipt);
			moduleNavigate(driver, module_Receipt);
			scrollTop(driver);
			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);
			globalValueSearchWindow1(driver,dropdownCondition,globalSearchFilterOption_Receipt,globalSearch_Number, "", "", "", "");
			globalValueSearchWindowScrollAndSelect(driver, receipt_Status_Filter, receipt_Status_Filer_Data);
			waitForElement(driver, recieptNo_Textfield);
			actual_Receipt_No=getAttribute(driver, recieptNo_Textfield, "value");
			//	Cheque Realization
			Extent_cal(test, test1, Module_Cash_Deposit);
			moduleNavigate(driver, Module_Cash_Deposit);
			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);
			globalValueSearchWindow1(driver,dropdownCondition,GlobalSearchFilterOption_Cash_Deposit,actual_Receipt_No, "", "", "", "");
			waitForDisplay(driver, retrivedGlobalValue);
			if(isDisplayed(driver, retrivedGlobalValue)) {
				click(driver, retrivedGlobalValue);
				waitForElement(driver, SelectButton);
				click(driver, SelectButton);
				formatLocatorClick(driver, receipt_Row_CD, actual_Receipt_No);
				waitForElement(driver, Delete_button_toolBar);
				click(driver, Delete_button_toolBar);
				waitForElement(driver, popup_Message_Yes_Button);
				click(driver,popup_Message_Yes_Button);
				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
			}else {
				click(driver, globalSearchCloseIcon_L);
			}
			//	Receipt
			Extent_cal(test, test1, module_Receipt);
			scrollTop(driver);
			waitForElement(driver, reciept_Module);
			click(driver, reciept_Module);
			waitForElement(driver, Module_Close);
			click(driver, Module_Close);
			moduleNavigate(driver, module_Receipt);
			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);
			globalValueSearchWindow1(driver,dropdownCondition,globalSearchFilterOption_Receipt2,actual_Receipt_No, "", "", "", "");
			globalValueSearchWindowScrollAndSelect(driver, receipt_Status_Filter, receipt_Status_Filer_Data);

			scrollTop(driver);
			waitForElement(driver, reciept_remarks_TextArea);
			sendKeys(driver, reciept_remarks_TextArea, receiptRemark);
			waitForElement(driver, Delete_button_toolBar);
			click(driver, Delete_button_toolBar);
			waitForElement(driver, popup_Message_Yes_Button);
			click(driver, popup_Message_Yes_Button);
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);
			//Invoice Reversal
			Extent_cal(test, test1, module_InvoiceReversal);
			moduleNavigate(driver, module_InvoiceReversal);
			newButton(driver);
			waitForElement(driver, invoiceNo_SearchButton);
			click(driver, invoiceNo_SearchButton);
			globalValueSearchWindow(driver,dropdownCondition,globalSearchFilterOption_InvoiceReversal,globalSearch_Number, "", "", "", "");
			waitForElement(driver, invoiceReversal_Show_Button);
			click(driver, invoiceReversal_Show_Button);
			formatLocatorClick(driver, issuedInvoice_Row, issuedInvoiceColor);
			click(driver, invoiceReversal_Remarks_TextArea);
			sendKeys(driver, invoiceReversal_Remarks_TextArea, invoiceReversalRemarks);
			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			jsClick(driver, SaveButton_ToolBar);
			waitForDisplay(driver, popup_Message_Yes_Button);
			if(isdisplayed(driver, popup_Message_Yes_Button)) {
				click(driver, popup_Message_Yes_Button);
			}
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);
		}
		reSetAgencyConfiguration(driver, AgencyConfigurationModule, Agency_Search_Column_Header, Attribute_Search_Column_Header, Condition, AgencyUser, description, configuration_Reset, newlyadded, Set_As_Default);
		Extent_completed(testcase_Name, test, test1);
	}
}