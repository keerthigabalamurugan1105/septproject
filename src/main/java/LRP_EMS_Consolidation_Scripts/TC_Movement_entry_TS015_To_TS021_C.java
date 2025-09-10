package LRP_EMS_Consolidation_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import LRP_EMS_Movement_Entry_Scripts.Movement_Entry_All_Elements;
import commonMethods.Keywords;
import commonMethods.TestNgXml;
import commonMethods.Utils;

public class TC_Movement_entry_TS015_To_TS021_C extends Keywords{
	
	public void movemententry15to21 (WebDriver driver,ExtentTest test,ExtentTest test1, String selected_dataset) throws Exception {
		
		String testCaseName15="TC_Movement_Entry_TS_015";
		String File_Path15 = TestNgXml.getfilePath_FromExecution().get(testCaseName15);
		String Sheet_Name15 = TestNgXml.getsheetName_FromExecution().get(testCaseName15);
		String url = TestNgXml.getdatafromExecution().get("TC_Movement_entry_TS015_To_TS021_C");
		Map<String, String> Excel_data15 = Utils.GetAllData(Sheet_Name15, testCaseName15,
				"Dataset" + selected_dataset, File_Path15);
		String username = Excel_data15.get("Username");
		String password = Excel_data15.get("Password");
		
		navigateUrl(driver, url);

		LRP_Login(driver, username, password);
					
		boolean ts15=true;
		if(ts15==true) {
		
			String testCaseName="TC_Movement_Entry_TS_015";
			String File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName);
			String Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName);
			Map<String, String> Excel_data = Utils.GetAllData(Sheet_Name, testCaseName,"Dataset" + selected_dataset, File_Path);
			
			String moduleName = Excel_data.get("ModuleMovementEntry");
			String activityEqpEntry = Excel_data.get("ActivityEqpEntry");
			String eqpNo = Excel_data.get("EquipmentNo");
			String savedPopupText = Excel_data.get("SavedPopup");
			String activityDateSingle = Excel_data.get("ActivityDate");
			String activityHourSingle = Excel_data.get("ActivityHour");
			String datePicker=Excel_data.get("DatePicker");

			Extent_Start(testCaseName, test, test1);

			Step_Start(1, "Enter the module name in the search box and click on the corresponding module from the list", test, test1);

//			Module Search
			
			moduleNavigate(driver, moduleName);
			
			Step_End(1, "Enter the module name in the search box and click on the corresponding module from the list", test, test1);
			Step_Start(2, "Input a valid container number in the Equipment No. field.", test, test1);
			// Movement Entry

			// Single Equipment Entry
			waitForDisplay(driver, singleEntryMovPage_L);

				waitForElement(driver, equipmentNoSearchField_L);
				sendKeys(driver, equipmentNoSearchField_L, eqpNo);

				Step_End(2, "Input a valid container number in the Equipment No. field.", test, test1);
				Step_Start(3, "Enter the given activity code in the data sheet and press Enter.", test, test1); 

				
				waitForElement(driver, activitySearchFieldInSingle_L);
				sendKeys(driver, activitySearchFieldInSingle_L, activityEqpEntry);
				waitForElement(driver, autoCompleteValue_ME);
				enter(driver);
				
				Step_End(3, "Enter the given activity code in the data sheet and press Enter.", test, test1);
				Step_Start(4, "Select the appropriate date from the date picker.", test, test1);
				
				waitForElement(driver, activeDateInSingle_L);

				if(datePicker.equalsIgnoreCase("Yes")) {
						selectDatePicker(driver, activeDateInSingle_L, activityDateSingle);
				}else {
					if(activityDateSingle.contains("-")) {
						click(driver, activeDateInSingle_L);
						String activityDateSingle_1=activityDateSingle.replace("-", "/");
						clearAndType(driver, activeDateInSingle_L, activityDateSingle_1);

					}else {
						click(driver, activeDateInSingle_L);
						clearAndType(driver, activeDateInSingle_L, activityDateSingle);
					}		
				}

				if (!activityHourSingle.equals("")) {

					click(driver, activityTime);

					if (isDisplayed(driver, Calender)) {
						click(driver, activityTime_Input);
						waitForElement(driver, activity_Time);
						clearAndType(driver, activity_Time, activityHourSingle);
						waitForElement(driver, activityTime_Close);
						click(driver, activityTime_Close);
					}				

				}
				
				Step_End(4, "Select the appropriate date from the date picker.", test, test1);
				Step_Start(5, "Click \"Show Input Fields\", and if a confirmation prompt appears for the check digit, click \"Yes\" to proceed.", test, test1);

				waitForElement(driver, showInputSin_L);
				click(driver, showInputSin_L);

				waitForDisplay(driver, popup_Message);
				if (isdisplayed(driver, popup_Message)) {
					click(driver, popup_Message_Yes_Button);
					
				}
				
