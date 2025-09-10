package LRP_Import_Invoice_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;


import locators.ImportDocumentation_Locators;

public class TC_Import_Invoice_SC028 extends Keywords {

	public void Import_Invoice_SC028(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {
		String testcase_Name = "TC_Import_Invoice_SC028";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String Field_Names = Excel_data.get("Field_Names");
		String AgencyConfigurationModule = Excel_data.get("AgencyConfigurationModule");
		String Attribute_value = Excel_data.get("Attribute_value");
		String Value_checkbox_perform = Excel_data.get("Value_checkbox_perform");
		String Updated_pop = Excel_data.get("Updated_pop");
		String Value_checkbox_perform_Return = Excel_data.get("Value_checkbox_perform_Return");
		String AgencyCode_Header = Excel_data.get("AgencyCode_Header");
		String Search_Condition = Excel_data.get("Search_Condition");

		String Attribute_Select = String.format(ImportDocumentation_Locators.globalConfig_Attribute, Attribute_value);
		navigateUrl(driver, url);

		Extent_Start(testcase_Name, test, test1);

		LRP_Login(driver, Username, Password);

		verifyMainMenu(driver);

		Step_Start(1, "Switch to import agency", test, test1);

		SwitchProfile(driver, AgencyUser);

		Step_End(1, "Switch to import agency", test, test1);

		Step_Start(2, "open the accounting configuration", test, test1);

		moduleNavigate(driver, AgencyConfigurationModule);

		Step_End(2, "open the accounting configuration", test, test1);

		Step_Start(3,
				"Click the new button system has validate- Do you want to create a new Accounting Configuration ?YES or NO",
				test, test1);

		newButton(driver);

		Step_End(3,
				"Click the new button system has validate- Do you want to create a new Accounting Configuration ?YES or NO",
				test, test1);

		Step_Start(5, "Select the agency in agency field", test, test1);

		waitForElement(driver, acc_config_agency);
		click(driver, acc_config_agency);

		twoColumnSearchWindow(driver, AgencyCode_Header, Search_Condition, AgencyUser);

		Step_End(5, "Select the agency in agency field", test, test1);
		Step_Start(6, "click show button", test, test1);

		waitForElement(driver, Attributr_show);
		click(driver, Attributr_show);

		Step_End(6, "click show button", test, test1);

		Step_Start(8, "Retrieve the attribute -HRB", test, test1);

		waitForElement(driver, acc_config_filter);
		click(driver, acc_config_filter);
		waitForElement(driver, condition_filter);
		click(driver, condition_filter);
		waitForElement(driver, Attributr_search);
		sendKeys(driver, Attributr_search, Attribute_value);
		waitForDisplay(driver, Attribute_Select);
		if (isdisplayed(driver, Attribute_Select)) {
			waitForElement(driver, acc_Config_First_Value);
			doubleClick(driver, acc_Config_First_Value);

			waitForElement(driver, Value_checkbox);
			checkBox(driver, Value_checkbox, Value_checkbox_perform);
			waitForElement(driver, Value_checkbox_edit);
			click(driver, Value_checkbox_edit);

			waitForPopup(driver, popup_Message, Updated_pop);

			String Voyage_Value = getText(driver, popup_Message);
			System.out.println(Voyage_Value);

			if (Updated_pop.equals(Voyage_Value)) {
				System.out.println(
						"Matched || Expected value was : " + Updated_pop + " || Actual value was : " + Voyage_Value);
				Extent_pass(driver,
						"Matched || Expected value was : " + Updated_pop + " || Actual value was : " + Voyage_Value,
						test, test1);

			} else {
				System.out.println(
						"NotMatched || Expected value was : " + Updated_pop + " || Actual value was : " + Voyage_Value);
				Extent_fail(driver,
						"NotMatched || Expected value was : " + Updated_pop + " || Actual value was : " + Voyage_Value,
						test, test1);

			}
			Step_End(8, "Retrieve the attribute -HRB", test, test1);
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);

		} else {

			Step_Start(7, "Click the add button in configuration table", test, test1);
			waitForElement(driver, II_att_add_btn);
			click(driver, popup_Message_Ok_Button);

			Step_End(7, "Click the add button in configuration table", test, test1);

			Step_Start(8, "Retrieve the attribute -HRB", test, test1);

			waitForElement(driver, II_att_add_input);
			sendKeys(driver, II_att_add_input, Attribute_value);
			waitForElement(driver, package_search_input_select);
			click(driver, package_search_input_select);
			Step_End(8, "retrieve the attribute -HRB", test, test1);

			Step_Start(9, "select the HRB attribute", test, test1);

			waitForElement(driver, privilegeCode_Filter_SelectButton);
			click(driver, privilegeCode_Filter_SelectButton);
			Step_End(9, "select the HRB attribute", test, test1);

			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);

			waitForElement(driver, acc_config_filter);
			click(driver, acc_config_filter);
			waitForElement(driver, condition_filter);
			click(driver, condition_filter);
			waitForElement(driver, Attributr_search);
			sendKeys(driver, Attributr_search, Attribute_value);
			Step_Start(11, "HRB attribute value set as marked", test, test1);
			waitForDisplay(driver, Attribute_Select);
			if (isdisplayed(driver, Attribute_Select)) {
				waitForElement(driver, acc_Config_First_Value);
				doubleClick(driver, acc_Config_First_Value);
				waitForElement(driver, Value_checkbox);
				checkBox(driver, Value_checkbox, Value_checkbox_perform);
				waitForElement(driver, Value_checkbox_edit);
				click(driver, Value_checkbox_edit);

				Step_Start(10, "System has validate -Accounting configuration property(s) saved", test, test1);

				waitForPopup(driver, popup_Message, Updated_pop);

				String Voyage_Value = getText(driver, popup_Message);
				System.out.println(Voyage_Value);

				if (Updated_pop.equals(Voyage_Value)) {
					System.out.println("Matched || Expected value was : " + Updated_pop + " || Actual value was : "
							+ Voyage_Value);
					Extent_pass(driver,
							"Matched || Expected value was : " + Updated_pop + " || Actual value was : " + Voyage_Value,
							test, test1);

				} else {
					System.out.println("NotMatched || Expected value was : " + Updated_pop + " || Actual value was : "
							+ Voyage_Value);
					Extent_fail(driver, "NotMatched || Expected value was : " + Updated_pop + " || Actual value was : "
							+ Voyage_Value, test, test1);

				}
				Step_End(10, "System has validate -Accounting configuration property(s) saved", test, test1);

				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);

				waitForElement(driver, Close_Current_tab);
				click(driver, Close_Current_tab);

			}

