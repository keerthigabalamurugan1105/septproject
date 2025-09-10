package LRP_Detention_Waiver_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_012 extends Keywords {

	public void Detention_Waiver_TS_012(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Detention_Waiver_TS_012";
		
		


		String username = Excel_data.get("Username");
		String pass_word = Excel_data.get("Password");
		String Module = Excel_data.get("Module");
		String agencyUser = Excel_data.get("agencyUser");
		String Bl_Number = Excel_data.get("Bl_Number");
		String Condition = Excel_data.get("Condition");
		String Bl_Input_Field = Excel_data.get("Bl_Input_Field");
		String Additional_Free_Days = Excel_data.get("Additional_Free_Days");
		String Container_number = Excel_data.get("Container_number");
		String WaiverOption = Excel_data.get("WaiverOption");

		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, username, pass_word);

		SwitchProfile(driver, agencyUser);

		verifyMainMenu(driver);

		moduleNavigate(driver, Module);

		Step_Start(1, "1.Click on New Button", test, test1);

		newButton(driver);

		Step_End(1, "Click on New Button", test, test1);

		Step_Start(2, "Click on BL No Search Field ", test, test1);

		String Waiveroption = String.format(DW_WaiverOption, WaiverOption);

		waitForElement(driver, DW_WaiverFor);
		click(driver, DW_WaiverFor);

		waitForElement(driver, Waiveroption);
		click(driver, Waiveroption);

		waitForElement(driver, DW_BookingNo_Search);
		click(driver, DW_BookingNo_Search);

		globalValueSearchWindow(driver, Condition, Bl_Number, Bl_Input_Field, "", "", "", "");

		Step_End(2, "Click on BL No Search Field ", test, test1);

		Step_Start(3, "Input your Confirm BL No ", test, test1);

		String Booking_No = getAttribute(driver, DW_BookingNo_Input, "value");

		if (Booking_No.equals(Bl_Input_Field)) {

			System.out.println("Given Booking number was retrived || Expected value is : " + Bl_Input_Field
					+ " || Actual value is : " + Booking_No);
			Extent_pass(driver, "Given Booking number was retrived || Expected value is : " + Bl_Input_Field
					+ " || Actual value is : " + Booking_No, test, test1);

		} else {

			System.out.println("Given Booking number was not retrived || Expected value is : " + Bl_Input_Field
					+ " || Actual value is : " + Booking_No);
			Extent_fail(driver, "Given Booking number was not retrived || Expected value is : " + Bl_Input_Field
					+ " || Actual value is : " + Booking_No, test, test1);
		}

		Step_End(3, "Input your Confirm BL No ", test, test1);

		Step_Start(4, "Click on show Button select the Row in Container Section", test, test1);

		waitForElement(driver, DW_Show);
		click(driver, DW_Show);

		Step_End(4, "Click on show Button select the Row in Container Section", test, test1);

		Step_Start(5, " Select theFre time Radio Button.", test, test1);

		scrollUsingElement(driver, DW_Total_records);

		formatLocatorClick(driver, DW_selectall_checkbox_option, Container_number);

		Step_End(5, " Select theFre time Radio Button.", test, test1);

		Step_Start(6, "Go to free time text field and enter Values as 5789609", test, test1);

		waitForElement(driver, DW_Additional_Free_Days);
		doubleClick(driver, DW_Additional_Free_Days);
	
		Newclear(driver, DW_Additional_Free_Days);
		sendKeys(driver, DW_Additional_Free_Days, Additional_Free_Days);

		Step_End(6, "Go to free time text field and enter Values as 5789609", test, test1);

		Step_Start(7, "Click the Plus(+) button", test, test1);

		waitForElement(driver, DW_Add_button);
		click(driver, DW_Add_button);

		Step_End(7, "Click the Plus(+) button", test, test1);

		Step_Start(8, "Verify  that system added the 5789 free time for requested container", test, test1);

		waitForElement(driver, DW_Value);
		String value = getText(driver, DW_Value);

		if (!Additional_Free_Days.equals(value)) {
			System.out.println("Free time for requested container Matched ||   Expected  : " + Additional_Free_Days
					+ "   ||   Actual   : " + value);
			Extent_pass(driver, "Free time for requested container Matched ||   Expected  : " + Additional_Free_Days
					+ "   ||   Actual   : " + value, test, test1);
		} else {
			System.out.println("Free time for requested container  Not Matched ||   Expected  : " + Additional_Free_Days
					+ "   ||   Actual   : " + value);
			Extent_fail(driver, "Free time for requested container Not Matched ||   Expected  : " + Additional_Free_Days
					+ "   ||   Actual   : " + value, test, test1);
		}
		Step_End(8, "Verify  that system added the 5789 free time for requested container", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}
}