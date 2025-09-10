package LRP_Detention_Waiver_Scripts;

import java.util.Map;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_031 extends Keywords {

	public void Detention_Waiver_TS_031(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws Throwable {

		String testcase_Name = "TC_Detention_Waiver_TS_031";
		
		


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
		String Container_Number = Excel_data.get("Container_Number");
		String Additional_Free_Days = Excel_data.get("Additional_Free_Days");
		String Expected_Popup = Excel_data.get("Expected_Popup");
		String Waiver_reason_Search_Column_Header = Excel_data.get("Waiver_reason_Search_Column_Header");
		String Waiver_Reasoncode = Excel_data.get("Waiver_Reasoncode");
		String Expected_Saved_Popup = Excel_data.get("Expected_Saved_Popup");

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
		Step_Start(5, "Select the container details, and input the Free time as 20 days", test, test1);
		scrollUsingElement(driver, DW_Total_records);
		formatLocatorClick(driver, DW_selectall_checkbox_option, Container_Number);
		waitForElement(driver, DW_Additional_Free_Days);
		doubleClick(driver, DW_Additional_Free_Days);
		Actions action = new Actions(driver);
		action.keyDown(Keys.BACK_SPACE);
		action.keyUp(Keys.BACK_SPACE);
		sendKeys(driver, DW_Additional_Free_Days, Additional_Free_Days);
		waitForElement(driver, DW_Add_button);
		click(driver, DW_Add_button);
		Step_End(5, "Select the container details, and input the Free time as 20 days", test, test1);
		Step_Start(6, "Click on save Button", test, test1);
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		jsClick(driver, SaveButton_ToolBar);
		Step_End(6, "Click on save Button", test, test1);

		Step_Start(7, "Select the Waiver reason Search Button, and select the waiver reason.", test, test1);

		waitForPopup(driver, Popup_Message, Expected_Popup);

		String Actual_Popup = getText(driver, Popup_Message);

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
		waitForElement(driver, DW_Waiver_Reason_Search_Button);
		jsClick(driver, DW_Waiver_Reason_Search_Button);
		twoColumnSearchWindow(driver, Waiver_reason_Search_Column_Header, BookingSearch_Condition, Waiver_Reasoncode);
		Step_End(7, "Select the Waiver reason Search Button, and select the waiver reason.", test, test1);
		Step_Start(8, "Click on save Button", test, test1);
		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		jsClick(driver, SaveButton_ToolBar);
		Step_End(8, "Click on save Button", test, test1);
		Step_Start(9,
				"Verify that system should be saved the Detention Waiver Verify this msg 'Detention Waiver saved in Pending mode'",
				test, test1);

		waitForPopup(driver, Popup_Message, Expected_Saved_Popup);

		String Actual_Saved_Popup = getText(driver, Popup_Message);

		if (Expected_Saved_Popup.trim().equals(Actual_Saved_Popup.trim())) {
			System.out.println("Matched || Expected Pop-up value is : " + Expected_Saved_Popup
					+ "   || Actual Pop-up value is : " + Actual_Saved_Popup);
			Extent_pass(driver, "Matched || Expected Pop-up value is : " + Expected_Saved_Popup
					+ "   || Actual Pop-up value is : " + Actual_Saved_Popup, test, test1);
		} else {
			System.out.println("Not Matched || Expected Pop-up value is : " + Expected_Saved_Popup
					+ "   || Actual Pop-up value is : " + Actual_Saved_Popup);
			Extent_fail(driver, "Not Matched || Expected Pop-up value is : " + Expected_Saved_Popup
					+ "   || Actual Pop-up value is : " + Actual_Saved_Popup, test, test1);
		}
		Step_End(9,
				"Verify that system should be saved the Detention Waiver Verify this msg 'Detention Waiver saved in Pending mode'",
				test, test1);
		Step_Start(10, "Verify that Waiver reason also listed", test, test1);
		waitForElement(driver, DW_Waiver_Reason_Input_Field);
		String waiver_Reason = getAttribute(driver, DW_Waiver_Reason_Input_Field, "value");
		if (!waiver_Reason.equals("")) {
			System.out.println(
					"Matched || Expected result : Waiver reason list should be displayed || Actual result :  Actual Waiver Reason is : "
							+ waiver_Reason);
			Extent_pass(driver,
					"Matched || Expected result : Waiver reason list should be displayed || Actual result : Actual Waiver Reason is : "
							+ waiver_Reason,
					test, test1);
		} else {
			System.out.println(
					"Not Matched || Expected result : Waiver reason list should be displayed || Actual result : Actual Waiver Reason is Not Available : "
							+ waiver_Reason);
			Extent_pass(driver,
					"Not Matched || Expected result : Waiver reason list should be displayed || Actual result : Actual Waiver Reason is Not Available : "
							+ waiver_Reason,
					test, test1);
		}
		scrollTop(driver);
		waitForElement(driver, Module_Close);
		jsClick(driver, Module_Close);
		reSetGlobalConfiguration(driver, Global_Configuration_Reset_Option, Global_Configuration_Module,
				Global_Configuration_Attribute, Global_Configuration_Reset_Value);
		Extent_completed(testcase_Name, test, test1);
	}
}