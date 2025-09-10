package LRP_Detention_Waiver_Scripts;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_019 extends Keywords {

	public void Detention_Waiver_TS_019(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException {

		String testcase_Name = "TC_Detention_Waiver_TS_019";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");
		String Container_number_Add = Excel_data.get("Container_number_Add");
		String Waiver_Lumsum_Days_Input = Excel_data.get("Waiver_Lumsum_Days_Input");
		String Waiver_lumsum_radio = Excel_data.get("Waiver_lumsum_radio");
		String WaiverOption = Excel_data.get("WaiverOption");
		String Pop_Expected = Excel_data.get("Pop_Expected");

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

		Step_Start(4, "Click on show Button select the Row in Container Section", test, test1);

		waitForElement(driver, DW_Show);
		click(driver, DW_Show);

		waitForElement(driver, Waiver_lumsum_radio_button);

		List<String> datas = splitAndExpand(Container_number_Add);

		// Add Additional days

		for (int i = 0; i < datas.size(); i++) {

			formatLocatorClick(driver, DW_selectall_checkbox_option, datas.get(i));

			Step_Start(5, "Select the LP  Radio Button", test, test1);
			
			checkBox(driver, Waiver_lumsum_radio_button, Waiver_lumsum_radio);
			
			Step_End(5, "Select the LP  Radio Button", test, test1);
			
			Step_End(4, "Click on show Button select the Row in Container Section", test, test1);
			
			waitForElement(driver, Waiver_lumsum_iput);
			doubleClick(driver, Waiver_lumsum_iput);

			Newclear(driver, Waiver_lumsum_iput);
			
			Step_Start(6, "Go to LP Field and enter the LP as", test, test1);
			
			sendKeys(driver, Waiver_lumsum_iput, Waiver_Lumsum_Days_Input);
			
			Step_End(6, "Go to LP Field and enter the LP as", test, test1);
			
			Step_Start(7, "Click the Plus(+) button", test, test1);
			
			waitForElement(driver, DW_Add_button);
			click(driver, DW_Add_button);
			
			Step_End(7, "Click the Plus(+) button", test, test1);

			Step_Start(8, " Verify that system shows the Validation as Expected 'Enter the Lumpsum Amount'",
					test, test1);
			
			waitForPopup(driver, Popup_Message, Pop_Expected);
			String popact = getText(driver, Popup_Message);

			if (Pop_Expected.equals(popact)) {
				System.out.println(
						"Matched || Expected popup message was : " + Pop_Expected + " || Actual popup message was : " + popact);
				Extent_pass(driver,
						"Matched || Expected popup message was : " + Pop_Expected + " || Actual popup message was : " + popact, test,
						test1);
			} else {
				System.out.println(
						"Not Matched || Expected popup message was : " + Pop_Expected + " || Actual popup message was : " + popact);
				Extent_fail(driver,
						"Not Matched || Expected popup message was : " + Pop_Expected + " || Actual popup message was  : " + popact,
						test, test1);
			}

		}
		Step_End(8, " Verify that system shows the Validation as Expected \r\n" + "\"Enter the Lumpsum Amount\"", test,
				test1);
		Extent_completed(testcase_Name, test, test1);

	}
}