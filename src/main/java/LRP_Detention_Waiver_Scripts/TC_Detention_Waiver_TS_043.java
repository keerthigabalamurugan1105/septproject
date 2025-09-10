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



public class TC_Detention_Waiver_TS_043 extends Keywords {

	public void Detention_Waiver_TS_043(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException {

		String testcase_Name = "TC_Detention_Waiver_TS_043";
		
		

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
		String WaiverPercentage = Excel_data.get("WaiverPercentage");
		String Remark = Excel_data.get("Remark");
		String Submitted_Popup = Excel_data.get("Submitted_Popup");
		String WaiverPercentage2 = Excel_data.get("WaiverPercentage2");
		String Counter_Popup = Excel_data.get("Counter_Popup");
		String LineContainerNumbers = Excel_data.get("LineContainerNumbers");
		String Waiver_Reason_Header = Excel_data.get("Waiver_Reason_Header");
		String Search_Condition = Excel_data.get("Search_Condition");
		String Reason = Excel_data.get("Reason");
		String ExpectedStatus = Excel_data.get("ExpectedStatus");
		String GridColumns = Excel_data.get("GridColumns");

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

		Step_Start(5, "Select the container details, and input the % 10% days", test, test1);

		waitForElement(driver, DW_BLNo_Input);

		scrollUsingElement(driver, DW_ContainersGrid);

		reArrangeAG_GridColumnsWithoutCheckbox(driver, GridColumns);

		List<String> Allcontainers = new ArrayList<String>();
		List<String> TariffAmount = new ArrayList<String>();

		if (Select_Containers.equals("Select All")) {

			waitForDisplay(driver, DW_ContainersGrid_SelectAll);
			jsClick(driver, DW_ContainersGrid_SelectAll);

			List<WebElement> element = listOfElements(driver, DW_Container_List);

			for (int i = 0; i < element.size(); i++) {

				WebElement element1 = element.get(i);

				moveToElement(driver, element1);

				String containernum = element1.getText();

				if (!containernum.isEmpty()) {

					Allcontainers.add(containernum);
				}

			}

			for (String containerNum : Allcontainers) {

				String Tariff_element = String.format(DW_Tariffamount, containerNum);

				String Amount = getText(driver, Tariff_element);

				TariffAmount.add(Amount);

			}

		} else if (Select_Containers.equals("Selected Containers")) {

			List<String> givencontainers = splitAndExpand(ContainerNumbers);

			for (String containerNum : givencontainers) {

				String Tariff_element = String.format(DW_Tariffamount, containerNum);

				String Amount = getText(driver, Tariff_element);

				TariffAmount.add(Amount);

				Allcontainers.add(containerNum);

				String container_element = String.format(DW_Container_Select, containerNum);

				mouseOverToElement(driver, container_element);

				jsClick(driver, container_element);

			}

		}

		waitForElement(driver, DW_percentage);
		click(driver, DW_percentage);

		waitForElement(driver, DW_percentage_Input);
		click(driver, DW_percentage_Input);
		Newclear(driver, DW_percentage_Input);
		Actionsendkeys(driver, DW_percentage_Input, WaiverPercentage);

		waitForElement(driver, DW_Add_button);
		click(driver, DW_Add_button);

		List<WebElement> WaiverValues = listOfElements(driver, DW_WaiverValue_GridList);

		for (WebElement ele : WaiverValues) {

			String Waivervalue = ele.getText();

			if (Waivervalue.equals(WaiverPercentage)) {

				System.out.println("Selected Containers are added with given waiver value || Expected value : "
						+ WaiverPercentage + " || Acutal value : " + Waivervalue);
				Extent_pass(driver, "Selected Containers are added with given waiver value || Expected value : "
						+ WaiverPercentage + " || Acutal value : " + Waivervalue, test, test1);

			} else {

				System.out.println("Selected Containers are added with diffetent waiver value || Expected value : "
						+ WaiverPercentage + " || Acutal value : " + Waivervalue);
				Extent_fail(driver, "Selected Containers are added with diffetent waiver value || Expected value : "
						+ WaiverPercentage + " || Acutal value : " + Waivervalue, test, test1);
			}

		}

		int i = 0;

		for (String Containerno : Allcontainers) {

			String WaiverAmountField = String.format(DW_Tariffamount_Grid, Containerno);

			String Waiver_Amount = getText(driver, WaiverAmountField);

			double ActualAmount = Double.valueOf(Waiver_Amount);

			String percent = TariffAmount.get(i);

			double convertedamount = getWaiverPercentAmount(percent, WaiverPercentage);

			if (ActualAmount == convertedamount) {

				System.out.println("Selected Containers are added with Correct waiver Amount || Expected Amount : "
						+ convertedamount + " || Acutal Amount : " + ActualAmount);
				Extent_pass(driver, "Selected Containers are added with Correct waiver Amount || Expected Amount : "
						+ convertedamount + " || Acutal Amount : " + ActualAmount, test, test1);

			} else {

				System.out.println("Selected Containers are added with diffetent waiver Amount || Expected Amount : "
						+ convertedamount + " || Acutal Amount : " + ActualAmount);
				Extent_fail(driver, "Selected Containers are added with diffetent waiver Amount || Expected Amount : "
						+ convertedamount + " || Acutal Amount : " + ActualAmount, test, test1);
			}

			i++;

		}

		scrollTop(driver);

		Step_End(5, "Select the container details, and input the % 10% days", test, test1);

		Step_Start(6, "Enter the Remarks", test, test1);

		waitForElement(driver, DW_Remarks);
		click(driver, DW_Remarks);

		sendKeys(driver, DW_Remarks, Remark);

		if (isdisplayed(driver, DW_ReasonSearch)) {

			waitForElement(driver, DW_ReasonSearch);
			click(driver, DW_ReasonSearch);

			twoColumnSearchWindow(driver, Waiver_Reason_Header, Search_Condition, Reason);

		}

		Step_End(6, "Enter the Remarks", test, test1);

		Step_Start(7, "Click the Submit button", test, test1);

		waitForElement(driver, DW_Submitted);
		click(driver, DW_Submitted);

		Step_End(7, "Click the Submit button", test, test1);

		Step_Start(8, "Click on save button", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(8, "Click on save button", test, test1);

		Step_Start(9, "Verify the Msg Detention Waiver saved in Submitted mode", test, test1);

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

		Step_End(9, "Verify the Msg Detention Waiver saved in Submitted mode", test, test1);

		Step_Start(10, "Switch to Line Login", test, test1);

		ResetProfile(driver);

		Step_End(10, "Switch to Line Login", test, test1);

		Step_Start(11, "Open Detention Waiver module", test, test1);

		moduleNavigate(driver, Detention_Module);

		Step_End(11, "Open Detention Waiver module", test, test1);

		Step_Start(12, "Click on Search Button", test, test1);

		Step_Start(13, "Enter Waiver No/ BL NO for", test, test1);

		Step_Start(14, "load  the data", test, test1);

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

		Step_End(12, "Click on Search Button", test, test1);

		Step_End(13, "Enter Waiver No/ BL NO for", test, test1);

		Step_End(14, "load  the data", test, test1);

		Step_Start(15, "Click on Edit Button", test, test1);

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);

		Step_End(15, "Click on Edit Button", test, test1);

		Step_Start(16, "Select the Containers", test, test1);

		waitForElement(driver, DW_BLNo_Input);
		scrollUsingElement(driver, DW_ContainersGrid);

		reArrangeAG_GridColumnsWithoutCheckbox(driver, GridColumns);

		List<String> givencontainers = splitAndExpand(LineContainerNumbers);

		List<String> Line_Allcontainers = new ArrayList<String>();
		List<String> Line_TariffAmount = new ArrayList<String>();

		if (Select_Containers.equals("Select All")) {

			waitForDisplay(driver, DW_ContainersGrid_SelectAll);
			jsClick(driver, DW_ContainersGrid_SelectAll);

			List<WebElement> element = listOfElements(driver, DW_Container_List);

			for (int j = 0; j < element.size(); j++) {

				WebElement element1 = element.get(j);

				moveToElement(driver, element1);

				String containernum = element1.getText();

				if (!containernum.isEmpty()) {

					Line_Allcontainers.add(containernum);
				}

			}

			for (String containerNum : Line_Allcontainers) {

				String Tariff_element = String.format(DW_Tariffamount, containerNum);

				String Amount = getText(driver, Tariff_element);

				Line_TariffAmount.add(Amount);

			}

		} else if (Select_Containers.equals("Selected Containers")) {

			for (String containerNum : givencontainers) {

				String Tariff_element = String.format(DW_Tariffamount, containerNum);

				String Amount = getText(driver, Tariff_element);

				Line_TariffAmount.add(Amount);

				Line_Allcontainers.add(containerNum);

				String container_element = String.format(DW_Container_Select, containerNum);

				mouseOverToElement(driver, container_element);

				jsClick(driver, container_element);

			}

		}

		Step_End(16, "Select the Containers", test, test1);

		Step_Start(17, "Enter the % 5%  and Click on Add Button", test, test1);

		waitForElement(driver, DW_percentage);
		click(driver, DW_percentage);

		waitForElement(driver, DW_percentage_Input);
		click(driver, DW_percentage_Input);

		Newclear(driver, DW_percentage_Input);
		Actionsendkeys(driver, DW_percentage_Input, WaiverPercentage2);

		waitForElement(driver, DW_Add_button);
		click(driver, DW_Add_button);

		Step_End(17, "Enter the % 5%  and Click on Add Button", test, test1);

		Step_Start(18, "Verify that system allow to added the 5% and values amount with New mode", test, test1);

		waitForElement(driver, DW_Add_button);

		if (Select_Containers.equals("Select All")) {

			for (String Containume : Line_Allcontainers) {

				String xpath = String.format(DW_WaiverValue, Containume);

				String Waivervalue = getText(driver, xpath);

				if (Waivervalue.equals(WaiverPercentage2)) {

					System.out.println("Selected Containers are added with given waiver value || Expected value : "
							+ WaiverPercentage2 + " || Acutal value : " + Waivervalue);
					Extent_pass(driver, "Selected Containers are added with given waiver value || Expected value : "
							+ WaiverPercentage2 + " || Acutal value : " + Waivervalue, test, test1);

				} else {

					System.out.println("Selected Containers are added with diffetent waiver value || Expected value : "
							+ WaiverPercentage2 + " || Acutal value : " + Waivervalue);
					Extent_fail(driver, "Selected Containers are added with diffetent waiver value || Expected value : "
							+ WaiverPercentage2 + " || Acutal value : " + Waivervalue, test, test1);
				}

			}

		} else {

			for (String Containume : Line_Allcontainers) {

				String xpath = String.format(DW_WaiverValue, Containume);

				String Waivervalue = getText(driver, xpath);

				if (Waivervalue.equals(WaiverPercentage2)) {

					System.out.println("Selected Containers are added with given waiver Value || Expected value : "
							+ WaiverPercentage2 + " || Acutal value : " + Waivervalue);
					Extent_pass(driver, "Selected Containers are added with given waiver Value || Expected value : "
							+ WaiverPercentage2 + " || Acutal value : " + Waivervalue, test, test1);

				} else {

					System.out.println("Selected Containers are added with diffetent waiver Value || Expected value : "
							+ WaiverPercentage2 + " || Acutal value : " + Waivervalue);
					Extent_fail(driver, "Selected Containers are added with diffetent waiver Value || Expected value : "
							+ WaiverPercentage2 + " || Acutal value : " + Waivervalue, test, test1);
				}

			}

		}

		int k = 0;

		for (String Containerno : Line_Allcontainers) {

			String WaiverAmountField = String.format(DW_Tariffamount_Grid, Containerno);

			String Waiver_Amount = getText(driver, WaiverAmountField);

			double ActualAmount = Double.valueOf(Waiver_Amount);

			String percent = Line_TariffAmount.get(k);

			double convertedamount = getWaiverPercentAmount(percent, WaiverPercentage);

			if (ActualAmount == convertedamount) {

				System.out.println("Selected Containers are added with Correct waiver Amount || Expected Amount : "
						+ convertedamount + " || Acutal Amount : " + ActualAmount);
				Extent_pass(driver, "Selected Containers are added with Correct waiver Amount || Expected Amount : "
						+ convertedamount + " || Acutal Amount : " + ActualAmount, test, test1);

			} else {

				System.out.println("Selected Containers are added with diffetent waiver Amount || Expected Amount : "
						+ convertedamount + " || Acutal Amount : " + ActualAmount);
				Extent_fail(driver, "Selected Containers are added with diffetent waiver Amount || Expected Amount : "
						+ convertedamount + " || Acutal Amount : " + ActualAmount, test, test1);
			}

			k++;

		}

		Step_End(18, "Verify that system allow to added the 5% and values amount with New mode", test, test1);

		Step_Start(19, "Click remaks tab add remarks and Counter Button", test, test1);

		scrollTop(driver);

		waitForElement(driver, DW_Remarks);
		click(driver, DW_Remarks);

		sendKeys(driver, DW_Remarks, Remark);

		if (isdisplayed(driver, DW_ReasonSearch)) {

			waitForElement(driver, DW_ReasonSearch);
			click(driver, DW_ReasonSearch);

			twoColumnSearchWindow(driver, Waiver_Reason_Header, Search_Condition, Reason);

		}

		waitForElement(driver, DW_Counter);
		click(driver, DW_Counter);

		Step_End(19, "Click remaks tab add remarks and Counter Button", test, test1);

		Step_Start(20, "Click on save Button", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForPopup(driver, popup, Counter_Popup);
		String Counter_popup_Message = getText(driver, popup);

		if (Counter_popup_Message.equals(Counter_Popup)) {

			System.out.println("Detention Waiver submitted successfully || Expected popup : " + Counter_Popup
					+ " || Actual popup : " + Counter_popup_Message);
			Extent_pass(driver, "Detention Waiver submitted successfully || Expected popup : " + Counter_Popup
					+ " || Actual popup : " + Counter_popup_Message, test, test1);

		} else {
			System.out.println("Detention Waiver not submitted || Expected popup : " + Counter_Popup
					+ " || Actual popup : " + Counter_popup_Message);
			Extent_fail(driver, "Detention Waiver not submitted || Expected popup : " + Counter_Popup
					+ " || Actual popup : " + Counter_popup_Message, test, test1);

		}

		Step_End(20, "Click on save Button", test, test1);

		Step_Start(21, "Verify that Status is now changed into Open", test, test1);

		waitForElement(driver, DW_WaiverStatus);
		String NewStatus = getText(driver, DW_WaiverStatus);

		if (NewStatus.contains(ExpectedStatus)) {

			System.out.println(
					"Expected result : After retrive the data, detention waiver status should show || Actual result : After retrive the data, detention waiver status shows "
							+ NewStatus);
			Extent_pass(driver,
					"Expected result : After retrive the data, detention waiver status should show || Actual result : After retrive the data, detention waiver status shows "
							+ NewStatus,
					test, test1);

		} else {

			System.out.println(
					"Expected result : After retrive the data, detention waiver status should show || Actual result : After retrive the data, detention waiver status shows "
							+ NewStatus);
			Extent_fail(driver,
					"Expected result : After retrive the data, detention waiver status should show || Actual result : After retrive the data, detention waiver status shows "
							+ NewStatus,
					test, test1);

		}

		Step_End(21, "Verify that Status is now changed into Open", test, test1);

		Extent_completed(testcase_Name, test, test1);

	}
}
