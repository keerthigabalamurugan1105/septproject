package LRP_Cost_Scripts;

import java.util.List;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;

public class TC_Cost_Activity_Report_TS055 extends Keywords {

	public void Cost_Activity_Report_TS055(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws Exception {

		String tc_Name = "TC_Cost_Activity_Report_TS055";
		String Agency = Excel_data.get("Agency");
		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
		String Cost_Activity_Report_Module = Excel_data.get("Cost_Activity_Report_Module");
		
		String GivenContract_Type = Excel_data.get("GivenContract_Type");
		String GivenMode = Excel_data.get("GivenMode");
		String Condition1 = Excel_data.get("Condition1");
		String Service = Excel_data.get("Service");
		String Vessel = Excel_data.get("Vessel");
		String Port = Excel_data.get("Port");
		String Terminal = Excel_data.get("Terminal");
		String Arrival_Date = Excel_data.get("Arrival_Date");
		String Service_Filter_Header = Excel_data.get("Service_Filter_Header");
		String Vessel_Filter_Header = Excel_data.get("Vessel_Filter_Header");
		String Port_Filter_Header = Excel_data.get("Port_Filter_Header");
		String Terminal_Filter_Header = Excel_data.get("Terminal_Filter_Header");
		String ArrivalDate_Filter_Header = Excel_data.get("ArrivalDate_Filter_Header");
		String Table_Headers_column = Excel_data.get("Table_Headers_column");
		String MainActivity_Names = Excel_data.get("MainActivity_Names");
		String Contract_Number_Values = Excel_data.get("Contract_Number_Values");
		String Head_Values = Excel_data.get("Head_Values");
		String Version_Number_Values = Excel_data.get("Version_Number_Values");
		String Type_Quantity = Excel_data.get("Type_Quantity");
		String CAR_Already_Created = Excel_data.get("CAR_Already_Created");
		String CAR_Saved_Popup = Excel_data.get("CAR_Saved_Popup");
		String Table_Headers_ExpenseTable = Excel_data.get("Table_Headers_ExpenseTable");

		
		
		Extent_Start(tc_Name, test, test1);

		Step_Start(1,
				"Once login to the application and click on switch profile option and select for the required agency",
				test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, username, password);

		Step_End(1,
				"Once login to the application and click on switch profile option and select for the required agency",
				test, test1);

		Step_Start(2, "Enter the screen name as 'Cost Activity Report' in module search field", test, test1);
		verifyMainMenu(driver);
		SwitchProfile(driver, Agency);
		moduleNavigate(driver, Cost_Activity_Report_Module);
		Step_End(2, "Enter the screen name as 'Cost Activity Report' in module search field", test, test1);

		
		Step_Start(3, "Click on the Service search button and select the required service code", test, test1);
		waitForElement(driver, Contract_type);
		click(driver, Contract_type);
		formatLocatorClick(driver, DropDown_Select, GivenContract_Type);

		waitForElement(driver, Select_Mode);
		click(driver, Select_Mode);
		formatLocatorClick(driver, DropDown_Select, GivenMode);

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

		if(isdisplayed(driver, popup_Message)) {
			String popup_Act=getText(driver, popup_Message);
			if(CAR_Already_Created.equals(popup_Act)) {
				System.out.println("Expected : CAR should not Already Created for the given inputs || Actual : CAR Already created for the given inputs");
				Extent_FailNew(driver, "Expected : CAR should not Already Created for the given inputs || Actual : CAR Already created for the given inputs", test, test1);
			}else {
				System.out.println("Expected : Popup Should not Displayed when click the CAR Show button || Actual : Popup displayed When click the CAR Show button , Error : "+popup_Act );
				Extent_fail(driver, "Expected : Popup Should not Displayed when click the CAR Show button || Actual : Popup displayed When click the CAR Show button , Error : "+popup_Act , test, test1);
			}
		}

		Step_End(8, "Click on the Show button", test, test1);

		Step_Start(9, "Click on the Predictable Reporting tab", test, test1);

		waitForElement(driver, Predictable_Reporting_CAR);
		click(driver,Predictable_Reporting_CAR);
		waitForElement(driver, Predictable_Table_CAR);
		
		Step_End(9, "Click on the Predictable Reporting tab", test, test1);
		
		waitForElement(driver, Predicatble_More_Grid_CAR);
		click(driver,Predicatble_More_Grid_CAR);
		
		waitForElement(driver, Predicatble_ConditionFilter_CAR);
		click(driver,Predicatble_ConditionFilter_CAR);
	
		reArrangeAG_GridColumns(driver, Table_Headers_column);

		
		Step_Start(10, "Select the required data in the grid by using the check box selection", test, test1);

		List<String> Table_Activities_Values=splitAndExpand(MainActivity_Names);
		List<String> Un_Predictable_Activities=splitAndExpand(MainActivity_Names);
		
		List<String> Activity_Head_Values=splitAndExpand(Head_Values);
		List<String> Contract_Numbers=splitAndExpand(Contract_Number_Values);
		List<String> Version_Numbers=splitAndExpand(Version_Number_Values);
		List<String> Quantity_Lists=splitAndExpand(Type_Quantity);
		
		for(int i=0;i<Table_Activities_Values.size();i++) {
			String Activity=Table_Activities_Values.get(i);
			String Head =Activity_Head_Values.get(i);
			String Contract_Num =Contract_Numbers.get(i);
			String Version_Num =Version_Numbers.get(i);
			String Quantity =Quantity_Lists.get(i);

			waitForElement(driver, Activity_Name_CAR);
			Newclear(driver, Activity_Name_CAR);
			sendKeys(driver, Activity_Name_CAR, Activity);
			
			if(!Head.trim().equals("")) {
				waitForElement(driver, Head_Filter_input_CAR);
				Newclear(driver, Head_Filter_input_CAR);
				sendKeys(driver, Head_Filter_input_CAR, Head);
			}
			
			if(!Contract_Num.trim().equals("")) {
				waitForElement(driver, ContractNo_Filter_Input_CAR);
				Newclear(driver, ContractNo_Filter_Input_CAR);
				sendKeys(driver, ContractNo_Filter_Input_CAR, Contract_Num);
			}
			
			if(!Version_Num.trim().equals("")) {
				waitForElement(driver, VersionNo_Filter_Input_CAR);
				Newclear(driver, VersionNo_Filter_Input_CAR);
				sendKeys(driver, VersionNo_Filter_Input_CAR, Version_Num);
			}
			
			String ActivityColumn_Predictable=String.format(Predictable_Activity_Column_CAR, Activity);
			if(isdisplayed(driver, ActivityColumn_Predictable)) {

				Un_Predictable_Activities.remove(Activity);
				formatLocatorClick(driver, Quantity_Column_Predicatble, Activity);
				formatLocatorDoubleClick(driver, Quantity_Column_Predicatble, Activity);
				formatLocatorSendKeys(driver, Quantity_Input_Predictable, Activity, Quantity);
				
				waitForElement(driver, ActivityColumn_Predictable);
				click(driver,ActivityColumn_Predictable);
				
				waitForElement(driver, UnPredictable_ChargeRate);
				String chargeRateValueAct=getText(driver, UnPredictable_ChargeRate);
				double chrageRate=getNumberValue(chargeRateValueAct);
				
				waitForElement(driver, Total_Cost_Column_Pred_CAR);
				String totalCostValue=getText(driver, Total_Cost_Column_Pred_CAR);
				double totalcost_Act=getNumberValue(totalCostValue);
				double inputQuantity=getNumberValue(Quantity);
				
				double totalcost_Exp=(inputQuantity*chrageRate);
				Step_Start(13, "After the selection enter the required quantity value for the selected records in the unpredictable reporting tab and ensure that the total cost is shown based on the multiplication of quantity given and its charge rate.", test, test1);
				if(totalcost_Exp==totalcost_Act) {
					System.out.println("Total Cost Matched for "+Activity+" || Expected : "+totalcost_Exp+" || Actual value : "+totalcost_Act);
					Extent_pass(driver, "Total Cost Matched for "+Activity+" || Expected : "+totalcost_Exp+" || Actual value : "+totalcost_Act, test, test1);
				}else {
					System.out.println("Total Cost Not Matched for "+Activity+" || Expected : "+totalcost_Exp+" || Actual value : "+totalcost_Act);
					Extent_fail(driver, "Total Cost Not Matched for "+Activity+" || Expected : "+totalcost_Exp+" || Actual value : "+totalcost_Act, test, test1);
				}
				Step_End(13, "After the selection enter the required quantity value for the selected records in the unpredictable reporting tab and ensure that the total cost is shown based on the multiplication of quantity given and its charge rate.", test, test1);

			}
		}
		Step_End(10, "Select the required data in the grid by using the check box selection", test, test1);

		Step_Start(11, "Click on the Unpredictable Reporting tab. ", test, test1);
		waitForElement(driver, UnPredictable_Tab_CAR);
		click(driver,UnPredictable_Tab_CAR);
		waitForElement(driver, UnPredictable_Table_CAR);
		
		waitForElement(driver, More_Grid_UnPredictable_CAR);
		click(driver,More_Grid_UnPredictable_CAR);
		
		waitForElement(driver, Condition_UnPredictable_CAR);
		click(driver,Condition_UnPredictable_CAR);
		Step_End(11, "Click on the Unpredictable Reporting tab. ", test, test1);

		Step_Start(12, "Select the required data in the grid by using the check box selection.", test, test1);
		reArrangeAG_GridColumns(driver, Table_Headers_column);
		
		for(int i=0;i<Table_Activities_Values.size();i++) {
			
			String Activity=Table_Activities_Values.get(i);//
			if(!Un_Predictable_Activities.contains(Activity)) {
				continue;
			}
			String Head =Activity_Head_Values.get(i);
			String Contract_Num =Contract_Numbers.get(i);
			String Version_Num =Version_Numbers.get(i);
			String Quantity =Quantity_Lists.get(i);

			waitForElement(driver, Activity_Name_CAR);
			Newclear(driver, Activity_Name_CAR);
			sendKeys(driver, Activity_Name_CAR, Activity);
			
			if(!Head.trim().equals("")) {
				waitForElement(driver, Head_Filter_input_CAR);
				Newclear(driver, Head_Filter_input_CAR);
				sendKeys(driver, Head_Filter_input_CAR, Head);
			}
			
			if(!Contract_Num.trim().equals("")) {
				waitForElement(driver, ContractNo_Filter_Input_CAR);
				Newclear(driver, ContractNo_Filter_Input_CAR);
				sendKeys(driver, ContractNo_Filter_Input_CAR, Contract_Num);
			}
			
			if(!Version_Num.trim().equals("")) {
				waitForElement(driver, VersionNo_Filter_Input_CAR);
				Newclear(driver, VersionNo_Filter_Input_CAR);
				sendKeys(driver, VersionNo_Filter_Input_CAR, Version_Num);
			}
			
			String ActivityColumn_Predictable=String.format(Predictable_Activity_Column_CAR, Activity);
			waitForElement(driver, ActivityColumn_Predictable);
			String SelectColumn_UnPredictable=String.format(Select_Table_Row_CAR, Activity);
			
			waitForElement(driver, UnPredictable_Quantity);
			doubleClick(driver,UnPredictable_Quantity);
			waitForElement(driver, quantity_Input_CAR);
			Newclear(driver, quantity_Input_CAR);
			sendKeys(driver, quantity_Input_CAR, Quantity);
			
			waitForElement(driver, UnPredict_Activity_GridCell_CAR);
			click(driver,UnPredict_Activity_GridCell_CAR);
		
			waitForElement(driver, UnPredictable_ChargeRate);
			String UP_Chargerate = getText(driver, UnPredictable_ChargeRate).replace(",", "");
			double chrageRate=getNumberValue(UP_Chargerate);
			
			waitForDisplay(driver, SelectColumn_UnPredictable);
			jsClick(driver, SelectColumn_UnPredictable);
			
			waitForElement(driver, Total_Cost_Column_Pred_CAR);
			String UP_TotalCost = getText(driver, Total_Cost_Column_Pred_CAR).replace(",", "");
			double totalcost_Act=getNumberValue(UP_TotalCost);
			double inputQuantity=getNumberValue(Quantity);
			double totalcost_Exp=(inputQuantity*chrageRate);
			
			Step_Start(13, "After the selection enter the required quantity value for the selected records in the unpredictable reporting tab and ensure that the total cost is shown based on the multiplication of quantity given and its charge rate.", test, test1);

			if(totalcost_Exp==totalcost_Act) {
				System.out.println("Total Cost Matched for "+Activity+" || Expected : "+totalcost_Exp+" || Actual value : "+totalcost_Act);
				Extent_pass(driver, "Total Cost Matched for "+Activity+" || Expected : "+totalcost_Exp+" || Actual value : "+totalcost_Act, test, test1);
			}else {
				System.out.println("Total Cost Not Matched for "+Activity+" || Expected : "+totalcost_Exp+" || Actual value : "+totalcost_Act);
				Extent_fail(driver, "Total Cost Not Matched for "+Activity+" || Expected : "+totalcost_Exp+" || Actual value : "+totalcost_Act, test, test1);
			}
			Step_End(13, "After the selection enter the required quantity value for the selected records in the unpredictable reporting tab and ensure that the total cost is shown based on the multiplication of quantity given and its charge rate.", test, test1);
		}
		Step_End(12, "Select the required data in the grid by using the check box selection.", test, test1);

		Step_Start(14, "Click on the tool bar save button", test, test1);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		Step_End(14, "Click on the tool bar save button", test, test1);

		Step_Start(15, "Check whether the system shows the information message as \"Container Activity Report Saved\". Click on the ok option", test, test1);

		waitForPopup(driver, popup_Message, CAR_Saved_Popup);
		String Act_Popup = getText(driver, popup_Message);

		if (Act_Popup.equals(CAR_Saved_Popup)) {
			System.out.println("Popup  Matched || Expected : " + CAR_Saved_Popup + " || Actual : "+ Act_Popup);
			Extent_pass(driver,	"Popup  Matched || Expected : " + CAR_Saved_Popup + " || Actual : "+ Act_Popup,test, test1);
		} else {
			System.out.println("Popup Not Matched || Expected : " + CAR_Saved_Popup + " || Actual : "+ Act_Popup);
			Extent_fail(driver,	"Popup Not Matched || Expected : " + CAR_Saved_Popup + " || Actual : "+ Act_Popup,test, test1);
		}

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);
		Step_End(15, "Check whether the system shows the information message as \"Container Activity Report Saved\". Click on the ok option", test, test1);

		Step_Start(16, "Click on the expense report option. ", test, test1);

		waitForElement(driver, Expense_report);
		click(driver, Expense_report);
		
		waitForElement(driver, Open_Expensive_CAR);
		click(driver,Open_Expensive_CAR);
		Step_End(16, "Click on the expense report option. ", test, test1);

		Step_Start(17, "Ensure that the same quantities with the same cost is shown for the activities based on the quantity and cost for the activities from the grid.", test, test1);

		waitForElement(driver, Expensive_More_Option_CAR);
		click(driver,Expensive_More_Option_CAR);
		
		waitForElement(driver, Filter_Option_Expensive_CAR);
		click(driver,Filter_Option_Expensive_CAR);
		
		waitForElement(driver, Expensive_Column_Filt_CAR);
		click(driver, Expensive_Column_Filt_CAR);
		waitForElement(driver, Expensive_Filter_input_CAR);
		jsClick(driver, SelectAll_Checkbox_Expensive_CAR);
		if(isdisplayed(driver, Open_Expense_Table_Rows)) {
			jsClick(driver, SelectAll_Checkbox_Expensive_CAR);
		}
		
		List<String> ExpensiveTable_Headers=splitAndExpand(Table_Headers_ExpenseTable);
		for(String FilterHeader : ExpensiveTable_Headers) {
			waitForElement(driver, Expensive_Filter_input_CAR);
			clear(driver, Expensive_Filter_input_CAR);
			waitForElement(driver, Expensive_Filter_input_CAR);
			sendKeys(driver, Expensive_Filter_input_CAR,FilterHeader);
		
			String checkbox=String.format(Select_Column_Expensive_CAR,FilterHeader);
			waitForDisplay(driver, checkbox);
			jsClick(driver, checkbox);
		}
		
		jsClick(driver, Expensive_Column_Filt_CAR);
		waitForElement(driver, Expensive_Table_CAR);
		
		boolean expense=true;
		for(int k=0;k<Table_Activities_Values.size();k++) {
			String Actvity=Table_Activities_Values.get(k);
			String Head=Activity_Head_Values.get(k);
			waitForElement(driver, ActivityName_Filter);
			Newclear(driver, ActivityName_Filter);
			sendKeys(driver, ActivityName_Filter, Actvity);
			
			waitForElement(driver, Head_Filter);
			Newclear(driver, Head_Filter);
			sendKeys(driver, Head_Filter, Head);
			
			if(!isdisplayed(driver, Open_Expense_Table_Rows)) {
				System.out.println("Expected : Quantity changed activity ("+Actvity+") details should display in expense || Actual : Quantity Changed Activity ("+Actvity+")  values not updated in the expense table" );
				Extent_fail(driver, "Expected : Quantity changed activity ("+Actvity+") details should display in expense || Actual : Quantity Changed Activity ("+Actvity+")  values not updated in the expense table" , test, test1);
			}
		}
		
		if(expense) {
			System.out.println("Expected : Quantity changed activity details should display in expense || Actual : Quantity Changed Activity values updated in the expense table" );
			Extent_pass(driver, "Expected : Quantity changed activity details should display in expense || Actual : Quantity Changed Activity values updated in the expense table" , test, test1);
		}
		Step_End(17, "Ensure that the same quantities with the same cost is shown for the activities based on the quantity and cost for the activities from the grid.", test, test1);

		Extent_completed(tc_Name, test, test1);

	}

}
