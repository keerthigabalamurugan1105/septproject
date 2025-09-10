package LRP_Vendor_Invoice_Registration_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;

public class TC_Vendor_Invoice_Registration_SC56 extends Keywords {
	public void Vendor_Invoice_Registration_SC56(WebDriver driver, ExtentTest test, ExtentTest test1,
			String selected_Excel_dataset, Map<String, String> Excel_data, String url) {

		String testCaseName = "TC_Vendor_Invoice_Registration_SC56";

		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
		String moduleName = Excel_data.get("Module_Name");
		String agencyCode = Excel_data.get("AgencyCode");
		String dropdownCondition = Excel_data.get("DropdownCondition");
		String Vendor_Code_Search_VM = Excel_data.get("Vendor_Code_Search_VM");
		String vendorCode = Excel_data.get("VendorCode");
		String activityType = Excel_data.get("ActivityType");
		String value = Excel_data.get("value");
		String Header = Excel_data.get("Header");
		String value_two = Excel_data.get("value_two");
		String Select_Columns = Excel_data.get("Column_name");
		String invoiceAmount = Excel_data.get("invoiceAmount");
		String Module_Name_credit = Excel_data.get("Module_Name_credit");
		String credit_note = Excel_data.get("credit_note");
		String header_invoice_no = Excel_data.get("header_invoice_no");
		String popup_credit_note = Excel_data.get("popup_credit_note");
		String cannot_reverse_expected = Excel_data.get("cannot_reverse_expected");
		String Select_Columns_dispute = Excel_data.get("Select_Columns_dispute");
		String BackGroundColor = Excel_data.get("Colour");

		navigateUrl(driver, url);
		Extent_Start(testCaseName, test, test1);

		LRP_Login(driver, username, password);

		SwitchProfile(driver, agencyCode);
		Step_Start(1, "Enter the screen name as a \"Vendor Invoice Registration\" in the Search", test, test1);

		moduleNavigate(driver, moduleName);

		Step_End(1, "Enter the screen name as a \"Vendor Invoice Registration\" in the Search", test, test1);

		Step_Start(2, "Click the global search", test, test1);

		Step_Start(3, "Enter the Vendor invoice Reg no in the Vendor invoice Reg no field", test, test1);

		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);

		globalValueSearchWindow(driver, dropdownCondition, Vendor_Code_Search_VM, vendorCode, "", "", "", "");
		
		Step_End(2, "Click the global search", test, test1);
		Step_Start(3, "Enter the Vendor invoice  no in the Vendor invoice  no field", test, test1);

		waitForElement(driver, ven_invoice_no);
		sendKeys(driver, ven_invoice_no, value);
		Step_End(3, "Enter the Vendor invoice  no in the Vendor invoice  no field", test, test1);

		Step_Start(4, "Adding the Vendor type", test, test1);
		
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		
		waitForElement(driver, Vendor_activity_type);
		click(driver, Vendor_activity_type);

		String select_ActivityType = String.format(DropDown_Select, activityType);
		waitForElement(driver, select_ActivityType);
		click(driver, select_ActivityType);

		click(driver, Vendor_Invoice_HCN_Plus);

		twoColumnSearchWindow(driver, Header, dropdownCondition, value_two);

		waitForElement(driver, Add_Button_VIR);
		click(driver, Add_Button_VIR);

		Step_End(4, "Adding the Vendor type", test, test1);
		Step_Start(5, "Adding the invoice amount", test, test1);

		reArrangeAG_GridColumns(driver, Select_Columns);

		waitForElement(driver, invoiceAmount_Gridcell_VIR);
		doubleClick(driver, invoiceAmount_Gridcell_VIR);

		waitForElement(driver, invoiceAmount_Input_Gridcell_VIR);
		clearAndType(driver, invoiceAmount_Input_Gridcell_VIR, invoiceAmount);
		enter(driver);
		Step_End(5, "Adding the invoice amount", test, test1);
		Step_Start(6, "saving the invoice", test, test1);

		waitForElement(driver, SaveButton_ToolBar);

		click(driver, SaveButton_ToolBar);
		waitForElement(driver, popup_Message_Ok_Button);

		click(driver, popup_Message_Ok_Button);
		Step_End(6, "saving the invoice", test, test1);
		Step_Start(7, "Getting dispute amount", test, test1);

		reArrangeAG_GridColumns(driver, Select_Columns_dispute);
		String dispute_amount = getText(driver, dispute_amt);
		System.out.println("Dispute amount is" + dispute_amount);

		Step_End(7, "Getting dispute amount", test, test1);
		Step_Start(8, "adding the vendor invoice amount", test, test1);

		waitForElement(driver, Edit_Button_toolBar);

		click(driver, Edit_Button_toolBar);
		waitForElement(driver, Vendor_Invoice_input_VIR);
		clear(driver, Vendor_Invoice_input_VIR);
		waitForElement(driver, Vendor_Invoice_input_VIR);
		sendKeys(driver, Vendor_Invoice_input_VIR, invoiceAmount);
		waitForElement(driver, Confirmed_button_VIR);
		click(driver, Confirmed_button_VIR);
		Step_End(8, "adding the vendor invoice amount", test, test1);

