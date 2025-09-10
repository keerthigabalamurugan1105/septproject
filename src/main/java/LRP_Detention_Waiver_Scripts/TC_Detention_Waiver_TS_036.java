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



public class TC_Detention_Waiver_TS_036 extends Keywords {

	public void Detention_Waiver_TS_036(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException, AWTException {

		String testcase_Name = "TC_Detention_Waiver_TS_036";
		
		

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

		String Additonal_Date_Value = Excel_data.get("Additonal_Date_Value");
		String Detention_Waiver_Saved_Popup = Excel_data.get("Detention_Waiver_Saved_Popup");
		String Waiver_remove_popup = Excel_data.get("Waiver_remove_popup");

		String Lumbsum_Value = Excel_data.get("Lumbsum_Value");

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
		
		waitForElement(driver, DW_Storage_Option);
		click(driver, DW_Storage_Option);
		Step_Start(4, "Click on show Button", test, test1);
		waitForElement(driver, DW_Show_Button);
		click(driver, DW_Show_Button);
		Step_End(4, "Click on show Button", test, test1);

		Step_Start(5, "Select the container details, and input the Free time as 20 days", test, test1);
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

		scrollBottom(driver);
		waitForElement(driver, DW_Addition_Days_Input);
		Newclear(driver, DW_Addition_Days_Input);
		Actionsendkeys(driver, DW_Addition_Days_Input, Additonal_Date_Value);
		click(driver, DW_Add_Days_RadioBtn);

		waitForElement(driver, DW_Waiver_Add_button);
		click(driver, DW_Waiver_Add_button);

		waitForElement(driver, DW_Waiver_Table_Cell);

		List<WebElement> waiverValueColumn = listOfElements(driver, DW_Waiver_Values_ColumnTable);
		List<String> Act_Waiver_ValuesList = new ArrayList<String>();
		for (WebElement columns : waiverValueColumn) {

			String ColText = columns.getText();
			Act_Waiver_ValuesList.add(ColText);

		}

		for (int i = 0; i < Act_Waiver_ValuesList.size(); i++) {

			String waiverValue = Act_Waiver_ValuesList.get(i);
			double exp_Amount = getNumberValue(Additonal_Date_Value);
			double Act_Amount = getNumberValue(waiverValue);
			if (exp_Amount == Act_Amount) {
				System.out.println("Waiver Value Matched For the Container : " + ContainersList.get(i)
						+ "  || Expected  : " + Additonal_Date_Value + " || Actual : " + waiverValue);
				Extent_pass(
						driver, "Waiver Value Matched For the Container : " + ContainersList.get(i)
								+ "  || Expected  : " + Additonal_Date_Value + " || Actual : " + waiverValue,
						test, test1);
			} else {
				System.out.println("Waiver Value Not Matched For the Container : " + ContainersList.get(i)
						+ "  || Expected  : " + Additonal_Date_Value + " || Actual : " + waiverValue);
				Extent_fail(
						driver, "Waiver Value Not Matched For the Container : " + ContainersList.get(i)
								+ "  || Expected  : " + Additonal_Date_Value + " || Actual : " + waiverValue,
						test, test1);
			}

		}
		Step_End(5, "Select the container details, and input the Free time as 20 days", test, test1);
		Step_Start(6, "Click on save Button", test, test1);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(6, "Click on save Button", test, test1);

		Step_Start(7, "System shown the Validation \"Detention Waiver saved in Pending mode\"", test, test1);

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

		Step_End(7, "System shown the Validation \"Detention Waiver saved in Pending mode\"", test, test1);

		Step_Start(8, "Click on Edit Button", test, test1);
		scrollTop(driver);
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		Step_End(8, "Click on Edit Button", test, test1);

		Step_Start(8, "a.go to the last grid select the container", test, test1);
		scrollBottom(driver);
		waitForDisplay(driver, DW_Waiver_Table_SelectAll_Checkbox);
		jsClick(driver, DW_Waiver_Table_SelectAll_Checkbox);
		Step_End(8, "a.go to the last grid select the container", test, test1);

		Step_Start(8, "b.click the remove -system has validate", test, test1);
		waitForElement(driver, DW_Waiver_Remove_button);
		click(driver, DW_Waiver_Remove_button);

		Step_End(8, "b.click the remove -system has validate", test, test1);

		Step_Start(8, "c.click the yes -containers are removed in the grid.", test, test1);

		waitForPopup(driver, popup_Message, Waiver_remove_popup);

		String Act_Popup_remove = getText(driver, popup_Message);

		if (Act_Popup_remove.contains(Waiver_remove_popup)) {
			System.out.println(
					"Popup Matched ||  Expected : " + Waiver_remove_popup + " || Actual : " + Act_Popup_remove);
			Extent_pass(driver,
					"Popup Matched ||  Expected : " + Waiver_remove_popup + " || Actual : " + Act_Popup_remove, test,
					test1);
		} else {
			System.out.println(
					"Popup Not Matched ||  Expected : " + Waiver_remove_popup + " || Actual : " + Act_Popup_remove);
			Extent_fail(driver,
					"Popup Not Matched ||  Expected : " + Waiver_remove_popup + " || Actual : " + Act_Popup_remove,
					test, test1);
		}

		waitForElement(driver, popup_Message_Yes_Button);
		click(driver, popup_Message_Yes_Button);
waitForDisplay(driver, DW_Waiver_Table_Cell);
		if (isdisplayed(driver, DW_Waiver_Table_Cell)) {
			System.out.println(
					"Fail || Expected result is : Waiver table value should be removed || Actual result is : Waiver Table Values not removed after removing it");
			Extent_fail(driver,
					"Fail || Expected result is : Waiver table value should be removed || Actual result is : Waiver Table Values not removed after removing it",
					test, test1);
		} else {
			System.out.println(
					"Pass || Expected result is : Waiver table value should be removed || Actual result is : Waiver Table Values are removed after removing it");
			Extent_pass(driver,
					"Pass || Expected result is : Waiver table value should be removed || Actual result is : Waiver Table Values are removed after removing it",
					test, test1);
		}
		Step_End(8, "c.click the yes -containers are removed in the grid.", test, test1);

		Step_Start(9, "Select the Rows in Container Grid  ", test, test1);
		mouseOverToElement(driver, DW_Select_All_Checkbox);
		waitForDisplay(driver, DW_Select_All_Checkbox);

		ContainersList = new ArrayList<String>();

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
		Step_End(9, "Select the Rows in Container Grid  ", test, test1);

		Step_Start(10, "Select LP radio button, and etner the New LP Value, ", test, test1);
		waitForElement(driver, DW_Lumpsum_radioBtn);
		click(driver, DW_Lumpsum_radioBtn);

		waitForElement(driver, DW_Lumpsum_Input);
		Newclear(driver, DW_Lumpsum_Input);
		Actionsendkeys(driver, DW_Lumpsum_Input, Lumbsum_Value);
		click(driver, DW_Lumpsum_radioBtn);

		waitForElement(driver, DW_Waiver_Add_button);
		click(driver, DW_Waiver_Add_button);
		Step_End(10, "Select LP radio button, and etner the New LP Value, ", test, test1);

		Step_Start(11, "Verify that Newly added LP amount Days is added in below grid", test, test1);

		waitForElement(driver, DW_Waiver_Table_Cell);

		List<WebElement> waiverValueColumns = listOfElements(driver, DW_Waiver_Values_ColumnTable);
		List<String> Act_Waiver_ValuesList1 = new ArrayList<String>();
		for (WebElement columns : waiverValueColumns) {

			String ColText = columns.getText();
			Act_Waiver_ValuesList1.add(ColText);

		}

		List<WebElement> waiverAmountValueColumns = listOfElements(driver, DW_Waiver_Amount_ColumnTable);
		List<String> Act_Waiver_AmountList1 = new ArrayList<String>();
		for (WebElement columns : waiverAmountValueColumns) {

			String ColText = columns.getText();
			Act_Waiver_AmountList1.add(ColText);

		}

		for (int i = 0; i < Act_Waiver_AmountList1.size(); i++) {

			String waiverValue = Act_Waiver_AmountList1.get(i);
			double exp_Amount = getNumberValue(Lumbsum_Value);
			double Act_Amount = getNumberValue(waiverValue);
			if (exp_Amount == Act_Amount) {
				System.out.println("Waiver Amount Value Matched For the Container : " + ContainersList.get(i)
						+ "  || Expected  : " + Lumbsum_Value + " || Actual : " + waiverValue);
				Extent_pass(driver, "Waiver Amount Value Matched For the Container : " + ContainersList.get(i)
						+ "  || Expected  : " + Lumbsum_Value + " || Actual : " + waiverValue, test, test1);
			} else {
				System.out.println("Waiver Amount Value Not Matched For the Container : " + ContainersList.get(i)
						+ "  || Expected  : " + Lumbsum_Value + " || Actual : " + waiverValue);
				Extent_fail(driver, "Waiver Amount Value Not Matched For the Container : " + ContainersList.get(i)
						+ "  || Expected  : " + Lumbsum_Value + " || Actual : " + waiverValue, test, test1);
			}

		}

		for (int i = 0; i < Act_Waiver_ValuesList1.size(); i++) {

			String waiverValue = Act_Waiver_ValuesList1.get(i);
			double exp_Amount = getNumberValue(Lumbsum_Value);
			double Act_Amount = getNumberValue(waiverValue);
			if (exp_Amount == Act_Amount) {
				System.out.println("Waiver Value Matched For the Container : " + ContainersList.get(i)
						+ "  || Expected  : " + Lumbsum_Value + " || Actual : " + waiverValue);
				Extent_pass(driver, "Waiver Value Matched For the Container : " + ContainersList.get(i)
						+ "  || Expected  : " + Lumbsum_Value + " || Actual : " + waiverValue, test, test1);
			} else {
				System.out.println("Waiver Value Not Matched For the Container : " + ContainersList.get(i)
						+ "  || Expected  : " + Lumbsum_Value + " || Actual : " + waiverValue);
				Extent_fail(driver, "Waiver Value Not Matched For the Container : " + ContainersList.get(i)
						+ "  || Expected  : " + Lumbsum_Value + " || Actual : " + waiverValue, test, test1);
			}

		}

		Step_End(11, "Verify that Newly added LP amount Days is added in below grid", test, test1);

		Step_Start(12, "Click on save Button.", test, test1);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(12, "Click on save Button.", test, test1);

		Step_Start(13, "Verify System shown the Validation \"Detention Waiver saved in Pending mode\"", test, test1);

		waitForPopup(driver, Popup_Message, Detention_Waiver_Saved_Popup);

		Act_Popup = getText(driver, Popup_Message);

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

		Step_End(13, "Verify System shown the Validation \"Detention Waiver saved in Pending mode\"", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}

}
