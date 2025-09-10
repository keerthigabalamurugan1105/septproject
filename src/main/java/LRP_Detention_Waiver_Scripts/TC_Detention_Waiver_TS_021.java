package LRP_Detention_Waiver_Scripts;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import com.aventstack.extentreports.ExtentTest;
import commonMethods.Keywords;


import locators.Detention_Waiver_Locators;

public class TC_Detention_Waiver_TS_021 extends Keywords {
	public void Detention_Waiver_TS_021(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException {

		String testcase_Name = "TC_Detention_Waiver_TS_021";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String Booking_number = Excel_data.get("Booking_number");
		String Container_number_Add = Excel_data.get("Container_number_Add");
		String Additional_days_radio = Excel_data.get("Additional_days_radio");
		String WaiverOption = Excel_data.get("WaiverOption");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Days_value = Excel_data.get("Days_value");
		String Free_Days_Input = Excel_data.get("Free_Days_Input");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		LRP_Login(driver, Username, Password);

		SwitchProfile(driver, AgencyName);

		verifyMainMenu(driver);

		Extent_call(test, test1, "Open Detention Waiver");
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

		List<WebElement> vesselCodes = listOfElements(driver, Due_days_table);
		for (int i = 1; i <= vesselCodes.size(); i++) {

			String Vessel = vesselCodes.get(i - 1).getText();
			if (Days_value.equals(Vessel)) {

				Step_Start(7, " Verify that Due Date Column has Empty", test, test1);

				String date = String.format(Due_date_table, i);
				String date_text = getText(driver, date);
				System.out.println(date_text);
				if (date_text.equals("")) {
					System.out.println("Due days present 0 or the  Due date present empty");
					Extent_pass(driver, "Due days present 0 and Due date present empty", test, test1);

				} else {
					System.out.println("Due days present 0 or the  Due date was not empty");
					extent_fail(driver, "Due days present 0 or the  Due date was not empty", test, test1);

				}

				Step_End(7, " Verify that Due Date Column has Empty", test, test1);

			} else {

				System.out.println("Due days was not present 0 value");
			}
		}

		List<String> datas = splitAndExpand(Container_number_Add);
		List<String> datas1 = splitAndExpand(Free_Days_Input);
		// Add Additional days

		for (int i = 0; i < datas.size(); i++) {
			String ReferenceType_Select = String.format(Detention_Waiver_Locators.DW_selectall_checkbox_option,
					datas.get(i));
			waitForElement(driver, ReferenceType_Select);
			click(driver, ReferenceType_Select);
			Step_Start(5, " Click on Free time Radio Button", test, test1);

			checkBox(driver, Addtional_free_days_radio_button, Additional_days_radio);
			Step_End(5, "  Click on Free time Radio Button", test, test1);
			waitForElement(driver, DW_Additional_Free_Days);
			doubleClick(driver, DW_Additional_Free_Days);

			Newclear(driver, DW_Additional_Free_Days);

			Step_Start(6, " add the max value in the Free time", test, test1);

			sendKeys(driver, DW_Additional_Free_Days, datas1.get(i));

			Step_End(6, "add the max value in the Free time", test, test1);

			Step_Start(7, " click on (+) Button", test, test1);

			waitForElement(driver, DW_Add_button);
			click(driver, DW_Add_button);

			Step_End(7, " click on (+) Button", test, test1);

			Step_Start(8, " Verify that system allowed to add the Values when we have Due Date is not available?.",
					test, test1);

			waitForElement(driver, Waiver_value_gird);
			List<WebElement> Amount = listOfElements(driver, Waiver_value_gird);
			String Vessel = Amount.get(i).getText();
			System.out.println(Vessel);
			String[] splitVessel = Vessel.split("\\.");

			// Print the part before the period
			System.out.println("Part before the period: " + splitVessel[0]);

			if (datas1.get(i).equals(splitVessel[0])) {
				System.out.println("Matched || Expected value was : " + datas1.get(i) + " || Actual value was : "
						+ splitVessel[0]);
				Extent_pass(driver,
						"Matched || Expected value was : " + datas1.get(i) + " || Actual value was : " + splitVessel[0],
						test, test1);
				Extent_pass(driver, "system allowed to add the Values when we have Due Date is not available", test,
						test1);
			} else {
				System.out.println("Not Matched || Expected value was : " + datas1.get(i) + " || Actual value was : "
						+ splitVessel[0]);
				Extent_fail1(test1, "system not allowed to add the Values when we have Due Date is not available");
				Extent_fail(driver, "Not Matched || Expected value was : " + datas1.get(i) + " || Actual value was  : "
						+ splitVessel[0], test, test1);
			}
		}

		Step_End(8, " Verify that system allowed to add the Values when we have Due Date is not available?.", test,
				test1);

		Extent_completed(testcase_Name, test, test1);

	}
}
