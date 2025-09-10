package LRP_Import_Documentation_Scripts;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;


import locators.ImportDocumentation_Locators;

public class TC_Import_Documentation_SC049 extends Keywords {

	public void Import_Documentation_SC049(WebDriver driver, ExtentTest test, ExtentTest test1,
			String selected_dataset,Map<String, String> Excel_data,String url) {
		String testcase_Name="TC_Import_Documentation_SC049";
		
		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String ImportDocumentationModule = Excel_data.get("ImportDocumentationModule");
		String BL_Condition = Excel_data.get("BL_Condition");
		String BL_Num = Excel_data.get("BL_Num");
		String Export_Agency = Excel_data.get("Export_Agency");
		String Manifest_Module = Excel_data.get("Manifest_Module");
		String Corection_Type_Option = Excel_data.get("Corection_Type_Option");
		String Charge_Code_Input = Excel_data.get("Charge_Code_Input");
		String Base_Rate_Unit_Input = Excel_data.get("Base_Rate_Unit_Input");
		String Curency_Code_Input = Excel_data.get("Curency_Code_Input");
		String Equip_Type_Input = Excel_data.get("Equip_Type_Input");
		String Base_Rate_Inpput = Excel_data.get("Base_Rate_Inpput");
		String Amount_Input = Excel_data.get("Amount_Input");
		String PayBY_Input = Excel_data.get("PayBY_Input");
		String Payment_Mode_Input = Excel_data.get("Payment_Mode_Input");
		String MCN_Remarks_Input = Excel_data.get("MCN_Remarks_Input");
		String MCN_Popup_Msg = Excel_data.get("MCN_Popup_Msg");
		String MCN_Approved_msg = Excel_data.get("MCN_Approved_msg");
		String Refresh_Popup_Msg = Excel_data.get("Refresh_Popup_Msg");
		String Updated_Popup_Msg = Excel_data.get("Updated_Popup_Msg");
		String Table_Headers = Excel_data.get("ID_Charges_Table_Headers");
		String Table_Name = Excel_data.get("Collect_Chareges_Table_Name");
		String Green_Color = Excel_data.get("Green_Color");
		String Terminal = Excel_data.get("Terminal");
		String Label_Select_1 = Excel_data.get("Label_Select_1");
		String Label_Select_2 = Excel_data.get("Label_Select_2");
		String Local_Check_Box_Select = Excel_data.get("Local_Check_Box_Select");
		String Transhipment_Check_Box_Select = Excel_data.get("Transhipment_Check_Box_Select");
		String BL_Retrive_Option=Excel_data.get("BL_Retrive_Option");
		String Port = Excel_data.get("Portcode");
		String Service = Excel_data.get("Service");
		String Vessel = Excel_data.get("Vessel");
		String Voyage = Excel_data.get("Voyage");
		String Bound = Excel_data.get("Bound");
		String Remove_Charge_perform = Excel_data.get("Remove_Charge_perform");
		String equipment_id = Excel_data.get("equipment_id");
		String charge_code = Excel_data.get("charge_code_Remove");
		String NewImportDocumentationPopup = Excel_data.get("NewImportDocumentationPopup");
		String pol_Value = Excel_data.get("pol_Value");
		String Condition_Filter = Excel_data.get("Condition_Filter");
		String Import_Documentation_delete_perform = Excel_data.get("Import_Documentation_delete_perform");
		String select_Option_1 = String.format(DropDown_Select, Label_Select_1);
		String select_Option_2 = String.format(DropDown_Select, Label_Select_2);
		
		String status_input_show=Excel_data.get("status_input_show");

		String ImportDoc_Select_Type1=Excel_data.get("ImportDoc_Select_Type1");
		String ImportDoc_Select_Type2=Excel_data.get("ImportDoc_Select_Type2");
		String ImportDoc_Select_Type3=Excel_data.get("ImportDoc_Select_Type3");
		String ImportDoc_Select_Value2=Excel_data.get("ImportDoc_Select_Value2");
		String ImportDoc_Select_Value3=Excel_data.get("ImportDoc_Select_Value3");
		
		String ChargeCode_Header=Excel_data.get("ChargeCode_Header");
		String BaseRate_Unit_Header=Excel_data.get("BaseRate_Unit_Header");
		String Currency_Code_Header=Excel_data.get("Currency_Code_Header");

		String POL_Search_Header=Excel_data.get("POL_Search_Header");
		String BL_Number_Header=Excel_data.get("BL_Number_Header");
		
		
		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);
		verifyMainMenu(driver);
		SwitchProfile(driver, AgencyUser);
		Step_Start(1, "open the import documentaiton module.", test, test1);

