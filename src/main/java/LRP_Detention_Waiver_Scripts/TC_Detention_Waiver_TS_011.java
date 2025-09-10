package LRP_Detention_Waiver_Scripts;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_011 extends Keywords {

	public void Detention_Waiver_TS_011(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Detention_Waiver_TS_011";
		
		


		String username = Excel_data.get("Username");
		String pass_word = Excel_data.get("Password");
		String Module = Excel_data.get("Module");
		String agencyUser = Excel_data.get("agencyUser");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");
		String WaiverOption = Excel_data.get("WaiverOption");
		String Net_TariffAmount = Excel_data.get("Net_TariffAmount");
		String Invoice_grid = Excel_data.get("Invoice_grid");
		String Waiver_Lumpsum = Excel_data.get("Waiver_Lumpsum");
		String Waiver_Lumpsum_popup = Excel_data.get("Waiver_Lumpsum_Popup");
		String Waiver_Input = Excel_data.get("Waiver_Input");
		String Container_number = Excel_data.get("Container_number");
		String Popup_value = Excel_data.get("Popup_value");

		Popup_value = String.format(Popup_value, Container_number);

		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, username, pass_word);

		SwitchProfile(driver, agencyUser);

		verifyMainMenu(driver);

		moduleNavigate(driver, Module);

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

		String Booking_No = getAttribute(driver, DW_BookingNo_Input, "value");

//		if (Booking_No.equals(Booking_number)) {
//
//			System.out.println("Given Booking number was retrived || Expected  value is : " + Booking_number
//					+ " || Actual value is : " + Booking_No);
//			Extent_pass(driver, "Given Booking number was retrived || Expected value is : " + Booking_number
//					+ " || Actual value is : " + Booking_No, test, test1);
//
//		} else {
//
//			System.out.println("Given Booking number was not retrived || Expected value is : " + Booking_number
//					+ " || Actual value is : " + Booking_No);
//			Extent_fail(driver, "Given Booking number was not retrived || Expected value is : " + Booking_number
//					+ " || Actual value is : " + Booking_No, test, test1);
//		}

		Step_End(3, "Input your Confirm BL No", test, test1);

		Step_Start(4, "Click on show Button select the Row in Container Section,", test, test1);

		waitForElement(driver, DW_Show);
		click(driver, DW_Show);

		Step_End(4, "Click on show Button select the Row in Container Section,", test, test1);

		scrollUsingElement(driver, DW_Total_records);

		Step_Start(5, "Verify that Net Tariff Amount  0.00 for the selected container", test, test1);

		reArrangeAG_GridColumnsWithoutCheckbox(driver, Invoice_grid);

		List<WebElement> rows = listOfElements(driver, DW_Net_Tariff_Amount);
		ArrayList<String> net_Tariff_amount = new ArrayList<String>();

		for (int i = 0; i < rows.size(); i++) {

			String value = rows.get(i).getText();
			System.out.println("value :" + value);
			net_Tariff_amount.add(value);

			if (value.equals(Net_TariffAmount)) {
				System.out.println("Net_Tariff Amount of Row " + i + 1 + " || Matched ||   Expected  : "
						+ Net_TariffAmount + "   ||   Actual   : " + value);
				Extent_pass(driver, "Net_Tariff Amount of Row " + i + 1 + " || Matched ||   Expected  : "
						+ Net_TariffAmount + "   ||   Actual   : " + value, test, test1);
			} else {
				System.out.println("Net_Tariff Amount of Row " + i + 1 + " || Not Matched ||   Expected  : "
						+ Net_TariffAmount + "   ||   Actual   : " + value);
				Extent_fail(driver, "Net_Tariff Amount of Row " + i + 1 + " ||NOt Matched ||   Expected  : "
						+ Net_TariffAmount + "   ||   Actual   : " + value, test, test1);
			}

		}
		Step_End(5, "Verify that Net Tariff Amount  0.00 for the selected container", test, test1);

		Step_Start(6, "Select the %/LP  Radio Button", test, test1);

		waitForElement(driver, DW_ContainersGrid_SelectAll);
		click(driver, DW_ContainersGrid_SelectAll);

		Step_End(6, "Select the %/LP  Radio Button", test, test1);

		Step_Start(7, "Select the %/LP  Radio Button", test, test1);

		waitForElement(driver, DW_Waiver_Lumpsum);
		click(driver, DW_Waiver_Lumpsum);

		Step_End(7, "Select the %/LP  Radio Button", test, test1);

		Step_Start(8, "Go to LP/% Field and enter the % /LPas  1000 and 101", test, test1);

		waitForElement(driver, DW_Waiver_Lumpsum_input_field);
		doubleClick(driver, DW_Waiver_Lumpsum_input_field);
		Actions action = new Actions(driver);
		action.keyDown(Keys.BACK_SPACE);
		action.keyUp(Keys.BACK_SPACE);
		sendKeys(driver, DW_Waiver_Lumpsum_input_field, Waiver_Lumpsum);

		Step_End(8, "Go to LP/% Field and enter the % /LPas  1000 and 101", test, test1);

		Step_Start(9, "Click the Plus(+) button.", test, test1);

		waitForElement(driver, DW_Add_button);
		click(driver, DW_Add_button);

		Step_End(9, "Click the Plus(+) button.", test, test1);

		waitForPopup(driver, popup_Message, Waiver_Lumpsum_popup);
		String popup_act = getText(driver, popup_Message);

		if (Waiver_Lumpsum_popup.equals(popup_act)) {
			System.out.println("Matched ||   Expected  popup value is : " + Waiver_Lumpsum_popup
					+ "   ||   Actual   popup value is : " + popup_act);
			Extent_pass(driver, " Matched ||   Expected   popup value is : " + Waiver_Lumpsum_popup
					+ "   ||   Actual  popup value is  : " + popup_act, test, test1);
		} else {
			System.out.println("Not Matched ||   Expected   popup value is : " + Waiver_Lumpsum_popup
					+ "   ||   Actual   popup value is : " + popup_act);
			Extent_fail(driver, " Not Matched ||   Expected  popup value is : " + Waiver_Lumpsum_popup
					+ "   ||   Actual   popup value is : " + popup_act, test, test1);
		}

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		Step_Start(10,
				"Verify that system shows the Validation along with container Number.like(((No Detention is available for requested Container(s) ( Container No ALLU9920244 ))))",
				test, test1);

		waitForElement(driver, DW_ContainersGrid_SelectAll);
		click(driver, DW_ContainersGrid_SelectAll);

		waitForElement(driver, DW_Waiver_Radio_button);
		click(driver, DW_Waiver_Radio_button);

		formatLocatorClick(driver, DW_selectall_checkbox_option, Container_number);

		waitForElement(driver, DW_Waiver_input_Field);
		doubleClick(driver, DW_Waiver_input_Field);
		Actions action1 = new Actions(driver);
		action1.keyDown(Keys.BACK_SPACE);
		action1.keyUp(Keys.BACK_SPACE);
		sendKeys(driver, DW_Waiver_input_Field, Waiver_Input);

		waitForElement(driver, DW_Add_button);
		click(driver, DW_Add_button);

		waitForPopup(driver, popup_Message, Popup_value);
		String Act_popup = getText(driver, popup_Message);

		if (Popup_value.equals(Act_popup)) {
			System.out.println("Matched ||   Expected  popup value is : " + Popup_value
					+ "   ||   Actual   popup value is : " + Act_popup);
			Extent_pass(driver, " Matched ||   Expected   popup value is : " + Popup_value
					+ "   ||   Actual   popup value is : " + Act_popup, test, test1);
		} else {
			System.out.println("Not Matched ||   Expected   popup value is : " + Popup_value
					+ "   ||   Actual  popup value is  : " + Act_popup);
			Extent_fail(driver, " Not Matched ||   Expected  popup value is : " + Popup_value
					+ "   ||   Actual   popup value is : " + Act_popup, test, test1);
		}
		Extent_completed(testcase_Name, test, test1);

	}
}