				Step_End(5, "Click \"Show Input Fields\", and if a confirmation prompt appears for the check digit, click \"Yes\" to proceed.", test, test1);
				Step_Start(6, "Based on the provided data sheet, ensure the script fills the fields in the correct sequence.", test, test1);

				
				Movement_Entry_All_Elements allElements=new Movement_Entry_All_Elements();
				allElements.movementEntryAllElements(driver, Excel_data, test, test1);
				
				Step_End(6, "Based on the provided data sheet, ensure the script fills the fields in the correct sequence.", test, test1);
				Step_Start(7, "Finally, click the \"Save\" button from the toolbar.", test, test1);

				scrollTop(driver);
				waitForElement(driver, equipmentNoSearchField_L);
				String ActualEqNo = getAttribute(driver, equipmentNoSearchField_L, "value");
				System.out.println("ActualEqNo:" + ActualEqNo);
				
				scrollTop(driver);
				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);

				Step_End(7, "Finally, click the \"Save\" button from the toolbar.", test, test1);
				Step_Start(8, "A \"Single Entry Save\" success message should be displayed upon successful submission.", test, test1);

				waitForPopup(driver, popup_Message, savedPopupText);
					String actText = getText(driver, popup_Message);
					if (actText.equals(savedPopupText)) {
						System.out.println("Matched || " + " Expected popup is : " + savedPopupText
								+ " || Actual popup is : " + actText);
						Extent_pass(driver, "Matched || " + " Expected popup is : " + savedPopupText
								+ " || Actualpopup is : " + actText+"\r\n"+savedPopupText + " popup is displayed", test, test1);
						System.out.println(savedPopupText + " popup is displayed");
						click(driver, popup_Message_Ok_Button);

					} else {
						System.out.println("Not matched || " + " Expected popup is : " + savedPopupText
								+ " || Actual popup  is : " + actText);
						System.out.println(savedPopupText + " popup is not displayed");
						Extent_fail(driver, "Not matched || " + " Expected popup is : " + savedPopupText
								+ " || Actual popup is : " + actText+"\r\n"+savedPopupText + " popup is not displayed", test, test1);
					}
				
				
				Extent_pass(driver, "Actual Equipment Number : "+ActualEqNo, test, test1);
				

				Step_End(8, "A \"Single Entry Save\" success message should be displayed upon successful submission.", test, test1);
				
				// Search

				waitForElement(driver, cancel_Common_btn);
				click(driver, cancel_Common_btn);

				newButton(driver);
				
				waitForElement(driver, equipmentNoSearchField_L);
				sendKeys(driver, equipmentNoSearchField_L, ActualEqNo);
				
				waitForElement(driver, showHistoryButton_L);
				click(driver, showHistoryButton_L);
				
				String retrieved_Record=String.format(retrieved_Equipment_Number, ActualEqNo);
				waitForElement(driver, retrieved_Record);

				String actSaved = getText(driver, retrieved_Record);
				if (actSaved.equals(ActualEqNo)) {
					System.out.println("Matched || " + "Single Movement Entry is saved || " + " Expected Equipment Number is : "
							+ ActualEqNo + " || Actual Equipment Number is : " + actSaved);

					Extent_pass(driver, "Matched || " + "Single Movement Entry is saved || " + " Expected Equipment Number is : "
							+ ActualEqNo + " || ActualEquipment Number is : " + actSaved+"\r\n"+"Single Movement Entry is saved", test, test1);
				} else {
					System.out.println("Not matched || " + "Single Movement Entry is not saved || "
							+ " Expected Equipment Number is : " + ActualEqNo + " || Actual Equipment Number  is : " + actSaved);

					Extent_fail(driver, "Not matched || " + "Single Movement Entry is not saved ||"
							+ " Expected Equipment Number is : " + ActualEqNo + " || Actual Equipment Number is : " + actSaved+"\r\n"+"Single Movement Entry not saved", test, test1);
				}

			
			Extent_completed(testCaseName, test, test1);
			
		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);
		}
		
		boolean ts16=true;
		
		if(ts16==true) {
			String testCaseName="TC_Movement_Entry_TS_016";

			String File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName);
			String Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName);
			Map<String, String> Excel_data = Utils.GetAllData(Sheet_Name, testCaseName,
					"Dataset" + selected_dataset, File_Path);

			String moduleName = Excel_data.get("ModuleMovementEntry");
			String activityEqpEntryMulti = Excel_data.get("ActivityEqpEntry");
			String activityDate = Excel_data.get("ActivityDate");
			String eqpNoMulti_1 = Excel_data.get("EquipmentNumbers");
			String multiSavedPopup = Excel_data.get("MultipleSavedPopup");
			String activityHour = Excel_data.get("ActivityHour");
			String datePicker = Excel_data.get("DatePicker");
			
			Extent_Start(testCaseName, test, test1);
			
			Step_Start(1, "Enter the module name in the search box and click on the desired module.", test, test1);

