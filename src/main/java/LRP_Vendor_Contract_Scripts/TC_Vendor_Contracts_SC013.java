package LRP_Vendor_Contract_Scripts;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;

public class TC_Vendor_Contracts_SC013 extends Keywords {

	public void Vendor_Contracts_SC013(WebDriver driver, ExtentTest test, ExtentTest test1,
			String selected_Excel_dataset, Map<String, String> Excel_data, String url) {

		String testCaseName = "TC_Vendor_Contracts_SC013";

		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
		String moduleName = Excel_data.get("Module_Name");
		String agencyCode = Excel_data.get("AgencyCode");
		String Global_Search_Option = Excel_data.get("Global_Search_Option");
		String Global_Search_Condition = Excel_data.get("Global_Search_Condition");
		String Contract_Number = Excel_data.get("Contract_Number");
		String Grid_Filter_Columns = Excel_data.get("Grid_Filter_Columns");
		String ActivityCode_ForDelete = Excel_data.get("ActivityCode_ForDelete");
		String Main_Activity = Excel_data.get("Main_Activity");
		String Charge_Type = Excel_data.get("Charge_Type");
		String Contract_Amount = Excel_data.get("Contract_Amount");
		String Given_From_Date = Excel_data.get("From_Date");
		String To_Date = Excel_data.get("To_Date");
		String VC_ActivityCode_Header = Excel_data.get("VC_ActivityCode_Header");
		String Twocolumnsearch_Condition = Excel_data.get("Twocolumnsearch_Condition");
		String ActivityCode = Excel_data.get("ActivityCode");
		String Select_ChargeType = Excel_data.get("Select_ChargeType");
		String Charge_Type_Selected_popup = Excel_data.get("Charge_Type_Selected_popup");
		String Select_Eqp_Type = Excel_data.get("Select_Eqp_Type");
		String EquipmentType_Selected_Popup = Excel_data.get("EquipmentType_Selected_Popup");
		String Select_Eqp_Status = Excel_data.get("Select_Eqp_Status");
		String EquipmentStatus_Selected_Popup = Excel_data.get("EquipmentStatus_Selected_Popup");
		String Select_Eqp_Currency = Excel_data.get("Select_Eqp_Currency");
		String EquipmentCurrency_Selected_Popup = Excel_data.get("EquipmentCurrency_Selected_Popup");
		String Select_Disbursement = Excel_data.get("Select_Disbursement");
		String Send_Disbursement_Poup = Excel_data.get("Send_Disbursement_Poup");
		String Formula_Build_Option = Excel_data.get("Formula_Build_Option");
		String Formula_Value = Excel_data.get("Formula_Value");
		String Formula_Variable = Excel_data.get("Formula_Variable");
		String Formula_Variable_Header = Excel_data.get("Formula_Variable_Header");
		String Select_Formula_Condition = Excel_data.get("Select_Formula_Condition");
		String Num_Value_Formula = Excel_data.get("Num_Value_Formula");
		String Select_Slab_Option = Excel_data.get("Select_Slab_Option");
		String Cumulative_Select = Excel_data.get("Cumulative_Select");
		String From_input_Slab = Excel_data.get("From_input_Slab");
		String To_Input_Slab = Excel_data.get("To_Input_Slab");
		String Consonant_Input_Slab = Excel_data.get("Consonant_Input_Slab");
		String Renegotitate_Popup = Excel_data.get("Renegotitate_Popup");
		String Update_Confirmation_Popup = Excel_data.get("Update_Confirmation_Popup");
		String Updated_popup = Excel_data.get("Updated_popup");
		String NegotiatedBY = Excel_data.get("NegotiatedBY");
		String Negotiated_From_Date = Excel_data.get("Negotiated_From_Date");
		String Negotiated_To_Date = Excel_data.get("Negotiated_To_Date");
		String Saved_popup = Excel_data.get("Saved_popup");
		String Activitycode_column = Excel_data.get("Activitycode_column");

		Extent_Start(testCaseName, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, username, password);

		Step_Start(1,
				"Enter the screen name as 'Vendor contract' in module search field and select the saved contract using global search option in the toolbar",
				test, test1);

		SwitchProfile(driver, agencyCode);

		moduleNavigate(driver, moduleName);

		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);

