package LRP_EMS_Movement_Entry_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Movement_Entry_TS_016 extends Keywords {

//	To Create Moves via Multiple Entry in movement entry

	public void createMovesviaMultipleEntry(WebDriver driver, ExtentTest test, ExtentTest test1,String selected_dataset,Map<String, String> Excel_data,String url) {
		String testCaseName="TC_Movement_Entry_TS_016";
//		Get data from excel sheet

		
		
		
		


		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
		String moduleName = Excel_data.get("ModuleMovementEntry");
		String activityEqpEntryMulti = Excel_data.get("ActivityEqpEntry");
		String activityDate = Excel_data.get("ActivityDate");
		String eqpNoMulti_1 = Excel_data.get("EquipmentNumbers");
		String multiSavedPopup = Excel_data.get("MultipleSavedPopup");
		String activityHour = Excel_data.get("ActivityHour");
		String datePicker = Excel_data.get("DatePicker");
		
		navigateUrl(driver, url);

		Extent_Start(testCaseName, test, test1);

		// Login

		LRP_Login(driver, username, password);
		
		Step_Start(1, "Enter the module name in the search box and click on the desired module.", test, test1);

//		Module Search
		moduleNavigate(driver, moduleName);
		
		Step_End(1, "Enter the module name in the search box and click on the desired module.", test, test1);

		// Multiple Equipment Entry

		Step_Start(2, "Click the Multiple Equipment Entry tab to proceed.", test, test1);
		waitForElement(driver, multiEntryMovPage_L);
		click(driver, multiEntryMovPage_L);
		waitForDisplay(driver, multiEntryMovPage_L);

			Step_End(2, "Click the Multiple Equipment Entry tab to proceed.", test, test1);
			Step_Start(3, "Enter the activity code and press Enter.", test, test1);
			
			waitForElement(driver, activitySearchField_L);
			sendKeys(driver, activitySearchField_L, activityEqpEntryMulti);
			waitForElement(driver, autoCompleteValue_ME);
			enter(driver);
			
			Step_End(3, "Enter the activity code and press Enter.", test, test1);
			Step_Start(4, "Select the required date from the date picker.", test, test1);
			
			waitForElement(driver, activeDateField_L);

			if (datePicker.equalsIgnoreCase("Yes")) {
				selectDatePicker(driver, activeDateField_L, activityDate);

			} else {
				if (activityDate.contains("-")) {
					click(driver, activeDateField_L);

					String activityDate_1 = activityDate.replace("-", "/");

					clearAndType(driver, activeDateField_L, activityDate_1);

				} else {
					click(driver, activeDateField_L);

					clearAndType(driver, activeDateField_L, activityDate);

				}
			}

			if (!activityHour.equals("")) {
				waitForElement(driver, activityTimeMultiple);
				click(driver, activityTimeMultiple);

				waitForElement(driver, Calender);
				if (isDisplayed(driver, Calender)) {
					click(driver, activityTime_Input);
					waitForElement(driver, activityTime_Input);

					click(driver, activityTime_Input);
					waitForElement(driver, activity_Time);
					clearAndType(driver, activity_Time, activityHour);
					waitForElement(driver, activityTime_Close);
					click(driver, activityTime_Close);

				}

			} 
			Step_End(4, "Select the required date from the date picker.", test, test1);

			Step_Start(5, "Click the Show Input button to continue.", test, test1);

			waitForElement(driver, showInputButton);
			click(driver, showInputButton);

			Step_End(5, "Click the Show Input button to continue.", test, test1);
			Step_Start(6, "Based on the provided data sheet, ensure the script fills in the fields in the correct sequence.", test, test1);
			
			Movement_Entry_All_Elements allElements=new Movement_Entry_All_Elements();
			allElements.movementEntryAllElements(driver, Excel_data, test, test1);
			
			Step_End(6, "Based on the provided data sheet, ensure the script fills in the fields in the correct sequence.", test, test1);
			
			List<String> equipment_Number = splitAndExpand(eqpNoMulti_1);
			for(int i=0;i<equipment_Number.size();i++) {
				
				Step_Start(7, "Once all required fields are entered, click the Add button.", test, test1);
				
				waitForElement(driver, addButtonMulti_L);
				click(driver, addButtonMulti_L);

				Step_End(7, "Once all required fields are entered, click the Add button.", test, test1);
				Step_Start(8, "Enter a valid container number in the Equipment No. field within the grid.", test, test1);
				
			String equipmentNumber_Add=String.format(equipmentNumber_Grid_Textfield, i);
			String equipmentNumber_Input_Add=String.format(equipmentNumber_Grid_Input_Textfield, i);
			String equipmentNo=equipment_Number.get(i);
			
			waitForElement(driver, equipmentNumber_Add);
			scrollUsingElement(driver, equipmentNumber_Add);
			waitForElement(driver, equipmentNumber_Add);
			click(driver, equipmentNumber_Add);

			waitForElement(driver, equipmentNumber_Input_Add);
			sendKeys(driver, equipmentNumber_Input_Add, equipmentNo);

			Step_End(8, "Enter a valid container number in the Equipment No. field within the grid.", test, test1);

			
			}
			
			Step_Start(9, "Click the Save button. The system should then display a confirmation message indicating that the data has been saved successfully.", test, test1);

			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			waitForDisplay(driver, errorRecordsFrame_L);
			if (isdisplayed(driver, errorRecordsFrame_L)) {
				if (isdisplayed(driver, errorRecApply_L)) {
					click(driver, errorRecApply_L);

				}
				else if (isdisplayed(driver, okButtonErrorFrame_L)) {
					waitForElement(driver, okButtonErrorFrame_L);
					click(driver, okButtonErrorFrame_L);
				}
			}

			for(int i=0;i<equipment_Number.size();i++) {
				String equipmentNumber_Gridcell=String.format(equipmentNumber_Gridcell_Value, i);
			
			waitForDisplay(driver, equipmentNumber_Gridcell);
			String actualEqpNumber = getText(driver, equipmentNumber_Gridcell);
			Extent_pass(driver, "Actual Equipment Number "+(i+1)+" : "+actualEqpNumber, test, test1);
			}
			
			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			waitForPopup(driver, popup_Message, multiSavedPopup);
			
				String actText = getText(driver, popup_Message);
				if (actText.equals(multiSavedPopup)) {
					System.out.println("Matched || " + " Expected Popup is : " + multiSavedPopup
							+ " || Actual Popup is : " + actText);
					Extent_pass(driver, "Matched || " + " Expected Popup is : " + multiSavedPopup
							+ " || Actual Popup is : " + actText+"<br>"+multiSavedPopup + " popup is displayed", test, test1);
					click(driver, popup_Message_Ok_Button);
				} else {
					System.out.println("Not matched || " + " Expected Popup is : " + multiSavedPopup
							+ " || Actual Popup  is : " + actText);

					Extent_fail(driver, "Not matched || " + " Expected Popup is : " + multiSavedPopup
							+ " || Actual Popup is : " + actText+"<br>"+multiSavedPopup + " popup is not displayed", test, test1);
				}

			
			Step_End(9, "Click the Save button. The system should then display a confirmation message indicating that the data has been saved successfully.", test, test1);

		
		Extent_completed(testCaseName, test, test1);
	}
	
}
