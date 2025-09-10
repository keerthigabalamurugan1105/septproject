package LRP_Vendor_Invoice_Registration_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Vendor_Invoice_Registration_SC01 extends Keywords {
	public void Vendor_Invoice_Registration_SC01(WebDriver driver, ExtentTest test, ExtentTest test1,
			String selected_Excel_dataset,Map<String, String> Excel_data,String url) {

		String testCaseName = "TC_Vendor_Invoice_Registration_SC01";
		// Get data from excel sheet
		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
		String Module_Name = Excel_data.get("Module_Name");
		String dropdownCondition = Excel_data.get("DropdownCondition");
		String Vendor_Code_Search_VM = Excel_data.get("Vendor_Code_Search_VM");
		String vendorCode = Excel_data.get("VendorCode");
		String Vendor_Master_Module = Excel_data.get("Vendor_Master_Module");
		String Vendor_Code_header=Excel_data.get("Vendor_Code_header");
		String Condition_Filter=Excel_data.get("Condition_Filter");
		String Vendor_Code_value =Excel_data.get("Vendor_Code_value");
		String costConfiguration_Module = Excel_data.get("CostConfiguration_Module");
		String cost_Attribute = Excel_data.get("cost_Attribute");
		String value = Excel_data.get("Value");
		String Open_Value = Excel_data.get("Open_Value");
		String Approved_Value = Excel_data.get("Approved_Value");
		String Exp_pop = Excel_data.get("Exp_pop");
		

		navigateUrl(driver, url);

		Extent_Start(testCaseName, test, test1);

		// Login

		LRP_Login(driver, username, password);

		//	Vendor Master
		Step_Start(1, "Enter the screen name as a \"Vendor Invoice Registration\" in the Search", test, test1);
		moduleNavigate(driver, Module_Name);
		Step_End(1, "Enter the screen name as a \"Vendor Invoice Registration\" in the Search", test, test1);

		Step_Start(2, "Click the Vendor code search ", test, test1);
		waitForElement(driver, Vedor_Code_Search_Button_VIR);
		click(driver,Vedor_Code_Search_Button_VIR);
		Step_End(2, "Click the Vendor code search ", test, test1);


		Step_Start(3, "Select the required vendor", test, test1);
		globalValueSearchWindow(driver, dropdownCondition, Vendor_Code_Search_VM, vendorCode, "", "", "", "");
		Step_End(3, "Select the required vendor", test, test1);

		Step_Start(3.1, "Vendor code and name based on the vendor master", test, test1);
		waitForElement(driver, Close_Current_tab);
		click(driver,Close_Current_tab);
		moduleNavigate(driver, Vendor_Master_Module);

		AGGridValueFilter(driver,Vendor_Code_header,Condition_Filter,Vendor_Code_value);

		waitForElement(driver, Vendor_Master_Eye_icon);
		click(driver,Vendor_Master_Eye_icon);

		waitForElement(driver, Close_Current_tab);
		click(driver,Close_Current_tab);


		Step_End(3.1, "Vendor code and name based on the vendor master", test, test1);


		Step_Start(3.2, "In that vendor master based on the VES Configuration", test, test1);

		moduleNavigate(driver, costConfiguration_Module);

		waitForElement(driver, cost_Attribute_Filter_CSO);
		sendKeys(driver, cost_Attribute_Filter_CSO, cost_Attribute);

		waitForElement(driver, retrieved_Attribute_Value_CSO);
		doubleClick(driver, retrieved_Attribute_Value_CSO);

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);

		waitForElement(driver, value_Textfield_CSO);
		clearAndType(driver, value_Textfield_CSO, value);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);


		Step_End(3.2, "In that vendor master based on the VES Configuration", test, test1);

		moduleNavigate(driver, Vendor_Master_Module);

		AGGridValueFilter(driver,Vendor_Code_header,Condition_Filter,Vendor_Code_value);

		waitForElement(driver, Vendor_Master_Eye_icon);
		click(driver,Vendor_Master_Eye_icon);

		Step_Start(3.3, "While the value is \"Y\" We can able to approve or Open", test, test1);
		if(value.equalsIgnoreCase("Y")){
			waitForDisplay(driver, Vendor_Master_Status_Box);
			if(isdisplayed(driver, Vendor_Master_Status_Box)) {
				System.out.println("Matched || Expected : In cost configuration module VES attribute value is 'Y' then in vendor Master module Open and Approved Status buttons Should be display || Actual : In cost configuration module VES attribute value is 'Y' then in vendor Master module Open and Approved Status buttons is display");
				Extent_pass(driver, "Matched ||Expected : In cost configuration module VES attribute value is 'Y' then in vendor Master module Open and Approved Status buttons Should be display || Actual : In cost configuration module VES attribute value is 'Y' then in vendor Master module Open and Approved Status buttons is display", test, test1);

			}else {
				System.out.println("Not Matched || Expected : In cost configuration module VES attribute value is 'Y' then in vendor Master module Open and Approved Status buttons Should be display || Actual : In cost configuration module VES attribute value is 'Y' then in vendor Master module Open and Approved Status buttons is display");
				Extent_fail(driver, "Not Matched || Expected : In cost configuration module VES attribute value is 'Y' then in vendor Master module Open and Approved Status buttons Should be display|| Actual : In cost configuration module VES attribute value is 'Y' then in vendor Master module Open and Approved Status buttons is display", test, test1);
			}
			Step_End(3.3, "While the value is \"Y\" We can able to approve or Open", test, test1);
			waitForElement(driver, Vendor_Master_Status);
			String status_value= getText(driver, Vendor_Master_Status);

			moduleNavigate(driver, Module_Name);

		
			waitForElement(driver, Vedor_Code_Search_Button_VIR);
			click(driver,Vedor_Code_Search_Button_VIR);
			

			
			globalValueSearchWindow1(driver, dropdownCondition, Vendor_Code_Search_VM, vendorCode, "", "", "", "");
			

			if(status_value.equalsIgnoreCase(Approved_Value)) {
				waitForDisplay(driver, retrivedGlobalValue);
				if(isDisplayed(driver, retrivedGlobalValue)) {
					System.out.println("Matched || Expected : The approved values are should be display in vendor invoice Registraction module Vendor code search option || Actual : The approved values are is displayed in vendor invoice Registraction module Vendor code search option");
					Extent_pass(driver, "Matched || Expected : The approved values are should be display in vendor invoice Registraction module Vendor code search option || Actual : The approved values are is  displayed in vendor invoice Registraction module Vendor code search option", test, test1);
				}else {
					System.out.println("Not Matched || Expected : The approved values are should be display in vendor invoice Registraction module Vendor code search option || Actual : The approved values are is Not displayed in vendor invoice Registraction module Vendor code search option");
					Extent_fail(driver, "Not Matched || Expected : The approved values are should be display in vendor invoice Registraction module Vendor code search option || Actual : The approved values are is  Not displayed in vendor invoice Registraction module Vendor code search option", test, test1);
				}
				waitForElement(driver, retrivedGlobalValue);
				click(driver, retrivedGlobalValue);
				waitForElement(driver, SelectButton);
				click(driver, SelectButton);
			}else if(status_value.equalsIgnoreCase(Open_Value)){

				waitForPopup(driver, Popup_Message, Exp_pop);
				String Act_pop =getText(driver, Popup_Message);

				if(Exp_pop.equals(Act_pop)) {
					System.out.println("Matched || Expected : The open status values are should not display in vendor invoice Registraction module Vendor code search option || The expeted popup message is : "+ Exp_pop +" || The actual popup message is displayed : "+Act_pop  );
					Extent_pass(driver,"Matched || Expected : The open status values are should not display in vendor invoice Registraction module Vendor code search option || The expeted popup message is : "+ Exp_pop +" || The actual popup message is displayed : "+Act_pop,test, test1 );
				}

				System.out.println("Not Matched || Expected : The open status values are should not display in vendor invoice Registraction module Vendor code search option || The expeted popup message is : "+ Exp_pop +" || The actual popup message is not displayed : "+Act_pop  );
				Extent_fail(driver,"Not Matched || Expected : The open status values are should not display in vendor invoice Registraction module Vendor code search option || The expeted popup message is : "+ Exp_pop +" || The actual popup message is Not displayed : "+Act_pop,test, test1 );

			}



		}else if (value.equalsIgnoreCase("N")){
			Step_Start(3.4, "While the Value is \"N\", when save the vendor It automatically approved.", test, test1);
			waitForDisplay(driver, Vendor_Master_Status_Box);
			if(!isdisplayed(driver, Vendor_Master_Status_Box)) {
				System.out.println("Matched || Expected : In cost configuration module VES attribute value is 'N' then in vendor Master module Open and Approved Status buttons Should Not display || Actual : In cost configuration module VES attribute value is 'N' then in vendor Master module Open and Approved Status buttons is Not displayed");
				Extent_pass(driver, "Matched ||Expected : In cost configuration module VES attribute value is 'N' then in vendor Master module Open and Approved Status buttons Should Not display|| Actual : In cost configuration module VES attribute value is 'N' then in vendor Master module Open and Approved Status buttons is Not display", test, test1);

			}else {
				System.out.println("Not Matched || Expected : In cost configuration module VES attribute value is 'N' then in vendor Master module Open and Approved Status buttons Should Not display || Actual : In cost configuration module VES attribute value is 'N' then in vendor Master module Open and Approved Status buttons is display");
				Extent_fail(driver, "Not Matched ||Expected : In cost configuration module VES attribute value is 'N' then in vendor Master module Open and Approved Status buttons Should Not display|| Actual : In cost configuration module VES attribute value is 'N' then in vendor Master module Open and Approved Status buttons is display", test, test1);
			}
			Step_End(3.4, "While the Value is \"N\", when save the vendor It automatically approved.", test, test1);
			
			Step_Start(4, "After change the Configuration,Need to close and open the vendor invoice registration.", test, test1);
			
			moduleNavigate(driver, Module_Name);

			
			
			waitForElement(driver, Vedor_Code_Search_Button_VIR);
			click(driver,Vedor_Code_Search_Button_VIR);
			

			
			globalValueSearchWindow1(driver, dropdownCondition, Vendor_Code_Search_VM, vendorCode, "", "", "", "");
			
			waitForDisplay(driver, retrivedGlobalValue);
			if(isDisplayed(driver, retrivedGlobalValue)) {
				System.out.println("Matched || Expected : The approved values are should be display in vendor invoice Registraction module Vendor code search option || Actual : The approved values are is displayed in vendor invoice Registraction module Vendor code search option");
				Extent_pass(driver, "Matched || Expected : The approved values are should be display in vendor invoice Registraction module Vendor code search option || Actual : The approved values are is  displayed in vendor invoice Registraction module Vendor code search option", test, test1);
			}else {
				System.out.println("Not Matched || Expected : The approved values are should be display in vendor invoice Registraction module Vendor code search option || Actual : The approved values are is Not displayed in vendor invoice Registraction module Vendor code search option");
				Extent_fail(driver, "Not Matched || Expected : The approved values are should be display in vendor invoice Registraction module Vendor code search option || Actual : The approved values are is  Not displayed in vendor invoice Registraction module Vendor code search option", test, test1);
			}
			waitForElement(driver, retrivedGlobalValue);
			click(driver, retrivedGlobalValue);
			waitForElement(driver, SelectButton);
			click(driver, SelectButton);

		}

		Step_End(4, "After change the Configuration,Need to close and open the vendor invoice registration.", test, test1);
		Extent_completed(testCaseName, test, test1);

	}
}