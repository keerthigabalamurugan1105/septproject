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

public class TC_Detention_Waiver_TS_025 extends Keywords {

	public void Detention_Waiver_TS_025(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException {

		String testcase_Name = "TC_Detention_Waiver_TS_025";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String Value = Excel_data.get("Value");
		String Global_Attribute = Excel_data.get("Global_Attribute");
		String Booking_number = Excel_data.get("Booking_number");
		String Container_number_Add = Excel_data.get("Container_number_Add");
		String Global_Configration = Excel_data.get("Global_Configration");
		String DW_Waiver_Radio = Excel_data.get("DW_Waiver_Radio");
		String WaiverOption = Excel_data.get("WaiverOption");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Value_Reset = Excel_data.get("Value_Reset");
		String Value_Reset_Perform = Excel_data.get("Value_Reset_Perform");
		String Days_value = Excel_data.get("Days_value");
		String Waiver_Input = Excel_data.get("Waiver_Input");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		LRP_Login(driver, Username, Password);

		SwitchProfile(driver, AgencyName);

		verifyMainMenu(driver);
		Extent_call(test, test1, "Open Global configuraiton module");
		setGlobalConfiguration(driver, Global_Configration, Global_Attribute, Value);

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
				String date = String.format(Due_date_table, i);
				String date_text = getText(driver, date);
				System.out.println(date_text);
				if (date_text.equals("")) {
					System.out.println(
							"Expected result : Due date should be zero || Actual result : Due days present 0 or the Due date present empty");
					Step_Start(7, " Verify that Due Date Column has Empty", test, test1);
					Extent_pass(driver,
							"Expected result : Due date should be zero || Actual result : Due days present 0 or the Due date present empty",
							test, test1);
					Step_End(7, " Verify that Due Date Column has Empty", test, test1);
				} else {

					System.out.println(
							"Expected result : Due date should be zero || Actual result : Due days present 0 and Due date was not empty");
					Extent_fail(driver,
							"Expected result : Due date should be zero || Actual result : Due days present 0 and Due date was not empty",
							test, test1);

				}

			} else {

				System.out.println("Due days was not present 0 value");
			}
		}

		List<String> datas = splitAndExpand(Container_number_Add);
		List<String> datas1 = splitAndExpand(Waiver_Input);
		// Add Additional days

		for (int i = 0; i < datas.size(); i++) {
			String ReferenceType_Select = String.format(Detention_Waiver_Locators.DW_selectall_checkbox_option,
					datas.get(i));
			waitForElement(driver, ReferenceType_Select);
			click(driver, ReferenceType_Select);
			Step_Start(5, "Click on % Radio Button", test, test1);
			checkBox(driver, DW_Waiver_Radio_button, DW_Waiver_Radio);
			Step_End(5, "Click on % Radio Button", test, test1);
			waitForElement(driver, DW_Percenteage_Input_Field);
			doubleClick(driver, DW_Percenteage_Input_Field);

			Newclear(driver, DW_Percenteage_Input_Field);

			Step_Start(6, "Enter the % value in Text Fields,", test, test1);
			sendKeys(driver, DW_Percenteage_Input_Field, datas1.get(i));
			Step_End(6, "Enter the % value in Text Fields,", test, test1);
			waitForElement(driver, DW_Add_button);
			click(driver, DW_Add_button);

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
				Extent_pass(driver, "System added % value in the Grid", test, test1);
				Extent_pass(driver,
						"Matched || Expected value was : " + datas1.get(i) + " || Actual value was : " + splitVessel[0],
						test, test1);
			} else {
				System.out.println("Not Matched || Expected value was : " + datas1.get(i) + " || Actual value was : "
						+ splitVessel[0]);
				Extent_fail1(test1, "System did not added % value in the Grid");
				Extent_fail(driver, "Not Matched || Expected value was : " + datas1.get(i) + " || Actual value was  : "
						+ splitVessel[0], test, test1);
			}
		}

		Step_End(8, "Verify that system added % value in Below Grid.", test, test1);

		scrollTop(driver);
		waitForElement(driver, Module_Close);
		click(driver, Module_Close);

		reSetGlobalConfiguration(driver, Value_Reset_Perform, Global_Configration, Global_Attribute, Value_Reset);
		Extent_completed(testcase_Name, test, test1);

	}
}