		Step_Start(9, "saving the vendor invoice amount", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);
		Step_End(9, "saving the vendor invoice amount", test, test1);

		Step_Start(10, "Getting the  vendor invoice reg number", test, test1);

		waitForElement(driver, invoice_reg);

		String invoice_reg_no = getAttribute(driver, invoice_reg, "value");

		System.out.println(invoice_reg_no);

		waitForElement(driver, invoice_reg);
		String Act_col = getTextBackgroundColor(driver, invoice_reg);
		System.out.println("Backround Color: " + Act_col);

		String color = getColorName(Act_col);

		if (BackGroundColor.equals(color)) {
			System.out.println("Matched exp value : " + BackGroundColor + "actual value : " + color);
			Extent_pass(driver, "Matched || " + " Expected Report Activity is : " + BackGroundColor
					+ " || Actual Report Activity is : " + color, test, test1);
		} else {
			System.out.println("Not Matched exp value :" + BackGroundColor + "actual value : " + color);
			Extent_fail(driver, "Matched || " + " Expected Report Activity is : " + BackGroundColor
					+ " || Actual Report Activity is : " + color, test, test1);
		}

		Step_End(10, "Getting the  vendor invoice reg number", test, test1);
		Step_Start(11, "Navigate to Vendor credit note tab and  add Vendor code", test, test1);

		moduleNavigate(driver, Module_Name_credit);

		waitForElement(driver, ven_code_credit);
		click(driver, ven_code_credit);

		globalValueSearchWindow(driver, dropdownCondition, Vendor_Code_Search_VM, vendorCode, "", "", "", "");

		Step_End(11, "Navigate to Vendor credit note tab and  add Vendor code", test, test1);
		Step_Start(12, "add Vendor credit note number", test, test1);

		waitForElement(driver, ven_credit_note_no);
		sendKeys(driver, ven_credit_note_no, credit_note);
		Step_End(12, "add Vendor credit note number", test, test1);
		Step_Start(13, "add Vendor credit amount and click on vendor invoice number search button", test, test1);

		waitForElement(driver, ven_cred_amt);
		Newclear(driver, ven_cred_amt);
		sendKeys(driver, ven_cred_amt, dispute_amount);
		waitForElement(driver, ven_credit_note_no);
		click(driver, ven_credit_note_no);

		waitForElement(driver, venor_invoice_search);
		click(driver, venor_invoice_search);

		Step_End(13, "add Vendor credit amount and click on vendor invoice number search button", test, test1);
		Step_Start(14, "add  vendor invoice number and click save button", test, test1);

		twoColumnSearchWindow(driver, header_invoice_no, dropdownCondition, invoice_reg_no);

		waitForElement(driver, venor_invoice_add);
		click(driver, venor_invoice_add);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		Step_End(14, "add  vendor invoice number and click save button", test, test1);
		Step_Start(15, "Check the popup message in vendor credit notes page", test, test1);

		waitForElement(driver, popup_Message_Ok_Button);
		String popup_credit = getText(driver, popup_Message);
		System.out.println(popup_credit);

		if (popup_credit_note.equals(popup_credit)) {
			System.out.println("Matched || Expected Popup Message is : " + popup_credit_note
					+ " || Actual Popup Message is : " + popup_credit);
			Extent_pass(driver, "Matched || Expected Popup Message is : " + popup_credit_note
					+ " || Actual Popup Message is : " + popup_credit, test, test1);
			click(driver, popup_Message_Ok_Button);
		} else {
			System.out.println("NotMatched || Expected Popup Message is : " + popup_credit_note
					+ " || Actual Popup Message is : " + popup_credit);
			Extent_fail(driver, "NotMatched || Expected Popup Message is : " + popup_credit_note
					+ " || Actual Popup Message is : " + popup_credit, test, test1);
		}

		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);
		Step_End(15, "Check the popup message in vendor credit notes page", test, test1);
		Step_Start(16, "Click on invoice reverse button and  check the popup message", test, test1);

		waitForElement(driver, invoice_reverse);
		click(driver, invoice_reverse);

		waitForElement(driver, popup_Message_Ok_Button);
		String cannot_reverse_actual = getText(driver, popup_Message);

		if (cannot_reverse_expected.equals(cannot_reverse_actual)) {
			System.out.println("Matched || Expected Popup Message is : " + cannot_reverse_expected
					+ " || Actual Popup Message is : " + cannot_reverse_actual);
			Extent_pass(driver, "Matched || Expected Popup Message is : " + cannot_reverse_expected
					+ " || Actual Popup Message is : " + cannot_reverse_actual, test, test1);
			click(driver, popup_Message_Ok_Button);
		} else {
			System.out.println("NotMatched || Expected Popup Message is : " + cannot_reverse_expected
					+ " || Actual Popup Message is : " + cannot_reverse_actual);
			Extent_fail(driver, "NotMatched || Expected Popup Message is : " + cannot_reverse_expected
					+ " || Actual Popup Message is : " + cannot_reverse_actual, test, test1);
		}
		Step_Start(16, "Click on invoice reverse button and  check the popup message", test, test1);

		Extent_completed(testCaseName, test, test1);

	}
}
