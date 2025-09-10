package LRP_Import_Invoice_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC005C  extends Keywords{
	public void Import_Invoice_SC005C(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Import_Invoice_SC005C";
		
		


		String username = Excel_data.get("Username");
		String pass_word = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String ImportDocumentationModule = Excel_data.get("ImportDocumentationModule");
		String IMPORT_Invoice_Retrive_Option = Excel_data.get("IMPORT_Invoice_Retrive_Option");
		String NewImportDocumentationPopup = Excel_data.get("NewImportDocumentationPopup");
		String Select_Search_Type_Import_Doc = Excel_data.get("Select_Search_Type_Import_Doc");
		String dropdownCondition1 = Excel_data.get("dropdownCondition1");
		String BL_Num = Excel_data.get("BL_Num");
		String Service = Excel_data.get("Service");
		String Vessel = Excel_data.get("Vessel");
		String Voyage = Excel_data.get("Voyage");
		String Bound = Excel_data.get("Bound");
		String Port = Excel_data.get("Port");
		String Terminal = Excel_data.get("Terminal");
		String pol_Value = Excel_data.get("pol_Value");
		String Condition_Filter = Excel_data.get("Condition_Filter");
		String Label_Select_1 = Excel_data.get("Label_Select_1");
		String Label_Select_2 = Excel_data.get("Label_Select_2");
		String Local_Check_Box_Select = Excel_data.get("Local_Check_Box_Select");
		String Transhipment_Check_Box_Select = Excel_data.get("Transhipment_Check_Box_Select");
		String Draft_saved_pop = Excel_data.get("Draft_saved_pop");
		String Field_Names1 = Excel_data.get("Field_Names1");
		String BL_type_input = Excel_data.get("BL_Type");
		String Import_invoice_delete = Excel_data.get("Import_invoice_delete");
		String pol_Value1 = Excel_data.get("POL_HEADER");
		String BL_Number = Excel_data.get("BL_Number");
		String SERVICE_HEADER = Excel_data.get("SERVICE");
		String VESSEL = Excel_data.get("VESSEL");
		String VOYAGE = Excel_data.get("VOYAGE");
		String Import_Doc_BL_Retrive_Option = Excel_data.get("Import_Doc_BL_Retrive_Option");

		String select_Option_1 = String.format(DropDown_Select, Label_Select_1);
		String select_Option_2 = String.format(DropDown_Select, Label_Select_2);
		String bl_type = String.format(bl_typr_dp_select, BL_type_input);

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		// Login

		LRP_Login(driver, username, pass_word);
		verifyMainMenu(driver);

		Step_Start(1, "Switch to agency", test, test1);

		SwitchProfile(driver, AgencyUser);

		Step_End(1, "Switch to agency", test, test1);

		Step_Start(2, "open the import documentation module", test, test1);

		moduleNavigate(driver, ImportDocumentationModule);

		Step_End(2, "open the import documentation module", test, test1);
		Step_Start(3, "retrieve the bl in tool bar -bl has saved in import documentation", test, test1);

		if (Import_Doc_BL_Retrive_Option.equalsIgnoreCase("By_BL")) {
			Extent_call(test, test1, "Import Documentation retrived by BL");
			waitForDisplay(driver, NewButton_ToolBar);
			if (isdisplayed(driver, NewButton_ToolBar) && IsElementEnabled(driver, NewButton_ToolBar)) {
				click(driver, NewButton_ToolBar);

				waitForPopup(driver, popup_Message, NewImportDocumentationPopup);

				String NewImportDocumentation = getText(driver, popup_Message).trim();
				if (NewImportDocumentationPopup.equals(NewImportDocumentation)) {
					System.out.println("Matched || Expected value was : " + NewImportDocumentationPopup
							+ " || Actual value was : " + NewImportDocumentation);
					Extent_pass(driver, "Matched || Expected value was : " + NewImportDocumentationPopup
							+ " || Actual value was : " + NewImportDocumentation, test, test1);
					safeclick(driver, popup_Message_Yes_Button);
				} else {
					System.out.println("NotMatched || Expected value was : " + NewImportDocumentationPopup
							+ " || Actual value was : " + NewImportDocumentation);
					Extent_fail(driver, "NotMatched || Expected value was : " + NewImportDocumentationPopup
							+ " || Actual value was : " + NewImportDocumentation, test, test1);
				}
			}
			waitForDisplay(driver, cancel_Common_btn);
			if (isClickable(driver, cancel_Common_btn)) {
				click(driver, cancel_Common_btn);
			}
			waitForElement(driver, SearchButton_Toolbar);
			click(driver, SearchButton_Toolbar);


			globalValueSearchWindow(driver, dropdownCondition1, Select_Search_Type_Import_Doc, BL_Num, "", "", "", "");

			waitForDisplay(driver, bl_saved);
			if (isdisplayed(driver, bl_saved)) {
				waitForElement(driver, Edit_Button_toolBar);
				click(driver, Edit_Button_toolBar);

			} else {

				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);

				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);

			}
			waitForElement(driver, Edit_Button_toolBar);
			if (isClickable(driver, Edit_Button_toolBar)) {
				waitForElement(driver, Edit_Button_toolBar);
				click(driver, Edit_Button_toolBar);
			}

		} else if (Import_Doc_BL_Retrive_Option.equalsIgnoreCase("By_Service")) {
			Extent_call(test, test1, "Import Documentation retrived by Service");
			waitForDisplay(driver, NewButton_ToolBar);
			if (isdisplayed(driver, NewButton_ToolBar) && IsElementEnabled(driver, NewButton_ToolBar)) {
				click(driver, NewButton_ToolBar);
				if (isdisplayed(driver, popup_Message_Yes_Button)) {

					waitForPopup(driver, popup_Message, NewImportDocumentationPopup);

					String NewImportDocumentation = getText(driver, popup_Message).trim();
					if (NewImportDocumentationPopup.equals(NewImportDocumentation)) {
						System.out.println("Matched || Expected value was : " + NewImportDocumentationPopup
								+ " || Actual value was : " + NewImportDocumentation);
						Extent_pass(driver, "Matched || Expected value was : " + NewImportDocumentationPopup
								+ " || Actual value was : " + NewImportDocumentation, test, test1);
						safeclick(driver, popup_Message_Yes_Button);
					} else {
						System.out.println("NotMatched || Expected value was : " + NewImportDocumentationPopup
								+ " || Actual value was : " + NewImportDocumentation);
						Extent_fail(driver, "NotMatched || Expected value was : " + NewImportDocumentationPopup
								+ " || Actual value was : " + NewImportDocumentation, test, test1);
					}
				}
			}
			waitForElement(driver, ID_servicename);
			sendKeys(driver, ID_servicename, Service);

			if (!Vessel.equals("")) {
				waitForElement(driver, ID_grid_vesselcode);
				sendKeys(driver, ID_grid_vesselcode, Vessel);
			}
			if (!Voyage.equals("")) {
				sendKeys(driver, ID_grid_voyagecode, Voyage);
			}
			if (!Bound.equals("")) {
				sendKeys(driver, ID_grid_bound, Bound);
			}
			if (!Port.equals("")) {
				scrollUsingElement(driver, grid_scroll);
				horizontalscroll(driver, grid_scroll, 100);
				sendKeys(driver, ID_grid_portcode, Port);
			}
			if (!Terminal.equals("")) {
				waitForElement(driver, grid_scroll);
				scrollUsingElement(driver, grid_scroll);
				horizontalscroll(driver, grid_scroll, 500);
				click1(driver, ID_grid_terminal);
				sendKeys(driver, ID_grid_terminal, Terminal);
			}

			waitForElement(driver, Select_Service_Details);
			click(driver, Select_Service_Details);
			click(driver, ID_grid_selectbtn);

			if (!pol_Value.equals("")) {
				waitForElement(driver, POLSearch);
				click(driver, POLSearch);
				twoColumnSearchWindow(driver, pol_Value1, Condition_Filter, pol_Value);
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

			waitForElement(driver, BlNoSearchButton);
			click(driver, BlNoSearchButton);

			twoColumnSearchWindow(driver, BL_Number, Condition_Filter, BL_Num);

			waitForDisplay(driver, bl_saved);

			if (isdisplayed(driver, bl_saved)) {
				waitForElement(driver, Edit_Button_toolBar);
				click(driver, Edit_Button_toolBar);
			} else {

				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);

				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
				if (isClickable(driver, Edit_Button_toolBar)) {
					waitForElement(driver, Edit_Button_toolBar);
					click(driver, Edit_Button_toolBar);

				}
			}
		}
		Step_End(3, "retrieve the bl in tool bar -bl has saved in import documentation", test, test1);

		Step_Start(4,
				"Navigate from Import Documentation Verify that same BL Number has to show in import invoice module Save the Import Invoice",
				test, test1);


		Step_End(4,
				"Navigate from Import Documentation Verify that same BL Number has to show in import invoice module Save the Import Invoice",
				test, test1);

		Step_Start(5, "Open Import Invoice module Directly and load the BL and Check open the import invoice module",
				test, test1);


		Step_End(9, "Verify that same BL Number has to show in import invoice module Save the Import Invoice", test,
				test1);

		if (IMPORT_Invoice_Retrive_Option.equals("Navigate_it_Via_Uninvoiced_BL_Report")) {
			Extent_call(test, test1, "Import invoice Navigate_it_Via_Uninvoiced_BL_Report ");

			waitForElement(driver, Close_Current_tab);
			click(driver, Close_Current_tab);

			Step_Start(10, "Open Uninvoiced BL Report Module", test, test1);

			moduleNavigate(driver, Field_Names1);

			Step_End(10, "Open Uninvoiced BL Report Module", test, test1);

			Step_Start(11, "Verify that New button is enabled, then Click on New Button", test, test1);

			newButton(driver);

			Step_End(11, "Verify that New button is enabled, then Click on New Button", test, test1);

			Step_Start(12,
					"If BL Type is selected as Import Follow Below Steps,Select the BL/MCN (Which has to be there in Test Data) Radio button",
					test, test1);

			waitForElement(driver, bl_typr_dp);
			click(driver, bl_typr_dp);

			waitForElement(driver, bl_type);
			click(driver, bl_type);

			Step_End(12,
					"If BL Type is selected as Import Follow Below Steps,Select the BL/MCN (Which has to be there in Test Data) Radio button",
					test, test1);

			waitForElement(driver, service_search_uninvoiced);
			click(driver, service_search_uninvoiced);

			twoColumnSearchWindow(driver, SERVICE_HEADER, Condition_Filter, Service);

			waitForElement(driver, vessels_search_uninvoiced);
			click(driver, vessels_search_uninvoiced);

			twoColumnSearchWindow(driver, VESSEL, Condition_Filter, Vessel);

			waitForElement(driver, voyage_search_uninvoiced);
			click(driver, voyage_search_uninvoiced);

			twoColumnSearchWindow(driver, VOYAGE, Condition_Filter, Voyage);

			Step_Start(13, "Click on SHow Button", test, test1);
			waitForElement(driver, show_button_uninvoiced);
			click(driver, show_button_uninvoiced);
			Step_End(13, "Click on SHow Button", test, test1);

			Step_Start(14, "Filter, Pass your BL NO and Find the Row and Double Click it", test, test1);
			waitForElement(driver, filter_uninvoiced);
			click(driver, filter_uninvoiced);
			waitForElement(driver, filter_uninvoiced_in);
			click(driver, filter_uninvoiced_in);
			waitForElement(driver, filter_uninvoiced_bl_input);
			sendKeys(driver, filter_uninvoiced_bl_input, BL_Num);
			waitForElement(driver, filter_uninvoiced_bl_input_select);
			click(driver, filter_uninvoiced_bl_input_select);
			doubleClick(driver, filter_uninvoiced_bl_input_select);

			Step_End(14, "Filter, Pass your BL NO and Find the Row and Double Click it", test, test1);

			Step_Start(15,
					"System will open the Import Invoice module Verify that same BL Number has to show in import invoice module Save the Import Invoice.",
					test, test1);

			waitForElement(driver, import_invoice_draft_button);
			click(driver, import_invoice_draft_button);

			waitForElement(driver, by_Bl_Number_Txtfield);
			String Bl_number_import_invoice = getAttribute(driver, by_Bl_Number_Txtfield, "value");
			System.out.println(Bl_number_import_invoice);

			if (BL_Num.equals(Bl_number_import_invoice)) {
				System.out.println("Matched || Expected value shown in import documentation : " + BL_Num
						+ " || Actual value shown in import invoice : " + Bl_number_import_invoice);
				Extent_pass(driver,
						"Matched || Expected value shown in import documentation : " + BL_Num
								+ " || Actual value shown in import invoice : " + Bl_number_import_invoice,
						test, test1);

			} else {
				System.out.println("NotMatched || Expected value shown in import documentation : " + BL_Num
						+ " || Actual value shown in import invoice : " + Bl_number_import_invoice);
				Extent_fail(driver,
						"NotMatched || Expected value shown in import documentation : " + BL_Num
								+ " || Actual value shown in import invoice : " + Bl_number_import_invoice,
						test, test1);
			}

			waitForElement(driver, SaveButton_ToolBar);
			click(driver, SaveButton_ToolBar);

			waitForPopup(driver, popup_Message, Draft_saved_pop);

			String import_saved_act = getText(driver, popup_Message);
			System.out.println(import_saved_act);

			if (Draft_saved_pop.equals(import_saved_act)) {
				System.out.println(
						"Matched || Expected Popup : " + Draft_saved_pop + " || Actual Popup : " + import_saved_act);
				Extent_pass(driver,
						"Matched || Expected Popup : " + Draft_saved_pop + " || Actual Popup : " + import_saved_act,
						test, test1);

			} else {
				System.out.println("Not Matched || Expected Popup : " + Draft_saved_pop + " || Actual Popup : "
						+ import_saved_act);

				Extent_fail(driver,
						"Not Matched || Expected Popup : " + Draft_saved_pop + " || Actual Popup : " + import_saved_act,
						test, test1);

			}
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);

		}

		Step_End(15, "System will open the Import Invoice module"
				+ "Verify that same BL Number has to show in import invoice module." + "Save the Import Invoice.", test,
				test1);

		Step_Start(16, "Delete the invoice Steps, has to follow.", test, test1);
	
		if (Import_invoice_delete.equalsIgnoreCase("YES")) {
			waitForElement(driver, Delete_button_toolBar);
			click(driver, Delete_button_toolBar);
			waitForElement(driver, popup_Message_Yes_Button);
			click(driver, popup_Message_Yes_Button);
			waitForElement(driver, popup_Message_Ok_Button);
			click(driver, popup_Message_Ok_Button);
		}
		
		Step_End(16, "Delete the invoice Steps, has to follow.", test, test1);

		Extent_completed(testcase_Name, test, test1);
	}
}
