package LRP_Import_Documentation_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Documentation_SC073  extends Keywords {
	
	
	
	
	public void Import_Documentation_SC073(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {
		String testcase_Name="TC_Import_Documentation_SC073";
		
		
		navigateUrl(driver, url);


		
		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser").trim();
		String ImportDocumentationModule = Excel_data.get("ImportDocumentationModule");
		String BL_Condition = Excel_data.get("BL_Condition");
		String BL_Num = Excel_data.get("BL_Num");
		String Updated_pop = Excel_data.get("Updated_pop");
		String Terminal = Excel_data.get("Terminal");
		String Label_Select_1 = Excel_data.get("Label_Select_1");
		String Label_Select_2 = Excel_data.get("Label_Select_2");
		String Local_Check_Box_Select = Excel_data.get("Local_Check_Box_Select");
		String Transhipment_Check_Box_Select = Excel_data.get("Transhipment_Check_Box_Select");
		String BL_Retrive_Option=Excel_data.get("BL_Retrive_Option");
		String Port = Excel_data.get("Port");
		String Service = Excel_data.get("Service");
		String Vessel = Excel_data.get("Vessel");
		String Voyage = Excel_data.get("Voyage");
		String Bound = Excel_data.get("Bound");
		String NewImportDocumentationPopup = Excel_data.get("NewImportDocumentationPopup");
		String Select_Search_Type_Import_Doc=Excel_data.get("Select_Search_Type_Import_Doc");
		String Import_invoice_perform=Excel_data.get("Import_invoice_perform");
		String Arrival_notice_perform=Excel_data.get("Arrival_notice_perform");
		String Delete_perform = Excel_data.get("Delete_perform");
		String pol_Value = Excel_data.get("pol_Value");
		String Condition_Filter = Excel_data.get("Condition_Filter");
		String Pol_Header = Excel_data.get("Pol_Header");
		String BLNumber_Header = Excel_data.get("BLNumber_Header");
		String Vessel_Name_Input = Excel_data.get("Vessel_Name_Input");
		String Vessel_Name_Search = Excel_data.get("Vessel_Name_Search");
		String Vessel_Code_Input = Excel_data.get("Vessel_Code_Input");
		String Vessel_Code_Search = Excel_data.get("Vessel_Code_Search");
		
		
		
		String select_Option_1 = String.format(DropDown_Select, Label_Select_1);
		String select_Option_2 = String.format(DropDown_Select, Label_Select_2);
	

		Extent_Start(testcase_Name, test, test1);
navigateUrl(driver,url);

		LRP_Login(driver, Username, Password);
		verifyMainMenu(driver);
//		Switch the Profile
		Step_Start(1, "Switch to agency.", test, test1);
		SwitchProfile(driver, AgencyUser);
		Step_End(1, "Switch to agency.", test, test1);
		
		
		Extent_cal(test, test1, "Import Documentation");	
		Step_Start(2, "Open the import documentation module.", test, test1);
		Extent_cal(test, test1," module_ImportDocumentation");
		moduleNavigate(driver, ImportDocumentationModule);


		Step_End(2, "Open the import documentation module.", test, test1);
		
		if(BL_Retrive_Option.equalsIgnoreCase("By_BL")) {
			
			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);
			
			Step_Start(3, "Load the BL in search field ", test, test1);

			globalValueSearchWindow(driver, BL_Condition, Select_Search_Type_Import_Doc, BL_Num, Vessel_Code_Search, Vessel_Code_Input, Vessel_Name_Search, Vessel_Name_Input);


			Step_End(2, "Open the import documentation module click on search field and enter the BL no", test, test1);


			Step_End(3, "Load the BL in search field ", test, test1);
			Step_Start(4, "All datas has to be shown ", test, test1);
		
			waitForDisplay(driver, BL_status_IMP_DOC);
			String BL_Value=getText(driver, BL_status_IMP_DOC);
			if(!BL_Value.equalsIgnoreCase("NEW")) {
				System.out.println("bl was already saved");
			}else {
				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);
				
				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
			}
			waitForElement(driver, Edit_Button_toolBar);
			if(isClickable(driver, Edit_Button_toolBar)) {
				click(driver, Edit_Button_toolBar);
			}

			
		}else if(BL_Retrive_Option.equalsIgnoreCase("By_Service")) {
			waitForDisplay(driver, NewButton_ToolBar);
			if(isdisplayed(driver, NewButton_ToolBar) && IsElementEnabled(driver, NewButton_ToolBar)) {
				click(driver, NewButton_ToolBar);
				waitForElement(driver, popup_Message_Yes_Button);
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
				click(driver, POLSearch);
				twoColumnSearchWindow(driver, Pol_Header, Condition_Filter, pol_Value);

			}

			waitForElement(driver, slection_Label_1);
			click(driver, slection_Label_1);
			click(driver, select_Option_1);
			click(driver, slection_Label_2);
			click(driver, select_Option_2);
			click(driver, Show_BL_Button);

			waitForElement(driver, Local_Check_Box);
			checkBox(driver, Local_Check_Box, Local_Check_Box_Select);		
			waitForElement(driver, Transhipment_Check_Box);
			checkBox(driver, Transhipment_Check_Box, Transhipment_Check_Box_Select);

			waitForElement(driver, BL_SearchButton_IMP_DOC);
			click(driver, BL_SearchButton_IMP_DOC);
			twoColumnSearchWindow(driver, BLNumber_Header, Condition_Filter, BL_Num);

			
			waitForDisplay(driver, BL_status_IMP_DOC);
			String BL_Value=getText(driver, BL_status_IMP_DOC);
			if(!BL_Value.equalsIgnoreCase("NEW")) {
				System.out.println("bl was already saved");
			}else {
				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);
				
				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
			}
			waitForElement(driver, Edit_Button_toolBar);
			if(isClickable(driver, Edit_Button_toolBar)) {
				click(driver, Edit_Button_toolBar);
			}

		}
		
		
		Step_End(1, "open the import documentation and  retrieve the bill using tool bar search", test, test1);
		
		Step_Start(2, "click the save button - bl has saved in import documentation system has validate import documentation is saved", test, test1);
	
		Step_End(2, "click the save button - bl has saved in import documentation system has validate import documentation is saved", test, test1);
        Step_Start(3, "once saved the import documentation navigate to the delivery order", test, test1);
		
        waitForElement(driver, importDoc_RemarksTab);
		click(driver, importDoc_RemarksTab);
        
		waitForElement(driver, Delivery_Order_checkbox);
		String Do_Status = getAttribute(driver, Delivery_Order_checkbox, "class");
		System.out.println(Do_Status);		
		
		waitForElement(driver, Arrival_notice_button);
		String Do_Status1 = getAttribute(driver, Arrival_notice_button, "class");
		System.out.println(Do_Status1);
				
		if(Import_invoice_perform.equalsIgnoreCase("YES")) {
			
			waitForElement(driver, import_invoice_button);
			click(driver, import_invoice_button);
			Step_End(3, "once saved the import documentation navigate to the import invoice", test, test1);
			
			if(isClickable(driver, Edit_Button_toolBar)) {
			waitForElement(driver, Edit_Button_toolBar);
			click(driver, Edit_Button_toolBar);
			}
			Step_Start(4, "open the import invoice and saved the import invoice", test, test1);
			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);
			Step_End(4, "open the import invoice and saved the import invoice", test, test1);

			waitForPopup(driver, popup_Message, Updated_pop);
			
		   	String Import_updated_pop= getText(driver, popup_Message);
			
			if(Import_updated_pop.equals(Updated_pop)) {
		   		System.out.println("Matched || Expected Popup was : " + Import_updated_pop + " || Actual Popup was : " + Updated_pop);
				Extent_pass(driver, "Matched || Expected Popup was : " + Import_updated_pop + " || Actual Popup was : " + Updated_pop, test,
						test1);

			} else {
				System.out.println("NotMatched || Expected Popup was : " + Import_updated_pop + " || Actual Popup was : " + Updated_pop);
				Extent_fail(driver, "NotMatched || Expected Popup was : " + Import_updated_pop + " || Actual Popup was : " + Updated_pop,
						test, test1);
		   	}		
			

			waitForElement(driver, popup_Message_Ok_Button);
			safeclick(driver, popup_Message_Ok_Button);
			waitForElement(driver, close_second_tab);
			click(driver, close_second_tab); 
		    	
		}
		
		
		if(Arrival_notice_perform.equalsIgnoreCase("YES")) {
			 waitForElement(driver, Arrival_notice_button);
			 click(driver, Arrival_notice_button); 
			
			
			 waitForElement(driver, Edit_Button_toolBar);
			 click(driver, Edit_Button_toolBar); 
			 waitForElement(driver, Arrival_select_all);
			 click(driver, Arrival_select_all); 
			 waitForElement(driver, SaveButton_ToolBar);
			 click(driver, SaveButton_ToolBar); 
		
			 waitForElement(driver, close_second_tab);
			 click(driver, close_second_tab); 
			 waitForElement(driver, Close_Current_tab);
			 click(driver, Close_Current_tab);
		}
		
		
				Step_End(7, "DO issue location field has disabled.", test, test1);
				Step_Start(8, "once verified then close the import documentation module.", test, test1);
		
				Step_Start(11, "open the import documentation module and retrive the bill  .", test, test1);

				moduleNavigate(driver, ImportDocumentationModule);
				waitForElement(driver, SearchButton_Toolbar);
				click(driver, SearchButton_Toolbar);
				
				
				globalValueSearchWindow(driver, BL_Condition, Select_Search_Type_Import_Doc, BL_Num, Vessel_Code_Search, Vessel_Code_Input, Vessel_Name_Search, Vessel_Name_Input);

				
				Step_End(11, "open the import documentation module and retrive the bill  .", test, test1);
				
				Step_Start(12, "new ,search,edit and delete icon has shown in tool bar  .", test, test1);
				Step_Start(13, ".click the delete icon and system has validate( Do you want to delete import documentation YES or N0", test, test1);

				waitForElement(driver, Edit_Button_toolBar);
		        click(driver, Edit_Button_toolBar);
		         if(isdisplayed(driver, popup_Message_Ok_Button)) {
		        	 
		        	 waitForElement(driver, popup_Message_Ok_Button);safeclick(driver, popup_Message_Ok_Button);
		         }
		        
		    	waitForElement(driver, Issue_location_search_IMP);
				if(isClickable(driver, Issue_location_search_IMP)) {
					System.out.println("Expected : DO Issue Location Search button Should not be Enable || Actual : DO Issue Location Search button is Enabled");
					Extent_fail(driver, "Expected : DO Issue Location Search button Should not be Enable || Actual : DO Issue Location Search button is Enabled", test, test1);
				}else {
					System.out.println("Expected : DO Issue Location Search button Should not be Enable || Actual : DO Issue Location Search button is not Enabled");
					Extent_pass(driver, "Expected : DO Issue Location Search button Should not be Enable || Actual : DO Issue Location Search button is not Enabled", test, test1);
				}
				
				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);
				
				waitForElement(driver, popup_Message_Ok_Button);
				safeclick(driver, popup_Message_Ok_Button);
				
				if(Import_invoice_perform.equalsIgnoreCase("YES")) {
					
					waitForElement(driver, import_invoice_button);
					click(driver, import_invoice_button);
					Step_End(3, "once saved the import documentation navigate to the import invoice", test, test1);
					
//					
					waitForElement(driver, Delete_button_toolBar);
					click(driver, Delete_button_toolBar);
					waitForElement(driver, popup_Message_Yes_Button);
					click(driver, popup_Message_Yes_Button);
					waitForElement(driver, popup_Message_Ok_Button);
					safeclick(driver, popup_Message_Ok_Button);
					waitForElement(driver, close_second_tab);
					click(driver, close_second_tab); 
					
				}
				
				
				if(Arrival_notice_perform.equalsIgnoreCase("YES")) {
					waitForElement(driver, Arrival_notice_button);
					click(driver, Arrival_notice_button); 
					
					
					waitForElement(driver, Arrival_select_all);
					click(driver, Arrival_select_all); 
					
					waitForElement(driver, Delete_button_toolBar);
					click(driver, Delete_button_toolBar); 
					waitForElement(driver, popup_Message_Yes_Button);
					click(driver, popup_Message_Yes_Button);
					waitForElement(driver, close_second_tab);
					click(driver, close_second_tab); 
						
				}
				
				waitForElement(driver, Close_Current_tab);
				click(driver, Close_Current_tab);
				if(Delete_perform.equalsIgnoreCase("YES")){
					
				moduleNavigate(driver, ImportDocumentationModule);
				waitForElement(driver, SearchButton_Toolbar);
				click(driver, SearchButton_Toolbar);
				
				globalValueSearchWindow(driver, BL_Condition, Select_Search_Type_Import_Doc, BL_Num, Vessel_Code_Search, Vessel_Code_Input, Vessel_Name_Search, Vessel_Name_Input);

					safeclick(driver, Delete_button_toolBar);
					Step_Start(15, "click the yes and system has validate import documentation is deleted ..", test, test1);
					waitForPopup(driver, popup_Message, "Do you want to delete");

					safeclick(driver, popup_Message_Yes_Button);
					waitForElement(driver, popup_Message_Ok_Button);
					safeclick(driver, popup_Message_Ok_Button);
				}
					
				Step_End(12, "new ,search,edit and delete icon has shown in tool bar  .", test, test1);
				Step_End(13, ".click the delete icon and system has validate( Do you want to delete import documentation YES or N0", test, test1);
				Step_End(14, "click the yes and system has validate import documentation is deleted ..", test, test1);
				Extent_completed(testcase_Name, test, test1);

	}

}
