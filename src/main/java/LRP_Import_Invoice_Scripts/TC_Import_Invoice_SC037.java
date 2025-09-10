package LRP_Import_Invoice_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC037 extends Keywords {

	public void Import_Invoice_SC037(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws Exception {

		String testcase_Name = "TC_Import_Invoice_SC037";
		
		


		String username = Excel_data.get("Username");
		String pass_word = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");

		String Import_Invoice_ModuleName = Excel_data.get("Import_Invoice_ModuleName");
		String BL_Retrive_Option = Excel_data.get("BL_Retrive_Option");
		String BL_Filter_Type = Excel_data.get("BL_Filter_Type");
		String BL_Condition = Excel_data.get("BL_Condition");
		String BL_Number_input = Excel_data.get("BL_Number_input");
		String Service_Code = Excel_data.get("Service_Code");
		String Vessel_Code = Excel_data.get("Vessel_Code");
		String Voyage_Number = Excel_data.get("Voyage_Number");
		String Bound_Input = Excel_data.get("Bound_Input");
		String Port_Code = Excel_data.get("Port_Code");
		String Terminal_Code = Excel_data.get("Terminal_Code");

		String Invoice_Save_Type = Excel_data.get("Invoice_Save_Type");
		String Invoice_saved_pop = Excel_data.get("Invoice_saved_pop");
		String Invoice_Status_Module = Excel_data.get("Invoice_Status_Module");

		String Delete_Invoice = Excel_data.get("Delete_Invoice");
		String Invoice_Reversel_Module = Excel_data.get("Invoice_Reversel_Module");
		String Reversal_Filter_Type = Excel_data.get("Reversal_Filter_Type");
		String Invoice_Reversal_Remark = Excel_data.get("Invoice_Reversal_Remark");
		String Invoice_Reversal_Success = Excel_data.get("Invoice_Reversal_Success");
		String Reversal_Invoice_Popup = Excel_data.get("Reversal_Invoice_Popup");
		String Reversal_Invoice_Popup_Group = Excel_data.get("Reversal_Invoice_Popup_Group");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		LRP_Login(driver, username, pass_word);
		verifyMainMenu(driver);

		SwitchProfile(driver, AgencyUser);

		Step_Start(1, "Create the Import Invoice in Draft status(Use By Vessel/BL option )", test, test1);

		moduleNavigate(driver, Import_Invoice_ModuleName);

		newButton(driver);

		if (BL_Retrive_Option.equalsIgnoreCase("By_BL")) {

			waitForDisplay(driver, By_BL_Number_Btn);
			click(driver, By_BL_Number_Btn);
			waitForElement(driver, bl_Search_Button_IN);
			click(driver, bl_Search_Button_IN);

			globalValueSearchWindow(driver, BL_Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

		} else if (BL_Retrive_Option.equalsIgnoreCase("By_Vessel")) {
			waitForDisplay(driver, By_Vessel_Btn);
			click(driver, By_Vessel_Btn);

			waitForElement(driver, service_Txtfield_IN);
			sendKeys(driver, service_Txtfield_IN, Service_Code);
			waitForElement(driver, vessels_code_input);

			sendKeys(driver, vessels_code_input, Vessel_Code);
			sendKeys(driver, voyage_code_input, Voyage_Number);
			sendKeys(driver, bounnd_code_input, Bound_Input);
			sendKeys(driver, PortCode_Input, Port_Code);

			horizontalscroll(driver, InvoiceGridScroll, 300);
			click(driver, PortTerminal_Input);
			sendKeys(driver, PortTerminal_Input, Terminal_Code);
			waitForElement(driver, service_grid_first_row);
			click(driver, service_grid_first_row);

			waitForElement(driver, service_select_btn);
			click(driver, service_select_btn);

			waitForElement(driver, customer_Search_Icon);
			click(driver, customer_Search_Icon);

			globalValueSearchWindow1(driver, BL_Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

			waitForElement(driver, SystemCode_FilterInput);
			sendKeys(driver, SystemCode_FilterInput, "CN");
			waitForElement(driver, retrivedGlobalValue);
			click(driver, retrivedGlobalValue);
			waitForElement(driver, SelectButton);
			click(driver, SelectButton);

			waitForElement(driver, BL_Show_click);
			click(driver, BL_Show_click);
			
			waitForDisplay(driver, popup_Message_Ok_Button);
			if(isdisplayed(driver, popup_Message_Ok_Button)) {
				waitForElement(driver, popup_Message_Ok_Button);
				click(driver, popup_Message_Ok_Button);
			}
			
			
			RemoveBLfromInvoice(driver, BL_Number_input, BL_Details_Tab_IN, BL_details_Tab_Row, BL_Details_Table_Row, BL_Details_BL_Select);
		

		}

		
		scrollTop(driver);
		if (Invoice_Save_Type.equalsIgnoreCase("DRAFT")) {
			waitForElement(driver, import_invoice_draft_button);
			click(driver, import_invoice_draft_button);
		} else {
			waitForElement(driver, issued_Button);
			click(driver, issued_Button);
		}

		waitForElement(driver, SaveButton_ToolBar);
		click1(driver, SaveButton_ToolBar);

		waitForPopup(driver, popup_Message, Invoice_saved_pop);
		String import_saved_act = getText(driver, popup_Message);
		System.out.println(import_saved_act);
		if (Invoice_saved_pop.equals(import_saved_act)) {
			System.out.println(
					"Matched || Expected Popup : " + Invoice_saved_pop + " || Actual Popup : " + import_saved_act);
			Extent_pass(driver,
					"Matched || Expected Popup : " + Invoice_saved_pop + " || Actual Popup : " + import_saved_act, test,
					test1);
		} else {
			System.out.println(
					"Not Matched || Expected Popup : " + Invoice_saved_pop + " || Actual Popup : " + import_saved_act);
			Extent_fail(driver,
					"Not Matched || Expected Popup : " + Invoice_saved_pop + " || Actual Popup : " + import_saved_act,
					test, test1);
		}

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);

		waitForElement(driver, importInvoice_Table_Header);

		waitForElement(driver, import_invoice_first_row);

		BL_Number_input = getAttribute(driver, BL_Number_Input, "value");
		List<Map<String, String>> tabledata1 = getTableData(driver, importInvoice_Table_Header,
				import_invoice_first_row);
		String StartDateValue = getFirstValueByHeader(tabledata1, "Inv Date");
		String EndDateValue = getFirstValueByHeader(tabledata1, "Inv Due Date");

		Step_End(1, "Create the Import Invoice in Draft status(Use By Vessel/BL option )", test, test1);

		Step_Start(2, "Go to Invoice status Report", test, test1);
		moduleNavigate(driver, Invoice_Status_Module);
		waitForElement(driver, NewButton_ToolBar);
		Step_End(2, "Go to Invoice status Report", test, test1);

		Step_Start(3, "select from and To date as per Invoice Date", test, test1);
		waitForElement(driver, FromDate_ISR);
		selectDatePicker(driver, FromDate_ISR, StartDateValue);
		waitForElement(driver, ToDate_ISR);
		selectDatePicker(driver, ToDate_ISR, EndDateValue);
		Step_End(3, "select from and To date as per Invoice Date", test, test1);

		Step_Start(4, "click on show Button", test, test1);
		waitForElement(driver, ShowButton_ISR);
		click(driver, ShowButton_ISR);
		Step_End(4, "click on show Button", test, test1);

		Step_Start(5,
				"Capture the Count and Download as Excel-Open the Excel Match the Count if not matched then it is failed",
				test, test1);

		waitForElement(driver, TableGrid_ISR);
		waitForElement(driver, II_Total_RecordInput);
		String TotalRecordValue = getText(driver, II_Total_RecordInput);
		int TotalRecords_Application = Integer.parseInt(TotalRecordValue);

		waitForElement(driver, MoreOption_Grid);
		click(driver, MoreOption_Grid);

		waitForElement(driver, II_Download_Excel_Xlsx);
		String downlaoad_Path = downloadFile(driver, II_Download_Excel_Xlsx);

		int row_Count = countNonEmptyRows(downlaoad_Path);
		int TotalRecordsCount_Excel = row_Count - 1;

		if (TotalRecords_Application == TotalRecordsCount_Excel) {
			System.out.println("Matched || Records Count in Application : " + TotalRecords_Application
					+ " ||  Records Count in Excel : " + TotalRecordsCount_Excel);
			Extent_pass(driver, "Matched || Records Count in Application : " + TotalRecords_Application
					+ " || Records Count in Excel : " + TotalRecordsCount_Excel, test, test1);
		} else {
			System.out.println("Not Matched || Records Count in Application : " + TotalRecords_Application
					+ " ||  Records Count in Excel : " + TotalRecordsCount_Excel);
			Extent_fail(driver, "Not Matched || Records Count in Application : " + TotalRecords_Application
					+ " || Records Count in Excel : " + TotalRecordsCount_Excel, test, test1);
		}

		Step_End(5,
				"Capture the Count and Download as Excel-Open the Excel Match the Count if not matched then it is failed",
				test, test1);

		if (Delete_Invoice.equalsIgnoreCase("Yes")) {
			Extent_cal(test, test1, "Delete / Reverse Invoice - Start");
			if (!Invoice_Save_Type.equalsIgnoreCase("DRAFT")) {
				Extent_cal(test, test1, " Delete import invoice");
				moduleNavigate(driver, Invoice_Reversel_Module);

				newButton(driver);

				waitForElement(driver, invoiceNo_SearchButton);
				click(driver, invoiceNo_SearchButton);

				globalValueSearchWindow(driver, BL_Condition, Reversal_Filter_Type, BL_Number_input, "", "", "", "");

				waitForElement(driver, invoiceReversal_Show_Button);
				click(driver, invoiceReversal_Show_Button);

				waitForElement(driver, inv_Reversal_Table_Header);
				List<Map<String, String>> invoice_Details_Table = getTableData(driver, inv_Reversal_Table_Header,
						invoiceReversal_Table_Rows);

				List<String> invoice_Numbers = getValuesByHeader(invoice_Details_Table, "Invoice No");

				System.out.println("INVOICE NUMBERS SHOWN IN THE GRID ARE :" + invoice_Numbers);

				waitForElement(driver, invoiceReversal_Table_Rows);
				click(driver, invoiceReversal_Table_Rows);
				click(driver, invoiceReversal_Remarks_TextArea);
				sendKeys(driver, invoiceReversal_Remarks_TextArea, Invoice_Reversal_Remark);

				scrollTop(driver);
				waitForElement(driver, SaveButton_ToolBar);
				click1(driver, SaveButton_ToolBar);

				waitForPopup(driver, popup_Message, Reversal_Invoice_Popup);
				String ReversalMessage = getText(driver, popup_Message);
				if (ReversalMessage.contains(Reversal_Invoice_Popup)) {
					System.out.println(
							"Matched || Expected : " + Reversal_Invoice_Popup + "  || Actual : " + ReversalMessage);
					Extent_pass(driver,
							"Matched || Expected : " + Reversal_Invoice_Popup + "  || Actual : " + ReversalMessage,
							test, test1);
					waitForElement(driver, popup_Message_Yes_Button);
					click(driver, popup_Message_Yes_Button);
				} else if (ReversalMessage.contains(Reversal_Invoice_Popup_Group)) {
					System.out.println("Matched || Expected : " + Reversal_Invoice_Popup_Group + "  || Actual : "
							+ ReversalMessage);
					Extent_pass(driver, "Matched || Expected : " + Reversal_Invoice_Popup_Group + "  || Actual : "
							+ ReversalMessage, test, test1);
					waitForElement(driver, popup_Message_Yes_Button);
					click(driver, popup_Message_Yes_Button);
				} else {
					System.out.println(
							"Not Matched || Expected : " + Reversal_Invoice_Popup + "  || Actual : " + ReversalMessage);
					Extent_fail(driver,
							"Not Matched || Expected : " + Reversal_Invoice_Popup + "  || Actual : " + ReversalMessage,
							test, test1);
				}

				waitForPopup(driver, popup_Message, Invoice_Reversal_Success);
				String ReversalSuccessMessage = getText(driver, popup_Message);
				if (ReversalSuccessMessage.contains(Invoice_Reversal_Success)) {
					System.out.println("Matched || Expected : " + Invoice_Reversal_Success + "  || Actual : "
							+ ReversalSuccessMessage);
					Extent_pass(driver, "Matched || Expected : " + Invoice_Reversal_Success + "  || Actual : "
							+ ReversalSuccessMessage, test, test1);
					waitForElement(driver, popup_Message_Ok_Button);
					click(driver, popup_Message_Ok_Button);
				} else {
					System.out.println("Not Matched || Expected : " + Invoice_Reversal_Success + "  || Actual : "
							+ ReversalSuccessMessage);
					Extent_fail(driver, "Not Matched || Expected : " + Invoice_Reversal_Success + "  || Actual : "
							+ ReversalSuccessMessage, test, test1);
				}
			}
			Extent_cal(test, test1, "Delete / Reverse Invoice - End");
		}

		Extent_completed(testcase_Name, test, test1);

	}
}