		globalValueSearchWindow(driver, Global_Search_Condition, Global_Search_Option, Contract_Number, "", "", "", "");

		waitForElement(driver, contract_No_VC);

		String contractNo = getAttribute(driver, contract_No_VC, "value");

		if (contractNo.equals(Contract_Number)) {

			System.out.println("Expected contract no was retrieved || Expected no : " + Contract_Number
					+ " || Actual no : " + contractNo);
			Extent_pass(driver, "Expected contract no was retrieved || Expected no : " + Contract_Number
					+ " || Actual no : " + contractNo, test, test1);
		} else {

			System.out.println("Expected contract no was not retrieved || Expected no : " + Contract_Number
					+ " || Actual no : " + contractNo);
			Extent_fail(driver, "Expected contract no was not retrieved || Expected no : " + Contract_Number
					+ " || Actual no : " + contractNo, test, test1);

		}

		Step_End(1,
				"Enter the screen name as 'Vendor contract' in module search field and select the saved contract using global search option in the toolbar",
				test, test1);

		Step_Start(2, "Click on the tool bar 'Edit' button", test, test1);

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);

		Step_End(2, "Click on the tool bar 'Edit' button", test, test1);

		Step_Start(3, "Select any one of the activities to change the amount for LumpSum charge type", test, test1);
		
		
		List<String> activitycodes = splitAndExpand(ActivityCode_ForDelete);

		for (String activitycode : activitycodes) {

			reArrangeAG_GridColumnsNew(driver, AG_Gridcolumns_new, Activitycode_column);

			waitForElement(driver, Vendor_Filter);
			click(driver, Vendor_Filter);

			waitForElement(driver, VC_activity_Code_TF);
			clear(driver, VC_activity_Code_TF);
			sendKeys(driver, VC_activity_Code_TF, activitycode);

			waitForElement(driver, AG_Grid_First_Row);
			click(driver, AG_Grid_First_Row);
			RightClick(driver, AG_Grid_First_Row);

			waitForElement(driver, Remove_Selected_Items_VC);
			click(driver, Remove_Selected_Items_VC);

			if (isdisplayed(driver, popup_Message_Yes_Button)) {

				click(driver, popup_Message_Yes_Button);
			}

			waitForDisplay(driver, popup_Message_Yes_Button);
			if (isdisplayed(driver, popup_Message_Yes_Button)) {

				click(driver, popup_Message_Yes_Button);
			}

		}
		

		reArrangeAG_GridColumnsNew(driver, AG_Gridcolumns_new, Grid_Filter_Columns);

		waitForElement(driver, Vendor_Filter);
		click(driver, Vendor_Filter);

		waitForElement(driver, VC_MainActivity_filterInput);
		sendKeys(driver, VC_MainActivity_filterInput, Main_Activity);

		waitForElement(driver, VC_Chargetype_input);
		sendKeys(driver, VC_Chargetype_input, Charge_Type);

		waitForElement(driver, VC_Amount_input);
		doubleClick(driver, VC_Amount_input);
		Newclear(driver, VC_Amount_input);
		Actionsendkeys(driver, VC_Amount_input, Contract_Amount);

		waitForElement(driver, VC_Grid_row1);
		click(driver, VC_Grid_row1);

		waitForElement(driver, VC_Amount_input);
		String changed_Amount = getText(driver, VC_Amount_input).replace(",", "");

		if (changed_Amount.equals(Contract_Amount)) {

			System.out.println("Given amount was updated in the grid || Expected amount was : " + Contract_Amount
					+ " || Actual amount was : " + changed_Amount);
			Extent_pass(driver, "Given amount was updated in the grid || Expected amount was : " + Contract_Amount
					+ " || Actual amount was : " + changed_Amount, test, test1);

		} else {

			System.out.println("Given amount was not updated in the grid || Expected amount was : " + Contract_Amount
					+ " || Actual amount was : " + changed_Amount);
			Extent_fail(driver, "Given amount was not updated in the grid || Expected amount was : " + Contract_Amount
					+ " || Actual amount was : " + changed_Amount, test, test1);

		}

		Step_End(3, "Select any one of the activities to change the amount for LumpSum charge type", test, test1);

		Step_Start(4, "Select the required valid from and valid to date and also currency", test, test1);

		waitForElement(driver, valid_from_date_Vc);
		selectDatePicker(driver, valid_from_date_Vc, Given_From_Date);

		waitForElement(driver, valid_To_date_Vc);
		selectDatePicker(driver, valid_To_date_Vc, To_Date);

		Step_End(4, "Select the required valid from and valid to date and also currency", test, test1);

		Step_Start(5, "Select the main activity to add the required subactivity", test, test1);

		click(driver, VC_ResetFilter);

		waitForElement(driver, AG_Gridcolumns_new);
		click(driver, AG_Gridcolumns_new);

		Newclear(driver, Column_Search_Input);

		waitForElement(driver, Column_Search_Input);
		safeclick(driver, SelectAll_Column_CheckBox);

		waitForElement(driver, Column_Search_Input);
		safeclick(driver, SelectAll_Column_CheckBox);

		waitForElement(driver, AG_Gridcolumns_new);
		click(driver, AG_Gridcolumns_new);

