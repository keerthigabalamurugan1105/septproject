package LRP_Detention_Waiver_Scripts;

import java.awt.AWTException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_051 extends Keywords {

	public void Detention_Waiver_TS_051(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException, AWTException {

		String testcase_Name = "TC_Detention_Waiver_TS_051";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");

		String Agency_User = Excel_data.get("Agency_User");
		String Detention_Module = Excel_data.get("Detention_Module");

		String BL_retreive_Type1 = Excel_data.get("BL_retreive_Type1");
		String BL_Condition = Excel_data.get("BL_Condition");
		String BL_Number = Excel_data.get("BL_Number");
		String BL_retreive_Type2 = Excel_data.get("BL_retreive_Type2");
		String BL_Number_Input2 = Excel_data.get("BL_Number_Input2");
		String BL_retreive_Type3 = Excel_data.get("BL_retreive_Type3");
		String BL_Number_Input3 = Excel_data.get("BL_Number_Input3");

		String Shipment_Type = Excel_data.get("Shipment_Type");
		String Seletct_Container_All = Excel_data.get("Seletct_Container_All");
		String Select_Containers_List = Excel_data.get("Select_Containers_List");

		String Condition_Filter = Excel_data.get("Condition_Filter");
		String Waiver_Reason_Header = Excel_data.get("Waiver_Reason_Header");
		String Waiver_Reason_Value = Excel_data.get("Waiver_Reason_Value");

		String Waiver_Percentage_Value = Excel_data.get("Waiver_Percentage_Value");
		String Detention_Waiver_Saved_Popup = Excel_data.get("Detention_Waiver_Saved_Popup");
		String Remarks_value = Excel_data.get("Remarks_value");
		String Submitted_Popup = Excel_data.get("Submitted_Popup");

		String Select_Approve_Module = Excel_data.get("Select_Approve_Module");
		String Approved_Popup = Excel_data.get("Approved_Popup");
		String Approved_Status = Excel_data.get("Approved_Status");
		String Approved_Success_popup_Detention = Excel_data.get("Approved_Success_popup_Detention");

		String Additonal_Date_Value = Excel_data.get("Additonal_Date_Value");
		String Kindly_Select_Lumpsum_Popup = Excel_data.get("Kindly_Select_Lumpsum_Popup");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		LRP_Login(driver, Username, Password);
		verifyMainMenu(driver);

		SwitchProfile(driver, Agency_User);

		Extent_call(test, test1, "Open Detention Waiver  - Start");
		moduleNavigate(driver, Detention_Module);
		Extent_call(test, test1, "Open Detention Waiver  - End");

		Step_Start(1, "Click on New Button", test, test1);
		newButton(driver);
		Step_End(1, "Click on New Button", test, test1);

		Step_Start(2, "Click on BL No Search Field", test, test1);
		Step_Start(3, "Input your Confirm BL No", test, test1);
		waitForElement(driver, DW_Shipment_Select);
		click(driver, DW_Shipment_Select);

		String Select_ShipemntType = String.format(DW_Shipment_Options, Shipment_Type);
		waitForElement(driver, Select_ShipemntType);
		click(driver, Select_ShipemntType);

		waitForElement(driver, DW_BookingNo_Search_btn);
		click(driver, DW_BookingNo_Search_btn);

		globalValueSearchWindow(driver, BL_Condition, BL_retreive_Type1, BL_Number, BL_retreive_Type2, BL_Number_Input2,
				BL_retreive_Type3, BL_Number_Input3);

		if (IsElementEnabled(driver, DW_Waiver_ReasonSearch_btn)) {
			click(driver, DW_Waiver_ReasonSearch_btn);
			twoColumnMultipleSearchWindow(driver, Waiver_Reason_Header, Condition_Filter, Waiver_Reason_Value);
		}

		Step_End(3, "Input your Confirm BL No", test, test1);
		Step_End(2, "Click on BL No Search Field", test, test1);

		Step_Start(4, "Click on show Button", test, test1);
		waitForElement(driver, DW_Show_Button);
		click(driver, DW_Show_Button);
		Step_End(4, "Click on show Button", test, test1);

		Step_Start(5, " Select the container details, and input the 10% Using % option,", test, test1);
		mouseOverToElement(driver, DW_Select_All_Checkbox);

		List<String> ContainersList = new ArrayList<String>();

		if (Seletct_Container_All.equalsIgnoreCase("Yes")) {
			List<WebElement> containerTable = listOfElements(driver, DW_Containers_Column);
			for (WebElement ele : containerTable) {
				String eletext = ele.getText();
				ContainersList.add(eletext);
			}

			waitForDisplay(driver, DW_Select_All_Checkbox);
			jsClick(driver, DW_Select_All_Checkbox);

		} else {
			List<String> Containers_Select = splitAndExpand(Select_Containers_List);
			for (String container : Containers_Select) {

				String containerInput = String.format(DW_Select_Container_Checkbox, container);
				waitForDisplay(driver, containerInput);
				jsClick(driver, containerInput);
			}
			ContainersList.addAll(Containers_Select);
		}

		waitForElement(driver, DW_Waiver_percent_RadioBtn);
		click(driver, DW_Waiver_percent_RadioBtn);

		waitForElement(driver, DW_Waiver_percent_Input);
		Newclear(driver, DW_Waiver_percent_Input);
		Actionsendkeys(driver, DW_Waiver_percent_Input, Waiver_Percentage_Value);

		waitForElement(driver, DW_Waiver_Add_button);
		click(driver, DW_Waiver_Add_button);

		waitForElement(driver, DW_Waiver_Table_Cell);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForPopup(driver, Popup_Message, Detention_Waiver_Saved_Popup);
		String Act_Popup = getText(driver, Popup_Message);
		if (Detention_Waiver_Saved_Popup.equals(Act_Popup)) {
			System.out.println(
					"Popup Matched ||  Expected : " + Detention_Waiver_Saved_Popup + " || Actual : " + Act_Popup);
			Extent_pass(driver,
					"Popup Matched ||  Expected : " + Detention_Waiver_Saved_Popup + " || Actual : " + Act_Popup, test,
					test1);
		} else {
			System.out.println(
					"Popup Not Matched ||  Expected : " + Detention_Waiver_Saved_Popup + " || Actual : " + Act_Popup);
			Extent_fail(driver,
					"Popup Not Matched ||  Expected : " + Detention_Waiver_Saved_Popup + " || Actual : " + Act_Popup,
					test, test1);
		}

		Step_End(5, " Select the container details, and input the 10% Using % option,", test, test1);

		Step_Start(6, " Enter the Remarks", test, test1);
		scrollTop(driver);
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);

		scrollBottom(driver);
		waitForElement(driver, DW_Remarks_Input);
		sendKeys(driver, DW_Remarks_Input, Remarks_value);
		Step_End(6, " Enter the Remarks", test, test1);

		Step_Start(7, "Click the Submit button,", test, test1);
		scrollTop(driver);
		waitForElement(driver, DW_Submitted_Option);
		click(driver, DW_Submitted_Option);
		Step_End(7, "Click the Submit button,", test, test1);

		Step_Start(8, "click on save button", test, test1);
		waitForElement(driver, SaveButton_ToolBar);
		jsClick(driver, SaveButton_ToolBar);
		Step_End(8, "click on save button", test, test1);

		Step_Start(9, "Verify the Msg  Detention Waiver saved in Submitted mode", test, test1);

		waitForPopup(driver, Popup_Message, Submitted_Popup);

		String Act_Popup_Submit = getText(driver, Popup_Message);

		if (Submitted_Popup.equals(Act_Popup_Submit)) {
			System.out.println("Popup Matched ||  Expected : " + Submitted_Popup + " || Actual : " + Act_Popup_Submit);
			Extent_pass(driver, "Popup Matched ||  Expected : " + Submitted_Popup + " || Actual : " + Act_Popup_Submit,
					test, test1);
		} else {
			System.out.println(
					"Popup Not Matched ||  Expected : " + Submitted_Popup + " || Actual : " + Act_Popup_Submit);
			Extent_fail(driver,
					"Popup Not Matched ||  Expected : " + Submitted_Popup + " || Actual : " + Act_Popup_Submit, test,
					test1);
		}
		waitForElement(driver, DW_Waiver_Reference_input);
		String ref_No = getAttribute(driver, DW_Waiver_Reference_input, "value");

		Step_End(9, "Verify the Msg  Detention Waiver saved in Submitted mode", test, test1);

		Step_Start(10, " Switch to Line Login", test, test1);

		ResetProfile(driver);
		Step_End(10, " Switch to Line Login", test, test1);

		Step_Start(11, " Open WaiverGate or detention waiver", test, test1);
		if (Select_Approve_Module.equalsIgnoreCase("Waiver Gate")) {
			moduleNavigate(driver, Select_Approve_Module);
			Step_End(11, " Open WaiverGate or detention waiver", test, test1);

			Step_Start(12, " Enter From and To Date and click on show button", test, test1);
			waitForElement(driver, WG_Submitted_Option);
			click(driver, WG_Submitted_Option);
			Step_End(12, " Enter From and To Date and click on show button", test, test1);

			Step_Start(13, " Filter the by Waiver number and click on Approve button,", test, test1);
			waitForElement(driver, WG_BL_Filter_Input);
			click(driver, WG_BL_Filter_Input);
			sendKeys(driver, WG_BL_Filter_Input, BL_Number);

			String Select_CheckBox_BL = String.format(WG_Select_BL_CheckBox, BL_Number);
			waitForDisplay(driver, Select_CheckBox_BL);
			jsClick(driver, Select_CheckBox_BL);

			waitForElement(driver, WG_Approved_Button);
			click(driver, WG_Approved_Button);
			Step_End(13, " Filter the by Waiver number and click on Approve button,", test, test1);

			waitForPopup(driver, Popup_Message, Approved_Popup);

			String Act_Popup_Approved = getText(driver, Popup_Message);

			if (Approved_Popup.equals(Act_Popup_Approved)) {
				System.out.println(
						"Popup Matched ||  Expected : " + Approved_Popup + " || Actual : " + Act_Popup_Approved);
				Extent_pass(driver,
						"Popup Matched ||  Expected : " + Approved_Popup + " || Actual : " + Act_Popup_Approved, test,
						test1);
			} else {
				System.out.println(
						"Popup Not Matched ||  Expected : " + Approved_Popup + " || Actual : " + Act_Popup_Approved);
				Extent_fail(driver,
						"Popup Not Matched ||  Expected : " + Approved_Popup + " || Actual : " + Act_Popup_Approved,
						test, test1);
			}

		} else {

			moduleNavigate(driver, Select_Approve_Module);
			Step_End(11, " Open WaiverGate or detention waiver", test, test1);

			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);

			globalValueSearchWindow1(driver, BL_Condition, BL_retreive_Type1, BL_Number, "", "", "", "");
			
			waitForElement(driver, DW_Waiver_Ref_No_FilterInput);
			sendKeys(driver, DW_Waiver_Ref_No_FilterInput, ref_No);

			waitForElement(driver, retrivedGlobalValue);
			click(driver, retrivedGlobalValue);
			waitForElement(driver, SelectButton);
			click(driver, SelectButton);
			elementnotvisible1(driver, SelectButton);

			scrollTop(driver);
			waitForElement(driver, Edit_Button_toolBar);
			click(driver, Edit_Button_toolBar);

			waitForElement(driver, DW_Approved_option);
			click(driver, DW_Approved_option);

			scrollBottom(driver);
			waitForElement(driver, DW_Remarks_Input);
			sendKeys(driver, DW_Remarks_Input, Remarks_value);

			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			waitForPopup(driver, Popup_Message, Approved_Success_popup_Detention);

			String Act_Popup_approved = getText(driver, Popup_Message);

			if (Approved_Success_popup_Detention.equals(Act_Popup_approved)) {
				System.out.println("Popup Matched ||  Expected : " + Approved_Success_popup_Detention + " || Actual : "
						+ Act_Popup_approved);
				Extent_pass(driver, "Popup Matched ||  Expected : " + Approved_Success_popup_Detention + " || Actual : "
						+ Act_Popup_approved, test, test1);
			} else {
				System.out.println("Popup Not Matched ||  Expected : " + Approved_Success_popup_Detention
						+ " || Actual : " + Act_Popup_approved);
				Extent_fail(driver, "Popup Not Matched ||  Expected : " + Approved_Success_popup_Detention
						+ " || Actual : " + Act_Popup_approved, test, test1);
			}

			waitForElement(driver, DW_Waiver_Status);
			String Act_Status = getText(driver, DW_Waiver_Status);
			if (Act_Status.contains(Approved_Status)) {
				System.out.println("Status Matched ||  Expected : " + Approved_Status + " || Actual : " + Act_Status);
				Extent_pass(driver, "Status Matched ||  Expected : " + Approved_Status + " || Actual : " + Act_Status,
						test, test1);
			} else {
				System.out
						.println("Status Not Matched ||  Expected : " + Approved_Status + " || Actual : " + Act_Status);
				Extent_fail(driver,
						"Status Not Matched ||  Expected : " + Approved_Status + " || Actual : " + Act_Status, test,
						test1);
			}

		}

		Step_Start(14, " Switch to agency and open waiver module", test, test1);
		SwitchProfile(driver, Agency_User);
		moduleNavigate(driver, Detention_Module);
		Step_End(14, " Switch to agency and open waiver module", test, test1);

		Step_Start(15, " Click on New Button", test, test1);
		newButton(driver);
		Step_End(15, " Click on New Button", test, test1);

		Step_Start(16, " Click on BL No Search Field ", test, test1);
		Step_Start(17, " Input your Confirm BL No  ", test, test1);

		waitForElement(driver, DW_Shipment_Select);
		click(driver, DW_Shipment_Select);

		String Select_ShipemntType1 = String.format(DW_Shipment_Options, Shipment_Type);
		waitForElement(driver, Select_ShipemntType1);
		click(driver, Select_ShipemntType1);

		waitForElement(driver, DW_BookingNo_Search_btn);
		click(driver, DW_BookingNo_Search_btn);

		globalValueSearchWindow(driver, BL_Condition, BL_retreive_Type1, BL_Number, BL_retreive_Type2, BL_Number_Input2,
				BL_retreive_Type3, BL_Number_Input3);

		if (IsElementEnabled(driver, DW_Waiver_ReasonSearch_btn)) {
			click(driver, DW_Waiver_ReasonSearch_btn);
			twoColumnMultipleSearchWindow(driver, Waiver_Reason_Header, Condition_Filter, Waiver_Reason_Value);
		}
		Step_End(17, " Input your Confirm BL No  ", test, test1);
		Step_End(16, " Click on BL No Search Field ", test, test1);

		Step_Start(18, " Click on show Button", test, test1);
		waitForElement(driver, DW_Show_Button);
		click(driver, DW_Show_Button);
		Step_End(18, " Click on show Button", test, test1);

		Step_Start(19, "Select the container details, and and select free days radio button", test, test1);
		mouseOverToElement(driver, DW_Select_All_Checkbox);

		if (Seletct_Container_All.equalsIgnoreCase("Yes")) {
			waitForDisplay(driver, DW_Select_All_Checkbox);
			jsClick(driver, DW_Select_All_Checkbox);

		} else {
			List<String> Containers_Select = splitAndExpand(Select_Containers_List);
			for (String container : Containers_Select) {

				String containerInput = String.format(DW_Select_Container_Checkbox, container);
				waitForElement(driver, containerInput);
				jsClick(driver, containerInput);
			}
		}

		scrollBottom(driver);
		click(driver, DW_Add_Days_RadioBtn);

		Step_End(19, "Select the container details, and and select free days radio button", test, test1);

		Step_Start(20, "enter the free days and click + button,", test, test1);

		waitForElement(driver, DW_Addition_Days_Input);
		Newclear(driver, DW_Addition_Days_Input);
		Actionsendkeys(driver, DW_Addition_Days_Input, Additonal_Date_Value);
		click(driver, DW_Add_Days_RadioBtn);

		waitForElement(driver, DW_Waiver_Add_button);
		click(driver, DW_Waiver_Add_button);
		Step_End(20, "enter the free days and click + button,", test, test1);

		Step_Start(21, "Verify the Validation", test, test1);

		waitForPopup(driver, Popup_Message, Kindly_Select_Lumpsum_Popup);

		String Act_Popup_Lumpsum = getText(driver, Popup_Message);

		if (Kindly_Select_Lumpsum_Popup.equals(Act_Popup_Lumpsum)) {
			System.out.println("Popup Matched ||  Expected : " + Kindly_Select_Lumpsum_Popup + " || Actual : "
					+ Act_Popup_Lumpsum);
			Extent_pass(driver,
					"Popup Matched ||  Expected : " + Kindly_Select_Lumpsum_Popup + " || Actual : " + Act_Popup_Lumpsum,
					test, test1);
		} else {
			System.out.println("Popup Not Matched ||  Expected : " + Kindly_Select_Lumpsum_Popup + " || Actual : "
					+ Act_Popup_Lumpsum);
			Extent_fail(driver, "Popup Not Matched ||  Expected : " + Kindly_Select_Lumpsum_Popup + " || Actual : "
					+ Act_Popup_Lumpsum, test, test1);
		}

		Step_End(21, "Verify the Validation", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}

}
