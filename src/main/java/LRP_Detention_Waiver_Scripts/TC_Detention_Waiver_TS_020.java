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



public class TC_Detention_Waiver_TS_020 extends Keywords {

	public void Detention_Waiver_TS_020(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException {

		String testcase_Name = "TC_Detention_Waiver_TS_020";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");
		String WaiverOption = Excel_data.get("WaiverOption");
		String Days_value = Excel_data.get("Days_value");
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

		Step_Start(5, "Verify that Due Date is Zero", test, test1);
		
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
							"Expected result : Due date should be zer || Actual result : Due days present 0 or the Due date present empty");
					Extent_pass(driver,
							"Expected result : Due date should be zer || Actual result : Due days present 0 or the Due date present empty",
							test, test1);
				} else {

					System.out.println(
							"Expected result : Due date should be zer || Actual result : Due days present 0 or the Due date was not empty");
					extent_fail(driver,
							"Expected result : Due date should be zer || Actual result : Due days present 0 or the Due date was not empty",
							test, test1);

				}

			} else {

				System.out.println("Due days was not present 0 value");
			}
		}

		Step_End(5, "Verify that Due Date is Zero", test, test1);
		Extent_completed(testcase_Name, test, test1);
	}
}
