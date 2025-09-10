package LRP_Detention_Waiver_Scripts;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;


import locators.Detention_Waiver_Locators;

public class TC_Detention_Waiver_TS_016 extends Keywords {
	public void Detention_Waiver_TS_016(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException {

		String testcase_Name = "TC_Detention_Waiver_TS_016";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");
		String Container_number_Add = Excel_data.get("Container_number_Add");
		String Free_Days_Input = Excel_data.get("Free_Days_Input");
		String Container_number_remove = Excel_data.get("Container_number_remove");
		String Additional_days_radio = Excel_data.get("Additional_days_radio");
		String WaiverOption = Excel_data.get("WaiverOption");

		navigateUrl(driver, url);

		Extent_Start(testcase_Name, test, test1);

		LRP_Login(driver, Username, Password);

		SwitchProfile(driver, AgencyName);

		verifyMainMenu(driver);

		moduleNavigate(driver, Detention_Module);

		Step_Start(1, "Click on New Button", test, test1);

		newButton(driver);

		String Waiveroption = String.format(DW_WaiverOption, WaiverOption);
		waitForElement(driver, DW_WaiverFor);
		click(driver, DW_WaiverFor);

		waitForElement(driver, Waiveroption);
		click(driver, Waiveroption);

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

		List<String> datas = splitAndExpand(Container_number_Add);
		List<String> datas1 = splitAndExpand(Free_Days_Input);
		// Add Additional days

		for (int i = 0; i < datas.size(); i++) {
			String ReferenceType_Select = String.format(Detention_Waiver_Locators.DW_selectall_checkbox_option,
					datas.get(i));
			waitForElement(driver, ReferenceType_Select);
			click(driver, ReferenceType_Select);

			Step_Start(5, " Select the Free time Radio Button", test, test1);
			checkBox(driver, Addtional_free_days_radio_button, Additional_days_radio);
			Step_End(5, " Select the Free time Radio Button", test, test1);
			Step_End(4, "Click on show Button select the Row in Container Section", test, test1);
			waitForElement(driver, DW_Additional_Free_Days);
			doubleClick(driver, DW_Additional_Free_Days);

			Actions action = new Actions(driver);
			action.keyDown(Keys.BACK_SPACE);
			action.keyUp(Keys.BACK_SPACE);
			Step_Start(6, " Go to free time text field and enter Values", test, test1);
			sendKeys(driver, DW_Additional_Free_Days, datas1.get(i));
			Step_End(6, " Go to free time text field and enter Values", test, test1);
			Step_Start(7, "Click the Plus(+) button.", test, test1);
			waitForElement(driver, DW_Add_button);
			click(driver, DW_Add_button);
			Step_End(7, "Click the Plus(+) button.", test, test1);

			scrollBottom(driver);
			Step_Start(8, "system added the free time", test, test1);
			waitForElement(driver, Waiver_value_gird);
			List<WebElement> Amount = listOfElements(driver, Waiver_value_gird);
			String Vessel = Amount.get(i).getText();
			System.out.println(Vessel);
			String[] splitVessel = Vessel.split("\\.");

			// Print the part before the period
			System.out.println("Part before the period: " + splitVessel[0]);

			Step_Start(8, "Verify that system added % value in Below Grid.", test, test1);
			if (datas1.get(i).equals(splitVessel[0])) {
				System.out.println("Matched || Expected value was : " + datas1.get(i) + " || Actual value was : "
						+ splitVessel[0]);
				Extent_pass(driver,
						"Matched || Expected value was : " + datas1.get(i) + " || Actual value was : " + splitVessel[0],
						test, test1);
			} else {
				System.out.println("Not Matched || Expected value was : " + datas1.get(i) + " || Actual value was : "
						+ splitVessel[0]);
				Extent_fail(driver, "Not Matched || Expected value was : " + datas1.get(i) + " || Actual value was  : "
						+ splitVessel[0], test, test1);
			}
			Step_End(8, "system added the free time", test, test1);

		}

		// Remove additional days

		List<String> data = splitAndExpand(Container_number_remove);
		for (int i = 0; i < data.size(); i++) {
			Step_Start(9, "select the row in step 8.", test, test1);
			String ReferenceType_Select = formatLocatorClick(driver, DW_selectall_checkbox_option_Additional,
					data.get(i));
			System.out.println(ReferenceType_Select);
			Step_End(9, "select the row in step 8.", test, test1);
			Step_Start(10, "click (-)Minus Button and Validation Occqur and Click on Yes in that", test, test1);
			waitForElement(driver, DW_remove_button);
			click(driver, DW_remove_button);
			Step_End(10, "click (-)Minus Button and Validation Occqur and Click on Yes in that", test, test1);
			waitForElement(driver, popup_Message_Yes_Button);
			click(driver, popup_Message_Yes_Button);
			Step_Start(11, "Verify that selected Container is removed.", test, test1);
			waitForDisplay(driver, ReferenceType_Select);
			if (!isdisplayed(driver, ReferenceType_Select)) {

				Extent_pass(driver,
						"Expected result : Cotainer should not be removed" + data.get(i)
								+ " Actual result : Container was not removed after clicking remove button ",
						test, test1);
			} else {
				Extent_fail(driver, "Expected result : Cotainer should not be removed" + data.get(i)
						+ " Actual result Container was removed after clicking remove button ", test, test1);
			}
		}
		Step_End(11, "Verify that selected Container is removed.", test, test1);
		Extent_completed(testcase_Name, test, test1);

	}
}
