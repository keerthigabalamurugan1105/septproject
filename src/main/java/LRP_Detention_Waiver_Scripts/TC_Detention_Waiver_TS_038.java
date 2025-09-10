package LRP_Detention_Waiver_Scripts;

import java.awt.AWTException;
import java.io.IOException;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_038 extends Keywords {

	public void Detention_Waiver_TS_038(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException, AWTException {

		String testcase_Name = "TC_Detention_Waiver_TS_038";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");

		String Agency_User = Excel_data.get("Agency_User");
		String Detention_Module = Excel_data.get("Detention_Module");

		String BL_retreive_Type1 = Excel_data.get("BL_retreive_Type1");
		String BL_Condition = Excel_data.get("BL_Condition");
		String BL_Number = Excel_data.get("BL_Number");

		String BL_retreive_Type2 = Excel_data.get("BL_retreive_Type2");
		String BL_retreive_Value2 = Excel_data.get("BL_retreive_Value2");
		String BL_retreive_Type3 = Excel_data.get("BL_retreive_Type3");
		String BL_retreive_Value3 = Excel_data.get("BL_retreive_Value3");

		String Remarks_value = Excel_data.get("Remarks_value");
		String Deleted_Popup = Excel_data.get("Deleted_Popup");
		String Condition_Filter = Excel_data.get("Condition_Filter");
		String Waiver_Reason_Header = Excel_data.get("Waiver_Reason_Header");
		String Waiver_Reason_Value = Excel_data.get("Waiver_Reason_Value");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		LRP_Login(driver, Username, Password);
		verifyMainMenu(driver);

		SwitchProfile(driver, Agency_User);

		Extent_call(test, test1, "Open Detention Waiver  - Start");
		moduleNavigate(driver, Detention_Module);
		Extent_call(test, test1, "Open Detention Waiver  - End");

		Step_Start(1, "Click on Search Button", test, test1);
		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);
		Step_End(1, "Click on Search Button", test, test1);

		Step_Start(2, "Enter Waiver No/ BL NO and", test, test1);
		Step_Start(3, "load  the data.", test, test1);

		globalValueSearchWindow(driver, BL_Condition, BL_retreive_Type1, BL_Number, BL_retreive_Type2,
				BL_retreive_Value2, BL_retreive_Type3, BL_retreive_Value3);

		Step_End(3, "load  the data.", test, test1);
		Step_End(2, "Enter Waiver No/ BL NO and", test, test1);

		Step_Start(4, "Click on Edit Button", test, test1);
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		Step_End(4, "Click on Edit Button", test, test1);

		Step_Start(5, "Click on Yes Button in Confirmation Msg", test, test1);
		if (BL_retreive_Value2.equalsIgnoreCase("SUBMITTED")) {
			waitForElement(driver, popup_Message_Yes_Button);
			click(driver, popup_Message_Yes_Button);
		}
		Step_End(5, "Click on Yes Button in Confirmation Msg", test, test1);

		Step_Start(6, "Enter the Remarks in Remarks section", test, test1);
		waitForElement(driver, DW_Cancelled_Btn);
		click(driver, DW_Cancelled_Btn);

		waitForElement(driver, DW_Remarks_Input);
		sendKeys(driver, DW_Remarks_Input, Remarks_value);
		Step_End(6, "Enter the Remarks in Remarks section", test, test1);

		scrollTop(driver);
		if (IsElementEnabled(driver, DW_Waiver_ReasonSearch_btn)) {
			click(driver, DW_Waiver_ReasonSearch_btn);
			twoColumnMultipleSearchWindow(driver, Waiver_Reason_Header, Condition_Filter, Waiver_Reason_Value);
		}

		Step_Start(7, "Click on save button", test, test1);
		
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		
		Step_End(7, "Click on save button", test, test1);

		Step_Start(8, "Verify the Msg\"Detention Waiver saved in Cancelled mode\"", test, test1);
		
		waitForPopup(driver, Popup_Message, Deleted_Popup);
		
		String Act_Popup = getText(driver, Popup_Message);
		
		if (Deleted_Popup.equals(Act_Popup)) {
			System.out.println("Popup Matched ||  Expected : " + Deleted_Popup + " || Actual : " + Act_Popup);
			Extent_pass(driver, "Popup Matched ||  Expected : " + Deleted_Popup + " || Actual : " + Act_Popup, test,
					test1);
		} else {
			System.out.println("Popup Not Matched ||  Expected : " + Deleted_Popup + " || Actual : " + Act_Popup);
			Extent_fail(driver, "Popup Not Matched ||  Expected : " + Deleted_Popup + " || Actual : " + Act_Popup, test,
					test1);
		}

		Step_End(8, "Verify the Msg\"Detention Waiver saved in Cancelled mode\"", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}

}
