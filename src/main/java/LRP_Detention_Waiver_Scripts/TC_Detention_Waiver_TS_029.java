package LRP_Detention_Waiver_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_029 extends Keywords {

	public void Detention_Waiver_TS_029(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws Throwable {

		String testcase_Name = "TC_Detention_Waiver_TS_029";
		
		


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
		Step_Start(5, "Verify that waiver Reason New Search option is listed", test, test1);
		waitForDisplay(driver, DW_Waiver_Reason_Input_Field);
		if (isDisplayed(driver, DW_Waiver_Reason_Input_Field)) {
			System.out.println(
					"Matched || Expected result : Waiver reason search is displayed || Actual result is : waiver Reason New Search option is listed");
			Extent_pass(driver,
					"Matched || Expected result : Waiver reason search is displayed || Actual result is :  waiver Reason New Search option is listed",
					test, test1);
		} else {
			System.out.println(
					"Not Matched || Expected result : Waiver reason search is displayed || Actual result is :  waiver Reason New Search option is Not listed");
			Extent_fail(driver,
					"Not Matched || Expected result : Waiver reason search is displayed || Actual result is :  waiver Reason New Search option is Not listed",
					test, test1);
		}

		Step_End(5, "Verify that waiver Reason New Search option is listed", test, test1);

		reSetGlobalConfiguration(driver, Global_Configuration_Reset_Option, Global_Configuration_Module,
				Global_Configuration_Attribute, Global_Configuration_Reset_Value);

		Extent_completed(testcase_Name, test, test1);
	}
}