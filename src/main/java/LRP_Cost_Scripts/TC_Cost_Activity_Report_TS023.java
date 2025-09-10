package LRP_Cost_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;

public class TC_Cost_Activity_Report_TS023 extends Keywords {

	public void Cost_Activity_Report_TS023(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws Exception {

		String tc_Name = "TC_Cost_Activity_Report_TS023";
		
		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
		String Cost_Activity_Report_Module = Excel_data.get("Cost_Activity_Report_Module");
		String GivenContract_Type = Excel_data.get("GivenContract_Type");
		String Service = Excel_data.get("Service");
		String Vessel = Excel_data.get("Vessel");
		String Port = Excel_data.get("Port");
		String Terminal = Excel_data.get("Terminal");
		String Arrival_Date = Excel_data.get("Arrival_Date");
		String Condition1 = Excel_data.get("Condition1");
		String GivenMode = Excel_data.get("GivenMode");
		String FilterColumn = Excel_data.get("FilterColumn");
		String ActivityName = Excel_data.get("GivenActivity");
		String Updated_Popup = Excel_data.get("Updated_Popup");
		String Save_Popup = Excel_data.get("Save_Popup");
		String Simulator_Value = Excel_data.get("Simulator_Value");
		String Agency = Excel_data.get("Agency");
		String Service_Filter_Header = Excel_data.get("Service_Filter_Header");
		String Vessel_Filter_Header = Excel_data.get("Vessel_Filter_Header");
		String Port_Filter_Header = Excel_data.get("Port_Filter_Header");
		String Terminal_Filter_Header = Excel_data.get("Terminal_Filter_Header");
		String ArrivalDate_Filter_Header = Excel_data.get("ArrivalDate_Filter_Header");

		String Contract_option = String.format(Select_ContractType, GivenContract_Type);
		String Mode_option = String.format(Select_ModeOption, GivenMode);
		String FindRow = String.format(Given_Row, ActivityName);

		Extent_Start(tc_Name, test, test1);

		navigateUrl(driver, url);

		Step_Start(1,
				"Once login to the application and click on switch profile option and select for the required agency",
				test, test1);

		LRP_Login(driver, username, password);
		
		if (!Agency.equals("")) {

			SwitchProfile(driver, Agency);

		}

		verifyMainMenu(driver);

		Step_End(1,
				"Once login to the application and click on switch profile option and select for the required agency",
				test, test1);
		Step_Start(2, "Enter the screen name as Cost Activity Report in module search field", test, test1);

		moduleNavigate(driver, Cost_Activity_Report_Module);

		Step_End(2, "Enter the screen name as Cost Activity Report in module search field", test, test1);

		Step_Start(3, "Click on the Service search button and select the required service code", test, test1);

		waitForElement(driver, Contract_type);
		click(driver, Contract_type);

		waitForElement(driver, Contract_option);
		click(driver, Contract_option);

		waitForElement(driver, Select_Mode);
		click(driver, Select_Mode);

		waitForElement(driver, Mode_option);
		click(driver, Mode_option);

		waitForElement(driver, Service_Search);
		click(driver, Service_Search);

		twoColumnSearchWindow(driver, Service_Filter_Header, Condition1, Service);

		Step_End(3, "Click on the Service search button and select the required service code", test, test1);

		Step_Start(4, "Click on the Vessel search button and select the required vessel code", test, test1);

		waitForElement(driver, Vessel_Search);
		click(driver, Vessel_Search);

		twoColumnSearchWindow(driver, Vessel_Filter_Header, Condition1, Vessel);

		Step_End(4, "Click on the Vessel search button and select the required vessel code", test, test1);

		Step_Start(5, "Click on the Port search button and select the required port code", test, test1);

		waitForElement(driver, port_Search);
		click(driver, port_Search);

		twoColumnSearchWindow(driver, Port_Filter_Header, Condition1, Port);

		Step_End(5, "Click on the Port search button and select the required port code", test, test1);

		Step_Start(6, "Click on the Terminal search button and select the required terminal code", test, test1);

		waitForElement(driver, CAR_Terminal_Search);
		click(driver, CAR_Terminal_Search);

		twoColumnSearchWindow(driver, Terminal_Filter_Header, Condition1, Terminal);

		Step_End(6, "Click on the Terminal search button and select the required terminal code", test, test1);

		Step_Start(7, "Click on the Arrival date search button and select the required date", test, test1);

		waitForElement(driver, ArrivalDate_Search);
		click(driver, ArrivalDate_Search);

		twoColumnSearchWindow(driver, ArrivalDate_Filter_Header, Condition1, Arrival_Date);

		Step_End(7, "Click on the Arrival date search button and select the required date", test, test1);

		Step_Start(8, "Click on the Show button", test, test1);

		waitForElement(driver, Show_Button_CAR);
		click(driver, Show_Button_CAR);

		if (isdisplayed(driver, popup_Message_Yes_Button)) {

			click(driver, popup_Message_Yes_Button);
		}

		Step_End(8, "Click on the Show button", test, test1);

		Step_Start(9, "Click on the Predictable Reporting tab", test, test1);

		waitForElement(driver, UnPredictable_Tab_CAR);
		click(driver, UnPredictable_Tab_CAR);

		Step_End(9, "Click on the Predictable Reporting tab", test, test1);

		Step_Start(10, "Select the required data in the grid by using the check box selection", test, test1);

		waitForElement(driver, ColumnFilter);
		click(driver, ColumnFilter);

		waitForDisplay(driver, DeselectAll);
		jsClick(driver, DeselectAll);

		jsClick(driver, DeselectAll);

		List<String> filtercolumns = splitAndExpand(FilterColumn);

		for (String columnname : filtercolumns) {

			waitForElement(driver, Filter_Input);
			clear(driver, Filter_Input);
			sendKeys(driver, Filter_Input, columnname);

			waitForElement(driver, Filter_Input);
			jsClick(driver, DeselectAll);
		}

		waitForElement(driver, FindRow);
		String rowid = getAttribute(driver, FindRow, "row-id");

		String Checkbox = String.format(Select_Checkbox_CAR, rowid);

		String Formual_value = String.format(Formula_field, rowid);

		waitForElement(driver, Formual_value);

		String Formual_Text = getText(driver, Formual_value);

		Step_Start(11,
				"After the selection enter the required quantity value for the selected records in the unpredictable reporting tab and check whether the activity has any variables in formula colomn",
				test, test1);

		Step_Start(13,
				".Incase,if the selected activity contains any formula along with the To be reported(Formula) checkbox selection false means,we have to input the required variable values in the value field and click the simulator option. An information message will be displayed as \"The result for Sample Values along with simulator value\" and click ok option",
				test, test1);

		if (!Formual_Text.isEmpty()) {

			if(IsElementEnabled(driver, Edit_Button_toolBar)) {
				waitForElement(driver, Edit_Button_toolBar);
				click(driver, Edit_Button_toolBar);
			}
			
			waitForElement(driver, ColumnFilter);
			click(driver, ColumnFilter);

			waitForDisplay(driver, DeselectAll);
			jsClick(driver, DeselectAll);

			jsClick(driver, DeselectAll);

			for (String columnname : filtercolumns) {

				waitForElement(driver, Filter_Input);
				clear(driver, Filter_Input);
				sendKeys(driver, Filter_Input, columnname);

				waitForElement(driver, Filter_Input);
				jsClick(driver, DeselectAll);
			}

			scrollBottom(driver);

			waitForElement(driver, Checkbox);
			click(driver, Checkbox);

			Step_End(10, "Select the required data in the grid by using the check box selection", test, test1);

			Step_End(11,
					"After the selection enter the required quantity value for the selected records in the unpredictable reporting tab and check whether the activity has any variables in formula colomn",
					test, test1);

			Step_End(13,
					".Incase,if the selected activity contains any formula along with the To be reported(Formula) checkbox selection false means,we have to input the required variable values in the value field and click the simulator option. An information message will be displayed as \"The result for Sample Values along with simulator value\" and click ok option",
					test, test1);

			String formulavalue = evaluateExpression(Formual_Text, Simulator_Value);

			String expectedvalue = String.format("%.2f", Double.parseDouble(formulavalue));

			waitForElement(driver, Variable_Input);
			jsClick(driver, Variable_Input);

			Newclear_Type(driver);
			typeText(Simulator_Value);

			click(driver, Formual_value);

			waitForElement(driver, Simulator);
			click(driver, Simulator);

			Step_Start(14, "Ensure that Total cost and charge rate gets updated for that activity", test, test1);

			waitForPopup(driver, popup_Message, expectedvalue);
			String SimulatorPopupmessage = getText(driver, popup_Message);

			if (SimulatorPopupmessage.contains(expectedvalue)) {

				System.out.println("Simulator option is working fine for the formula || Expected value : "+expectedvalue+" Actual value was : "+ SimulatorPopupmessage);
				Extent_pass(driver, "Simulator option is working fine for the formula || Expected value : "+expectedvalue+" Actual value was : "+ SimulatorPopupmessage, test, test1);

			} else {

				System.out.println("Simulator option is not working fine for the formula || Expected value : "+expectedvalue+" Actual value was : "+ SimulatorPopupmessage);
				Extent_fail(driver, "Simulator option is not working fine for the formula || Expected value : "+expectedvalue+" Actual value was : "+ SimulatorPopupmessage, test, test1);

			}

			Step_End(14, "Ensure that Total cost and charge rate gets updated for that activity", test, test1);

			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);

			scrollTop(driver);

			Step_Start(15,
					".Click on the tool bar save button and check whether the system shows the information message as Container Activity Report Saved Click on the ok option",
					test, test1);

			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			waitForPopup(driver, popup_Message, Updated_Popup);
			String SavePopupmessage = getText(driver, popup_Message);

			if (SavePopupmessage.equals(Updated_Popup)) {

				System.out.println(
						"Activity report is saved || Expected : " + Updated_Popup + " || Actual : " + SavePopupmessage);
				Extent_pass(driver,
						"Activity report is saved || Expected : " + Updated_Popup + " || Actual : " + SavePopupmessage,
						test, test1);
			} else {

				System.out.println("Activity report is not saved || Expected : " + Updated_Popup + " || Actual : "
						+ SavePopupmessage);
				Extent_fail(driver, "Activity report is not saved || Expected : " + Updated_Popup + " || Actual : "
						+ SavePopupmessage, test, test1);
			}

			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);

		} else {

			scrollTop(driver);

			Step_Start(12, "Click on the tool bar save button,if the selected activity does not contains any formula",
					test, test1);

			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			waitForPopup(driver, popup_Message, Save_Popup);
			String SavePopupmessage = getText(driver, popup_Message);

			if (SavePopupmessage.equals(Save_Popup)) {

				System.out.println(
						"Activity report is saved || Expected : " + Save_Popup + " || Actual : " + SavePopupmessage);
				Extent_pass(driver,
						"Activity report is saved || Expected : " + Save_Popup + " || Actual : " + SavePopupmessage,
						test, test1);
			} else {

				System.out.println("Activity report is not saved || Expected : " + Save_Popup + " || Actual : "
						+ SavePopupmessage);
				Extent_fail(driver,
						"Activity report is not saved || Expected : " + Save_Popup + " || Actual : " + SavePopupmessage,
						test, test1);
			}

			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);

			Step_End(12, "Click on the tool bar save button,if the selected activity does not contains any formula",
					test, test1);

		}

		Extent_completed(tc_Name, test, test1);

	}

}
