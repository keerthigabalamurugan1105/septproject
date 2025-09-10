package LRP_Detention_Waiver_Scripts;

import java.util.Map;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_026 extends Keywords {

	public void Detention_Waiver_TS_026(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws Throwable {

		String testcase_Name = "TC_Detention_Waiver_TS_026";
		
		


		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");
		String Global_Configuration_Module = Excel_data.get("Global_Configuration_Module");
		String Global_Configuration_Attribute = Excel_data.get("Global_Configuration_Attribute");
		String Global_Configuration_Value = Excel_data.get("Global_Configuration_Value");
		String Global_Configuration_Reset_Value = Excel_data.get("Global_Configuration_Reset_Value");
		String Global_Configuration_Reset_Option = Excel_data.get("Global_Configuration_Reset_Option");
		String Radio_Button_Option = Excel_data.get("Radio_Button_Option");
		String Container_Number = Excel_data.get("Container_Number");
		String percentage_Value = Excel_data.get("percentage_Value");
		String Expected_Popup = Excel_data.get("Expected_Popup");
		String WaiverOption = Excel_data.get("WaiverOption");

		navigateUrl(driver, url);
		Extent_Start(testcase_Name, test, test1);
		
		LRP_Login(driver, Username, Password);
		
		verifyMainMenu(driver);
		setGlobalConfiguration(driver, Global_Configuration_Module, Global_Configuration_Attribute,
				Global_Configuration_Value);
		
		SwitchProfile(driver, AgencyName);
		
		Extent_cal(test, test1, "Open Detention Waiver");
		
		moduleNavigate(driver, Detention_Module);
		
		Step_Start(1, "Click on New Button", test, test1);
		
		newButton(driver);
		
		Step_End(1, "Click on New Button", test, test1);
		
		Step_Start(2, "Click on BL No Search Field", test, test1);
		
		waitForElement(driver, DW_WaiverFor);
		click(driver, DW_WaiverFor);
		
		formatLocatorClick(driver, DW_WaiverOption, WaiverOption);
		
		waitForElement(driver, DW_BookingNo_Search);
		click(driver, DW_BookingNo_Search);
		
		Step_End(2, "Click on BL No Search Field", test, test1);
		
		Step_Start(3, "Input your Confirm BL No", test, test1);
		
		globalValueSearchWindow(driver, BookingSearch_Condition, BookingSearch_Option, Booking_number, "", "", "", "");
		
		Step_End(3, "Input your Confirm BL No", test, test1);
		
		Step_Start(4, "Click on show Button", test, test1);
		
		waitForElement(driver, DW_Show);
		click(driver, DW_Show);
		
		Step_End(4, "Click on show Button", test, test1);
		
		Step_Start(5, "Click on % Radio Button", test, test1);
		
		scrollUsingElement(driver, DW_Total_records);
		formatLocatorClick(driver, DW_selectall_checkbox_option, Container_Number);
		formatLocatorClick(driver, DW_Radio_Button, Radio_Button_Option);
		
		Step_End(5, "Click on % Radio Button", test, test1);
		
		Step_Start(6, "Enter the % value in Text Fields", test, test1);
		
		waitForElement(driver, DW_Percenteage_Input_Field);
		doubleClick(driver, DW_Percenteage_Input_Field);
		
		Newclear(driver, DW_Percenteage_Input_Field);
		
		sendKeys(driver, DW_Percenteage_Input_Field, percentage_Value);
		
		Step_End(6, "Enter the % value in Text Fields", test, test1);
		
		waitForElement(driver, DW_Add_button);
		click(driver, DW_Add_button);
		
		Step_Start(7,
				"Verify that system shows Validation(Capture Validation.)\r\n"
						+ "No Detention is available for the Container(s) ( Container No PRRU4509434 )\r\n" + "Ok",
				test, test1);
		
		waitForPopup(driver, popup_Message, Expected_Popup);
		
		String Actual_Popup = getText(driver, popup_Message);
		Expected_Popup = String.format(Expected_Popup, Container_Number);
		
		if (Expected_Popup.trim().equals(Actual_Popup.trim())) {
			System.out.println("Matched || Expected Pop-up value is : " + Expected_Popup
					+ "   || Actual Pop-up value is : " + Actual_Popup);
			Extent_pass(driver, "Matched || Expected Pop-up value is : " + Expected_Popup
					+ "   || Actual Pop-up value is : " + Actual_Popup, test, test1);
		} else {
			System.out.println("Not Matched || Expected Pop-up value is : " + Expected_Popup
					+ "   || Actual Pop-up value is : " + Actual_Popup);
			Extent_fail(driver, "Not Matched || Expected Pop-up value is : " + Expected_Popup
					+ "   || Actual Pop-up value is : " + Actual_Popup, test, test1);
		}
		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);
		Step_End(7,
				"Verify that system shows Validation(Capture Validation.)\r\n"
						+ "No Detention is available for the Container(s) ( Container No PRRU4509434 )\r\n" + "Ok",
				test, test1);
		scrollTop(driver);
		waitForElement(driver, Module_Close);
		jsClick(driver, Module_Close);
		reSetGlobalConfiguration(driver, Global_Configuration_Reset_Option, Global_Configuration_Module,
				Global_Configuration_Attribute, Global_Configuration_Reset_Value);
		Extent_completed(testcase_Name, test, test1);
	}
}
