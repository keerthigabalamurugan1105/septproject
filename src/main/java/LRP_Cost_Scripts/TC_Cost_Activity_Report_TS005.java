package LRP_Cost_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Cost_Activity_Report_TS005 extends Keywords{

	public void  Cost_Activity_Report_TS005(WebDriver driver, ExtentTest test, ExtentTest test1,String selected_dataset,Map<String, String> Excel_data,String url) throws Exception{
		
		String tc_Name = "TC_Cost_Activity_Report_TS005";
		
		
		
		

		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String Cost_Activity_Report_Module = Excel_data.get("Cost_Activity_Report_Module");
		
		String CAR_Retrieve_Type1 = Excel_data.get("CAR_Retrieve_Type1");
		String CAR_Retrieve_Condition1 = Excel_data.get("CAR_Retrieve_Condition1");
		String CAR_Number_Retrieve_Value1 = Excel_data.get("CAR_Number_Retrieve_Value1");

		String CAR_Retrieve_Type2 = Excel_data.get("CAR_Retrieve_Type2");
		String CAR_Number_Retrieve_Value2 = Excel_data.get("CAR_Number_Retrieve_Value2");
		String CAR_Retrieve_Type3 = Excel_data.get("CAR_Retrieve_Type3");
		String CAR_Number_Retrieve_Value3 = Excel_data.get("CAR_Number_Retrieve_Value3");
		
		String Activity_updated_Popup = Excel_data.get("Activity_updated_Popup");
		
		Extent_Start(tc_Name, test, test1);
		navigateUrl(driver, url);
		LRP_Login(driver, username, password);

		verifyMainMenu(driver);
		
		Step_Start(1, "Once login to the application and click on switch profile option and select the required agency.", test, test1);
		SwitchProfile(driver, AgencyUser);
		Step_End(1, "Once login to the application and click on switch profile option and select the required agency.", test, test1);
		
		Step_Start(2, "Enter the screen name as \"Cost Activity Report\" in module search field.", test, test1);
		moduleNavigate(driver, Cost_Activity_Report_Module);
		Step_End(2, "Enter the screen name as \"Cost Activity Report\" in module search field.", test, test1);
		
		Step_Start(3, "Retrive the CAR number using global search", test, test1);
		waitForElement(driver, SearchButton_Toolbar);
		click(driver,SearchButton_Toolbar);
		
		waitForElement(driver, type_Select1);
		
		globalValueSearchWindow(driver,CAR_Retrieve_Condition1,CAR_Retrieve_Type1,CAR_Number_Retrieve_Value1,CAR_Retrieve_Type2,CAR_Number_Retrieve_Value2,CAR_Retrieve_Type3,CAR_Number_Retrieve_Value3);
		
		waitForElement(driver, CAR_Number_Input_CAR);
		Step_End(3, "Retrive the CAR number using global search", test, test1);
		
		Step_Start(4, "Click on the tool bar \"Edit\" button", test, test1);
		waitForElement(driver, Edit_Button_toolBar);
		click(driver,Edit_Button_toolBar);
		Step_End(4, "Click on the tool bar \"Edit\" button", test, test1);
		
		Step_Start(5, "Click on the Predictable reporting tab", test, test1);
		waitForElement(driver, Predictable_Reporting_CAR);
		click(driver,Predictable_Reporting_CAR);
		waitForElement(driver, Predictable_Table_CAR);
		Step_End(5, "Click on the Predictable reporting tab", test, test1);
		
		if(isdisplayed(driver, Non_ReportedActivity_name_CAR)) {
			Step_Start(6, "Select any of the not reported activity in it(without pink color indication).Reported activities are highlighted with pink color", test, test1);
			waitForElement(driver, Non_ReportedActivity_name_CAR);
			String non_ReportActivity=getText(driver, Non_ReportedActivity_name_CAR);
			
			String selectColumn=String.format(Predictable_Activity_Column_CAR, non_ReportActivity);
			waitForElement(driver, selectColumn);
			click(driver,selectColumn);
			Step_End(6, "Select any of the not reported activity in it(without pink color indication).Reported activities are highlighted with pink color", test, test1);
			
			Step_Start(7, "Click on the tool bar save button", test, test1);
			waitForElement(driver, SaveButton_ToolBar);
			click(driver,SaveButton_ToolBar);
			Step_End(7, "Click on the tool bar save button", test, test1);
			
			Step_Start(8, "Check whether the system populates the information message as \"Container Activity Report Updated\"", test, test1);
			waitForPopup(driver, popup_Message, Activity_updated_Popup);
			String Popup_Text_Act=getText(driver, popup_Message);
			
			if(Popup_Text_Act.equals(Activity_updated_Popup)) {
				System.out.println("Popup Matched  ||   Expected Popup : "+Activity_updated_Popup+"   ||   Actual Popup  : "+Popup_Text_Act);
				Extent_pass(driver, "Popup Matched  ||   Expected Popup : "+Activity_updated_Popup+"   ||   Actual  Popup : "+Popup_Text_Act, test, test1);
			}else {
				System.out.println("Popup Not Matched  ||   Expected Popup : "+Activity_updated_Popup+"   ||   Actual  Popup : "+Popup_Text_Act);
				Extent_fail(driver, "Popup Not Matched  ||   Expected Popup : "+Activity_updated_Popup+"   ||   Actual Popup  : "+Popup_Text_Act, test, test1);
			}
			
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver,popup_Message_Ok_Button);
			Step_End(8, "Check whether the system populates the information message as \"Container Activity Report Updated\"", test, test1);

			Step_Start(9, "Check whether the selected activity is reported or not,if it reported means it should show along with pink color indication", test, test1);
			waitForElement(driver, Predictable_Reporting_CAR);
			click(driver,Predictable_Reporting_CAR);
			waitForElement(driver, Predictable_Table_CAR);
			
			String UpdatedColumn=String.format(Updated_Activity_Row_CAR, non_ReportActivity);
			waitForElement(driver, UpdatedColumn);
			String updatedColumn_value=getAttribute(driver, UpdatedColumn, "class");
			if(updatedColumn_value.contains("pink")) {
				System.out.println("Expected : Updated Acivity Column Should be Highlight in pink color || Actual : Updated Acivity Column Highlighted in pink color");
				Extent_pass(driver, "Expected : Updated Acivity Column Should be Highlight in pink color || Actual : Updated Acivity Column Highlighted in pink color", test, test1);
			}else {
				System.out.println("Expected : Updated Acivity Column Should be Highlight in pink color || Actual : Updated Acivity Column not Highlighted in pink color");
				Extent_fail(driver, "Expected : Updated Acivity Column Should be Highlight in pink color || Actual : Updated Acivity Column not Highlighted in pink color", test, test1);
			}
			Step_End(9, "Check whether the selected activity is reported or not,if it reported means it should show along with pink color indication", test, test1);

		}else {
			System.out.println("Non Reported Activity Column is not present");
			Extent_FailNew(driver, "Non Reported Activity Column is not present", test, test1);
		}
		
		Extent_completed(tc_Name, test, test1);
		
	}
}