		moduleNavigate(driver, ImportDocumentationModule);
		Step_End(1, "open the import documentaiton module.", test, test1);

		Step_Start(2, "load the bl in import documentation module.", test, test1);
		
		if(BL_Retrive_Option.equalsIgnoreCase("By_BL")) {
			waitForDisplay(driver, NewButton_ToolBar);
			if( IsElementEnabled(driver, NewButton_ToolBar)) {
				click(driver, NewButton_ToolBar);
				waitForPopup(driver, popup_Message, NewImportDocumentationPopup);
				String NewImportDocumentation=getText(driver, popup_Message).trim();
				if (NewImportDocumentationPopup.equals(NewImportDocumentation)) {
					System.out.println("Matched || Expected Popup was : " + NewImportDocumentationPopup + " || Actual Popup was : " + NewImportDocumentation);
					Extent_pass(driver, "Matched || Expected Popup was : " + NewImportDocumentationPopup + " || Actual Popup was : " + NewImportDocumentation, test,test1);
					safeclick(driver, popup_Message_Yes_Button);
				} else {
					System.out.println("NotMatched || Expected Popup was : " + NewImportDocumentationPopup + " || Actual Popup was : " + NewImportDocumentation);
					Extent_fail(driver, "NotMatched || Expected Popup was : " + NewImportDocumentationPopup + " || Actual Popup was : " + NewImportDocumentation,test, test1);
				}
			}
			waitForDisplay(driver, cancel_Common_btn);
			if(isClickable(driver, cancel_Common_btn)) {
				click(driver, cancel_Common_btn);
			}
			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);
			Step_Start(3, "Load the BL in search field ", test, test1);

			globalValueSearchWindow(driver, BL_Condition, ImportDoc_Select_Type1, BL_Num, ImportDoc_Select_Type2, ImportDoc_Select_Value2, ImportDoc_Select_Type3, ImportDoc_Select_Value3);

			Step_End(2, "Open the import documentation module click on search field and enter the BL no", test, test1);
			Step_End(3, "Load the BL in search field ", test, test1);

			Step_Start(4, "All datas has to be shown ", test, test1);
		
