package LRP_Detention_Waiver_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_006 extends Keywords {

	public void Detention_Waiver_TS_006(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Detention_Waiver_TS_006";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");
		String Container_number = Excel_data.get("Container_number");
		String Waiver_Lumpsum = Excel_data.get("Waiver_Lumpsum");
		String DW_Radio_Button_input_Value = Excel_data.get("DW_Radio_Button_input_Value");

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

		// select the container row

		String select_Container = String.format(DW_select_Container_Row, Container_number);
		waitForElement(driver, select_Container);
		click(driver, select_Container);

		Step_Start(5, "Select the LP  Radio Button", test, test1);

		String select_Waiver_Lumpsum_radiobutton = String.format(DW_Radio_Button, Waiver_Lumpsum);
		waitForElement(driver, select_Waiver_Lumpsum_radiobutton);
		click(driver, select_Waiver_Lumpsum_radiobutton);

		Step_End(5, "Select the LP  Radio Button", test, test1);

		scrollBottom(driver);

		Step_Start(6, "Go to LP Field and enter the LP Amount", test, test1);
	
		waitForElement(driver, DW_Radio_Button_input);
		click(driver, DW_Radio_Button_input);
		
		waitForElement(driver, DW_Radio_Button_input);
		clear(driver, DW_Radio_Button_input);
		
		waitForElement(driver, DW_Radio_Button_input);
		sendKeys(driver, DW_Radio_Button_input, DW_Radio_Button_input_Value);
		
		Step_End(6, "Go to LP Field and enter the LP Amount", test, test1);

		waitForElement(driver, DW_Radio_Button_input);
		click(driver, DW_Radio_Button_input);

		waitForElement(driver, Waier_plus_button);
		click(driver, Waier_plus_button);

		Step_Start(7, " Verify that LP Amount is Entered", test, test1);

		waitForElement(driver, DW_waiverAmount_Gridcell);
		String actualAmount = getText(driver, DW_waiverAmount_Gridcell);

		scrollTop(driver);
		
		scrollBottom(driver);

		if (actualAmount.equals(DW_Radio_Button_input_Value)) {
			System.out.println("Matched ||   Expected Amount : " + DW_Radio_Button_input_Value
					+ "   ||   Actual Amount   : " + actualAmount);
			Extent_pass(driver, "  Matched ||   Expected Amount : " + DW_Radio_Button_input_Value
					+ "   ||   Actual Amount   : " + actualAmount, test, test1);
		} else {
			System.out.println(" Not Matched ||   Expected Amount  : " + DW_Radio_Button_input_Value
					+ "   ||   Actual Amount   : " + actualAmount);
			Extent_fail(driver, " Not Matched ||   Expected Amount  : " + DW_Radio_Button_input_Value
					+ "   ||   Actual Amount   : " + actualAmount, test, test1);
		}

		Step_End(7, " Verify that LP Amount is Entered", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}
}