			Step_End(11, "HRB attribute value set as marked", test, test1);

		}

		Step_Start(12, "open the import invoice", test, test1);

		moduleNavigate(driver, Field_Names);

		newButton(driver);

		Step_End(12, "open the import invoice", test, test1);

		Step_Start(13, "receipt button not showing in import invoice right side", test, test1);

		waitForDisplay(driver, II_receipt_button);
		if (!isdisplayed(driver, II_receipt_button)) {
			System.out.println(
					"Pass || Expected result is : Receipt button should not show in the right side || Actual result is : Receipt button was not present in the import invoice");
			Extent_pass(driver,
					"Pass || Expected result is : Receipt button should not show in the right side || Actual result is : Receipt button was not present in the import invoice",
					test, test1);
			Extent_call(test, test1, "Receipt button was not present in the import invoice");
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
		} else {
			System.out.println(
					"Fail || Expected result is : Receipt button should not show in the right side || Actual result is : Receipt button was present in the import invoice");
			Extent_fail(driver,
					"Fail || Expected result is : Receipt button should not show in the right side || Actual result is : Receipt button was present in the import invoice",
					test, test1);
		}

		Step_End(13, "receipt button not showing in import invoice right side", test, test1);

		Extent_call(test, test1, "Need to replace the Configuration as per the existing level.");
		moduleNavigate(driver, AgencyConfigurationModule);

		newButton(driver);

		waitForElement(driver, acc_config_agency);
		click(driver, acc_config_agency);

		twoColumnSearchWindow(driver, AgencyCode_Header, Search_Condition, AgencyUser);

		waitForElement(driver, Attributr_show);
		click(driver, Attributr_show);
		waitForElement(driver, acc_config_filter);
		click(driver, acc_config_filter);
		waitForElement(driver, condition_filter);
		click(driver, condition_filter);
		waitForElement(driver, Attributr_search);
		sendKeys(driver, Attributr_search, Attribute_value);
		waitForDisplay(driver, Attribute_Select);
		if (isdisplayed(driver, Attribute_Select)) {
			waitForElement(driver, acc_Config_First_Value);
			doubleClick(driver, acc_Config_First_Value);

			waitForElement(driver, Value_checkbox);
			checkBox(driver, Value_checkbox, Value_checkbox_perform);
			waitForElement(driver, Value_checkbox_edit);
			click(driver, Value_checkbox_edit);

			waitForPopup(driver, popup_Message, Updated_pop);

			String Voyage_Value = getText(driver, popup_Message);
			System.out.println(Voyage_Value);

			if (Updated_pop.equals(Voyage_Value)) {
				System.out.println(
						"Matched || Expected value was : " + Updated_pop + " || Actual value was : " + Voyage_Value);
				Extent_pass(driver,
						"Matched || Expected value was : " + Updated_pop + " || Actual value was : " + Voyage_Value,
						test, test1);

			} else {
				System.out.println(
						"NotMatched || Expected value was : " + Updated_pop + " || Actual value was : " + Voyage_Value);
				Extent_fail(driver,
						"NotMatched || Expected value was : " + Updated_pop + " || Actual value was : " + Voyage_Value,
						test, test1);

			}

			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);

		} else {
			waitForElement(driver, II_att_add_btn);
			click(driver, II_att_add_btn);
			waitForElement(driver, II_att_add_input);
			sendKeys(driver, II_att_add_input, Attribute_value);
			waitForElement(driver, package_search_input_select);
			click(driver, package_search_input_select);

			waitForElement(driver, privilegeCode_Filter_SelectButton);
			click(driver, privilegeCode_Filter_SelectButton);
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);

			waitForElement(driver, acc_config_filter);
			click(driver, acc_config_filter);
			waitForElement(driver, condition_filter);
			click(driver, condition_filter);
			waitForElement(driver, Attributr_search);
			sendKeys(driver, Attributr_search, Attribute_value);
			waitForDisplay(driver, Attribute_Select);
			if (isdisplayed(driver, Attribute_Select)) {
				waitForElement(driver, acc_Config_First_Value);
				doubleClick(driver, acc_Config_First_Value);
				waitForElement(driver, Value_checkbox);
				checkBox(driver, Value_checkbox, Value_checkbox_perform_Return);
				waitForElement(driver, Value_checkbox_edit);
				click(driver, Value_checkbox_edit);

				waitForPopup(driver, popup_Message, Updated_pop);

				String Voyage_Value = getText(driver, popup_Message);
				System.out.println(Voyage_Value);

				if (Updated_pop.equals(Voyage_Value)) {
					System.out.println("Matched || Expected value was : " + Updated_pop + " || Actual value was : "
							+ Voyage_Value);
					Extent_pass(driver,
							"Matched || Expected value was : " + Updated_pop + " || Actual value was : " + Voyage_Value,
							test, test1);

				} else {
					System.out.println("NotMatched || Expected value was : " + Updated_pop + " || Actual value was : "
							+ Voyage_Value);
					Extent_fail(driver, "NotMatched || Expected value was : " + Updated_pop + " || Actual value was : "
							+ Voyage_Value, test, test1);

				}

				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);

				waitForElement(driver, Close_Current_tab);
				click(driver, Close_Current_tab);

			}
		}

		Extent_completed(testcase_Name, test, test1);
	}

}