			waitForDisplay(driver, BL_status_IMP_DOC);
			String BL_Value=getText(driver, BL_status_IMP_DOC);
			if(!BL_Value.equalsIgnoreCase("NEW")) {
				System.out.println("Expected : Given BL should be in 'SAVED' Status || Actual : Given BL is in 'SAVED' Mode ");
				Extent_pass(driver, "Expected : Given BL should be in 'SAVED' Status || Actual : Given BL is in 'SAVED' Mode ", test, test1);
			}else {
				scrollTop(driver);
				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);
				waitForPopup(driver, popup_Message,"Import Documentation Saved");
				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
			}
			
		}else if(BL_Retrive_Option.equalsIgnoreCase("By_Service")) {
			waitForDisplay(driver, NewButton_ToolBar);
			if(IsElementEnabled(driver, NewButton_ToolBar)) {
				click(driver, NewButton_ToolBar);
				waitForPopup(driver, popup_Message, NewImportDocumentationPopup);
				String NewImportDocumentation=getText(driver, popup_Message).trim();
				if (NewImportDocumentationPopup.equals(NewImportDocumentation)) {
					System.out.println("Matched || Expected Popup was : " + NewImportDocumentationPopup + " || Actual Popup was : " + NewImportDocumentation);
					Extent_pass(driver, "Matched || Expected Popup was : " + NewImportDocumentationPopup + " || Actual Popup was : " + NewImportDocumentation, test,test1);
					safeclick(driver, popup_Message_Yes_Button);
				} else {
					System.out.println("NotMatched || Expected Popup was : " + NewImportDocumentationPopup + " || Actual Popup was : " + NewImportDocumentation);
					Extent_fail(driver, "NotMatched || Expected Popup was : " + NewImportDocumentationPopup + " || Actual Popup was : " + NewImportDocumentation,test, test1);
				}
			}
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
			if(!pol_Value.equals("")) {
				waitForElement(driver, POLSearch);
				jsClick(driver, POLSearch);
				
				twoColumnMultipleSearchWindow(driver, POL_Search_Header, Condition_Filter, pol_Value);
			}

			waitForElement(driver, slection_Label_1);
			click(driver, slection_Label_1);
			
			waitForElement(driver, select_Option_1);
			click(driver, select_Option_1);
			
			waitForElement(driver, slection_Label_2);
			click(driver, slection_Label_2);
			
			waitForElement(driver, select_Option_2);
			click(driver, select_Option_2);
			
			waitForElement(driver, Show_BL_Button);
			click(driver, Show_BL_Button);
			
			waitForElement(driver, Local_Check_Box);
			checkBox(driver, Local_Check_Box, Local_Check_Box_Select);		
			waitForElement(driver, Transhipment_Check_Box);
			checkBox(driver, Transhipment_Check_Box, Transhipment_Check_Box_Select);

			waitForElement(driver, BL_SearchButton_IMP_DOC);
			click(driver, BL_SearchButton_IMP_DOC);
			
			twoColumnMultipleSearchWindow(driver, BL_Number_Header, Condition_Filter, BL_Num);	
			
			waitForDisplay(driver, BL_status_IMP_DOC);
			String BL_Value=getText(driver, BL_status_IMP_DOC);
			if(!BL_Value.equalsIgnoreCase("NEW")) {
				System.out.println("Expected : Given BL should be in 'SAVED' Status || Actual : Given BL is in 'SAVED' Mode ");
				Extent_pass(driver, "Expected : Given BL should be in 'SAVED' Status || Actual : Given BL is in 'SAVED' Mode ", test, test1);
			}else {
				scrollTop(driver);
				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);
				waitForPopup(driver, popup_Message,"Import Documentation Saved");
				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
			}
		}
	
		
		Step_End(3, "bl has saved in import documentation.", test, test1);

		Step_Start(4, "switch to the export agency", test, test1);

		SwitchProfile(driver, Export_Agency);

		Step_End(4, "switch to the export agency", test, test1);

		Step_Start(5, "open the manifest correction notes module (MCN)", test, test1);

		moduleNavigate(driver, Manifest_Module);
		Step_End(5, "open the manifest correction notes module (MCN)", test, test1);

		Step_Start(6, "select the multi correction in correction type field", test, test1);

		waitForElement(driver, Corection_Type_DropDown);
		click(driver, Corection_Type_DropDown);

		formatLocatorClick(driver, correctionType_MCN, Corection_Type_Option);
		Step_End(6, "select the multi correction in correction type field", test, test1);

		Step_Start(7, "load the same bl in bl search field", test, test1);
		waitForElement(driver, BL_Search_Button);
		click(driver, BL_Search_Button);
		
		globalValueSearchWindow(driver, BL_Condition, ImportDoc_Select_Type1, BL_Num, ImportDoc_Select_Type2, ImportDoc_Select_Value2, ImportDoc_Select_Type3, ImportDoc_Select_Value3);

		Step_End(7, "load the same bl in bl search field", test, test1);

		Step_Start(8, "datas fetched all the tabs", test, test1);
		
		waitForPopup(driver, popup_Message_Yes_Button, "Import Documentation has been done for this BL. Do you want to continue ?");
		waitForElement(driver, popup_Message_Yes_Button);
		click(driver, popup_Message_Yes_Button);
		Step_End(8, "datas fetched all the tabs", test, test1);

		Step_Start(9, "go to the charge tab", test, test1);

		waitForElement(driver, Manifest_Charges_Tab);
		click(driver, Manifest_Charges_Tab);
		Step_End(9, "go to the charge tab", test, test1);
				
		if(Remove_Charge_perform.equalsIgnoreCase("YES")) {
			List<String> datas = splitAndExpand(charge_code);
			List<String> datas1 = splitAndExpand(equipment_id);
			for (int i=0 ;i<datas.size();i++) {
				
				String remove_select = String.format(ImportDocumentation_Locators.remove_code, datas1.get(i),datas.get(i));
				waitForElement(driver, remove_select);
				click(driver, remove_select);
				waitForElement(driver, Mcn_remove_btn);
				click(driver, Mcn_remove_btn);
				waitForElement(driver, remove_select);
			}
		}
		
		Step_Start(10, "enter the charge code in charge field", test, test1);
		
		
		List<String> datas = splitAndExpand(Charge_Code_Input);
		List<String> datas1 = splitAndExpand(Base_Rate_Unit_Input);
		List<String> datas11 = splitAndExpand(Curency_Code_Input);
		List<String> datas12 = splitAndExpand(Equip_Type_Input);
		List<String> datas13 = splitAndExpand(Base_Rate_Inpput);
		List<String> datas14 = splitAndExpand(Payment_Mode_Input);
		List<String> datas15 = splitAndExpand(Amount_Input);
		List<String> datas16 = splitAndExpand(PayBY_Input);
		
		for (int i=0 ;i<datas.size();i++) {
		waitForElement(driver, Charge_Code_Search);
		click(driver, Charge_Code_Search);
		
		twoColumnMultipleSearchWindow(driver, ChargeCode_Header, Condition_Filter, datas.get(i));					

		Step_End(10, "enter the charge code in charge field", test, test1);

		Step_Start(11, "enter the base rate unit in base rate unit field", test, test1);
		waitForElement(driver, Base_Rate_Unit_Search_MCN);
		click(driver, Base_Rate_Unit_Search_MCN);
		
		twoColumnMultipleSearchWindow(driver, BaseRate_Unit_Header, Condition_Filter, datas1.get(i));	

		Step_End(11, "enter the base rate unit in base rate unit field", test, test1);

		Step_Start(12, "enter the currency in currency field.", test, test1);
		waitForElement(driver, Currency_Search);
		click(driver, Currency_Search);
		
		twoColumnMultipleSearchWindow(driver, Currency_Code_Header, Condition_Filter, datas11.get(i));	

		Step_End(12, "enter the currency in currency field.", test, test1);

		Step_Start(13, "select  the Eqp type in Egp type dropdown field", test, test1);

		waitForElement(driver, Eqp_Type_Dropdown);
		click(driver, Eqp_Type_Dropdown);
		formatLocatorClick(driver, DropDown_Select, datas12.get(i));
		Step_End(13, "select  the Eqp type in Egp type dropdown field", test, test1);

		Step_Start(14, "rate refno field datas automatically feteched once select the eqp type", test, test1);
		Step_End(14, "rate refno field datas automatically feteched once select the eqp type", test, test1);

		Step_Start(15, "enter the base rate", test, test1);
		waitForElement(driver, Base_Rate_Field);
		Newclear(driver, Base_Rate_Field);
		sendKeys(driver, Base_Rate_Field, datas13.get(i));
		Step_End(15, "enter the base rate", test, test1);

		Step_Start(16, "base rate quantity automactically feteched the base rate quantity field", test, test1);
		Step_End(16, "base rate quantity automactically feteched the base rate quantity field", test, test1);

		Step_Start(17, "payment mode dropdown field -prepaid,collect and payat ", test, test1);

		waitForElement(driver, Payment_Mode_Dropdown);
		click(driver, Payment_Mode_Dropdown);
		formatLocatorClick(driver, DropDown_Select, datas14.get(i));
		Step_End(17, "payment mode dropdown field -prepaid,collect and payat ", test, test1);

		Step_Start(18, "select the collect ", test, test1);

		Step_End(18, "select the collect ", test, test1);

		Step_Start(19, "pay location field automaticaly fetched", test, test1);

		Step_End(19, "pay location field automaticaly fetched", test, test1);

		Step_Start(20, "amount field automatically amount has shown based on base rate and quantity", test, test1);
		waitForElement(driver, Amount_Field);
		clear(driver, Amount_Field);
		sendKeys(driver, Amount_Field, datas15.get(i));
		Step_End(20, "amount field automatically amount has shown based on base rate and quantity", test, test1);

		Step_Start(21, "Pay by Drop down fied CN/NT has shown", test, test1);
		waitForElement(driver, PayBy_Dropdown);
		click(driver, PayBy_Dropdown);
		Step_End(21, "Pay by Drop down fied CN/NT has shown", test, test1);
		
		Step_Start(22, "select the CN", test, test1);
		formatLocatorClick(driver, DropDown_Select, datas16.get(i));
		Step_End(22, "select the CN", test, test1);

		Step_Start(23, "click the add button", test, test1);

		waitForElement(driver, Charges_Add_Button);
		click(driver, Charges_Add_Button);
}
		Step_End(23, "click the add button", test, test1);
		
		Step_Start(24, "details will be fected in the below grid", test, test1);
		Step_End(24, "details will be fected in the below grid", test, test1);

		Step_Start(25, "click the save button in tool bar", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		Step_End(25, "click the save button in tool bar", test, test1);

		Step_Start(26,
				"system has validate \n Do you want to save as Pending or Submit or Cancel for process? \n Pending---  \n Submit-- \n Cancel--button has enable",
				test, test1);

		waitForDisplay(driver, Manifest_Pending_Button);
		if (IsElementEnabled(driver, Manifest_Pending_Button)) {
			System.out.println("Expected Result : Pending Button Should be Enabled || Actual Result : Pending button is enabled ");
			Extent_pass(driver, "Expected Result : Pending Button Should be Enabled || Actual Result : Pending button is enabled ", test, test1);
		} else {
			System.out.println("Expected Result : Pending Button Should be Enabled || Actual Result : Pending button is disabled ");
			Extent_fail(driver, "Expected Result : Pending Button Should be Enabled || Actual Result : Pending button is disabled ", test, test1);
		}
		waitForDisplay(driver, Manifest_Submit_Button);
		if (IsElementEnabled(driver, Manifest_Submit_Button)) {
			System.out.println("Expected Result : Submit Button Should be Enabled || Actual Result : Submit button is enabled ");
			Extent_pass(driver, "Expected Result : Submit Button Should be Enabled || Actual Result : Submit button is enabled ", test, test1);
		} else {
			System.out.println("Expected Result : Submit Button Should be Enabled || Actual Result : Submit button is disabled ");
			Extent_fail(driver, "Expected Result : Submit Button Should be Enabled || Actual Result : Submit button is disabled ", test, test1);
		}
		waitForDisplay(driver, Manifest_Cancel_Button);
		if (IsElementEnabled(driver, Manifest_Cancel_Button)) {
			System.out.println("Expected Result : Cancel Button Should be Enabled || Actual Result : Cancel button is enabled ");
			Extent_pass(driver, "Expected Result : Cancel Button Should be Enabled || Actual Result : Cancel button is enabled ", test, test1);
		} else {
			System.out.println("Expected Result : Cancel Button Should be Enabled || Actual Result : Cancel button is disabled ");
			Extent_fail(driver, "Expected Result : Cancel Button Should be Enabled || Actual Result : Cancel button is disabled ", test, test1);
		}
		Step_End(26,
				"system has validate \\n Do you want to save as Pending or Submit or Cancel for process? \\n Pending---  \\n Submit-- \\n Cancel--button has enable",
				test, test1);

		Step_Start(27, "click the submit button", test, test1);

		waitForElement(driver, Manifest_Submit_Button);
		click(driver, Manifest_Submit_Button);
		Step_End(27, "click the submit button", test, test1);

		Step_Start(28, "system will popluate the mcn remarks window", test, test1);

		waitForElement(driver, Remarks_Field);
		Step_End(28, "system will popluate the mcn remarks window", test, test1);

		Step_Start(29, "enter the remarks ---click the okay button", test, test1);

		sendKeys(driver, Remarks_Field, MCN_Remarks_Input);

		click(driver, Remarks_OK_Button);
		Step_End(29, "enter the remarks ---click the okay button", test, test1);

		Step_Start(30,
				"System has validate -MCN is moved to FINAL PORT AGENCY for their approval and acceptance OK button",
				test, test1);
		waitForPopup(driver, popup_Message,"MCN is moved to FINAL PORT AGENCY");

		Step_End(30,
				"System has validate -MCN is moved to FINAL PORT AGENCY for their approval and acceptance OK button",
				test, test1);

		Step_Start(31, "click the ok", test, test1);
		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);
		Step_End(31, "click the ok", test, test1);

		Step_Start(32, "switch to import agency", test, test1);

		waitForElement(driver, Mail_Cancel_button);
		click(driver, Mail_Cancel_button);

		SwitchProfile(driver, AgencyUser);
		Step_End(32, "switch to import agency", test, test1);

		Step_Start(33, "open the manifest correction notes module", test, test1);
		moduleNavigate(driver, Manifest_Module);
		
		Step_End(33, "open the manifest correction notes module", test, test1);

		Step_Start(34, "load the bill in tool bar search", test, test1);

		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);
				
		waitForElement(driver, type_Select1);
		selectByText(driver, type_Select1, ImportDoc_Select_Type1);
		waitForElement(driver, globalSearch_Condition_Dropdown1);
		selectByText(driver, globalSearch_Condition_Dropdown1, BL_Condition);
		
		waitForElement(driver, globalSearch_InputTextfield1);
		sendKeys(driver, globalSearch_InputTextfield1, BL_Num);
		
		click(driver, globalSearch_Frame_SearchButton);
		Step_End(34, "load the bill in tool bar search", test, test1);
		waitForElement(driver, status_input_IMP_DOC);
		sendKeys(driver, status_input_IMP_DOC, status_input_show);
		
		Step_Start(35, "click the edit button", test, test1);
		waitForElement(driver, retrivedGlobalValue);
		click(driver, retrivedGlobalValue);
		waitForElement(driver, SelectButton);
		click(driver, SelectButton);
		
		Step_End(34, "load the bill in tool bar search", test, test1);
		
		Step_Start(35, "click the edit button", test, test1);

		Step_End(35, "click the edit button", test, test1);

		Step_Start(36, "system go to status tab accept and reject button has enable", test, test1);
		Step_End(36, "system go to status tab accept and reject button has enable", test, test1);

		Step_Start(37, "click the accept button", test, test1);
		Step_End(37, "click the accept button", test, test1);

		Step_Start(38,
				"system has validate -Do you want to accept this MCN ?YES NO button has enable click the yes button",
				test, test1);
		Step_End(38,
				"system has validate -Do you want to accept this MCN ?YES NO button has enable click the yes button",
				test, test1);

		Step_Start(39, "system has validate the ACCEPTED", test, test1);
		Step_End(39, "system has validate the ACCEPTED", test, test1);

		Step_Start(40, "click the edit button in tool bar ", test, test1);
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		Step_End(40, "click the edit button in tool bar ", test, test1);
		Step_Start(41, "system go to the status tab", test, test1);
		Step_End(41, "system go to the status tab", test, test1);

		Step_Start(42, "Approve and Reject button has enable", test, test1);
		Step_End(42, "Approve and Reject button has enable", test, test1);

		Step_Start(43, "click the Approve button", test, test1);
		waitForElement(driver, Manifest_Approval_Button);
		click(driver, Manifest_Approval_Button);

		Step_End(43, "click the Approve button", test, test1);

		Step_Start(44, "Do you want to approve this MCN ?YES  NO", test, test1);

		waitForPopup(driver, popup_Message, MCN_Popup_Msg);
		String actual_MCN_Popup = getText(driver, popup_Message);
		if (MCN_Popup_Msg.trim().equals(actual_MCN_Popup.trim())) {
			System.out.println(
					"Matched || Expected Popup was : " + MCN_Popup_Msg + " || Actual Popup was : " + actual_MCN_Popup);
			Extent_pass(driver,
					"Matched || Expected Popup was : " + MCN_Popup_Msg + " || Actual Popup was : " + actual_MCN_Popup,
					test, test1);
			Step_End(44, "Do you want to approve this MCN ?YES  NO", test, test1);

			Step_Start(45, "click the yes", test, test1);

			click(driver, popup_Message_Yes_Button);
		} else {
			System.out.println("NotMatched || Expected Popup was : " + MCN_Popup_Msg + " || Actual Popup was : "
					+ actual_MCN_Popup);
			Extent_fail(driver, "NotMatched || Expected Popup was : " + MCN_Popup_Msg + " || Actual Popup was : "
					+ actual_MCN_Popup, test, test1);
		

		}
		Step_End(45, "click the yes", test, test1);

		Step_Start(46, "system wil popluat the window MCN approval Remarks enter the remarks click the ok", test,
				test1);

		waitForElement(driver, Remarks_Field);
		sendKeys(driver, Remarks_Field, MCN_Remarks_Input);
		click(driver, Remarks_OK_Button);
		Step_End(46, "system wil popluat the window MCN approval Remarks enter the remarks click the ok", test, test1);

		Step_Start(47, "system will popluate the validaiton --- MCN approved ", test, test1);

		waitForPopup(driver, popup_Message, MCN_Approved_msg);
		String actual_MCN_Approved_Popup = getText(driver, popup_Message);
		if (MCN_Approved_msg.equals(actual_MCN_Approved_Popup)) {
			System.out.println("Matched || Expected Popup was : " + MCN_Approved_msg + " || Actual Popup was : "
					+ actual_MCN_Approved_Popup);
			Extent_pass(driver, "Matched || Expected Popup was : " + MCN_Approved_msg + " || Actual Popup was : "
					+ actual_MCN_Approved_Popup, test, test1);
			click(driver, popup_Message_Ok_Button);
		} else {
			System.out.println("NotMatched || Expected Popup was : " + MCN_Approved_msg + " || Actual Popup was : "
					+ actual_MCN_Approved_Popup);
			Extent_fail(driver, "NotMatched || Expected Popup was : " + MCN_Approved_msg + " || Actual Popup was : "
					+ actual_MCN_Approved_Popup, test, test1);
		

		}
		waitForElement(driver, Mail_Cancel_button);
		click(driver, Mail_Cancel_button);
		Step_End(47, "system will popluate the validaiton --- MCN approved ", test, test1);

		Step_Start(48, "open the import documentation module ", test, test1);


		moduleNavigate(driver, ImportDocumentationModule);
		Step_End(48, "open the import documentation module ", test, test1);

		Step_Start(49, "load the bill", test, test1);
		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);
		
		globalValueSearchWindow(driver, BL_Condition, ImportDoc_Select_Type1, BL_Num, ImportDoc_Select_Type2, ImportDoc_Select_Value2, ImportDoc_Select_Type3, ImportDoc_Select_Value3);
		
		Step_End(49, "load the bill", test, test1);

		Step_Start(50, "for that bl -- the words \"(MCN Available )\" are shown  red color", test, test1);
		Step_End(50, "for that bl -- the words \"(MCN Available )\" are shown  red color", test, test1);

		Step_Start(51, "Click the Edit button in the toolbar search.", test, test1);

		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		Step_End(51, "Click the Edit button in the toolbar search.", test, test1);

		Step_Start(52,
				"The system will display the following validation message: \"MCN is available for this BL. Import documentation should be refreshed.\" Below are checkboxes: Refresh or Cancel",
				test, test1);

		waitForPopup(driver, Refresh_Popup,Refresh_Popup_Msg);
		String actual_Refresh_Popup = getText(driver, Refresh_Popup);
		if (Refresh_Popup_Msg.trim().equals(actual_Refresh_Popup.trim())) {
			System.out.println("Matched || Expected Popup was : " + Refresh_Popup_Msg + " || Actual Popup was : "
					+ actual_Refresh_Popup);
			Extent_pass(driver, "Matched || Expected Popup was : " + Refresh_Popup_Msg + " || Actual Popup was : "
					+ actual_Refresh_Popup, test, test1);
			Step_End(52,
					"The system will display the following validation message: \"MCN is available for this BL. Import documentation should be refreshed.\" Below are checkboxes: Refresh or Cancel",
					test, test1);

			Step_Start(53, "Click the Refresh button.", test, test1);

			click(driver, Refresh_Button);
		} else {
			System.out.println("NotMatched || Expected Popup was : " + Refresh_Popup_Msg + " || Actual Popup was : "
					+ actual_Refresh_Popup);
			Extent_fail(driver, "NotMatched || Expected Popup was : " + Refresh_Popup_Msg + " || Actual Popup was : "
					+ actual_Refresh_Popup, test, test1);
			

		}
		Step_End(53, "Click the Refresh button.", test, test1);

		Step_Start(54, "In the collect charge tab, added charge code has shown green color.", test, test1);

		waitForElement(driver, Collect_Charges_Tab);
		click(driver, Collect_Charges_Tab);
		scrollBottom(driver);
		verticalScroll(driver, Charges_Scroll, 1000);
		
		List<String> datast = splitAndExpand(Charge_Code_Input);
		for (int i=0 ;i<datas.size();i++) {
		
		
		String New_Added_row = String.format(ImportDocumentation_Locators.Newly_Added_row, datast.get(i));
		waitForElement(driver, New_Added_row);
		mouseOverToElement(driver, New_Added_row);
		String New_Row_color = getTextBackgroundColor(driver, New_Added_row);
		System.out.println("New_Green_Color : " + New_Row_color);
		String Act_Color=getColorName(New_Row_color);
		
		if (Green_Color.trim().equalsIgnoreCase(Act_Color.trim())) {
			System.out
					.println("Matched || The Newly Added Row Color Is Green and the color code is : " + Act_Color);
			Extent_pass(driver,
					"Matched || The Newly Added Row Color Is Green and the color code is : " + Act_Color, test,
					test1);
		} else {
			System.out.println(
					"Not Matched || The Newly Added Row Color Is Not Green and the color code is : " + Act_Color);
			Extent_fail(driver,
					"Not Matched || The Newly Added Row Color Is Not Green and the color code is : " + Act_Color,
					test, test1);
			
			
		}}
		Step_End(54, "In the collect charge tab, added charge code has shown green color.", test, test1);

		Step_Start(55, "Save the Import Documentation.", test, test1);

		scrollTop(driver);
		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);
		Step_End(55, "Save the Import Documentation.", test, test1);

		Step_Start(56, "once saved the import documentation system has validate import documentation is update.", test,
				test1);

		waitForPopup(driver, popup_Message, Updated_Popup_Msg);
		String actual_Updated_Popup = getText(driver, popup_Message);
		if (Updated_Popup_Msg.trim().equals(actual_Updated_Popup.trim())) {
			System.out.println("Matched || Expected Popup was : " + Updated_Popup_Msg + " || Actual Popup was : "
					+ actual_Updated_Popup);
			Extent_pass(driver, "Matched || Expected Popup was : " + Updated_Popup_Msg + " || Actual Popup was : "
					+ actual_Updated_Popup, test, test1);
			click(driver, popup_Message_Ok_Button);
		} else {
			System.out.println("NotMatched || Expected Popup was : " + Updated_Popup_Msg + " || Actual Popup was : "
					+ actual_Updated_Popup);
			Extent_fail(driver, "NotMatched || Expected Popup was : " + Updated_Popup_Msg + " || Actual Popup was : "
					+ actual_Updated_Popup, test, test1);
			

		}
		Step_End(56, "once saved the import documentation system has validate import documentation is update.", test,
				test1);

		Step_Start(57, "Verify  import documentation ,collect charges tab newly added charge code has shown from MCN.",
				test, test1);

		scrollBottom(driver);
		List<Map<String, String>> collect_Chareges_Tabledata = getTableData(driver, Collect_Charges_Table_Header,
				Collect_Charges_Table_Row);
		List<String> columnheader = splitAndExpand(Table_Headers);
		String ID_charges_Tabledata = TableDataForReport(driver, collect_Chareges_Tabledata, Table_Name, columnheader);
		List<String> datast1 = splitAndExpand(Charge_Code_Input);
		
		List<String> Mismatched_code=new ArrayList<String>();
		boolean Row_Added=true;
		for (int i=0 ;i<datas.size();i++) {
		
			String New_Added_row = String.format(ImportDocumentation_Locators.Newly_Added_row, datast1.get(i));
			waitForDisplay(driver, New_Added_row);
			if (!isdisplayed(driver, New_Added_row)) {
				Mismatched_code.add(datast1.get(i));
				Row_Added=false;
			}
		}
		
		Extent_pass(driver," Final Charge Table data was : \n" + "<pre>" + ID_charges_Tabledata + "</pre>",
				test, test1);
		if(Row_Added) {
			System.out.println("Expected Result : All the Newly Added Charges codes Should be shown in the Charges Tab || Actual : All the Newly Added Charges code shown in the Charges Tab");
			Extent_pass(driver, "Expected Result : All the Newly Added Charges codes Should be shown in the Charges Tab || Actual : All the Newly Added Charges code shown in the Charges Tab", test, test1);
		}else {
			System.out.println("Expected Result : All the Newly Added Charges codes Should be shown in the Charges Tab || Actual : All the Newly Added Charges codes are not shown in the Charges Tab || Missing Charges Codes List : "+Mismatched_code);
			Extent_fail(driver, "Expected Result : All the Newly Added Charges codes Should be shown in the Charges Tab || Actual : All the Newly Added Charges codes are not shown in the Charges Tab || Missing Charges Codes List : "+Mismatched_code, test, test1);
		}
		
		Step_End(57, "Verify  import documentation ,collect charges tab newly added charge code has shown from MCN.",
				test, test1);
		if(Import_Documentation_delete_perform.equalsIgnoreCase("YES")) {
			
			scrollTop(driver);
			waitForElement(driver, Delete_button_toolBar);
			safeclick(driver, Delete_button_toolBar);
			waitForPopup(driver, popup_Message, "Do you want to delete");

			waitForElement(driver, popup_Message_Yes_Button);
			safeclick(driver, popup_Message_Yes_Button);
			
			waitForElement(driver, popup_Message_Ok_Button);
			safeclick(driver, popup_Message_Ok_Button);
			
			}
			
			
		Extent_completed(testcase_Name, test, test1);

	}
}
