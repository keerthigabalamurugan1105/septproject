package LRP_Detention_Waiver_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_008 extends Keywords {

	public void Detention_Waiver_TS_008(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Detention_Waiver_TS_008";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);

		SwitchProfile(driver, AgencyName);

		verifyMainMenu(driver);

		moduleNavigate(driver, Detention_Module);

		Step_Start(1, "Click on New Button", test, test1);

		newButton(driver);

		Step_End(1, "Click on New Button", test, test1);

		Step_Start(2, "Click on BL No Search Field", test, test1);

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

		Step_Start(5, "Select the % Radio Button", test, test1);

		waitForElement(driver, DWPercentage_Radio_Button);
		click(driver, DWPercentage_Radio_Button);

		Step_End(5, "Select the % Radio Button", test, test1);

		Step_Start(6, " Select the Free time Radio Button.", test, test1);

		waitForElement(driver, DWAddtionfreedays_Radio_Button);
		click(driver, DWAddtionfreedays_Radio_Button);

		Step_End(6, " Select the Free time Radio Button.", test, test1);

		Step_Start(7, "Verify that  %Radio button is Unchecked and Free time button is checked", test, test1);
scrollBottom(driver);
		String FreeDays_RadioButton = getAttribute(driver, DWAddtionfreedays_Radio_ButtonCheck, "class");
		String Percentage_RadioButton = getAttribute(driver, DW_Percenteage_Radio_Button_Verify, "class");
		String Lumpsum_RadioButton = getAttribute(driver, DW_Lumpsum_Radio_Button_Verify, "class");

		if (FreeDays_RadioButton.contains("active")) {
			System.out.println(
					"Pass || Expected result is : Free time check box should be checked || Actual result is : Free time checkbox is checked");
			Extent_pass(driver,
					"Pass || Expected result is : Free time check box should be checked || Actual result is : Free time checkbox is checked",
					test, test1);
		} else {
			System.out.println(
					"Fail || Expected result is : Free time check box should be checked || Actual result is : Free time checkbox is not checked");
			Extent_fail(driver,
					"Fail || Expected result is : Free time check box should be checked || Actual result is : Free time checkbox is not checked",
					test, test1);
		}

		if (!Percentage_RadioButton.contains("active") && !Lumpsum_RadioButton.contains("active")) {
			System.out.println(
					"Pass || Expected result is : % Radio button & Lumpsum Radio button check box should be Unchecked || Actual result is : % Radio button & Lumpsum Radio button check box is Unchecked");
			Extent_pass(driver,
					"Pass || Expected result is :% Radio button & Lumpsum Radio button check box should be Unchecked || Actual result is : % Radio button & Lumpsum Radio button check box is Unchecked",
					test, test1);
		} else {
			System.out.println(
					"Pass || Expected result is : % Radio button & Lumpsum Radio button check box should be Unchecked || Actual result is : % Radio button & Lumpsum Radio button check box is checked");
			Extent_pass(driver,
					"Pass || Expected result is :% Radio button & Lumpsum Radio button check box should be Unchecked || Actual result is : % Radio button & Lumpsum Radio button check box is checked",
					test, test1);
		}

		Step_End(7, "Verify that  %Radio button is Unchecked and Free time button is checked", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}

}