//			Module Search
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
			
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
		}
		
		boolean ts17=true;
		if(ts17==true) {
		
			String testCaseName="TC_Movement_Entry_TS_017";
//			Get data from excel sheet

			String File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName);
			String Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName);
			Map<String, String> Excel_data = Utils.GetAllData(Sheet_Name, testCaseName,"Dataset" + selected_dataset, File_Path);

			String eqpNoSingleEdit = Excel_data.get("EquipmentNo");
			String uptadedSinglePopup = Excel_data.get("UpdatedPopup");
			String moduleName = Excel_data.get("ModuleMovementEntry");
			String movement_Code = Excel_data.get("Movement_Code");

			Extent_Start(testCaseName, test, test1);

			Step_Start(1, "Enter module name in searchbox & click the module", test, test1);

//			Search module
				moduleNavigate(driver, moduleName);
				
				Step_End(1, "Enter module name in searchbox & click the module", test, test1);

				
				// Movement Entry
				
				Step_Start(2, "Enter the required container number and click on \"Show History\".", test, test1);
				// Single Equipment Entry
				waitForDisplay(driver, singleEntryMovPage_L);

				waitForElement(driver, equipmentNoSearchField_L);
					sendKeys(driver, equipmentNoSearchField_L, eqpNoSingleEdit);

					waitForElement(driver, showHistoryButton_L);
					click(driver, showHistoryButton_L);

					Step_End(2, "Enter the required container number and click on \"Show History\".", test, test1);

					Step_Start(3, "Right-click on the activity code specified in the data sheet.", test, test1);
					
					waitForElement(driver, movementCode_Grid_Filter);
					click(driver, movementCode_Grid_Filter);
					waitForElement(driver, movementCode_Grid_Filter);
					sendKeys(driver, movementCode_Grid_Filter, movement_Code);
					
					
					waitForElement(driver, eqpNoInEqpDetails_L);
					String actSaved = getText(driver, eqpNoInEqpDetails_L);
					if (actSaved.equals(eqpNoSingleEdit)) {
						System.out.println("Matched || " + " Expected Value is : " + eqpNoSingleEdit + " || Actual Value is : "+ actSaved);
						Extent_pass(driver,
								"Matched || Equipment number is retrieved || " + " Expected Value is : " + eqpNoSingleEdit + " || ActualValue is : " + actSaved,
								test, test1);

						waitForDisplay(driver, eqpNoInEqpDetails_L);
						RightClick(driver, eqpNoInEqpDetails_L);
						
						Step_End(3, "Right-click on the activity code specified in the data sheet.", test, test1);
						Step_Start(4, "Click the \"Edit\" button to open the activity details.", test, test1);
						
						waitForElement(driver, singleEdit_2);
						click(driver, singleEdit_2);
						
						Step_End(4, "Click the \"Edit\" button to open the activity details.", test, test1);

					} else {
						System.out.println("Not matched || " + " Expected Value is : " + eqpNoSingleEdit
								+ " || Actual Value  is : " + actSaved);
						Extent_fail(driver, "Not matched || Equipment number not retrieved || " + " Expected Value is : " + eqpNoSingleEdit
								+ " || Actual Value is : " + actSaved, test, test1);
					}
					
					Step_Start(5, "Clear the existing data and enter the new values as provided in the data sheet.", test, test1);

					Movement_Entry_All_Elements allElements=new Movement_Entry_All_Elements();
					allElements.movementEntryAllElements(driver, Excel_data, test, test1);
					
					Step_End(5, "Clear the existing data and enter the new values as provided in the data sheet.", test, test1);
					Step_Start(6, "Click \"Save\", and the system should display a confirmation message indicating the update was successful.", test, test1);

					waitForElement(driver, equipmentNoSearchField_L);
					String ActualEqNo = getAttribute(driver, equipmentNoSearchField_L, "value");
					System.out.println("ActualEqNo:" + ActualEqNo);
					
					scrollTop(driver);
					waitForElement(driver, SaveButton_ToolBar);
					click(driver, SaveButton_ToolBar);

					waitForPopup(driver, popup_Message, uptadedSinglePopup);
					String actPopupText = getText(driver, popup_Message);
					if (actPopupText.equals(uptadedSinglePopup)) {
						System.out.println("Matched || " + " Expected Popup is : " + uptadedSinglePopup
								+ " || Actual Popup is : " + actPopupText);

						Extent_pass(driver, "Matched || "+uptadedSinglePopup + " popup is displayed" + " || Expected Popup is : " + uptadedSinglePopup
								+ " || Actual Popup is : " + actPopupText, test, test1);
						click(driver, popup_Message_Ok_Button);

					} else {
						System.out.println("Not matched || " + " Expected Popup is : " + uptadedSinglePopup
								+ " || Actual Popup  is : " + actPopupText);

						Extent_fail(driver, "Not matched || "+uptadedSinglePopup + " popup is not displayed" + "|| Expected Popup is : " + uptadedSinglePopup
								+ " || Actual Popup is : " + actPopupText, test, test1);
					}


					Step_End(6, "Click \"Save\", and the system should display a confirmation message indicating the update was successful.", test, test1);

			Extent_completed(testCaseName, test, test1);

			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
			
		}
		
		boolean ts18=true;
		if(ts18==true) {

			String testCaseName="TC_Movement_Entry_TS_018";
//			Get data from excel sheet

			String File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName);
			String Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName);
			Map<String, String> Excel_data = Utils.GetAllData(Sheet_Name, testCaseName,
					"Dataset" + selected_dataset, File_Path);
			String moduleName = Excel_data.get("ModuleMovementEntry");
			String retrieveEqpNo = Excel_data.get("RetrieveEqpNo");
			String updatedPopupMulti = Excel_data.get("MultiUpdatedPopup");

			String activityPlaceCheckBox = Excel_data.get("ActivityPlace_CheckBox");
			String depotCheckBox = Excel_data.get("Depot_CheckBox");
			String releaseRefCheckBox = Excel_data.get("ReleaseRef_CheckBox");
			String sizeTypeCheckBox = Excel_data.get("SizeType_CheckBox");
			String isoCheckBox = Excel_data.get("ISO_CheckBox");
			String leaseKindCheckBox = Excel_data.get("LeaseKind_CheckBox");
			String lessorCheckBox = Excel_data.get("Lessor_CheckBox");
			String lesseeCheckBox = Excel_data.get("Lessee_CheckBox");
			String remarksCheckBox = Excel_data.get("Remarks_CheckBox");
			String materialCheckBox = Excel_data.get("Material_CheckBox");
			String payLoadCheckBox = Excel_data.get("PayLoad_CheckBox");
			String grossWeightCheckBox = Excel_data.get("GrossWeight_CheckBox");
			String supplierContractCheckBox = Excel_data.get("SupplierContract_CheckBox");
			String manufacturedateCheckBox = Excel_data.get("Manufacturedate_CheckBox");
			String refNumberCheckBox = Excel_data.get("RefNumber_CheckBox");
			String TonCheckBox = Excel_data.get("30Ton_CheckBox");
			String blno_CheckBox = Excel_data.get("BLNO_CheckBox");

			String movement_Code = Excel_data.get("Movement_Code");
			String globalSearchFilterOption1 = Excel_data.get("GlobalSearchFilterOption1");
			String dropdownCondition = Excel_data.get("DropdownCondition");
			
			Extent_Start(testCaseName, test, test1);
			
			Step_Start(1, "Enter the module name in the search box and select the corresponding module.", test, test1);

