package LRP_Detention_Waiver_Scripts;

import java.io.IOException;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_023 extends Keywords {

	public void Detention_Waiver_TS_023(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException {

		String testcase_Name = "TC_Detention_Waiver_TS_023";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String Value = Excel_data.get("Value");
		String Global_Attribute = Excel_data.get("Global_Attribute");
		String Booking_number = Excel_data.get("Booking_number");
		String Global_Configration = Excel_data.get("Global_Configration");
		String WaiverOption = Excel_data.get("WaiverOption");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Value_Reset = Excel_data.get("Value_Reset");
		String Value_Reset_Perform = Excel_data.get("Value_Reset_Perform");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		LRP_Login(driver, Username, Password);

		SwitchProfile(driver, AgencyName);

		verifyMainMenu(driver);

		setGlobalConfiguration(driver, Global_Configration, Global_Attribute, Value);

		moduleNavigate(driver, Detention_Module);

		Step_Start(1, "Click on New Button", test, test1);

		newButton(driver);

		Step_End(1, "Click on New Button", test, test1);

		Step_Start(2, "Click on BL No Search Field", test, test1);
		String Waiveroption = String.format(DW_WaiverOption, WaiverOption);
		waitForElement(driver, DW_WaiverFor);
		click(driver, DW_WaiverFor);

		waitForElement(driver, Waiveroption);
		click(driver, Waiveroption);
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

		scrollBottom(driver);

		Step_Start(5, "Verify that Inclusive and Exclusive options are listed under DropDown.", test, test1);

		waitForDisplay(driver, DW_Additional_Free_Days);
		if (isdisplayed(driver, DW_Additional_Free_Days)) {
			System.out.println(
					"Expected result : Additional free days field should be displayed || Actual result : Additional free days field was displayed");
			Extent_pass(driver,
					"Expected result : Additional free days field should be displayed || Actual result : Additional free days field was displayed",
					test, test1);
		} else {
			System.out.println(
					"Expected result : Additional free days field should be displayed || Actual result : Additional free days field was not displayed");
			Extent_fail(driver,
					"Expected result : Additional free days field should be displayed || Actual result : Additional free days field was not displayed",
					test, test1);
		}

		waitForElement(driver, EX_IN_Field);
		click(driver, EX_IN_Field);

		waitForDisplay(driver, inclusive_Field);
		if (isdisplayed(driver, inclusive_Field)) {
			System.out.println(
					"Expected result : Inclusive option should be displayed || Actual result : Inclusive option was present in droupdown");
			Extent_pass(driver,
					"Expected result : Inclusive option should be displayed || Actual result : Inclusive option was present in droupdown",
					test, test1);
		} else {
			System.out.println(
					"Expected result : Inclusive option should be displayed || Actual result : Inclusive option was not present in droupdown");
			Extent_fail(driver,
					"Expected result : Inclusive option should be displayed || Actual result : Inclusive option was not present in droupdown",
					test, test1);
		}
		waitForDisplay(driver, exclusive_Field);
		if (isdisplayed(driver, exclusive_Field)) {
			System.out.println(
					"Expected result : Exclusive option should be displayed || Actual result : Exclusive option was present in droupdown");
			Extent_pass(driver,
					"Expected result : Exclusive option should be displayed || Actual result : Exclusive option was present in droupdown",
					test, test1);
		} else {
			System.out.println(
					"Expected result : Exclusive option should be displayed || Actual result : Exclusive option was not present in droupdown");
			Extent_fail(driver,
					"Expected result : Exclusive option should be displayed || Actual result : Exclusive option was not present in droupdown",
					test, test1);
		}

		Step_End(5, "Verify that Inclusive and Exclusive options are listed under DropDown.", test, test1);

		scrollTop(driver);

		waitForElement(driver, Module_Close);
		click(driver, Module_Close);

		reSetGlobalConfiguration(driver, Value_Reset_Perform, Global_Configration, Global_Attribute, Value_Reset);

		Extent_completed(testcase_Name, test, test1);

	}
}
