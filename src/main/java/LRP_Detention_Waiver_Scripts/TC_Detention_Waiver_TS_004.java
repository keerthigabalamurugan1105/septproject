package LRP_Detention_Waiver_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;



import commonMethods.Keywords;

public class TC_Detention_Waiver_TS_004 extends Keywords {

	public void Detention_Waiver_TS_004(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Detention_Waiver_TS_004";

		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String dropdownCondition = Excel_data.get("dropdownCondition");
		String BL_Number_Search_Type_DET = Excel_data.get("BL_Number_Search_Type_DET");
		String B_Number_DET = Excel_data.get("B_Number_DET");
		String Movement_Code = Excel_data.get("Movement_Code");
		String Additional_Free_Days = Excel_data.get("Additional _Free_Days");
	

		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);

		SwitchProfile(driver, AgencyName);

		verifyMainMenu(driver);

		moduleNavigate(driver, Detention_Module);

		Step_Start(1, "Click on New Button", test, test1);

		newButton(driver);

		Step_End(1, "Click on New Button", test, test1);

		Step_Start(2, "Click on Search", test, test1);

		waitForDisplay(driver, DW_BookingNo_Search);

		if (isElementEnabled(driver, DW_BookingNo_Search)) {

			System.out.println(
					"Pass || Expected result is : BL No Search button should be enabled || Actual result is : BL No Search button is enabled");
			Extent_pass(driver,
					"Pass || Expected result is : BL No Search button should be enabled || Actual result is : BL No Search button is enabled",
					test, test1);

			click(driver, DW_BookingNo_Search);
		} else {
			System.out.println(
					"Fail || Expected result is : BL No Search button should be enabled || Actual result is : BL No Search button is not enabled");
			Extent_fail(driver,
					"Fail || Expected result is : BL No Search button should be enabled || Actual result is : BL No Search button is not enabled",
					test, test1);
		}

		Step_End(2, "Click on Search", test, test1);

		globalValueSearchWindow(driver, dropdownCondition, BL_Number_Search_Type_DET, B_Number_DET, "", "", "", "");

		Step_Start(3, "Click on Show button", test, test1);

		click(driver, DW_Show);

		Step_End(3, "Click on Show button", test, test1);

		Step_Start(4, "Click on Container checkbox", test, test1);

		scrollBottom(driver);

		formatLocatorClick(driver, DW_Container_Select1, Movement_Code);

		Step_End(4, "Click on Container checkbox", test, test1);

		Step_Start(5, "Add additional free days", test, test1);

		waitForElement(driver, DW_Additional_Free_Days);

		sendKeys(driver, DW_Additional_Free_Days, Additional_Free_Days);

		click(driver, DW_plus_icon);

		Step_End(5, "Add additional free days", test, test1);

		Step_Start(6, "Get waiver value and  verify that", test, test1);

		String Wav_value = getText(driver, DW_Waiver_value);

		if (Additional_Free_Days.equals(Wav_value)) {

			System.out.println("Given Booking number was retrived || Expected : " + Additional_Free_Days
					+ " || Actual : " + Wav_value);

			Extent_pass(driver, "Given Booking number was retrived || Expected : " + Additional_Free_Days
					+ " || Actual : " + Wav_value, test, test1);

		} else {

			System.out.println("Given Booking number was not retrived || Expected : " + Additional_Free_Days
					+ " || Actual : " + Wav_value);
			Extent_fail(driver, "Given Booking number was not retrived || Expected : " + Additional_Free_Days
					+ " || Actual : " + Wav_value, test, test1);
		}

		String Action_by = getText(driver, DW_Action_by_value);

		String Action_by_1 = "Agency";

		if (Action_by.equals(Action_by_1)) {

			System.out.println(
					"Given Booking number was retrived || Expected : " + Action_by_1 + " || Actual : " + Action_by_1);
			Extent_pass(driver,
					"Given Booking number was retrived || Expected : " + Action_by_1 + " || Actual : " + Action_by_1,
					test, test1);

		} else {

			System.out.println("Given Booking number was not retrived || Expected : " + Action_by_1 + " || Actual : "
					+ Action_by_1);
			Extent_fail(driver, "Given Booking number was not retrived || Expected : " + Action_by_1 + " || Actual : "
					+ Action_by_1, test, test1);
		}

		Step_End(6, "Get waiver value and verify that", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}

}
