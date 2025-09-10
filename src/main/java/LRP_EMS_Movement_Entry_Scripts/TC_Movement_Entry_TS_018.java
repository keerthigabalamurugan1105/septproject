package LRP_EMS_Movement_Entry_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Movement_Entry_TS_018 extends Keywords {

//	To Edit & update location and terminal in movement entry via multiple equipment

	public void editUpdateLocationAndTerminalViaMultipleEntry(WebDriver driver, ExtentTest test, ExtentTest test1,String selected_dataset,Map<String, String> Excel_data,String url) {
		
		String testCaseName="TC_Movement_Entry_TS_018";
//		Get data from excel sheet

		
		
		
		

		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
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
		
		navigateUrl(driver, url);
		Extent_Start(testCaseName, test, test1);
		
		// Login

		LRP_Login(driver, username, password);
		
		Step_Start(1, "Enter the module name in the search box and select the corresponding module.", test, test1);

//		Search module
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
	}
}
