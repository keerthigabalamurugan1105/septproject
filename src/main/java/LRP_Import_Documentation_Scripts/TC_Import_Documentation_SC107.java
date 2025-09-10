package LRP_Import_Documentation_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Documentation_SC107 extends Keywords{

	public void Import_Documentation_SC107(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {
		String testcase_Name="TC_Import_Documentation_SC107";
		
		



		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String GlobalConfigurationModule = Excel_data.get("GlobalConfigurationModule");
		String GlobalValue = Excel_data.get("GlobalValue");
		String GlobalID = Excel_data.get("GlobalID");
		String ImportDocumentationModule = Excel_data.get("ImportDocumentationModule");
		String BL_Condition = Excel_data.get("BL_Condition");
		String SavedPopup = Excel_data.get("SavedPopup");
		String Manifest_Module = Excel_data.get("Manifest_Module");
		String Corection_Type_Option = Excel_data.get("Corection_Type_Option");
		String Customer_Type = Excel_data.get("Customer_Type");
		String Customer_Type_Option = Excel_data.get("Customer_Type_Option");
		String Customer = Excel_data.get("Customer_System_Code");
		String MCN_Status_Value = Excel_data.get("MCN_Status_Value");
		String MCN_Remarks_Input = Excel_data.get("MCN_Remarks_Input");
		String UpdatedPopup = Excel_data.get("UpdatedPopup");
		String Default_Value = Excel_data.get("Default_Value");
		String Globalsearch_MCN = Excel_data.get("Globalsearch_MCN");
		String GlobalsearchCustomer_MCN = Excel_data.get("GlobalsearchCustomer_MCN");
		String Service_Name = Excel_data.get("Service_Name");
		String vesselcode = Excel_data.get("vesselcode");
		String voyagecode = Excel_data.get("voyagecode");
		String bound = Excel_data.get("bound");
		String portcode = Excel_data.get("portcode");
		String terminal = Excel_data.get("terminal");
		String New_Import_Documentation = Excel_data.get("New_Import_Documentation");
		String BL_Retrive_Option = Excel_data.get("BL_Retrive_Option");
		String Select_Search_Type_Import_Doc = Excel_data.get("Select_Search_Type_Import_Doc");
		String bl_Number = Excel_data.get("bl_Number");
		String Delete_Perform = Excel_data.get("Delete_Perform");
		String pol_Value = Excel_data.get("pol_Value");
		String Label_Select_2 = Excel_data.get("Label_Select_2");
		String Label_Select_1 = Excel_data.get("Label_Select_1");
		String Condition = Excel_data.get("Condition");
		String Pol_Header = Excel_data.get("Pol_Header");
		String BLNumber_Header = Excel_data.get("BLNumber_Header");
		String Vessel_Name_Input = Excel_data.get("Vessel_Name_Input");
		String Vessel_Name_Search = Excel_data.get("Vessel_Name_Search");
		String Vessel_Code_Input = Excel_data.get("Vessel_Code_Input");
		String Vessel_Code_Search = Excel_data.get("Vessel_Code_Search");

		String select_Option_1 = String.format(DropDown_Select, Label_Select_1);
		String select_Option_2 = String.format(DropDown_Select, Label_Select_2);

		navigateUrl(driver, url);
		Extent_Start(testcase_Name, test, test1);
		LRP_Login(driver, Username, Password);
		verifyMainMenu(driver);

		SwitchProfile(driver, AgencyUser);


	    setGlobalConfiguration(driver, GlobalConfigurationModule, GlobalID, GlobalValue);
		
		moduleNavigate(driver, ImportDocumentationModule);

		if(BL_Retrive_Option.equalsIgnoreCase("By_BL")) {
			click(driver, SearchButton_Toolbar);
			waitForElement(driver, SearchButton_Toolbar );
			
			globalValueSearchWindow(driver, BL_Condition, Select_Search_Type_Import_Doc, bl_Number, Vessel_Code_Search, Vessel_Code_Input, Vessel_Name_Search, Vessel_Name_Input);

		}else if(BL_Retrive_Option.equalsIgnoreCase("By_Service")) {

			Step_Start(4, "Click the Home button", test, test1);
			waitForDisplay(driver, NewButton_ToolBar);
			if(IsElementEnabled(driver, NewButton_ToolBar)) {
				click(driver, NewButton_ToolBar);


				waitForPopup(driver, popup_Message, New_Import_Documentation);
				String new_import_documentation=getText(driver, popup_Message);
				if(new_import_documentation.equals(New_Import_Documentation)) {
					Extent_pass(driver, "Matched || Expected Pop up : "+new_import_documentation +" || Actual Pop up : "+New_Import_Documentation, test, test1);
					System.out.println("Matched || Expected Pop up : "+new_import_documentation +" || Actual Pop up : "+New_Import_Documentation);
				}else {
					Extent_fail(driver, "Not Matched || Expected Pop up : "+new_import_documentation +" || Actual Pop up : "+New_Import_Documentation, test, test1);
					System.out.println("Not Matched || Expected Pop up : "+new_import_documentation +" || Actual Pop up : "+New_Import_Documentation);
				}


				waitForElement(driver, popup_Message_Yes_Button);
				safeclick(driver, popup_Message_Yes_Button);
			}

			waitForElement(driver, ServiceInput_IMD);
			sendKeys(driver, ServiceInput_IMD, Service_Name);

			if(!vesselcode.equals("")) {
				waitForElement(driver, grid_vesselcode_IMP_DOC);
				sendKeys(driver, grid_vesselcode_IMP_DOC, vesselcode);
			}
			if(!voyagecode.equals("")) {
				waitForElement(driver, grid_voyagecode_IMP_DOC);
				sendKeys(driver, grid_voyagecode_IMP_DOC, voyagecode);
			}
			if(!bound.equals("")) {
				waitForElement(driver, grid_bound_IMP_DOC);
				sendKeys(driver, grid_bound_IMP_DOC, bound);
			}
			if(!portcode.equals("")) {
				scrollUsingElement(driver, grid_scroll);
				horizontalscroll(driver, grid_scroll, 100);
				waitForElement(driver, grid_portcodeIMP_DOC);
				sendKeys(driver, grid_portcodeIMP_DOC, portcode);
			}
			if(!terminal.equals("")) {
				waitForElement(driver, grid_scroll);
				scrollUsingElement(driver, grid_scroll);
				horizontalscroll(driver, grid_scroll, 500);
				click1(driver,grid_terminal_IMP_DOC);
				sendKeys(driver, grid_terminal_IMP_DOC, terminal);
			}
			waitForElement(driver, Select_Service_Details);
			click(driver, Select_Service_Details);
			
			waitForElement(driver, grid_selectbtn_IMP_DOC);
			click(driver, grid_selectbtn_IMP_DOC);

			scrollTop(driver);
			if(!pol_Value.equals("")) {
				waitForElement(driver, POLSearch);
				click(driver, POLSearch);
				twoColumnSearchWindow(driver, Pol_Header, Condition, pol_Value);

			}
			waitForElement(driver, slection_Label_1);
			click(driver, slection_Label_1);
			click(driver, select_Option_1);

			waitForElement(driver, slection_Label_2);
			click(driver, slection_Label_2);
			click(driver, select_Option_2);

			waitForElement(driver, Show_BL_Button);
			click(driver, Show_BL_Button);




			waitForElement(driver, BL_Number);
			String Get_BL_Number = getAttribute(driver, BL_Number,"value");
			System.out.println("Get_BL_Number:"+ Get_BL_Number);

			waitForElement(driver, BL_SearchButton_IMP_DOC);
			click(driver, BL_SearchButton_IMP_DOC);
			twoColumnSearchWindow(driver, BLNumber_Header, Condition, bl_Number);

		}
		Step_End(8, " open the  Import Documentation  and  Retrieve the  bill using tool bar search", test, test1);


		Step_Start(9, "import documentation has saved", test, test1);
		scrollTop(driver);
		waitForElement(driver, BL_status_IMP_DOC);
		String house_BL_Status = getText(driver, BL_status_IMP_DOC).trim();
		if (!house_BL_Status.equalsIgnoreCase("NEW")) {
			waitForElement(driver, Edit_Button_toolBar);
			click(driver, Edit_Button_toolBar);
		}


			
		waitForElement(driver, BL_status_IMP_DOC);
		String Get_BL_Status = getText(driver, BL_status_IMP_DOC);
		System.out.println("Get_BL_Status:"+ Get_BL_Status);
		
		if(!Get_BL_Status.equalsIgnoreCase("DRAFT")){
			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			safeclick(driver, SaveButton_ToolBar);
			waitForPopup(driver, popup_Message, SavedPopup);
			String BL_StatusValue= getText(driver, popup_Message);

			if(BL_StatusValue.equals(SavedPopup)) {
				System.out.println("Matched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + SavedPopup);
				Extent_pass(driver, "Matched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + SavedPopup, test,
						test1);

			} else if (BL_StatusValue.equals(UpdatedPopup)) {


				System.out.println("Matched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + UpdatedPopup);
				Extent_pass(driver, "Matched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + UpdatedPopup, test,
						test1);
			}else {
				System.out.println("NotMatched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + UpdatedPopup);
				Extent_fail(driver, "NotMatched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + UpdatedPopup,
						test, test1);

			}


			waitForElement(driver, popup_Message_Ok_Button);
			safeclick(driver, popup_Message_Ok_Button);
		}
			
		Step_End(9, "import documentation has saved", test, test1);
		waitForElement(driver, Close_Current_tab);
		safeclick(driver, Close_Current_tab);	


		Step_Start(10, "MCN has amended with any changes", test, test1);
		moduleNavigate(driver, Manifest_Module);

		waitForElement(driver, Corection_Type_DropDown);
		click(driver, Corection_Type_DropDown);
		String correctionType_ =  String.format(correctionType_MCN, Corection_Type_Option);

		waitForElement(driver, correctionType_);
		click(driver, correctionType_);
		waitForElement(driver, BL_Search_Button);
		click(driver, BL_Search_Button);
		globalValueSearchWindow(driver, BL_Condition, Globalsearch_MCN, bl_Number, "", "", "", "");
		
		waitForPopup(driver, popup_Message, "Do you want to fetch the record?");
		
		click(driver, popup_Message_Yes_Button);
		waitForElement(driver, Manifest_Customer_Tab);
		click(driver, Manifest_Customer_Tab); 

		String Customer_Select_ =  String.format(Customer_Select_Option, Customer_Type);

		waitForElement(driver, Customer_Select_);
		click(driver, Customer_Select_); 
		waitForElement(driver, Customer_Remove);
		click(driver, Customer_Remove);

		waitForElement(driver, Customer_Type_Dropdown);
		click(driver, Customer_Type_Dropdown); 


		String Customer_Type_Select_ =  String.format(DropDown_Select, Customer_Type_Option);
		waitForElement(driver, Customer_Type_Select_);
		click(driver, Customer_Type_Select_); 

		waitForElement(driver, Manifest_Customer_Search);
		click(driver, Manifest_Customer_Search); 
		globalValueSearchWindow(driver, BL_Condition, GlobalsearchCustomer_MCN, Customer, "", "", "", "");
		
		waitForElement(driver, MCN_CustomerAdd_Button);
		click(driver, MCN_CustomerAdd_Button);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		waitForElement(driver, Manifest_Submit_Button);
		click(driver, Manifest_Submit_Button);
		waitForElement(driver, Remarks_Field);
		sendKeys(driver, Remarks_Field, MCN_Remarks_Input);
		click(driver, Remarks_OK_Button);
		waitForElement(driver, popup_Message_Ok_Button);safeclick(driver, popup_Message_Ok_Button);

		waitForElement(driver, Mail_Cancel_button);
		click(driver, Mail_Cancel_button);

		Step_End(10, "MCN has amended with any changes", test, test1);
		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);
		Step_Start(11, "in import documentation retrieve the bl", test, test1);
		
		moduleNavigate(driver, ImportDocumentationModule);

		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);
		
		globalValueSearchWindow(driver, BL_Condition, Select_Search_Type_Import_Doc, bl_Number, Vessel_Code_Search, Vessel_Code_Input, Vessel_Name_Search, Vessel_Name_Input);

		Step_End(11, "in import documentation retrieve the bl", test, test1);

		Step_Start(12, "mcn available message has shown", test, test1);
		waitForElement(driver, MCN_Status_IMP_DOC);
		String MCN_Import_status=getText(driver, MCN_Status_IMP_DOC);
		if(MCN_Status_Value.equals(MCN_Import_status)) {
			System.out.println("Matched || Expected value was : " + MCN_Status_Value + " || Actual value was : " + MCN_Import_status);
			Extent_pass(driver, "Matched || Expected value was : " + MCN_Status_Value + " || Actual value was : " + MCN_Import_status, test,
					test1);
		} else {
			System.out.println("NotMatched || Expected value was : " + MCN_Status_Value + " || Actual value was : " + MCN_Import_status);
			Extent_fail(driver, "NotMatched || Expected value was : " + MCN_Status_Value + " || Actual value was : " + MCN_Import_status,
					test, test1);
		}

		Step_End(12, "mcn available message has shown", test, test1);

		Step_Start(13, "click edit and pop has shown but cross symbol has shown", test, test1);
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);
		waitForDisplay(driver, MCN_Refresh_Popup_close_button);
		if(isDisplayed(driver, MCN_Refresh_Popup_close_button))	{
			System.out.println("Expected : Refresh popup should display when click Edit button || Actual : Refresh popup is displayed when click Edit button ");
			Extent_pass(driver, "Expected : Refresh popup should display when click Edit button || Actual : Refresh popup is displayed when click Edit button ", test, test1);

		}else {
			System.out.println("Expected : Refresh popup should display when click Edit button || Actual : Refresh popup is not displayed when click Edit button ");
			Extent_fail(driver, "Expected : Refresh popup should display when click Edit button || Actual : Refresh popup is not displayed when click Edit button ", test, test1);
		}
		click(driver, Refresh_Button);
		Step_End(13, "click edit and pop has shown but cross symbol has shown", test, test1);

		Step_Start(14, "Save the Import Documentation.", test, test1);
		 scrollTop(driver);
		 waitForElement(driver, SaveButton_ToolBar);
			safeclick(driver, SaveButton_ToolBar);
		Step_End(14, "Save the Import Documentation.", test, test1);

		Step_Start(15, "system has validate -Import Documentation is updated.Ok", test, test1);
		
		waitForPopup(driver, popup_Message, SavedPopup);

		String BL_StatusValue= getText(driver, popup_Message);

		if(BL_StatusValue.equals(SavedPopup)) {
			System.out.println("Matched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + SavedPopup);
			Extent_pass(driver, "Matched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + SavedPopup, test,
					test1);
		} else if (BL_StatusValue.equals(UpdatedPopup)) {
			System.out.println("Matched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + UpdatedPopup);
			Extent_pass(driver, "Matched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + UpdatedPopup, test,
					test1);
		}else {
			System.out.println("NotMatched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + UpdatedPopup);
			Extent_fail(driver, "NotMatched || Expected Popup was : " + BL_StatusValue + " || Actual Popup was : " + UpdatedPopup,
					test, test1);
		}

		waitForElement(driver, popup_Message_Ok_Button);
		safeclick(driver, popup_Message_Ok_Button);
		Step_End(15, "system has validate -Import Documentation is updaed.Ok", test, test1);

		Step_Start(16, "once saved the import documentation  new ,search,edit and delete icon has shown in tool bar", test, test1);
		if(Delete_Perform.equalsIgnoreCase("YES")){
			waitForElement(driver, Delete_button_toolBar);
			Step_End(16, "once saved the import documentation  new ,search,edit and delete icon has shown in tool bar", test, test1);
	
			Step_Start(17, "click the delete icon and system has validate( Do you want to delete import documentation )YES or N0 ", test, test1);
			safeclick(driver, Delete_button_toolBar);
			Step_End(17,"click the delete icon and system has validate( Do you want to delete import documentation )YES or N0 " , test, test1);
	
			Step_Start(18, "click the yes and system has validate import documentation is deleted", test, test1);
			waitForPopup(driver, popup_Message, "Do you want to delete");

			waitForElement(driver, popup_Message_Yes_Button);
			safeclick(driver, popup_Message_Yes_Button);
			waitForElement(driver, popup_Message_Ok_Button);
			safeclick(driver, popup_Message_Ok_Button);
			Step_End(18, "click the yes and system has validate import documentation is deleted", test, test1);
		}
		
		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);

		reSetGlobalConfiguration(driver, GlobalConfigurationModule, GlobalID, GlobalID, Default_Value);
		
		Extent_completed(testcase_Name, test, test1);

	}
}
