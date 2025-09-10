package LRP_Import_Documentation_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import commonMethods.Keywords;



public class TC_Import_Documentation_SC100 extends Keywords{

	
	public void Import_Documentation_SC100(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {
		String testcase_Name="TC_Import_Documentation_SC100";
		
		


		String username = Excel_data.get("Username");
		String password = Excel_data.get("Password");
		String agencyUser = Excel_data.get("AgencyUser");
		String dropdownCondition = Excel_data.get("DropdownCondition");
		String agencyConfig_Description=Excel_data.get("AgencyConfig_Description");
		String updatedPopup=Excel_data.get("UpdatedPopup");
		String wantToDelete_Popup_IMD = Excel_data.get("WantToDelete_Popup_IMD");
		String deleted_Popup_IMD = Excel_data.get("Deleted_Popup_IMD");
		String saved_Popup_IMD = Excel_data.get("Saved_Popup_IMD");
		String attribute = Excel_data.get("Attribute");
		String value = Excel_data.get("Value");
		String defaultValue= Excel_data.get("DefaultValue");
		String house_Bl_Data= Excel_data.get("House_Bl_Data");
		String HBL_Check_Box_Status = Excel_data.get("HBL_Check_Box_Status");
		String bill_NO = Excel_data.get("Bill_NO");
		String module_Search_Data=Excel_data.get("Module_Search");
		String Select_search_value_import = Excel_data.get("Select_search_value_import");
		String module_AgencyConfiguration = Excel_data.get("Module_AgencyConfiguration");
		String collect_charges_header = Excel_data.get("collect_charges_header");
		String tablename = Excel_data.get("tablename");
		String master_BL_Status=Excel_data.get("Master_BL_Status");

		String conditionFilter=Excel_data.get("ConditionFilter");

		String Service = Excel_data.get("Service");
		String Vessel = Excel_data.get("Vessel");
		String Voyage = Excel_data.get("Voyage");
		String Bound = Excel_data.get("Bound");
		String Terminal = Excel_data.get("Terminal");
		String Port = Excel_data.get("Port");
		String all_Dropdown_1 = Excel_data.get("All_Dropdown_1");
		String all_Dropdown_2 = Excel_data.get("All_Dropdown_2");
		String POL_Loction = Excel_data.get("POL_Loction");
		String BL_Retrieve_Option = Excel_data.get("BL_Retrieve_Option");
		String wantToDelete = Excel_data.get("WantToDelete");
		
		String Attribute_Search_Column_Header = Excel_data.get("Attribute_Search_Column_Header");
		String Agency_Search_Column_Header = Excel_data.get("Agency_Search_Column_Header");
		String reset = Excel_data.get("reset");
		String BLNumber_Header = Excel_data.get("BLNumber_Header");
		String Pol_Header = Excel_data.get("Pol_Header");

		navigateUrl(driver, url);

		
		Extent_Start(testcase_Name, test, test1);

		String mater_Bl_DD=String.format(DropDown_Select, bill_NO);

		LRP_Login(driver, username, password);

		verifyMainMenu(driver);

	
		Step_Start(1, "switch the agency and .open the  Agency configuration module ", test, test1);

		SwitchProfile(driver, agencyUser);

	// Agency Configuration
	Extent_cal(test, test1, module_AgencyConfiguration);

	List<Boolean> newlyAdded =setAgencyConfiguration(driver, module_AgencyConfiguration, Agency_Search_Column_Header, Attribute_Search_Column_Header, conditionFilter, agencyUser, attribute, agencyConfig_Description, value);


		Step_Start(20, "open the Import Documentation and  Retrieve the  bill using tool bar search", test, test1);	

		moduleNavigate(driver, module_Search_Data);
		

		if(BL_Retrieve_Option.equals("By Service")) {
		
			newButton(driver);
			
			waitForElement(driver, ServiceInput_IMD);
			sendKeys(driver, ServiceInput_IMD, Service);
	
			if(!Vessel.equals("")) {
				waitForElement(driver, grid_vesselcode_IMP_DOC);
				sendKeys(driver, grid_vesselcode_IMP_DOC, Vessel);
			}
			if(!Voyage.equals("")) {
				waitForElement(driver, grid_voyagecode_IMP_DOC);
				sendKeys(driver, grid_voyagecode_IMP_DOC, Voyage);
			}
			if(!Bound.equals("")) {
				waitForElement(driver, grid_bound_IMP_DOC);
				sendKeys(driver, grid_bound_IMP_DOC, Bound);
			}
			if(!Port.equals("")) {
				scrollUsingElement(driver, grid_scroll);
				horizontalscroll(driver, grid_scroll, 100);
				waitForElement(driver, grid_portcodeIMP_DOC);
				sendKeys(driver, grid_portcodeIMP_DOC, Port);
			}
			if(!Terminal.equals("")) {
				waitForElement(driver, grid_scroll);
				scrollUsingElement(driver, grid_scroll);
				horizontalscroll(driver, grid_scroll, 500);
				click1(driver,grid_terminal_IMP_DOC);
				sendKeys(driver, grid_terminal_IMP_DOC, Terminal);
			}
			waitForElement(driver, Select_Service_Details);
			click(driver, Select_Service_Details);
			
			waitForElement(driver, grid_selectbtn_IMP_DOC);
			click(driver, grid_selectbtn_IMP_DOC);
			
			scrollTop(driver);
			waitForElement(driver, POLSearch);
			safeclick(driver, POLSearch);
			
			twoColumnSearchWindow(driver, Pol_Header, conditionFilter, POL_Loction);
	
			waitForElement(driver, all_Dropdown_1_IMD);
			click(driver, all_Dropdown_1_IMD);
			
			String select_All_Dropdown_1_Option=String.format(all_Dropdown_1_Option_IMD, all_Dropdown_1);
			waitForElement(driver, select_All_Dropdown_1_Option);
			click(driver, select_All_Dropdown_1_Option);
			
			waitForElement(driver, all_Dropdown_2_IMD);
			click(driver, all_Dropdown_2_IMD);
			
			String select_All_Dropdown_2_Option=String.format(all_Dropdown_2_Option_IMD, all_Dropdown_2);
			waitForElement(driver, select_All_Dropdown_2_Option);
			click(driver, select_All_Dropdown_2_Option);
			
			waitForElement(driver, show_BL_Button_IMD);
			safeclick(driver, show_BL_Button_IMD);
			
			waitForElement(driver, BL_SearchButton_IMP_DOC);
			click(driver, BL_SearchButton_IMP_DOC);
	
			twoColumnSearchWindow(driver, BLNumber_Header, conditionFilter, bill_NO);


		}else if(BL_Retrieve_Option.equals("By BL")) {
			click(driver, SearchButton_Toolbar);
			waitForElement(driver, SearchButton_Toolbar);
	
			globalValueSearchWindow(driver, dropdownCondition, Select_search_value_import, bill_NO, "", "", "", "");
	
		}

		
		Step_End(20, "open the Import Documentation and  Retrieve the  bill using tool bar search", test, test1);

		Extent_call(test, test1, "clicking the house button");
		Step_Start(21, "after retrieve the bl ,Master and House Bl button has available then click the house button.", test, test1);

		
		waitForElement(driver, House_Button_Imp_DOC);
		click(driver, House_Button_Imp_DOC);

		Step_End(21, "after retrieve the bl ,Master and House Bl button has available then click the house button.", test, test1);

		
		Step_Start(22, "Enter the HouseblNo and click the add in HBL updation Tab", test, test1);
		waitForElement(driver, HBL_Commodity_Table_Row);

		List<String> house_Bl_Input = splitAndExpand(house_Bl_Data);
		List<Map<String, String>> table_data_Commodity = getTableData(driver, HBL_Commodity_Table_Header, HBL_Commodity_Table_Row);
		
		List<String> container_numbers = getValuesByHeader(table_data_Commodity, "Container No");
		for(int  i=0;i<container_numbers.size();i++) {
			
			String house_BL=house_Bl_Input.get(i);
			
		Step_End(22, "Enter the HouseblNo and click the add in HBL updation Tab", test, test1);

		if(!house_BL.equals("")) {
		if(!house_BL.equals(" ") ) {
		waitForElement(driver, House_BL_Field);
		click(driver, House_BL_Field);
		sendKeys(driver, House_BL_Field, house_BL);
		waitForElement(driver, Add_House_BL_Button);
		click(driver, Add_House_BL_Button);
		waitForElement(driver, hbl_Label);
		click(driver, hbl_Label);
		String DropDown_Select_DD=String.format(hbl_Label_Options, house_BL);

		click(driver, DropDown_Select_DD);
		Step_End(4, "Seleccting the house bl number from the dropdown", test, test1);
		
		}
		
		}
		Step_Start(5, "clicking the checkbox", test, test1);
		String check_Box = String.format(container_Check_Box, i+1);
		
		waitForElement(driver, check_Box);
		checkBox(driver, check_Box, HBL_Check_Box_Status);
		
		Step_End(5, "clicking the checkbox", test, test1);
		Step_Start(6, "clicking the package add button", test, test1);
		waitForElement(driver, Package_Add_Button);
		click(driver, Package_Add_Button);
		Step_End(6, "clicking the package add button", test, test1);
		}
		
		
		scrollTop(driver);
		waitForElement(driver, BL_status_IMP_DOC);
		String actual_Master_BL_Status1=getText(driver, BL_status_IMP_DOC);
		
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(26, "save the import documentation.", test, test1);
		Step_Start(27, "system has validate -Import Documentation is saved.Ok", test, test1);
		
		
		if(actual_Master_BL_Status1.equals(master_BL_Status)) {
			
			waitForPopup(driver, popup_Message, saved_Popup_IMD);
				String actualPopup=getText(driver, popup_Message);
				if(actualPopup.equals(saved_Popup_IMD)) {
					System.out.println("Matched || Expected Popup :"+saved_Popup_IMD +" || Actual Popup : "+actualPopup);
					Extent_pass(driver, "Matched || Expected Popup :"+saved_Popup_IMD +" || Actual Popup : "+actualPopup, test, test1);
					click(driver, popup_Message_Ok_Button);
				}else {

					System.out.println("Not Matched || Expected Popup :"+saved_Popup_IMD +" || Actual Popup : "+actualPopup);
					Extent_fail(driver, "Not Matched || Expected Popup :"+saved_Popup_IMD +" || Actual Popup : "+actualPopup, test, test1);

				}

		}else {
		waitForPopup(driver, popup_Message, updatedPopup);
			String actualPopup=getText(driver, popup_Message);
			if(actualPopup.equals(updatedPopup)) {
				System.out.println("Matched || Expected Popup :"+updatedPopup +" || Actual Popup : "+actualPopup);
				Extent_pass(driver, "Matched || Expected Popup :"+updatedPopup +" || Actual Popup : "+actualPopup, test, test1);
				click(driver, popup_Message_Ok_Button);
			}else {

				System.out.println("Not Matched || Expected Popup :"+updatedPopup +" || Actual Popup : "+actualPopup);
				Extent_fail(driver, "Not Matched || Expected Popup :"+updatedPopup +" || Actual Popup : "+actualPopup, test, test1);

			}
		}
		
		
		Step_Start(7, "Selecting the maste bl number from the dropdown", test, test1);
		waitForElement(driver, HBL_No_DropDown);
		click(driver, HBL_No_DropDown);
		click(driver, mater_Bl_DD);
		Step_End(7, "Selecting the maste bl number from the dropdown", test, test1);
		Step_Start(8, "verifying whether the details were not showing in the table", test, test1);

		Extent_call(test, test1, "clicking the collect charges tab");
		waitForElement(driver, Collect_Charges_Tab);
		click(driver, Collect_Charges_Tab);
		waitForDisplay(driver, Collect_Charges_Table_Row);
		if(verifyElementHasNoText(driver, Collect_Charges_Table_Row)) {
			System.out.println("Expected : collect charges details Should not show || Actual : collect charges details has not shown");
			Extent_pass(driver, "Expected : collect charges details Should not show || Actual : collect charges details has not shown", test, test1);
		}else {
			System.out.println("Expected : collect charges details Should not show || Actual : collect charges details has shown");
			Extent_fail(driver, "Expected : collect charges details Should not show || Actual : collect charges details has shown", test, test1);
		}
		
		Step_End(8, "verifying whether the details were not showing in the table", test, test1);

		List<Map<String, String>> collect_Charges_Data = getTableData(driver, Collect_Charges_Table_Header, Collect_Charges_Table_Row);
		List<String> charges_table_headers = splitAndExpand(collect_charges_header);
		
		String charges_table = TableDataForReport(driver, collect_Charges_Data, tablename, charges_table_headers);
		
		Extent_pass(driver,"Matched || Expected : \n"+ "<pre>" +charges_table + "</pre>" +"|| Actual : \n"+ "<pre>" +charges_table+ "</pre>"  , test, test1);
		Step_Start(22, "click the delete icon and system has validate( Do you want to delete import documentation ?YES or NO)", test, test1);
		
		scrollTop(driver);

		if(wantToDelete.equalsIgnoreCase("Yes")){

		Step_Start(29, "i.once saved the import documentation  new ,search,edit and delete icon has shown in tool bar", test, test1);
		
		waitForElement(driver, Delete_button_toolBar);
		Step_End(29, "i.once saved the import documentation  new ,search,edit and delete icon has shown in tool bar", test, test1);
		Step_Start(30, "ii.click the delete icon and system has validate( Do you want to delete import documentation )?\r\n"
				+ "YES or N0  ", test, test1);
		click(driver, Delete_button_toolBar);

		waitForPopup(driver, popup_Message, wantToDelete_Popup_IMD);
			String actualPopup_WantToDelete=getText(driver, popup_Message);
			if(actualPopup_WantToDelete.equals(wantToDelete_Popup_IMD)) {
				System.out.println("Matched || Expected Popup :"+wantToDelete_Popup_IMD +" || Actual Popup : "+actualPopup_WantToDelete);
				Extent_pass(driver, "Matched || Expected Popup :"+wantToDelete_Popup_IMD +" || Actual Popup : "+actualPopup_WantToDelete, test, test1);
				click(driver, popup_Message_Yes_Button);
			}else {

				System.out.println("Not Matched || Expected Popup :"+wantToDelete_Popup_IMD +" || Actual Popup : "+actualPopup_WantToDelete);
				Extent_fail(driver, "Not Matched || Expected Popup :"+wantToDelete_Popup_IMD +" || Actual Popup : "+actualPopup_WantToDelete, test, test1);

			}
			
			Step_End(30, "ii.click the delete icon and system has validate( Do you want to delete import documentation )?\r\n"
					+ "YES or N0  ", test, test1);
			Step_Start(31, "iii.click the yes and system has validate import documentation is deleted .", test, test1);

			waitForPopup(driver, popup_Message, deleted_Popup_IMD);
			String actualPopup_Deleted=getText(driver, popup_Message);
			if(actualPopup_Deleted.equals(deleted_Popup_IMD)) {
				System.out.println("Matched || Expected Popup :"+deleted_Popup_IMD +" || Actual Popup : "+actualPopup_Deleted);
				Extent_pass(driver, "Matched || Expected Popup :"+deleted_Popup_IMD +" || Actual Popup : "+actualPopup_Deleted, test, test1);
				click(driver, popup_Message_Ok_Button);
			}else {

				System.out.println("Not Matched || Expected Popup :"+deleted_Popup_IMD +" || Actual Popup : "+actualPopup_Deleted);
				Extent_fail(driver, "Not Matched || Expected Popup :"+deleted_Popup_IMD +" || Actual Popup : "+actualPopup_Deleted, test, test1);

			}
		}
		Step_Start(32, "Go to Agency configuration module", test, test1);

		// Agency Configuration
		Extent_cal(test, test1, module_AgencyConfiguration);

		reSetAgencyConfiguration(driver, module_AgencyConfiguration, Agency_Search_Column_Header, attribute, conditionFilter, agencyUser, agencyConfig_Description, defaultValue, newlyAdded, reset);	

		Extent_completed(testcase_Name, test, test1);
	}
}
