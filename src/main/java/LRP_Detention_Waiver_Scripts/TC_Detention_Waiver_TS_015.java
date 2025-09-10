package LRP_Detention_Waiver_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_015 extends Keywords {

	public void Detention_Waiver_TS_015(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Detention_Waiver_TS_015";
		
		


		String username = Excel_data.get("Username");
		String pass_word = Excel_data.get("Password");
		String Module = Excel_data.get("Module");
		String agencyUser = Excel_data.get("agencyUser");
		String Additional_Free_Days = Excel_data.get("Additional_Free_Days");
		String Container_number = Excel_data.get("Container_number");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");
		String Popup = Excel_data.get("Popup");
		String Popup_Yes = Excel_data.get("Popup_Yes");
		String Popup_No = Excel_data.get("Popup_No");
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

		Step_End(2, "Click on BL No Search Field ", test, test1);

		Step_Start(3, "Input your Confirm BL No", test, test1);

		globalValueSearchWindow(driver, BookingSearch_Condition, BookingSearch_Option, Booking_number, "", "", "", "");

		String Booking_No = getAttribute(driver, DW_BookingNo_Input, "value");

		if (Booking_No.equals(Booking_number)) {

			System.out.println("Given Booking number was retrived || Expected value is : " + Booking_number
					+ " || Actual value is : " + Booking_No);
			Extent_pass(driver, "Given Booking number was retrived || Expected value is : " + Booking_number
					+ " || Actual value is : " + Booking_No, test, test1);

		} else {

			System.out.println("Given Booking number was not retrived || Expected value is : " + Booking_number
					+ " || Actual value is : " + Booking_No);
			Extent_fail(driver, "Given Booking number was not retrived || Expected value is : " + Booking_number
					+ " || Actual value is : " + Booking_No, test, test1);
		}

		Step_End(3, "Input your Confirm BL No", test, test1);

		Step_Start(4, "Click on show Button select the Row in Container Section", test, test1);

		waitForElement(driver, DW_Show);
		click(driver, DW_Show);

		Step_End(4, "Click on show Button select the Row in Container Section", test, test1);

		Step_Start(5, " Select theFre time Radio Button.", test, test1);

		scrollUsingElement(driver, DW_Total_records);

		formatLocatorClick(driver, DW_selectall_checkbox_option, Container_number);

		Step_End(5, " Select theFre time Radio Button.", test, test1);

		Step_Start(6, " Go to free time text field and enter Values as 0.", test, test1);

		waitForElement(driver, DW_Additional_Free_Days);
		doubleClick(driver, DW_Additional_Free_Days);

		Newclear(driver, DW_Additional_Free_Days);
		sendKeys(driver, DW_Additional_Free_Days, Additional_Free_Days);

		Step_End(6, " Go to free time text field and enter Values as 0.", test, test1);

		Step_Start(7, "Click the Plus(+) button", test, test1);

		waitForElement(driver, DW_Add_button);
		click(driver, DW_Add_button);

		Step_End(7, "Click the Plus(+) button", test, test1);

		Step_Start(8, "system added the free time", test, test1);

		waitForElement(driver, DW_Value);
		String Net_Tariff_Amount = getText(driver, DW_Value);
		System.out.println("Net_Tariff_Amount :" + Net_Tariff_Amount);

		if (Additional_Free_Days.equals(Net_Tariff_Amount)) {
			System.out.println("Contract Type Options Matched ||   Expected  value is: " + Additional_Free_Days
					+ "   ||   Actual  value is : " + Net_Tariff_Amount);
			Extent_pass(driver, "Contract Type Options Matched ||   Expected  value is : " + Additional_Free_Days
					+ "   ||   Actual value is  : " + Net_Tariff_Amount, test, test1);
			Extent_pass(driver, "System added the new time", test, test1);
		} else {
			System.out.println("Contract Type Options Not Matched ||   Expected  value is : " + Additional_Free_Days
					+ "   ||   Actual value is  : " + Net_Tariff_Amount);
			Extent_fail(driver, "Contract Type Options Not Matched ||   Expected value is : " + Additional_Free_Days
					+ "   ||   Actual value is  : " + Net_Tariff_Amount, test, test1);
		}

		Step_Start(9, " select the row in step 8.", test, test1);

		formatLocatorClick(driver, DW_Addition_First_row, Additional_Free_Days);

		Step_End(9, " select the row in step 8.", test, test1);

		Step_Start(10, " click (-)Minus Button and verify the validation", test, test1);

		waitForElement(driver, DW_remove_button);
		click(driver, DW_remove_button);

		waitForPopup(driver, popup_Message,Popup);
		String popup_act = getText(driver, popup_Message);

		if (Popup.equals(popup_act)) {
			System.out.println("Matched || Expected popup message is : " + Popup + "   ||   Actual popup message is : "
					+ popup_act);
			Extent_pass(driver, " Matched || Expected  : " + Popup + "   ||   Actual   : " + popup_act, test, test1);
		} else {
			System.out.println("Not Matched || Expected  popup message is : " + Popup
					+ "   ||   Actual  popup message is : " + popup_act);
			Extent_fail(driver, " Not Matched || Expected popup message is : " + Popup
					+ "   ||   Actual popup message is  : " + popup_act, test, test1);
		}

		waitForElement(driver, popup_Message_Yes_Button);
		String popup_Yes_act = getText(driver, popup_Message_Yes_Button);

		if (Popup_Yes.equals(popup_Yes_act)) {
			System.out.println("Matched || Expected  popup message is : " + Popup_Yes
					+ "   ||   Actual popup message is  : " + popup_Yes_act);
			Extent_pass(driver, " Matched || Expected popup message is : " + Popup_Yes
					+ "   ||   Actual popup message is  : " + popup_Yes_act, test, test1);
		} else {
			System.out.println("Not Matched || Expected  popup message is : " + Popup_Yes
					+ "   ||   Actual  popup message is : " + popup_Yes_act);
			Extent_fail(driver, " Not Matched || Expected popup message is : " + Popup_Yes
					+ "   ||   Actual  popup message is : " + popup_Yes_act, test, test1);
		}

		waitForElement(driver, popup_Message_No_Button);
		String popup_No_act = getText(driver, popup_Message_No_Button);

		if (Popup_No.equals(popup_No_act)) {
			System.out.println("Matched || Expected popup message is : " + Popup_No
					+ "   ||   Actual popup message is  : " + popup_No_act);
			Extent_pass(driver, " Matched || Expected popup message is : " + Popup_No
					+ "   ||   Actual popup message is  : " + popup_No_act, test, test1);
		} else {
			System.out.println("Not Matched || Expected popup message is : " + Popup_No
					+ "   ||   Actual popup message is  : " + popup_No_act);
			Extent_fail(driver, " Not Matched || Expected popup message is : " + Popup_No
					+ "   ||   Actual  popup message is : " + popup_No_act, test, test1);
		}

		Step_End(10, " click (-)Minus Button and verify the validation", test, test1);

		Step_Start(11, " Make sure that added container should not be removed", test, test1);

		waitForElement(driver, popup_Message_No_Button);
		click(driver, popup_Message_No_Button);

		waitForElement(driver, DW_Value);
		String Net_Tariff_Amount1 = getText(driver, DW_Value);
		System.out.println("Net_Tariff_Amount :" + Net_Tariff_Amount1);

		if (Additional_Free_Days.equals(Net_Tariff_Amount1)) {
			System.out.println("After click on No option added container is not removed || Expected  : "
					+ Additional_Free_Days + "   ||   Actual   : " + Net_Tariff_Amount1);
			Extent_pass(driver, " After click on No option added container is not removed || Expected  : "
					+ Additional_Free_Days + "   ||   Actual   : " + Net_Tariff_Amount1, test, test1);
		} else {
			System.out.println("After click on No option added container is removed || Expected  : "
					+ Additional_Free_Days + "   ||   Actual   : " + Net_Tariff_Amount1);
			Extent_fail(driver, "After click on No option added container is removed Not Matched || Expected  : "
					+ Additional_Free_Days + "   ||   Actual   : " + Net_Tariff_Amount1, test, test1);
		}

		Step_End(11, " Make sure that added container should not be removed", test, test1);

		Extent_completed(testcase_Name, test, test1);
	}

}