//		List<String> activitycodes = splitAndExpand(ActivityCode_ForDelete);
//
//		for (String activitycode : activitycodes) {
//
//			reArrangeAG_GridColumnsNew(driver, AG_Gridcolumns_new, Activitycode_column);
//
//			waitForElement(driver, Vendor_Filter);
//			click(driver, Vendor_Filter);
//
//			waitForElement(driver, VC_activity_Code_TF);
//			clear(driver, VC_activity_Code_TF);
//			sendKeys(driver, VC_activity_Code_TF, activitycode);
//
//			waitForElement(driver, AG_Grid_First_Row);
//			click(driver, AG_Grid_First_Row);
//			RightClick(driver, AG_Grid_First_Row);
//
//			waitForElement(driver, Remove_Selected_Items_VC);
//			click(driver, Remove_Selected_Items_VC);
//
//			if (isdisplayed(driver, popup_Message_Yes_Button)) {
//
//				click(driver, popup_Message_Yes_Button);
//			}
//
//			waitForDisplay(driver, popup_Message_Yes_Button);
//			if (isdisplayed(driver, popup_Message_Yes_Button)) {
//
//				click(driver, popup_Message_Yes_Button);
//			}
//
//		}

		reArrangeAG_GridColumnsNew(driver, AG_Gridcolumns_new, Grid_Filter_Columns);

		waitForElement(driver, VC_ResetFilter);
		click(driver, VC_ResetFilter);

		waitForElement(driver, AG_Gridcolumns_new);
		click(driver, AG_Gridcolumns_new);

		Newclear(driver, Column_Search_Input);

		waitForElement(driver, Column_Search_Input);
		safeclick(driver, SelectAll_Column_CheckBox);

		waitForElement(driver, Column_Search_Input);
		safeclick(driver, SelectAll_Column_CheckBox);

		waitForElement(driver, AG_Gridcolumns_new);
		click(driver, AG_Gridcolumns_new);

		reArrangeAG_GridColumnsNew(driver, AG_Gridcolumns_new, Grid_Filter_Columns);

		waitForElement(driver, Vendor_Filter);
		click(driver, Vendor_Filter);

		waitForElement(driver, VC_MainActivity_filterInput);
		sendKeys(driver, VC_MainActivity_filterInput, Main_Activity);

		waitForElement(driver, VC_Grid_row1);
		click(driver, VC_Grid_row1);
		RightClick(driver, VC_Grid_row1);

		waitForElement(driver, Add_item_PAB);
		click(driver, Add_item_PAB);

		if (isdisplayed(driver, select_Button)) {

			twoColumnSearchWindow(driver, VC_ActivityCode_Header, Twocolumnsearch_Condition, ActivityCode);

		}

		Step_End(5, "Select the main activity to add the required subactivity", test, test1);

		Step_Start(6, " Give the required charge type by clicking edit input details", test, test1);

		waitForElement(driver, VC_ResetFilter);
		click(driver, VC_ResetFilter);

		waitForElement(driver, AG_Gridcolumns_new);
		click(driver, AG_Gridcolumns_new);

		Newclear(driver, Column_Search_Input);

		waitForElement(driver, Column_Search_Input);
		safeclick(driver, SelectAll_Column_CheckBox);

		waitForElement(driver, Column_Search_Input);
		safeclick(driver, SelectAll_Column_CheckBox);

		waitForElement(driver, AG_Gridcolumns_new);
		click(driver, AG_Gridcolumns_new);

		reArrangeAG_GridColumnsNew(driver, AG_Gridcolumns_new, Grid_Filter_Columns);

		waitForElement(driver, Vendor_Filter);
		click(driver, Vendor_Filter);

		waitForElement(driver, VC_MainActivity_filterInput);
		sendKeys(driver, VC_MainActivity_filterInput, Main_Activity);

		waitForElement(driver, ActivityCode_input);
		sendKeys(driver, ActivityCode_input, ActivityCode);

		waitForElement(driver, VC_Grid_row1);
		click(driver, VC_Grid_row1);

		Step_End(4, "Select the required valid from and valid to date and also currency", test, test1);

		waitForElement(driver, edit_input_field_Vc);
		click(driver, edit_input_field_Vc);

		waitForElement(driver, ChargeType_Input_VC);
		click(driver, ChargeType_Input_VC);

		formatLocatorClick(driver, Select_ChargeTypeOption, Select_ChargeType);

		waitForPopup(driver, Popup_Message, Charge_Type_Selected_popup);
		String ChargeType_Popup_Act = getText(driver, Popup_Message);
		if (Charge_Type_Selected_popup.equals(ChargeType_Popup_Act)) {
			System.out.println("Charge Type Popup Matched || Expected Popup : " + Charge_Type_Selected_popup
					+ " || Actual Popup : " + ChargeType_Popup_Act);
			Extent_pass(driver, "Charge Type Popup Matched || Expected Popup : " + Charge_Type_Selected_popup
					+ " || Actual Popup : " + ChargeType_Popup_Act, test, test1);
		} else {
			System.out.println("Charge Type Popup Not Matched || Expected Popup : " + Charge_Type_Selected_popup
					+ " || Actual Popup : " + ChargeType_Popup_Act);
			Extent_fail(driver, "Charge Type Popup Not Matched || Expected Popup : " + Charge_Type_Selected_popup
					+ " || Actual Popup : " + ChargeType_Popup_Act, test, test1);
		}
		elementnotvisible1(driver, Popup_Message);

		waitForElement(driver, equip_type_dd_label_Vc);
		jsClick(driver, equip_type_dd_label_Vc);
		formatLocatorClick(driver, equip_type_options_Vc, Select_Eqp_Type);

		waitForPopup(driver, Popup_Message, EquipmentType_Selected_Popup);
		String Eqp_Popup_Act = getText(driver, Popup_Message);
		if (EquipmentType_Selected_Popup.equals(Eqp_Popup_Act)) {
			System.out.println("Equipement Type Popup Matched || Expected Popup : " + EquipmentType_Selected_Popup
					+ " || Actual Popup : " + Eqp_Popup_Act);
			Extent_pass(driver, "Equipement Type Popup Matched || Expected Popup : " + EquipmentType_Selected_Popup
					+ " || Actual Popup : " + Eqp_Popup_Act, test, test1);
		} else {
			System.out.println("Equipement Type Popup Not Matched || Expected Popup : " + EquipmentType_Selected_Popup
					+ " || Actual Popup : " + Eqp_Popup_Act);
			Extent_fail(driver, "Equipement Type Popup Not Matched || Expected Popup : " + EquipmentType_Selected_Popup
					+ " || Actual Popup : " + Eqp_Popup_Act, test, test1);
		}
		elementnotvisible1(driver, Popup_Message);

		waitForElement(driver, eqp_sts_label_vc);
		jsClick(driver, eqp_sts_label_vc);
		formatLocatorClick(driver, equip_sts_Vc_option, Select_Eqp_Status);

		waitForPopup(driver, Popup_Message, EquipmentStatus_Selected_Popup);
		String EqpStatus_Popup_Act = getText(driver, Popup_Message);
		if (EquipmentStatus_Selected_Popup.equals(EqpStatus_Popup_Act)) {
			System.out.println("Equipement Status Popup Matched || Expected Popup : " + EquipmentStatus_Selected_Popup
					+ " || Actual Popup : " + EqpStatus_Popup_Act);
			Extent_pass(driver, "Equipement Status Popup Matched || Expected Popup : " + EquipmentStatus_Selected_Popup
					+ " || Actual Popup : " + EqpStatus_Popup_Act, test, test1);
		} else {
			System.out.println("Equipement Status Popup Not Matched || Expected Popup : "
					+ EquipmentStatus_Selected_Popup + " || Actual Popup : " + EqpStatus_Popup_Act);
			Extent_fail(driver, "Equipement Status Popup Not Matched || Expected Popup : "
					+ EquipmentStatus_Selected_Popup + " || Actual Popup : " + EqpStatus_Popup_Act, test, test1);
		}
		elementnotvisible1(driver, Popup_Message);

		waitForElement(driver, currency_dd_Vc);
		jsClick(driver, currency_dd_Vc);
		formatLocatorClick(driver, currency_dd_options, Select_Eqp_Currency);

		waitForPopup(driver, Popup_Message, EquipmentCurrency_Selected_Popup);
		String EqpCurrency_Popup_Act = getText(driver, Popup_Message);
		if (EquipmentCurrency_Selected_Popup.equals(EqpCurrency_Popup_Act)) {
			System.out.println("Equipement Currency Popup Matched || Expected Popup : "
					+ EquipmentCurrency_Selected_Popup + " || Actual Popup : " + EqpCurrency_Popup_Act);
			Extent_pass(driver, "Equipement Currency Popup Matched || Expected Popup : "
					+ EquipmentCurrency_Selected_Popup + " || Actual Popup : " + EqpCurrency_Popup_Act, test, test1);
		} else {
			System.out.println("Equipement Currency Popup Not Matched || Expected Popup : "
					+ EquipmentCurrency_Selected_Popup + " || Actual Popup : " + EqpCurrency_Popup_Act);
			Extent_fail(
					driver, "Equipement Currency Popup Not Matched || Expected Popup : "
							+ EquipmentCurrency_Selected_Popup + " || Actual Popup : " + EqpCurrency_Popup_Act,
					test, test1);
		}
		elementnotvisible1(driver, Popup_Message);

		waitForElement(driver, Disbursement_Input_VC);
		click(driver, Disbursement_Input_VC);
		formatLocatorClick(driver, Select_Disbursement_option_VC, Select_Disbursement);

		waitForPopup(driver, Popup_Message, Send_Disbursement_Poup);
		String Disbursement_Popup_Act = getText(driver, Popup_Message);
		if (Send_Disbursement_Poup.equals(Disbursement_Popup_Act)) {
			System.out.println("Disbursement Popup Matched || Expected Popup : " + Send_Disbursement_Poup
					+ " || Actual Popup : " + Disbursement_Popup_Act);
			Extent_pass(driver, "Disbursement Popup Matched || Expected Popup : " + Send_Disbursement_Poup
					+ " || Actual Popup : " + Disbursement_Popup_Act, test, test1);
		} else {
			System.out.println("Disbursement Popup Not Matched || Expected Popup : " + Send_Disbursement_Poup
					+ " || Actual Popup : " + Disbursement_Popup_Act);
			Extent_fail(driver, "Disbursement Popup Not Matched || Expected Popup : " + Send_Disbursement_Poup
					+ " || Actual Popup : " + Disbursement_Popup_Act, test, test1);
		}
		elementnotvisible1(driver, Popup_Message);

		Step_End(6, " Give the required charge type by clicking edit input details", test, test1);

		Step_Start(7,
				"If the charge type is Sub to formula, Click on the formula builder to give the required formula details",
				test, test1);

		if (Select_ChargeType.equals("Sub to Formula")) {

			waitForElement(driver, Formula_builder_btn_VC);
			click(driver, Formula_builder_btn_VC);

			waitForElement(driver, Formula_Bulder_Window_VC);

			if (Formula_Build_Option.equals("By_Sendkeys")) {
				waitForElement(driver, Formula_Input_FormulaBuilder_VC);
				sendKeys(driver, Formula_Input_FormulaBuilder_VC, Formula_Value);

			} else {

				waitForElement(driver, Variable_SearchBtn_VC);
				click(driver, Variable_SearchBtn_VC);

				twoColumnSearchWindowMultipleValue(driver, Formula_Variable_Header, Twocolumnsearch_Condition,
						Formula_Variable);

				waitForElement(driver, Assign_Btn_FormulaBuilder_VC);
				click(driver, Assign_Btn_FormulaBuilder_VC);

				formatLocatorClick(driver, Select_Condition_Formula_VC, Select_Formula_Condition);

				waitForElement(driver, Elements_FormulaBuild_VC);
				click(driver, Elements_FormulaBuild_VC);

				waitForElement(driver, Variable_Input_Formula_VC);
				sendKeys(driver, Variable_Input_Formula_VC, Num_Value_Formula);

				waitForElement(driver, Assign_Btn_Element_VC);
				click(driver, Assign_Btn_Element_VC);

				waitForElement(driver, Slab_Builder_Btn_VC);
				click(driver, Slab_Builder_Btn_VC);

				waitForElement(driver, Slab_builder_Window_VC);
				formatLocatorDoubleClick(driver, Variable_Column_SlabBuilder_VC, Formula_Variable);

				formatLocatorClick(driver, SlabType_select, Select_Slab_Option);

				waitForElement(driver, From_Input_Colum_Slab_VC);
				doubleClick(driver, From_Input_Colum_Slab_VC);
				sendKeys(driver, From_Input_Slab_VC, From_input_Slab);

				doubleClick(driver, To_Input_Column_Slab_VC);
				sendKeys(driver, To_Input_Slab_VC, To_Input_Slab);

				doubleClick(driver, Consant_Input_Column_Slab_VC);
				sendKeys(driver, Consant_Input_Slab_VC, Consonant_Input_Slab);

				if (Cumulative_Select.equalsIgnoreCase("Yes")) {
					waitForElement(driver, Cumulative_Checkbox_VC);
					click(driver, Cumulative_Checkbox_VC);
				}

				waitForElement(driver, Save_Slab_button_VC);
				click(driver, Save_Slab_button_VC);

				waitForElement(driver, Slab_ok_Btn_VC);
				click(driver, Slab_ok_Btn_VC);

			}
			waitForElement(driver, Formula_Ok_Btn_VC);
			click(driver, Formula_Ok_Btn_VC);

		}

		Step_End(7,
				"If the charge type is Sub to formula, Click on the formula builder to give the required formula details",
				test, test1);

		Step_Start(8, "Click on the tool bar save button", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(8, "Click on the tool bar save button", test, test1);

		Step_Start(9, "Check whether the system populates the confirmation message as 'Do you want to renegotiate?'",
				test, test1);

		waitForPopup(driver, popup_Message, Renegotitate_Popup);

		String actual_negotiate_Popup = getText(driver, popup_Message);

		if (actual_negotiate_Popup.equals(Renegotitate_Popup)) {

			System.out.println("Renegotiate popup is displayed || Expected popup message was : " + Renegotitate_Popup
					+ " || Actual popup message was : " + actual_negotiate_Popup);
			Extent_pass(driver, "Renegotiate popup is displayed || Expected popup message was : " + Renegotitate_Popup
					+ " || Actual popup message was : " + actual_negotiate_Popup, test, test1);

		} else {

			System.out.println("Renegotiate popup is not displayed || Expected popup message was : "
					+ Renegotitate_Popup + " || Actual popup message was : " + actual_negotiate_Popup);
			Extent_fail(driver, "Renegotiate popup is not displayed || Expected popup message was : "
					+ Renegotitate_Popup + " || Actual popup message was : " + actual_negotiate_Popup, test, test1);
		}

		Step_End(9, "Check whether the system populates the confirmation message as 'Do you want to renegotiate?'",
				test, test1);

		Step_Start(10, "Click on 'No' option", test, test1);

		waitForElement(driver, popup_Message_No_Button);
		click(driver, popup_Message_No_Button);

		Step_End(10, "Click on 'No' option", test, test1);

		Step_Start(11,
				"Check whether the system populates the confirmation message as 'Do you want to update this contract?'",
				test, test1);

		waitForPopup(driver, popup_Message, Update_Confirmation_Popup);

		String Actualconfirmation_Popup = getText(driver, popup_Message);

		if (Actualconfirmation_Popup.equals(Update_Confirmation_Popup)) {

			System.out.println("Update confirmation popup is displayed || Expected popup message was : "
					+ Update_Confirmation_Popup + " || Actual popup message was : " + Actualconfirmation_Popup);
			Extent_pass(driver,
					"Update confirmation popup is displayed || Expected popup message was : "
							+ Update_Confirmation_Popup + " || Actual popup message was : " + Actualconfirmation_Popup,
					test, test1);

		} else {

			System.out.println("Update confirmation popup is not displayed || Expected popup message was : "
					+ Update_Confirmation_Popup + " || Actual popup message was : " + Actualconfirmation_Popup);
			Extent_fail(driver,
					"Update confirmation popup is not displayed || Expected popup message was : "
							+ Update_Confirmation_Popup + " || Actual popup message was : " + Actualconfirmation_Popup,
					test, test1);
		}

		Step_End(11,
				"Check whether the system populates the confirmation message as 'Do you want to update this contract?'",
				test, test1);

		Step_Start(12, "Click on 'No' option", test, test1);

		waitForElement(driver, popup_Message_No_Button);
		click(driver, popup_Message_No_Button);

		Step_End(12, "Click on 'No' option", test, test1);

		Step_Start(13, "Ensure that the vendor contract details are not updated", test, test1);

		if (!isdisplayed(driver, popup_Message_Ok_Button)) {

			System.out.println(
					"Expected result is : If the user click No button, Vendor contract should not be updated || Actual result is : If the user click No button, Vendor contract is not updated");
			Extent_pass(driver,
					"Expected result is : If the user click No button, Vendor contract should not be updated || Actual result is : If the user click No button, Vendor contract is not updated ",
					test, test1);
		} else {

			System.out.println(
					"Expected result is : If the user click No button, Vendor contract should not be updated || Actual result is : If the user click No button, Vendor contract is updated");
			Extent_fail(driver,
					"Expected result is : If the user click No button, Vendor contract should not be updated || Actual result is : If the user click No button, Vendor contract is updated ",
					test, test1);

		}

		Step_End(13, "Ensure that the vendor contract details are not updated", test, test1);

		Step_Start(14, " Click on 'Yes' option for the confirmation message 'Do you want to update  the contract?'",
				test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForElement(driver, popup_Message_No_Button);
		click(driver, popup_Message_No_Button);

		waitForElement(driver, popup_Message_Yes_Button);
		click(driver, popup_Message_Yes_Button);

		Step_End(14, " Click on 'Yes' option for the confirmation message 'Do you want to update  the contract?'", test,
				test1);

		Step_Start(15, "Click on 'ok' option for the validation message 'Vendor contracts updated'", test, test1);

		waitForPopup(driver, popup_Message, Updated_popup);

		String ActualUpdated_Popup = getText(driver, popup_Message);

		if (ActualUpdated_Popup.equals(Updated_popup)) {

			System.out.println("Vendor contract details are updated || Expected popup message was : " + Updated_popup
					+ " || Actual popup message was : " + ActualUpdated_Popup);
			Extent_pass(driver, "Vendor contract details are updated || Expected popup message was : " + Updated_popup
					+ " || Actual popup message was : " + ActualUpdated_Popup, test, test1);

		} else {

			System.out.println("Vendor contract details are updated || Expected popup message was : " + Updated_popup
					+ " || Actual popup message was : " + ActualUpdated_Popup);
			Extent_fail(driver, "Vendor contract details are updated || Expected popup message was : " + Updated_popup
					+ " || Actual popup message was : " + ActualUpdated_Popup, test, test1);
		}

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		Step_End(15, "Click on 'ok' option for the validation message 'Vendor contracts updated'", test, test1);

		Step_Start(16, "Click on 'Yes' for the confirmation message 'Do you want renegotiate?'", test, test1);

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForElement(driver, popup_Message_Yes_Button);
		click(driver, popup_Message_Yes_Button);

		Step_End(16, "Click on 'Yes' for the confirmation message 'Do you want renegotiate?'", test, test1);

		Step_Start(17, "Enter the negotiated by and enter the required negotiated valid from and valid to details",
				test, test1);

		waitForElement(driver, Negotiated_By);
		sendKeys(driver, Negotiated_By, NegotiatedBY);

		waitForElement(driver, Negotiated_FromDate);
		selectDatePicker(driver, Negotiated_FromDate, Negotiated_From_Date);

		waitForElement(driver, Negotiated_ToDate);
		selectDatePicker(driver, Negotiated_ToDate, Negotiated_To_Date);

		Step_End(17, "Enter the negotiated by and enter the required negotiated valid from and valid to details", test,
				test1);

		Step_Start(18, "Click on 'ok' option", test, test1);

		waitForElement(driver, Negotiated_Ok);
		click(driver, Negotiated_Ok);

		Step_End(18, "Click on 'ok' option", test, test1);

		Step_Start(19, "Ensure that the system shows the message as Vendor contract saved and click 'ok' option", test,
				test1);

		waitForPopup(driver, popup_Message, Saved_popup);

		String ActualSaved_Popup = getText(driver, popup_Message);

		if (ActualSaved_Popup.equals(Saved_popup)) {

			System.out.println("Vendor contract details are updated || Expected popup message was : " + Saved_popup
					+ " || Actual popup message was : " + ActualSaved_Popup);
			Extent_pass(driver, "Vendor contract details are updated || Expected popup message was : " + Saved_popup
					+ " || Actual popup message was : " + ActualSaved_Popup, test, test1);

		} else {

			System.out.println("Vendor contract details are updated || Expected popup message was : " + Saved_popup
					+ " || Actual popup message was : " + ActualSaved_Popup);
			Extent_fail(driver, "Vendor contract details are updated || Expected popup message was : " + Saved_popup
					+ " || Actual popup message was : " + ActualSaved_Popup, test, test1);
		}

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		Step_End(19, "Ensure that the system shows the message as Vendor contract saved and click 'ok' option", test,
				test1);

		Extent_completed(testCaseName, test, test1);

	}
}
