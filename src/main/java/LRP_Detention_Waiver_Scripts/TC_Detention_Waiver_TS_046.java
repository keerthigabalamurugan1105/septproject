package LRP_Detention_Waiver_Scripts;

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



public class TC_Detention_Waiver_TS_046 extends Keywords {

	public void Detention_Waiver_TS_046(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException {

		String testcase_Name = "TC_Detention_Waiver_TS_046";
		
		


		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");
		String Select_Containers = Excel_data.get("Select_Containers");
		String ContainerNumbers = Excel_data.get("ContainerNumbers");
		String WaiverOption = Excel_data.get("WaiverOption");
		String DetentionStorage_Option = Excel_data.get("DetentionStorage_Option");
		String Additional_FreeDays = Excel_data.get("Additional_FreeDays");
		String Remark = Excel_data.get("Remark");
		String Approved_Popup = Excel_data.get("Approved_Popup");
		String Submitted_Popup = Excel_data.get("Submitted_Popup");
		String Waiver_Reason_Header = Excel_data.get("Waiver_Reason_Header");
		String Search_Condition = Excel_data.get("Search_Condition");
		String Reason = Excel_data.get("Reason");
		String ImportInvoice_Module = Excel_data.get("ImportInvoice_Module");
		String IssuedPopup = Excel_data.get("IssuedPopup");
		String DetentionWaiver_Header = Excel_data.get("DetentionWaiver_Header");
		String WaiverNumber_Option = Excel_data.get("WaiverNumber_Option");
		String Error_Popup = Excel_data.get("Error_Popup");

		navigateUrl(driver, url);

		Extent_Start(testcase_Name, test, test1);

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

		String selectoptions = String.format(DW_DetentionStorageOption, DetentionStorage_Option);

		waitForElement(driver, selectoptions);
		click(driver, selectoptions);

		waitForElement(driver, DW_BookingNo_Search);
		click(driver, DW_BookingNo_Search);

		Step_End(2, "Click on BL No Search Field", test, test1);

		Step_Start(3, "Input your Confirm BL No", test, test1);

		globalValueSearchWindow(driver, BookingSearch_Condition, BookingSearch_Option, Booking_number, "", "", "", "");

		String Booking_No = getAttribute(driver, DW_BLNo_Input, "value");

		if (Booking_No.equals(Booking_number)) {

			System.out.println(
					"Given Booking number was retrived || Expected : " + Booking_number + " || Actual : " + Booking_No);
			Extent_pass(driver,
					"Given Booking number was retrived || Expected : " + Booking_number + " || Actual : " + Booking_No,
					test, test1);

		} else {

			System.out.println("Given Booking number was not retrived || Expected : " + Booking_number + " || Actual : "
					+ Booking_No);
			Extent_fail(driver, "Given Booking number was not retrived || Expected : " + Booking_number
					+ " || Actual : " + Booking_No, test, test1);
		}

		Step_End(3, "Input your Confirm BL No", test, test1);

		Step_Start(4, "Click on show Button", test, test1);

		waitForElement(driver, DW_Show);
		click(driver, DW_Show);

		Step_End(4, "Click on show Button", test, test1);

		Step_Start(5, "Select the container details, and input the Free time as 20 days", test, test1);

		waitForElement(driver, DW_BLNo_Input);

		scrollUsingElement(driver, DW_ContainersGrid);

		if (Select_Containers.equals("Select All")) {

			waitForDisplay(driver, DW_ContainersGrid_SelectAll);
			jsClick(driver, DW_ContainersGrid_SelectAll);

		} else if (Select_Containers.equals("Selected Containers")) {

			List<String> givencontainers = splitAndExpand(ContainerNumbers);

			for (String containerNum : givencontainers) {

				String container_element = String.format(DW_Container_Select, containerNum);

				mouseOverToElement(driver, container_element);

				jsClick(driver, container_element);

			}

		}

		Step_End(5, "Select the container details, and input the Free time as 20 days", test, test1);

		Step_Start(5, "(a) Select Submitt button", test, test1);

		waitForElement(driver, DW_Additional_Free_Days);
		click(driver, DW_Additional_Free_Days);

		Newclear(driver, DW_Additional_Free_Days);
		Actionsendkeys(driver, DW_Additional_Free_Days, Additional_FreeDays);

		waitForElement(driver, DW_Add_button);
		click(driver, DW_Add_button);

		List<WebElement> WaiverValues = listOfElements(driver, DW_WaiverValue_GridList);

		for (WebElement ele : WaiverValues) {

			String Waivervalue = ele.getText();

			if (Waivervalue.equals(Additional_FreeDays)) {

				System.out.println("Selected Containers are added with given waiver value || Expected value : "
						+ Additional_FreeDays + " || Acutal value : " + Waivervalue);
				Extent_pass(driver, "Selected Containers are added with given waiver value || Expected value : "
						+ Additional_FreeDays + " || Acutal value : " + Waivervalue, test, test1);

			} else {

				System.out.println("Selected Containers are added with diffetent waiver value || Expected value : "
						+ Additional_FreeDays + " || Acutal value : " + Waivervalue);
				Extent_fail(driver, "Selected Containers are added with diffetent waiver value || Expected value : "
						+ Additional_FreeDays + " || Acutal value : " + Waivervalue, test, test1);
			}

		}

		scrollTop(driver);

		waitForElement(driver, DW_Remarks);
		click(driver, DW_Remarks);

		sendKeys(driver, DW_Remarks, Remark);

		if (isdisplayed(driver, DW_ReasonSearch)) {

			waitForElement(driver, DW_ReasonSearch);
			click(driver, DW_ReasonSearch);

			twoColumnSearchWindow(driver, Waiver_Reason_Header, Search_Condition, Reason);

		}

		waitForElement(driver, DW_Submitted);
		click(driver, DW_Submitted);

		Step_End(5, "(a) Select Submitt button", test, test1);

		Step_Start(6, "Click on save Button", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(6, "Click on save Button", test, test1);

		Step_Start(7, "System shown the Validation 'Detention Waiver saved in Submit mode'", test, test1);

		waitForPopup(driver, popup, Submitted_Popup);
		String Submit_popup_Message = getText(driver, popup);

		if (Submit_popup_Message.equals(Submitted_Popup)) {

			System.out.println("Detention Waiver submitted successfully || Expected popup : " + Submitted_Popup
					+ " || Actual popup : " + Submit_popup_Message);
			Extent_pass(driver, "Detention Waiver submitted successfully || Expected popup : " + Submitted_Popup
					+ " || Actual popup : " + Submit_popup_Message, test, test1);

		} else {
			System.out.println("Detention Waiver not submitted || Expected popup : " + Submitted_Popup
					+ " || Actual popup : " + Submit_popup_Message);
			Extent_fail(driver, "Detention Waiver not submitted || Expected popup : " + Submitted_Popup
					+ " || Actual popup : " + Submit_popup_Message, test, test1);

		}

		Step_End(7, "System shown the Validation 'Detention Waiver saved in Submit mode'", test, test1);

		Step_Start(8, "Switch to Line", test, test1);

		ResetProfile(driver);

		Step_End(8, "Switch to Line", test, test1);

		Step_Start(9,
				"Open Waiver gate,or detention waiver module and selecte From and Tpo Date as Current Date, and click Show Button",
				test, test1);

		moduleNavigate(driver, Detention_Module);

		waitForElement(driver, last_Common_btn);
		click(driver, last_Common_btn);

		waitForElement(driver, DW_WaiverStatus);
		String Status = getText(driver, DW_WaiverStatus);

		if (Status.contains("Submitted")) {

			System.out.println(
					"Expected result : After retrive the data, detention waiver status should show || Actual result : After retrive the data, detention waiver status shows "
							+ Status);
			Extent_pass(driver,
					"Expected result : After retrive the data, detention waiver status should show || Actual result : After retrive the data, detention waiver status shows "
							+ Status,
					test, test1);

		} else {

			System.out.println(
					"Expected result : After retrive the data, detention waiver status should show || Actual result : After retrive the data, detention waiver status shows "
							+ Status);
			Extent_fail(driver,
					"Expected result : After retrive the data, detention waiver status should show || Actual result : After retrive the data, detention waiver status shows "
							+ Status,
					test, test1);

		}

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);

		waitForElement(driver, DW_Remarks);
		click(driver, DW_Remarks);

		sendKeys(driver, DW_Remarks, Remark);

		if (isdisplayed(driver, DW_ReasonSearch)) {

			waitForElement(driver, DW_ReasonSearch);
			click(driver, DW_ReasonSearch);

			twoColumnSearchWindow(driver, Waiver_Reason_Header, Search_Condition, Reason);

		}

		Step_End(9,
				"Open Waiver gate,or detention waiver module and selecte From and Tpo Date as Current Date, and click Show Button",
				test, test1);

		Step_Start(10, "Select the Row and approve the Waiver which is saved lastly", test, test1);

		waitForElement(driver, DW_Approved);
		click(driver, DW_Approved);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForPopup(driver, popup, Approved_Popup);
		String Approved_Popup_Message = getText(driver, popup);

		if (Approved_Popup_Message.equals(Approved_Popup)) {

			System.out.println("Detention Waiver submitted successfully || Expected popup : " + Approved_Popup
					+ " || Actual popup : " + Approved_Popup_Message);
			Extent_pass(driver, "Detention Waiver submitted successfully || Expected popup : " + Approved_Popup
					+ " || Actual popup : " + Approved_Popup_Message, test, test1);

		} else {
			System.out.println("Detention Waiver not submitted || Expected popup : " + Approved_Popup
					+ " || Actual popup : " + Approved_Popup_Message);
			Extent_fail(driver, "Detention Waiver not submitted || Expected popup : " + Approved_Popup
					+ " || Actual popup : " + Approved_Popup_Message, test, test1);

		}

		Step_End(10, "Select the Row and approve the Waiver which is saved lastly", test, test1);

		Step_Start(11, "Switch To Agency", test, test1);

		waitForElement(driver, Switch_Profile);
		safeclick(driver, Switch_Profile);

		waitForElement(driver, Profile_Dropdown);
		safeclick(driver, Profile_Dropdown);

		waitForElement(driver, Corporate_Profile);
		safeclick(driver, Corporate_Profile);

		waitForElement(driver, Profile_Dropdown);
		safeclick(driver, Profile_Dropdown);

		waitForElement(driver, Location_Profile);
		safeclick(driver, Location_Profile);

		waitForElement(driver, Switch_Profile);
		safeclick(driver, Switch_Profile);

		SwitchProfile(driver, AgencyName);

		Step_End(11, "Switch To Agency", test, test1);

		Step_Start(12, "Open Import Invoice module", test, test1);

		moduleNavigate(driver, ImportInvoice_Module);

		Step_End(12, "Open Import Invoice module", test, test1);

		Step_Start(13, "Click on New Button", test, test1);

		newButton(driver);

		Step_End(13, "Click on New Button", test, test1);

		Step_Start(14, "load the BL NO", test, test1);

		waitForElement(driver,SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);

		globalValueSearchWindow(driver, BookingSearch_Condition, BookingSearch_Option, Booking_number, "", "", "", "");

		Step_End(14, "load the BL NO", test, test1);

		Step_Start(15, "Go to Container Tab and make sure that Waiver Number is Available", test, test1);

		scrollBottom(driver);

		waitForElement(driver, Detention_Charges_Tab_IN);
		click(driver, Detention_Charges_Tab_IN);

		waitForElement(driver, detentionCharges_Table_Columns_IN);

		List<Map<String, String>> TabledataFull = getTableData(driver, detentionCharges_Table_Columns_IN,
				detentionCharges_Table_Rows_IN);

		List<String> WaiverNumbers = new ArrayList<>();

		for (Map<String, String> row : TabledataFull) {
			if (row.containsKey(DetentionWaiver_Header)) {
				WaiverNumbers.add(row.get(DetentionWaiver_Header));
			}
		}

		String Waiver_Numbers = WaiverNumbers.get(1);

		Step_End(15, "Go to Container Tab and make sure that Waiver Number is Available", test, test1);

		Step_Start(16, "Click on save Button", test, test1);

		scrollTop(driver);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);

		waitForElement(driver, import_Invoice_Issued_Button);
		click(driver, import_Invoice_Issued_Button);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForPopup(driver, popup_Message, IssuedPopup);
		String import_saved_act = getText(driver, popup_Message);

		System.out.println(import_saved_act);

		if (IssuedPopup.equals(import_saved_act)) {
			System.out.println("Matched || Expected Popup : " + IssuedPopup + " || Actual Popup : " + import_saved_act);
			Extent_pass(driver, "Matched || Expected Popup : " + IssuedPopup + " || Actual Popup : " + import_saved_act,
					test, test1);

		} else {
			System.out.println(
					"Not Matched || Expected Popup : " + IssuedPopup + " || Actual Popup : " + import_saved_act);

			Extent_fail(driver,
					"Not Matched || Expected Popup : " + IssuedPopup + " || Actual Popup : " + import_saved_act, test,
					test1);

		}
		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		Step_End(16, "Click on save Button", test, test1);

		Step_Start(17, "Close the Import Invoice and Open Detention Waiver module", test, test1);

		moduleNavigate(driver, Detention_Module);

		Step_End(17, "Close the Import Invoice and Open Detention Waiver module", test, test1);

		Step_Start(18, "Load the Same BL NO", test, test1);

		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);

		globalValueSearchWindow(driver, BookingSearch_Condition, WaiverNumber_Option, Waiver_Numbers, "", "", "", "");

		Step_End(18, "Load the Same BL NO", test, test1);

		Step_Start(19, "Click on Edit button", test, test1);

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);

		Step_End(19, "Click on Edit button", test, test1);

		Step_Start(20, "Capure the Validation And Verify it", test, test1);

		waitForPopup(driver, popup_Message, Error_Popup);
		String actual_popup = getText(driver, popup_Message);

		if (actual_popup.equals(Error_Popup)) {

			System.out.println("User getting expected warning message || Expected popup : " + Error_Popup
					+ " || Actual popup : " + actual_popup);
			Extent_pass(driver, "User getting expected warning message || Expected popup : " + Error_Popup
					+ " || Actual popup : " + actual_popup, test, test1);

		} else {

			System.out.println("User getting different warning message || Expected popup : " + Error_Popup
					+ " || Actual popup : " + actual_popup);
			Extent_fail(driver, "User getting different warning message || Expected popup : " + Error_Popup
					+ " || Actual popup : " + actual_popup, test, test1);
		}

		Step_End(20, "Capure the Validation And Verify it", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}
}
