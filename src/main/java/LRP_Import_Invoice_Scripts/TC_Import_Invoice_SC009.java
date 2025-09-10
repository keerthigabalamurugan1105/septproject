package LRP_Import_Invoice_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC009 extends Keywords {

	public void Import_Invoice_SC009(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String tc_Name = "TC_Import_Invoice_SC009";
		
		

		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
		String Agency_config_module = Excel_data.get("Agency_config_module");
		String import_Invoice_Module = Excel_data.get("import_Invoice_Module");
		String AgencyUser = Excel_data.get("AgencyUser");
		String Attribute_value = Excel_data.get("Attribute_value");
		String Value_checkbox_perform = Excel_data.get("Value_checkbox_perform");
		String Updated_pop = Excel_data.get("Updated_pop");
		String Value_checkbox_perform_Return = Excel_data.get("Value_checkbox_perform_Return");

		String Attribute_Select = String.format(globalConfig_Attribute, Attribute_value);

		Extent_Start(tc_Name, test, test1);
		navigateUrl(driver, url);

		LRP_Login(driver, username, password);

		verifyMainMenu(driver);

		Extent_call(test, test1, "**Switch the Profile Start**");

		SwitchProfile(driver, AgencyUser);

		Step_Start(1, " Open Accounting configuration module ", test, test1);

		if (Attribute_value.equalsIgnoreCase("NO_change")) {
			System.out.println("Accounting configiration was not changed");
		} else {
			Step_Start(1, " Open Accounting configuration module ", test, test1);
			moduleNavigate(driver, Agency_config_module);
			Step_End(1, " Open Accounting configuration module ", test, test1);
			Step_Start(2, " Click on new button if the New button is enabled else directly click on show button ", test,
					test1);
			newButton(driver);

			Step_Start(3, "put condition filter and click attribute search fields and add attribute, ", test, test1);

			waitForElement(driver, acc_config_agency);
			click(driver, acc_config_agency);
			waitForElement(driver, acc_config_agency_input);
			sendKeys(driver, acc_config_agency_input, AgencyUser);

			waitForElement(driver, package_search_input_select);
			click(driver, package_search_input_select);
			waitForElement(driver, Discharge_status_SelectBtn);
			click(driver, Discharge_status_SelectBtn);
			waitForElement(driver, Attributr_show);
			click(driver, Attributr_show);
			Step_End(2, " Click on new button if the New button is enabled else directly click on show button ", test,
					test1);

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
					System.out.println("Matched || Expected popup was : " + Updated_pop + " || Actual popup was : "
							+ Voyage_Value);
					Extent_pass(driver,
							"Matched || Expected popup was : " + Updated_pop + " || Actual popup was : " + Voyage_Value,
							test, test1);

				} else {
					System.out.println("NotMatched || Expected popup was : " + Updated_pop + " || Actual popup was : "
							+ Voyage_Value);
					Extent_fail(driver, "NotMatched || Expected popup was : " + Updated_pop + " || Actual popup was : "
							+ Voyage_Value, test, test1);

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
				Step_End(3, "put condition filter and click attribute search fields and add attribute, ", test, test1);
				sendKeys(driver, Attributr_search, Attribute_value);
				Step_Start(4, "double click the ROW, ", test, test1);

				waitForDisplay(driver, Attribute_Select);
				if (isdisplayed(driver, Attribute_Select)) {

					waitForElement(driver, acc_Config_First_Value);
					doubleClick(driver, acc_Config_First_Value);

					Step_End(4, "double click the ROW, ", test, test1);

					Step_Start(5, "Store initial the Value for the configuratio", test, test1);

					waitForElement(driver, Value_checkbox);
					checkBox(driver, Value_checkbox, Value_checkbox_perform);

					Step_End(5, "Store initial the Value for the configuratio", test, test1);

					Step_Start(6, "Click on edit button,", test, test1);

					waitForElement(driver, Value_checkbox_edit);
					click(driver, Value_checkbox_edit);

					Step_End(6, "Click on edit button,", test, test1);

					Step_Start(7, "system shows Validation as\"\" Accounting configuration property(s) updated\"\",,",
							test, test1);

					waitForPopup(driver, popup_Message, Updated_pop);

					String Voyage_Value = getText(driver, popup_Message);
					System.out.println(Voyage_Value);

					if (Updated_pop.equals(Voyage_Value)) {
						System.out.println("Matched || Expected popup was : " + Updated_pop + " || Actual popup was : "
								+ Voyage_Value);
						Extent_pass(driver, "Matched || Expected popup was : " + Updated_pop + " || Actual popup was : "
								+ Voyage_Value, test, test1);

					} else {
						System.out.println("NotMatched || Expected popup was : " + Updated_pop
								+ " || Actual popup was : " + Voyage_Value);
						Extent_fail(driver, "NotMatched || Expected popup was : " + Updated_pop
								+ " || Actual popup was : " + Voyage_Value, test, test1);

					}

					waitForElement(driver, popup_Message_Ok_Button);
					click(driver, popup_Message_Ok_Button);
					Step_End(7, "system shows Validation as\"\" Accounting configuration property(s) updated\"\",,",
							test, test1);
					waitForElement(driver, Close_Current_tab);
					click(driver, Close_Current_tab);

				}
			}
		}
		Step_Start(8, "open the import invoice module ", test, test1);
		moduleNavigate(driver, import_Invoice_Module);

		Step_End(8, "open the import invoice module ", test, test1);
		if (Attribute_value.equalsIgnoreCase("NO_change")) {
			Extent_call(test, test1, "Verify that if No Configuration enable system shows below Tabs");

			Extent_call(test, test1, "1. bl details");

			waitForElement(driver, Bl_Detial_tab);
			if (isElementEnabled(driver, Bl_Detial_tab)) {
				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, System displayed the show BL Details Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, System displayed the show BL Details Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, BL Details Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, BL Details Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "2. manifest charge");

			if (isElementEnabled(driver, Manifest_charges_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Manifest charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Manifest charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, Manifest charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, Manifest charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "3. non manifest charge");

			if (isElementEnabled(driver, Non_Manifest_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Non Manifest charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Non Manifest charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, Non Manifest charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, Non Manifest charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "4. detention charge");

			if (isElementEnabled(driver, Detention_Charges_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Detention charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Detention charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, Detention charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, Detention charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "5. storage charge");

			if (isElementEnabled(driver, port_Storage_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Storage charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Storage charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, Storage charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, Storage charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "6. additional charge");

			if (isElementEnabled(driver, Additional_charges_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Additional charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Additional charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, Additional charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, Additional charges Tab is not displayed",
						test, test1);
			}
		}

		if (Attribute_value.equalsIgnoreCase("EIM")) {

			Extent_call(test, test1,
					"Verify  that after load the bl in bl number field system has showing  the  following Tab,when accounting configuration enabled- EIM");

			Extent_call(test, test1, "1. bl details");

			waitForElement(driver, Bl_Detial_tab);
			if (isElementEnabled(driver, Bl_Detial_tab)) {
				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, System displayed the show BL Details Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, System displayed the show BL Details Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, BL Details Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, BL Details Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "2. manifest charge");

			if (isElementEnabled(driver, Manifest_charges_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Manifest charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Manifest charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, Manifest charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, Manifest charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "3. non manifest charge");

			if (isElementEnabled(driver, Non_Manifest_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Non Manifest charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Non Manifest charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, Non Manifest charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, Non Manifest charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "4. detention charge");

			if (isElementEnabled(driver, Detention_Charges_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Detention charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Detention charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, Detention charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, Detention charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "5. storage charge");

			if (isElementEnabled(driver, port_Storage_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Storage charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Storage charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, Storage charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, Storage charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "6. additional charge");

			if (isElementEnabled(driver, Additional_charges_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Additional charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Additional charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, Additional charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, Additional charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "7. E-invoice details");

			if (isElementEnabled(driver, E_invoice_Details_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show E-invoice details Tab || Actual result is : If 'No configuration is enabled, System displayed the show E-invoice details Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show E-invoice details Tab || Actual result is : If 'No configuration is enabled, System displayed the show E-invoice details Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show E-invoice details Tab || Actual result is : If 'No configuration is enabled, E-invoice details Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show E-invoice details Tab || Actual result is : If 'No configuration is enabled, E-invoice details Tab is not displayed",
						test, test1);
			}
		}

		if (Attribute_value.equalsIgnoreCase("HBR")) {

			Extent_call(test, test1,
					"Columns has to enable based on this accounting config,HBR-Invoice - Enable House BL Remarks Tab");

			Extent_call(test, test1, "1. bl details");

			waitForElement(driver, Bl_Detial_tab);
			if (isElementEnabled(driver, Bl_Detial_tab)) {
				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, System displayed the show BL Details Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, System displayed the show BL Details Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, BL Details Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, BL Details Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "2. manifest charge");

			if (isElementEnabled(driver, Manifest_charges_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Manifest charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Manifest charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, Manifest charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, Manifest charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "3. non manifest charge");

			if (isElementEnabled(driver, Non_Manifest_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Non Manifest charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Non Manifest charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, Non Manifest charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, Non Manifest charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "4. detention charge");

			if (isElementEnabled(driver, Detention_Charges_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Detention charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Detention charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, Detention charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, Detention charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "5. storage charge");

			if (isElementEnabled(driver, port_Storage_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Storage charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Storage charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, Storage charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, Storage charges Tab is not displayed",
						test, test1);
			}

			Extent_call(test, test1, "6. additional charge");

			if (isElementEnabled(driver, Additional_charges_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Additional charges Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Additional charges Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, Additional charges Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, Additional charges Tab is not displayed",
						test, test1);
			}
			Extent_call(test, test1, "7. House BL Remarks");
			waitForElement(driver, House_bl_remarks_tab);
			if (isElementEnabled(driver, House_bl_remarks_tab)) {

				System.out.println(
						"Pass || Expected result is : If 'No configuration is enabled, System should show House BL Remarks Tab || Actual result is : If 'No configuration is enabled, System displayed the show House BL Remarks Tab");
				Extent_pass(driver,
						"Pass || Expected result is : If 'No configuration is enabled, System should show House BL Remarks Tab || Actual result is : If 'No configuration is enabled, System displayed the show House BL Remarks Tab",
						test, test1);

			} else {
				System.out.println(
						"Fail || Expected result is : If 'No configuration is enabled, System should show House BL Remarks Tab || Actual result is : If 'No configuration is enabled, House BL Remarks Tab is not displayed");
				Extent_fail(driver,
						"Fail || Expected result is : If 'No configuration is enabled, System should show House BL Remarks Tab || Actual result is : If 'No configuration is enabled, House BL Remarks Tab is not displayed",
						test, test1);
			}
		}

		if (Attribute_value.equalsIgnoreCase("RDC")) {
			if (Value_checkbox_perform.equalsIgnoreCase("YES")) {

				Extent_call(test, test1,
						"Below column  enabled by enabling the accounting config,-RDC-Invoice - Restrict D&D calculation in Export/Import Invoice, If Y");

				Extent_call(test, test1, "1. bl details");

				waitForElement(driver, Bl_Detial_tab);
				if (isElementEnabled(driver, Bl_Detial_tab)) {
					System.out.println(
							"Pass || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, System displayed the show BL Details Tab");
					Extent_pass(driver,
							"Pass || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, System displayed the show BL Details Tab",
							test, test1);

				} else {
					System.out.println(
							"Fail || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, BL Details Tab is not displayed");
					Extent_fail(driver,
							"Fail || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, BL Details Tab is not displayed",
							test, test1);
				}

				Extent_call(test, test1, "2. manifest charge");

				if (isElementEnabled(driver, Manifest_charges_tab)) {

					System.out.println(
							"Pass || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Manifest charges Tab");
					Extent_pass(driver,
							"Pass || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Manifest charges Tab",
							test, test1);

				} else {
					System.out.println(
							"Fail || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, Manifest charges Tab is not displayed");
					Extent_fail(driver,
							"Fail || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, Manifest charges Tab is not displayed",
							test, test1);
				}

				Extent_call(test, test1, "3. non manifest charge");

				if (isElementEnabled(driver, Non_Manifest_tab)) {

					System.out.println(
							"Pass || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Non Manifest charges Tab");
					Extent_pass(driver,
							"Pass || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Non Manifest charges Tab",
							test, test1);

				} else {
					System.out.println(
							"Fail || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, Non Manifest charges Tab is not displayed");
					Extent_fail(driver,
							"Fail || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, Non Manifest charges Tab is not displayed",
							test, test1);
				}

				Extent_call(test, test1, "4. additional charge");
				if (isElementEnabled(driver, Additional_charges_tab)) {

					System.out.println(
							"Pass || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Additional charges Tab");
					Extent_pass(driver,
							"Pass || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Additional charges Tab",
							test, test1);

				} else {
					System.out.println(
							"Fail || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, Additional charges Tab is not displayed");
					Extent_fail(driver,
							"Fail || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, Additional charges Tab is not displayed",
							test, test1);
				}
			}

		}

		if (Attribute_value.equalsIgnoreCase("RDC")) {
			if (Value_checkbox_perform.equalsIgnoreCase("NO")) {
				Extent_call(test, test1,
						"Below column  enabled by enabling the accounting config,-RDC-Invoice - Restrict D&D calculation in Export/Import Invoice, If N");
				Extent_call(test, test1, "1. bl details");

				waitForElement(driver, Bl_Detial_tab);
				if (isElementEnabled(driver, Bl_Detial_tab)) {
					System.out.println(
							"Pass || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, System displayed the show BL Details Tab");
					Extent_pass(driver,
							"Pass || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, System displayed the show BL Details Tab",
							test, test1);

				} else {
					System.out.println(
							"Fail || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, BL Details Tab is not displayed");
					Extent_fail(driver,
							"Fail || Expected result is : If 'No configuration is enabled, System should show BL Details Tab || Actual result is : If 'No configuration is enabled, BL Details Tab is not displayed",
							test, test1);
				}

				Extent_call(test, test1, "2. manifest charge");

				if (isElementEnabled(driver, Manifest_charges_tab)) {

					System.out.println(
							"Pass || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Manifest charges Tab");
					Extent_pass(driver,
							"Pass || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Manifest charges Tab",
							test, test1);

				} else {
					System.out.println(
							"Fail || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, Manifest charges Tab is not displayed");
					Extent_fail(driver,
							"Fail || Expected result is : If 'No configuration is enabled, System should show Manifest charges Tab || Actual result is : If 'No configuration is enabled, Manifest charges Tab is not displayed",
							test, test1);
				}

				Extent_call(test, test1, "3. non manifest charge");

				if (isElementEnabled(driver, Non_Manifest_tab)) {

					System.out.println(
							"Pass || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Non Manifest charges Tab");
					Extent_pass(driver,
							"Pass || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Non Manifest charges Tab",
							test, test1);

				} else {
					System.out.println(
							"Fail || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, Non Manifest charges Tab is not displayed");
					Extent_fail(driver,
							"Fail || Expected result is : If 'No configuration is enabled, System should show Non Manifest charges Tab || Actual result is : If 'No configuration is enabled, Non Manifest charges Tab is not displayed",
							test, test1);
				}

				Extent_call(test, test1, "4. detention charge");

				if (isElementEnabled(driver, Detention_Charges_tab)) {

					System.out.println(
							"Pass || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Detention charges Tab");
					Extent_pass(driver,
							"Pass || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Detention charges Tab",
							test, test1);

				} else {
					System.out.println(
							"Fail || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, Detention charges Tab is not displayed");
					Extent_fail(driver,
							"Fail || Expected result is : If 'No configuration is enabled, System should show Detention charges Tab || Actual result is : If 'No configuration is enabled, Detention charges Tab is not displayed",
							test, test1);
				}

				Extent_call(test, test1, "5. storage charge");

				if (isElementEnabled(driver, port_Storage_tab)) {

					System.out.println(
							"Pass || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Storage charges Tab");
					Extent_pass(driver,
							"Pass || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Storage charges Tab",
							test, test1);

				} else {
					System.out.println(
							"Fail || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, Storage charges Tab is not displayed");
					Extent_fail(driver,
							"Fail || Expected result is : If 'No configuration is enabled, System should show Storage charges Tab || Actual result is : If 'No configuration is enabled, Storage charges Tab is not displayed",
							test, test1);
				}

				Extent_call(test, test1, "6. additional charge");

				if (isElementEnabled(driver, Additional_charges_tab)) {

					System.out.println(
							"Pass || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Additional charges Tab");
					Extent_pass(driver,
							"Pass || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, System displayed the show Additional charges Tab",
							test, test1);

				} else {
					System.out.println(
							"Fail || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, Additional charges Tab is not displayed");
					Extent_fail(driver,
							"Fail || Expected result is : If 'No configuration is enabled, System should show Additional charges Tab || Actual result is : If 'No configuration is enabled, Additional charges Tab is not displayed",
							test, test1);
				}
			}

		}

		Extent_call(test, test1,
				"EACH and Every data set system has to Reset the configuration what is available from the Begenning.");

		if (Attribute_value.equalsIgnoreCase("NO_change")) {
			System.out.println("Accounting configiration was not changed");
		} else {
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
			moduleNavigate(driver, Agency_config_module);
			newButton(driver);

			waitForElement(driver, acc_config_agency);
			click(driver, acc_config_agency);
			waitForElement(driver, acc_config_agency_input);
			sendKeys(driver, acc_config_agency_input, AgencyUser);

			waitForElement(driver, package_search_input_select);
			click(driver, package_search_input_select);
			waitForElement(driver, Discharge_status_SelectBtn);
			click(driver, Discharge_status_SelectBtn);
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
				checkBox(driver, Value_checkbox, Value_checkbox_perform_Return);
				waitForElement(driver, Value_checkbox_edit);
				click(driver, Value_checkbox_edit);

				waitForPopup(driver, popup_Message, Updated_pop);
				String Voyage_Value = getText(driver, popup_Message);
				System.out.println(Voyage_Value);
				if (Updated_pop.equals(Voyage_Value)) {
					System.out.println("Matched || Expected popup was : " + Updated_pop + " || Actual popup was : "
							+ Voyage_Value);
					Extent_pass(driver,
							"Matched || Expected popup was : " + Updated_pop + " || Actual popup was : " + Voyage_Value,
							test, test1);

				} else {
					System.out.println("Not Matched || Expected popup was : " + Updated_pop + " || Actual popup was : "
							+ Voyage_Value);
					Extent_fail(driver, "Not Matched || Expected popup was : " + Updated_pop + " || Actual popup was : "
							+ Voyage_Value, test, test1);

				}

				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
				waitForElement(driver, Close_Current_tab);
				click(driver, Close_Current_tab);

			}
		}

		Extent_completed(tc_Name, test, test1);

	}
}