//			Search module
				moduleNavigate(driver, moduleName);
			
			// Movement Entry
			
			Step_End(1, "Enter the module name in the search box and select the corresponding module.", test, test1);
			Step_Start(2, "Choose the Multiple Equipment Entry option.", test, test1);
			
			waitForElement(driver, multiEntryMovPage_L);
			click(driver, multiEntryMovPage_L);

			waitForDisplay(driver, multiEntryMovPage_L);
				
				Step_End(2, "Choose the Multiple Equipment Entry option.", test, test1);
				Step_Start(3, "Click on the Global Search icon in the toolbar", test, test1);
				
				waitForElement(driver, SearchButton_Toolbar);
				click(driver, SearchButton_Toolbar);
				
				Step_End(3, "Click on the Global Search icon in the toolbar", test, test1);
				Step_Start(4, "Enter the required container number in the appropriate field.", test,test1);
				Step_Start(5, "Select the desired container by enter the relevant in the search dropdown  & Click the Search button to retrieve the records.", test, test1);

				globalValueSearchWindow(driver, dropdownCondition, globalSearchFilterOption1, retrieveEqpNo, "", "", "", "");
				
				Step_End(4, "Enter the required container number in the appropriate field.", test, test1);
				Step_End(5, "Select the desired container by enter the relevant in the search dropdown  & Click the Search button to retrieve the records.", test, test1);
				Step_Start(6, "Select all the listed containers by using ctrl button, right-click and choose the Edit option.", test, test1);

				waitForElement(driver, eqpNoInEqpDetails_L);
				String actualRetNo = getText(driver, eqpNoInEqpDetails_L);

				System.out.println("Actual Eqp No:" + actualRetNo);
				System.out.println("Expected Eqp No:" + retrieveEqpNo);

					
					waitForElement(driver, movementCode_Grid_Filter);
					click(driver, movementCode_Grid_Filter);
					waitForElement(driver, movementCode_Grid_Filter);
					sendKeys(driver, movementCode_Grid_Filter, movement_Code);
					
					waitForElement(driver, eqpNoInEqpDetails_L);
					RightClick(driver, eqpNoInEqpDetails_L);
					waitForElement(driver, editOption_L);
					click(driver, editOption_L);


				Step_End(6, "Select all the listed containers by using ctrl button, right-click and choose the Edit option.", test, test1);

				// Edit
				waitForElement(driver, showInputFieldFrame_L);

					String locBefore1 = getAttribute(driver, location_Textfield_ME, "value");
					String termBefore1 = getAttribute(driver, term_Depot_Textfield_ME, "value");
					System.out.println("Location before edit:" + locBefore1);
					System.out.println("Terminal before edit:" + termBefore1);

					Step_Start(7, "Clear the existing data and input the new values as specified in the data sheet.", test, test1);

					Movement_Entry_All_Elements allElements=new Movement_Entry_All_Elements();
					allElements.movementEntryAllElements(driver, Excel_data, test, test1);
					
					Step_End(7, "Clear the existing data and input the new values as specified in the data sheet.", test, test1);

	// Select required Checkbox to edit
					
					Step_Start(8, "Click the green clour Edit button, then click Save.", test, test1);

					waitForElement(driver, editButtonMultiMove_L);
					click(driver, editButtonMultiMove_L);
					
					waitForElement(driver, selectCheckboxFrame_L);
					if (isDisplayed(driver, selectCheckboxFrame_L)) {
						
						if(activityPlaceCheckBox.equalsIgnoreCase("Yes")) {
						 
						scrollUsingElement(driver, activePlaceCheckbox_L);
						waitForElement(driver, activePlaceCheckbox_L);
						click(driver, activePlaceCheckbox_L);

						}
						if(depotCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, depotCheckbox_L);
							waitForElement(driver, depotCheckbox_L);
							click(driver, depotCheckbox_L);
						}
						if(releaseRefCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, releaseRefCheckBox_L);
							waitForElement(driver, releaseRefCheckBox_L);
							click(driver, releaseRefCheckBox_L);
						}
						if(sizeTypeCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, sizeTypeCheckBox_L);
							waitForElement(driver, sizeTypeCheckBox_L);
							click(driver, sizeTypeCheckBox_L);
						}
						if(isoCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, isoCheckBox_L);
							waitForElement(driver, isoCheckBox_L);
							click(driver, isoCheckBox_L);
						}
						if(leaseKindCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, leaseKind_CheckBox);
							waitForElement(driver, leaseKind_CheckBox);
							click(driver, leaseKind_CheckBox);
						}
						if(lessorCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, lessor_CheckBox);
							waitForElement(driver, lessor_CheckBox);
							click(driver, lessor_CheckBox);
						}
						if(lesseeCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, lessee_CheckBox);
							waitForElement(driver, lessee_CheckBox);
							click(driver, lessee_CheckBox);
						}
						if(remarksCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, remark_ChecBox);
							waitForElement(driver, remark_ChecBox);
							click(driver, remark_ChecBox);
						}
						if(materialCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, material_CheckBox);
							waitForElement(driver, material_CheckBox);
							click(driver, material_CheckBox);
						}
						if(payLoadCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, payLoad_Checkbox_L);
							waitForElement(driver, payLoad_Checkbox_L);
							click(driver, payLoad_Checkbox_L);
						}
						if(!grossWeightCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, grossWeihgt_Checkbox_L);
							waitForElement(driver, grossWeihgt_Checkbox_L);
							click(driver, grossWeihgt_Checkbox_L);
						}
						if(supplierContractCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, supplierContract_CheckBox);
							waitForElement(driver, supplierContract_CheckBox);
							click(driver, supplierContract_CheckBox);
						}
						if(manufacturedateCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, manufactureDate_CheckBox);
							waitForElement(driver, manufactureDate_CheckBox);
							click(driver, manufactureDate_CheckBox);
						}
						if(refNumberCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, refNumber_CheckBox);
							waitForElement(driver, refNumber_CheckBox);
							click(driver, refNumber_CheckBox);
						}
						if(TonCheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, thirtyDon_CheckBox);
							waitForElement(driver, thirtyDon_CheckBox);
							click(driver, thirtyDon_CheckBox);
						}
						if(blno_CheckBox.equalsIgnoreCase("Yes")) {
							 
							scrollUsingElement(driver, blNo_ChecBox);
							waitForElement(driver, blNo_ChecBox);
							click(driver, blNo_ChecBox);
						}
						
						waitForElement(driver, selectCheckboxOk_L);
						click(driver, selectCheckboxOk_L);
					}

					waitForElement(driver, verifyActivePlace_L);
					String actActivePlace = getText(driver, verifyActivePlace_L);
					String actDepot = getText(driver, verifyDepot_L);
					System.out.println("Actual Active Place:" + actActivePlace);
					System.out.println("Actual Dpot:" + actDepot);

					scrollTop(driver);
					waitForElement(driver, SaveButton_ToolBar);
					click(driver, SaveButton_ToolBar);

					Step_End(8, "Click the green clour Edit button, then click Save.", test, test1);
					Step_Start(9, "A confirmation message will appear indicating that the data has been successfully updated.", test, test1);

					waitForPopup(driver, popup_Message, updatedPopupMulti);
					String actText = getText(driver, popup_Message);
						if (actText.equals(updatedPopupMulti)) {
							System.out.println("Matched || "+updatedPopupMulti + " popup is displayed" + " Expected Popup is : " + updatedPopupMulti+ " || Actual Popup is : " + actText);
							Extent_pass(driver, "Matched || " +updatedPopupMulti + " popup is displayed"+ " Expected Popup is : " + updatedPopupMulti+ " || ActualPopup is : " + actText, test, test1);

							click(driver, popup_Message_Ok_Button);
						} else {
							System.out.println("Not matched || "+updatedPopupMulti + " popup is not displayed" + " Expected Popup is : " + updatedPopupMulti
									+ " || Actual Popup  is : " + actText);
							Extent_fail(driver, "Not matched || "+updatedPopupMulti + " popup is not displayed" + " Expected Popup is : " + updatedPopupMulti
									+ " || Actual Popup is : " + actText, test, test1);
						}

					Step_End(9, "A confirmation message will appear indicating that the data has been successfully updated.", test, test1);

			Extent_completed(testCaseName, test, test1);
			
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
			
		}
		
		boolean ts19=true;
		if(ts19==true) {
			
			String testCaseName="TC_Movement_Entry_TS_019";
//			Get data from excel sheet

			String File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName);
			String Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName);
			Map<String, String> Excel_data = Utils.GetAllData(Sheet_Name, testCaseName,"Dataset" + selected_dataset, File_Path);
			String moduleName = Excel_data.get("ModuleMovementEntry");
			String sureToDeletePopup = Excel_data.get("SureToDeletePopup");
			String eqpNo = Excel_data.get("EquipmentNo");
			String deletedSingle = Excel_data.get("DeletedSingle");
			String movementCode = Excel_data.get("MovementCode");

			Extent_Start(testCaseName, test, test1);
			
			Step_Start(1, "Enter the module name in the search box and click on the module.", test, test1);
			
			moduleNavigate(driver, moduleName);
			
			Step_End(1, "Enter the module name in the search box and click on the module.", test, test1);


			// Single Equipment Entry
			waitForDisplay(driver, singleEntryMovPage_L);
				
				Step_Start(2, "Enter the required container number and click Show History", test, test1);
				waitForElement(driver, equipmentNoSearchField_L);
				sendKeys(driver, equipmentNoSearchField_L, eqpNo);
				
				waitForElement(driver, showHistoryButton_L);
				click(driver, showHistoryButton_L);
				
				Step_End(2, "Enter the required container number and click Show History", test, test1);
				Step_Start(3, "Enter the movement code in the designated column.", test, test1);
				
				waitForElement(driver, eqpNoInEqpDetails_L);
				String actSaved = getText(driver, eqpNoInEqpDetails_L);
				if (actSaved.equals(eqpNo)) {
					System.out.println("Matched || " + "Single Movement Entry is retrieved || " + " Expected Value is : "
							+ eqpNo + " || Actual Value is : " + actSaved);

					Extent_pass(driver, "Matched || " + "Single Movement Entry is retrieved || " + " Expected Value is : "
							+ eqpNo + " || Actual Value is : " + actSaved, test, test1);
				} else {
					System.out.println("Not matched || " + "Single Movement Entry is not retrieved || "
							+ " Expected Value is : " + eqpNo + " || Actual Value  is : " + actSaved);

					Extent_fail(driver, "Not matched || " + "Single Movement Entry is not retrieved ||"
							+ " Expected Value is : " + eqpNo + " || Actual Value is : " + actSaved+"<br>"+"Single Movement Entry is not retrieved", test, test1);
				}

				List<String> movement_Code = splitAndExpand(movementCode);
				
				for(int i=0; i<movement_Code.size();i++) {
				
				String movement_Code_Input=movement_Code.get(i);
				
				waitForElement(driver, movementCode_Grid_Filter);
				click(driver, movementCode_Grid_Filter);
				waitForElement(driver, movementCode_Grid_Filter);
				sendKeys(driver, movementCode_Grid_Filter, movement_Code_Input);
				
				Step_End(3, "Enter the movement code in the designated column.", test, test1);
				Step_Start(4, "Once the move is filtered, right-click and select the Delete option", test, test1);
				
				waitForElement(driver, equipmentDetails_Grid_First_Row);
				RightClick(driver, equipmentDetails_Grid_First_Row);
				
				
				waitForElement(driver, deleteOpionSingle_L);
				click(driver, deleteOpionSingle_L);
				
				Step_End(4, "Once the move is filtered, right-click and select the Delete option", test, test1);
				Step_Start(5, "Click Yes on the system pop-up message to confirm the action", test, test1);
				
				waitForPopup(driver, popup_Message, sureToDeletePopup);
				String actConfirmDele = getText(driver, popup_Message);

				if (actConfirmDele.equals(sureToDeletePopup)) {
					Extent_pass(driver, "Matched || Expected Popup : "+sureToDeletePopup + " || Actual Popup : "+actConfirmDele, test, test1);
					System.out.println("Matched || Expected Popup : "+sureToDeletePopup + " || Actual Popup : "+actConfirmDele);
					click(driver, popup_Message_Yes_Button);
				}else {
					System.out.println("Not Matched || Expected Popup : "+sureToDeletePopup + " || Actual Popup : "+actConfirmDele);
					Extent_fail(driver, "Not Matched || Expected Popup : "+sureToDeletePopup + " || Actual Popup : "+actConfirmDele, test, test1);
				}
				
				Step_End(5, "Click Yes on the system pop-up message to confirm the action", test, test1);
				Step_Start(6, "A message will appear confirming that the selected container has been deleted", test, test1);

				waitForPopup(driver, popup_Message, deletedSingle);
				String actPopup = getText(driver, popup_Message);

				if (actPopup.equals(deletedSingle)) {
					Extent_pass(driver, "Matched || Expected Popup : "+deletedSingle + " || Actual Popup : "+actPopup, test, test1);
					System.out.println("Matched || Expected Popup : "+deletedSingle + " || Actual Popup : "+actPopup);
					click(driver, popup_Message_Ok_Button);
				}else {
					System.out.println("Not Matched || Expected Popup : "+deletedSingle + " || Actual Popup : "+actPopup);
					Extent_fail(driver, "Not Matched || Expected Popup : "+deletedSingle + " || Actual Popup : "+actPopup, test, test1);
				}
				Step_End(6, "A message will appear confirming that the selected container has been deleted", test, test1);

				}

		    Extent_completed(testCaseName, test, test1);
	    
	    waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);
		
		}
	
		boolean ts20=true;
		if(ts20==true) {
			String testCaseName="TC_Movement_Entry_TS_020";
//			Get data from excel sheet
			String File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName);
			String Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName);
			Map<String, String> Excel_data = Utils.GetAllData(Sheet_Name, testCaseName,"Dataset" + selected_dataset, File_Path);
			String moduleName = Excel_data.get("ModuleMovementEntry");
			String eqpNoMulti_1 = Excel_data.get("EquipmentNo1");
			String multiDeleted = Excel_data.get("MultipleMovEntryDeleted");
			String movementCode = Excel_data.get("MovementCode");
			String globalSearchFilterOption1 = Excel_data.get("GlobalSearchFilterOption1");
			String dropdownCondition = Excel_data.get("DropdownCondition");

			String globalSearchFilterOption2 = Excel_data.get("globalSearchFilterOption2");
			String globalSearchFilterOption3 = Excel_data.get("globalSearchFilterOption3");
			String searchValue2 = Excel_data.get("searchValue2");
			String searchValue3 = Excel_data.get("searchValue3");
			
			Extent_Start(testCaseName, test, test1);

			Step_Start(1, "Enter the module name in the search box and click on the module", test, test1);
			
			moduleNavigate(driver, moduleName);
			
			Step_End(1, "Enter the module name in the search box and click on the module", test, test1);

			
			// Multiple Equipment Entry
					Step_Start(2, "Select the Multiple Equipment Entry option", test, test1);
					
					waitForElement(driver, multiEntryMovPage_L);
					click(driver, multiEntryMovPage_L);
					
					Step_End(2, "Select the Multiple Equipment Entry option", test, test1);
					
			waitForDisplay(driver, multiEntryMovPage_L);
				
				waitForElement(driver, activitySearchField_L);
		
					Step_Start(3, "Click on the Global Search icon in the toolbar.", test, test1);
					
					waitForElement(driver, SearchButton_Toolbar);
					click(driver, SearchButton_Toolbar);
					
					Step_End(3, "Click on the Global Search icon in the toolbar.", test, test1);
					Step_Start(4, "Enter the required container number in the appropriate field", test, test1);
					Step_Start(5, "Click the Search button to view the results, then select the required container", test, test1);

					globalValueSearchWindow(driver, dropdownCondition, globalSearchFilterOption1, eqpNoMulti_1, globalSearchFilterOption2, searchValue2, globalSearchFilterOption3, searchValue3);

					Step_End(4, "Enter the required container number in the appropriate field", test, test1);
					Step_End(5, "Click the Search button to view the results, then select the required container", test, test1);

				
				List<String> movement_Code = splitAndExpand(movementCode);
				
				for(int i=0; i<movement_Code.size();i++) {
				
				String movement_Code_Input=movement_Code.get(i);
				
				Step_Start(6, "Enter the movement code in the designated column.", test, test1);

				waitForElement(driver, movementCode_Grid_Filter);
				click(driver, movementCode_Grid_Filter);
				waitForElement(driver, movementCode_Grid_Filter);
				sendKeys(driver, movementCode_Grid_Filter, movement_Code_Input);
				
				Step_End(6, "Enter the movement code in the designated column.", test, test1);
				Step_Start(7, "Right-click on the required container and select the Delete option.", test, test1);
				
				waitForElement(driver, equipmentDetails_Grid_First_Row);
				RightClick(driver, equipmentDetails_Grid_First_Row);
				
				waitForElement(driver, multiDeleteOption_L);
				click(driver, multiDeleteOption_L);
				
				Step_End(7, "Right-click on the required container and select the Delete option.", test, test1);
				Step_Start(8, "A confirmation message will appear indicating that the selected container has been deleted", test, test1);
				
				waitForPopup(driver, popup_Message, multiDeleted);

				if (isDisplayed(driver, popup_Message)) {
					click(driver, popup_Message_Yes_Button);
				}
				waitForPopup(driver, popup_Message, multiDeleted);

					String actText1 = getText(driver, popup_Message);
					if (actText1.equals(multiDeleted)) {
						Extent_pass(driver, "Matched || Expected Popup : "+multiDeleted + " || Actual Popup : "+actText1, test, test1);
						System.out.println("Matched || Expected Popup : "+multiDeleted + " || Actual Popup : "+actText1);
						click(driver, popup_Message_Ok_Button);
					}else {
						System.out.println("Not Matched || Expected Popup : "+multiDeleted + " || Actual Popup : "+actText1);
						Extent_fail(driver, "Not Matched || Expected Popup : "+multiDeleted + " || Actual Popup : "+actText1, test, test1);
					}
					Step_End(8, "A confirmation message will appear indicating that the selected container has been deleted", test, test1);

				}

			Extent_completed(testCaseName, test, test1);
			
			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);
			
		}
		
		boolean ts21=true;
		if(ts21==true) {
			
			String testCaseName="TC_Movement_Entry_TS_021";
//			Get data from excel sheet
			String File_Path = TestNgXml.getfilePath_FromExecution().get(testCaseName);
			String Sheet_Name = TestNgXml.getsheetName_FromExecution().get(testCaseName);
			Map<String, String> Excel_data = Utils.GetAllData(Sheet_Name, testCaseName,"Dataset" + selected_dataset, File_Path);

			String moduleName = Excel_data.get("ModuleMovementEntry");
			String retrieveEqpNo = Excel_data.get("RetrieveEqpNo");
			String globalSearchFilterOption1 = Excel_data.get("GlobalSearchFilterOption1");
			String dropdownCondition = Excel_data.get("DropdownCondition");
			String globalSearchFilterOption2 = Excel_data.get("globalSearchFilterOption2");
			String globalSearchFilterOption3 = Excel_data.get("globalSearchFilterOption3");
			String searchValue2 = Excel_data.get("searchValue2");
			String searchValue3 = Excel_data.get("searchValue3");
			
			Extent_Start(testCaseName, test, test1);

//			Module Search
			moduleNavigate(driver, moduleName);
			
			Step_Start(1, "Select Multiple Equipment Entry option", test, test1);
			waitForElement(driver, multiEntryMovPage_L);
			click(driver, multiEntryMovPage_L);

				Step_End(1, "Select Multiple Equipment Entry option", test, test1);
				Step_Start(2, "Click on global search icon option from toolbar", test, test1);
				
				waitForElement(driver, SearchButton_Toolbar);
				click(driver, SearchButton_Toolbar);

				Step_End(2, "Click on global search icon option from toolbar", test, test1);
				Step_Start(3, "Enter required container no on required field", test, test1);
			
				globalValueSearchWindow(driver, dropdownCondition, globalSearchFilterOption1, retrieveEqpNo, globalSearchFilterOption2, searchValue2, globalSearchFilterOption3, searchValue3);

				waitForElement(driver, eqpNoInEqpDetails_L);
				String actualRetNo2 = getText(driver, eqpNoInEqpDetails_L);
				System.out.println("Actual Eqp No:" + actualRetNo2);
				System.out.println("Expected Eqp No:" + retrieveEqpNo);

				if (actualRetNo2.equals(retrieveEqpNo)) {
					System.out.println("Matched || " + " Expected Value is : " + retrieveEqpNo + " || Actual Value is : "
							+ actualRetNo2);

					Extent_pass(driver, "Matched || " + " Expected Value is : " + retrieveEqpNo + " || Actual Value is : "
							+ actualRetNo2+"<br>"+"Multiple Movement Entry retrieved", test, test1);
				} else {
					System.out.println("Not matched || " + " Expected Value is : " + retrieveEqpNo
							+ " || Actual Value  is : " + actualRetNo2);

					Extent_fail(driver, "Not matched || " + " Expected Value is : " + retrieveEqpNo
							+ " || Actual Value is : " + actualRetNo2+"<br>"+"Multiple Movement Entry not retrieved", test, test1);
				}

			Step_End(4, "click search & select the required container to retrieve", test, test1);
			Extent_completed(testCaseName, test, test1);
		}
	}

}
