package LRP_Detention_Waiver_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_010 extends Keywords {

	public void Detention_Waiver_TS_010(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Detention_Waiver_TS_010";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");
		String Container_number = Excel_data.get("Container_number");
		String WaiverPercentage_greaterzero_popup = Excel_data.get("WaiverPercentage_greaterzero_popup");
		String WaiverPercentage_above_hundred_popup = Excel_data.get("WaiverPercentage_above_hundred_popup");
		String WaiverPercentage_Above_hundred = Excel_data.get("WaiverPercentage_Above_hundred");

		String DW_Percenteage_input_Value = Excel_data.get("DW_Percenteage_input_Value");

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

		Step_Start(4, "Click on show Button select the Row in Container Section", test, test1);

		waitForElement(driver, DW_Show);
		click(driver, DW_Show);

		String select_Container = String.format(DW_select_Container_Row, Container_number);
		waitForElement(driver, select_Container);
		click(driver, select_Container);

		Step_End(4, "Click on show Button select the Row in Container Section", test, test1);

		Step_Start(5, "Select the % Radio Button", test, test1);

		waitForElement(driver, DWPercentage_Radio_Button);
		click(driver, DWPercentage_Radio_Button);

		Step_End(5, "Select the % Radio Button", test, test1);

		Step_Start(6, "Go to % Field and enter the Value as -1 ", test, test1);

		waitForElement(driver, DW_Percenteage_Input_Field);
		click(driver, DW_Percenteage_Input_Field);
		waitForElement(driver, DW_Percenteage_Input_Field);
		clear(driver, DW_Percenteage_Input_Field);
		waitForElement(driver, DW_Percenteage_Input_Field);
		sendKeys(driver, DW_Percenteage_Input_Field, DW_Percenteage_input_Value);

		Step_End(6, "Go to % Field and enter the Value as -1 ", test, test1);

		waitForElement(driver, Waier_plus_button);
		click(driver, Waier_plus_button);

		Step_Start(7,
				"Verify that System shows Validation for Negative  'Waiver percentage should be greater than zero",
				test, test1);

		waitForPopup(driver, Popup_Message, WaiverPercentage_greaterzero_popup);
		String negative_value_greaterzero_validation = getText(driver, Popup_Message);

		if (negative_value_greaterzero_validation.equals(WaiverPercentage_greaterzero_popup)) {

			System.out.println("Matched ||   Expected popup : " + WaiverPercentage_greaterzero_popup
					+ "   ||   Actual popup   : " + negative_value_greaterzero_validation);
			Extent_pass(driver, "  Matched ||   Expected popup : " + WaiverPercentage_greaterzero_popup
					+ "   ||   Actual popup    : " + negative_value_greaterzero_validation, test, test1);
		} else {
			System.out.println(" Not Matched ||   Expected popup  : " + WaiverPercentage_greaterzero_popup
					+ "   ||   Actual popup    : " + negative_value_greaterzero_validation);
			Extent_fail(driver, " Not Matched ||   Expected popup  : " + WaiverPercentage_greaterzero_popup
					+ "   ||   Actual popup    : " + negative_value_greaterzero_validation, test, test1);
		}

		waitForElement(driver, DW_Percenteage_Input_Field);
		clear(driver, DW_Percenteage_Input_Field);
		waitForElement(driver, DW_Percenteage_Input_Field);
		sendKeys(driver, DW_Percenteage_Input_Field, WaiverPercentage_Above_hundred);

		waitForElement(driver, Waier_plus_button);
		click(driver, Waier_plus_button);

		waitForPopup(driver, popup_Message, WaiverPercentage_above_hundred_popup);
		String positive_value_above_hundered_validation = getText(driver, popup_Message);

		if (positive_value_above_hundered_validation.equals(WaiverPercentage_above_hundred_popup)) {
			System.out.println("Matched || Excepted popup : " + WaiverPercentage_above_hundred_popup
					+ " || Actual Value : " + positive_value_above_hundered_validation);
			Extent_pass(driver, "  Matched ||   Expected popup : " + WaiverPercentage_above_hundred_popup
					+ "   ||   Actual Value    : " + positive_value_above_hundered_validation, test, test1);
		} else {
			System.out.println("Not Matched ||   Expected popup  : " + WaiverPercentage_above_hundred_popup
					+ "   ||   Actual Value    : " + positive_value_above_hundered_validation);
			Extent_fail(driver, "Not Matched ||   Expected popup  : " + WaiverPercentage_above_hundred_popup
					+ "   ||   Actual Value    : " + positive_value_above_hundered_validation, test, test1);
		}

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		Step_End(7, "Verify that System shows Validation for Negative  'Waiver percentage should be greater than zero",
				test, test1);

		Extent_completed(testcase_Name, test, test1);

	}

}