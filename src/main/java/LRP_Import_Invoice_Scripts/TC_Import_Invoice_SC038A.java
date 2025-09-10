package LRP_Import_Invoice_Scripts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC038A extends Keywords {

	public void Import_Invoice_SC038A(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws Exception {

		String testcase_Name = "TC_Import_Invoice_SC038A";
		
		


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

		String Invoice_Validation_Row = Excel_data.get("Invoice_Validation_Row");
		String Invoice_Headers_Validate = Excel_data.get("Invoice_Headers_Validate");

		String Service_Details_Headers = Excel_data.get("Service_Details_Headers");
		String Service_Details_Validation = Excel_data.get("Service_Details_Validation");

		String Amount_Detail_Validation = Excel_data.get("Amount_Detail_Validation");
		String Amount_Validation_Header_Status = Excel_data.get("Amount_Validation_Header_Status");

		String Invoice_Status_Module = Excel_data.get("Invoice_Status_Module");
		String Invoice_Status_Table_Headers = Excel_data.get("Invoice_Status_Table_Headers");
		String Invoice_Status_Filters_New = Excel_data.get("Invoice_Status_Filters_New");
		String Invoice_Status_Filters_Draft = Excel_data.get("Invoice_Status_Filters_Draft");
		String Service_Headers_Invoice_Status = Excel_data.get("Service_Headers_Invoice_Status");

		String Voyage_ROE_Module = Excel_data.get("Voyage_ROE_Module");
		String Voyage_ROE_Filter_type = Excel_data.get("Voyage_ROE_Filter_type");
		String Voyage_ROE_Filter_Condition = Excel_data.get("Voyage_ROE_Filter_Condition");
		String Voyage_Currency_Header = Excel_data.get("Voyage_Currency_Header");
		String Voyage_ROE_Header = Excel_data.get("Voyage_ROE_Header");

		String Agency_ROE_Module = Excel_data.get("Agency_ROE_Module");
		String Agency_ROE_Filter_Type = Excel_data.get("Agency_ROE_Filter_Type");
		String Agency_ROE_Filter_Condition = Excel_data.get("Agency_ROE_Filter_Condition");
		String Agency_ROE_Currency_Header = Excel_data.get("Agency_ROE_Currency_Header");
		String Agency_ROE_Header = Excel_data.get("Agency_ROE_Header");

		String Agency_Master_Module_ = Excel_data.get("Agency_Master_Module_");
		String Agency_Master_Filter_type = Excel_data.get("Agency_Master_Filter_type");
		String Agency_Master_Filter_Condition = Excel_data.get("Agency_Master_Filter_Condition");

		String Delete_Invoice = Excel_data.get("Delete_Invoice");
		String Invoice_Reversel_Module = Excel_data.get("Invoice_Reversel_Module");
		String Reversal_Filter_Type = Excel_data.get("Reversal_Filter_Type");
		String Reversal_Condition = Excel_data.get("Reversal_Condition");
		String Invoice_Reversal_Remark = Excel_data.get("Invoice_Reversal_Remark");
		String Invoice_Reversal_Success = Excel_data.get("Invoice_Reversal_Success");
		String Reversal_Invoice_Popup = Excel_data.get("Reversal_Invoice_Popup");
		String Reversal_Invoice_Popup_Group = Excel_data.get("Reversal_Invoice_Popup_Group");
		String Tolerance_Value = Excel_data.get("Tolerance_Value");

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

		Step_End(1, "Create the Import Invoice in Draft status(Use By Vessel/BL option )", test, test1);

		Extent_cal(test, test1, "Get All the Details from Invoice Module  - start");

		List<String> InvoiceSelectRow = splitAndExpand(Invoice_Validation_Row);
		Map<String, Map<String, String>> InvoiceTableValues = new HashMap<String, Map<String, String>>();

		Map<String, String> ServiceDetails = new HashMap<String, String>();
		waitForElement(driver, vessel_Txtfield);
		String ServiceValue = getAttribute(driver, service_Txtfield_IN, "value");
		String VesselValue = getAttribute(driver, vessel_Txtfield, "value");
		String VoyageValue = getAttribute(driver, voyage_Txtfield, "value");
		String BoundValue = getText(driver, BoundInput);
		String POL_Value = getText(driver, POL_Input_All);
		String POL_TerminalValue = getText(driver, POLTerminal_Input);
		String PODValue = getText(driver, POD_Input);
		String POD_TerminalValue = getText(driver, PODTerminal_Input);
		String Call_IdValue = getText(driver, Call_Id_Input);
		String ETAValue = getText(driver, ETA_Date_Input);
		BL_Number_input = getAttribute(driver, BL_Number_Input, "value");

		List<String> ServiceHeaders = splitAndExpand(Service_Details_Headers);
		for (String head : ServiceHeaders) {
			if (head.equals("Service")) {
				ServiceDetails.put(head, ServiceValue);
			} else if (head.equals("Vessel")) {
				ServiceDetails.put(head, VesselValue);
			} else if (head.equals("Voyage")) {
				ServiceDetails.put(head, VoyageValue);
			} else if (head.equals("Bound")) {
				ServiceDetails.put(head, BoundValue);
			} else if (head.equals("POL")) {
				ServiceDetails.put(head, POL_Value);
			} else if (head.equals("POL~Terminal")) {
				ServiceDetails.put(head, POL_TerminalValue);
			} else if (head.equals("POD")) {
				ServiceDetails.put(head, PODValue);
			} else if (head.equals("POD~Terminal")) {
				ServiceDetails.put(head, POD_TerminalValue);
			} else if (head.equals("Call ID")) {
				ServiceDetails.put(head, Call_IdValue);
			} else if (head.equals("ETA")) {
				ServiceDetails.put(head, ETAValue);
			}
		}

		List<String> ROE_Values = new ArrayList<String>();

		List<String> columnHeaders = splitAndExpand(Invoice_Headers_Validate);
		for (String rowCount : InvoiceSelectRow) {
			String SelectRowValidate = String.format(Invoice_Row_Edit, rowCount);
			waitForElement(driver, importInvoice_Table_Header);
			List<Map<String, String>> tabledata1 = getTableData(driver, importInvoice_Table_Header, SelectRowValidate);
			Map<String, Map<String, String>> rowValues = getRowValuesByHeaders(tabledata1, columnHeaders, rowCount);

			if (columnHeaders.contains("Invoice Status")) {
				if (Invoice_Save_Type.equalsIgnoreCase("DRAFT")) {
					rowValues.get(rowCount).put("Invoice Status", "DRAFT");
				} else {
					rowValues.get(rowCount).put("Invoice Status", "CONFIRM");
				}
			}

			rowValues.get(rowCount).put("BL Number", BL_Number_input);
			String ROE_Value = getFirstValueByHeader(tabledata1, "ROE Type");
			ROE_Values.add(ROE_Value);

			InvoiceTableValues.putAll(rowValues);
		}
		List<Map<String, String>> TabledataFull = getTableData(driver, importInvoice_Table_Header,
				importInvoice_Table_Row);
		String AmountValuesExp_Tabledata = TableDataForReport(driver, TabledataFull, "Invoice Table Data",
				columnHeaders);

		String StartDate = InvoiceTableValues.get(InvoiceSelectRow.get(0)).get("Inv Date");
		String EndDate = InvoiceTableValues.get(InvoiceSelectRow.get(0)).get("Inv Due Date");

		Extent_cal(test, test1, "Get All the Details from Invoice Module  - End");

		moduleNavigate(driver, Agency_Master_Module_);
		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);

		globalValueSearchWindow(driver, Agency_Master_Filter_Condition, Agency_Master_Filter_type, AgencyUser, "", "",
				"", "");

		waitForElement(driver, CurrencyCode_AgencyMaster);
		String Agency_ROE_ValueExp = getAttribute(driver, CurrencyCode_AgencyMaster, "value");

		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);

		Step_Start(2, "Go to Invoice status Report", test, test1);
		moduleNavigate(driver, Invoice_Status_Module);
		waitForElement(driver, NewButton_ToolBar);
		Step_End(2, "Go to Invoice status Report", test, test1);

		Step_Start(3, "select from and To date as per Invoice Date", test, test1);
		waitForElement(driver, FromDate_ISR);
		selectDatePicker(driver, FromDate_ISR, StartDate);
		waitForElement(driver, ToDate_ISR);
		selectDatePicker(driver, ToDate_ISR, EndDate);
		Step_End(3, "select from and To date as per Invoice Date", test, test1);

		Step_Start(4, "click on show Button", test, test1);
		waitForElement(driver, ShowButton_ISR);
		click(driver, ShowButton_ISR);
		Step_End(4, "click on show Button", test, test1);

		Step_Start(5, "Verify that below Invoice Number,\r\n" + "Invoice Date,\r\n" + "Invoice Status\r\n"
				+ "Customer Code,\r\n" + "Customer Name\r\n" + "Vessel,Voyage,Bound,\r\n" + "Invoice Due Date\r\n"
				+ "BL Number\r\n" + "ETD\r\n" + "ETA\r\n" + "Invoice Currency\r\n" + "Invoice Amount", test, test1);
		waitForElement(driver, TableGrid_ISR);
		List<String> FilterHeadersName;
		if (Invoice_Save_Type.equalsIgnoreCase("DRAFT")) {
			FilterHeadersName = splitAndExpand(Invoice_Status_Filters_Draft);
		} else {
			FilterHeadersName = splitAndExpand(Invoice_Status_Filters_New);
		}

		waitForElement(driver, II_Status_Column);
		click(driver, II_Status_Column);

		waitForElement(driver, Column_Search_Input);
		click(driver, SelectAll_Column_CheckBox);

		for (String FilterHeader : FilterHeadersName) {
			waitForElement(driver, Column_Search_Input);
			clear(driver, Column_Search_Input);
			waitForElement(driver, Column_Search_Input);
			sendKeys(driver, Column_Search_Input, FilterHeader);

			String checkbox = String.format(Select_Column_tableHead, FilterHeader);
			waitForElement(driver, checkbox);
			jsClick(driver, checkbox);
		}

		if (Service_Details_Validation.equals("Yes")) {
			List<String> columns = splitAndExpand(Service_Headers_Invoice_Status);
			for (String column : columns) {
				if (Invoice_Status_Filters_New.contains(column)) {
					continue;
				}
				waitForElement(driver, Column_Search_Input);
				clear(driver, Column_Search_Input);
				waitForElement(driver, Column_Search_Input);
				sendKeys(driver, Column_Search_Input, column);

				String checkbox = String.format(Select_Column_tableHead, column);
				waitForElement(driver, checkbox);
				jsClick(driver, checkbox);
			}

		} else if (Amount_Detail_Validation.equalsIgnoreCase("Yes")) {
			List<String> columns = splitAndExpand(Amount_Validation_Header_Status);
			for (String column : columns) {
				if (Invoice_Status_Filters_Draft.contains(column)) {
					continue;
				}
				waitForElement(driver, Column_Search_Input);
				clear(driver, Column_Search_Input);
				waitForElement(driver, Column_Search_Input);
				sendKeys(driver, Column_Search_Input, column);

				String checkbox = String.format(Select_Column_tableHead, column);
				waitForElement(driver, checkbox);
				jsClick(driver, checkbox);
			}
		} else {
			List<String> columns = splitAndExpand(Invoice_Status_Table_Headers);
			for (String column : columns) {
				if (Invoice_Status_Filters_Draft.contains(column)) {
					continue;
				}
				waitForElement(driver, Column_Search_Input);
				clear(driver, Column_Search_Input);
				waitForElement(driver, Column_Search_Input);
				sendKeys(driver, Column_Search_Input, column);

				String checkbox = String.format(Select_Column_tableHead, column);
				waitForElement(driver, checkbox);
				jsClick(driver, checkbox);
			}
		}

		waitForElement(driver, II_Status_Column);
		click(driver, II_Status_Column);

		waitForElement(driver, MoreOption_Grid);
		click(driver, MoreOption_Grid);

		waitForElement(driver, FilterOption_Menu);
		click(driver, FilterOption_Menu);

		for (Map.Entry<String, Map<String, String>> entry : InvoiceTableValues.entrySet()) {
			String key = entry.getKey();
			Map<String, String> expectedList = entry.getValue();

			if (Invoice_Save_Type.equalsIgnoreCase("DRAFT")) {
				List<String> filterdetailHeader = splitAndExpand(Invoice_Status_Filters_Draft);
				for (String head : filterdetailHeader) {
					if (head.equals("Invoice Currency")) {
						String InvoiceNumber = InvoiceTableValues.get(key).get("Inv Currency");
						waitForElement(driver, InVoiceCurrency_FilterInput);
						clear(driver, InVoiceCurrency_FilterInput);
						sendKeys(driver, InVoiceCurrency_FilterInput, InvoiceNumber);
					} else if (head.equals("BL Number")) {
						waitForElement(driver, BL_Search_input);
						clear(driver, BL_Search_input);
						sendKeys(driver, BL_Search_input, BL_Number_input);
					} else if (head.equals("Invoice Category")) {
						String InvoiceCetegory = InvoiceTableValues.get(key).get("Category");
						waitForElement(driver, InVoiceCategory_FilterInput);
						clear(driver, InVoiceCategory_FilterInput);
						sendKeys(driver, InVoiceCategory_FilterInput, InvoiceCetegory);
					}
				}
			} else {
				List<String> filterdetailHeader = splitAndExpand(Invoice_Status_Filters_New);
				for (String head : filterdetailHeader) {
					if (head.equals("Invoice Number")) {
						String InvoiceNumber = InvoiceTableValues.get(key).get("Inv Number");
						waitForElement(driver, InVoiceNumber_FilterInput);
						clear(driver, InVoiceNumber_FilterInput);
						sendKeys(driver, InVoiceNumber_FilterInput, InvoiceNumber);
					} else if (head.equals("BL Number")) {
						waitForElement(driver, BL_Search_input);
						clear(driver, BL_Search_input);
						sendKeys(driver, BL_Search_input, BL_Number_input);
					}
				}
			}

			waitForElement(driver, TableGrid_ISR);
			waitForElement(driver, statusReporttableRow);
			List<Map<String, String>> StatusReport_TableData = extractTableDataByColumn(driver, TableGrid_ISR);
			System.out.println("StatusReport_TableData : " + StatusReport_TableData);
			List<String> statusHeaderList;
			if (Service_Details_Validation.equals("Yes")) {
				statusHeaderList = splitAndExpand(Service_Headers_Invoice_Status);
				Map<String, Map<String, String>> rowValues = getRowValuesByHeaders(StatusReport_TableData,
						statusHeaderList, key);

				Map<String, String> Act = rowValues.get(key);
				System.out.println("Exp Status rowValues  : " + ServiceDetails);
				System.out.println("Act Status rowValues  : " + Act);
				List<String> filterdetailHeader;
				if (Invoice_Save_Type.equalsIgnoreCase("DRAFT")) {
					filterdetailHeader = splitAndExpand(Invoice_Status_Filters_Draft);
				} else {
					filterdetailHeader = splitAndExpand(Invoice_Status_Filters_New);
				}
				statusHeaderList.addAll(filterdetailHeader);
				String Act_Tabledata = TableDataForReport(driver, StatusReport_TableData,
						"Invoice Status Report Table Data", statusHeaderList);

				if (CompareMapValues(ServiceDetails, Act)) {
					System.out.println(
							"Matched || Expected value was : " + ServiceDetails + " || Actual value was : " + Act);
					Extent_pass(driver,
							"Matched || Expected value was : " + ServiceDetails + " || Actual value was : " + Act, test,
							test1);
					Extent_pass(driver,
							"Matched || Invoice Table data was : \n" + "<pre>" + AmountValuesExp_Tabledata
									+ "</pre> \n " + "|| Status Report Table data was : \n" + "<pre>" + Act_Tabledata
									+ "</pre>",
							test, test1);
				} else {
					System.out.println(
							"Not Matched || Expected value was : " + ServiceDetails + " || Actual value was : " + Act);
					Extent_fail(driver,
							"Not Matched || Expected value was : " + ServiceDetails + " || Actual value was : " + Act,
							test, test1);
				}

			} else if (Amount_Detail_Validation.equalsIgnoreCase("Yes")) {

				int rowNum = Integer.parseInt(key);
				String ROE_ValueInvoice = ROE_Values.get(rowNum - 1);
				String AmountValue_Invoice = InvoiceTableValues.get(key).get("Amount");

				String CurrencyStatus = getFirstValueByHeader(StatusReport_TableData, "Invoice Currency");

				double USD_AmountValue;
				double AgencyMaster_Amount;
				double Agency_Amount;
				if (ROE_ValueInvoice.equalsIgnoreCase("V")) {
					moduleNavigate(driver, Voyage_ROE_Module);

					waitForElement(driver, SearchButton_Toolbar);
					click(driver, SearchButton_Toolbar);

					globalValueSearchWindow(driver, Voyage_ROE_Filter_Condition, Voyage_ROE_Filter_type, VesselValue,
							"", "", "", "");

					waitForElement(driver, Voyage_Roe_Table);
					List<Map<String, String>> VoyageROE_TableFul = extractTableDataDirect2(driver, Voyage_Roe_Table);
					String USD_Value = getValueByFirstColumnAndHeader(VoyageROE_TableFul, Voyage_Currency_Header, "USD",
							Voyage_ROE_Header);
					USD_AmountValue = getNumberValue(USD_Value);
					String AgencyMasterValues = getValueByFirstColumnAndHeader(VoyageROE_TableFul,
							Voyage_Currency_Header, Agency_ROE_ValueExp, Voyage_ROE_Header);
					AgencyMaster_Amount = getNumberValue(AgencyMasterValues);

					String AgencyValues = getValueByFirstColumnAndHeader(VoyageROE_TableFul, Voyage_Currency_Header,
							CurrencyStatus, Voyage_ROE_Header);
					Agency_Amount = getNumberValue(AgencyValues);

					waitForElement(driver, Close_Current_tab);
					click(driver, Close_Current_tab);

				} else {

					moduleNavigate(driver, Agency_ROE_Module);
					waitForElement(driver, SearchButton_Toolbar);
					click(driver, SearchButton_Toolbar);

					String DateValue;
					if (ROE_ValueInvoice.equalsIgnoreCase("S")) {
						DateValue = ETAValue;
					} else {
						DateValue = StartDate;
					}

					waitForElement(driver, type_Select1);
					click(driver, type_Select1);
					waitForElement(driver, type_Select1);
					selectByText(driver, type_Select1, Agency_ROE_Filter_Type);
					if (Agency_ROE_Filter_Type.equalsIgnoreCase("Roe date")) {
						waitForElement(driver, Date_Condition);
						selectByText(driver, Date_Condition, Agency_ROE_Filter_Condition);
						waitForElement(driver, Date_Input_);
						sendKeys(driver, Date_Input_, DateValue);
					} else {
						waitForElement(driver, globalSearch_Condition_Dropdown1);
						selectByText(driver, globalSearch_Condition_Dropdown1, Agency_ROE_Filter_Condition);
						waitForElement(driver, globalSearch_InputTextfield1);
						click(driver, globalSearch_InputTextfield1);
						sendKeys(driver, globalSearch_InputTextfield1, DateValue);
					}

					waitForElement(driver, globalSearch_Frame_SearchButton);
					click(driver, globalSearch_Frame_SearchButton);
					waitForElement(driver, retrivedGlobalValue);
					click(driver, retrivedGlobalValue);
					waitForElement(driver, SelectButton);
					click(driver, SelectButton);

					waitForElement(driver, AgencyRoe_TableRow);
					List<Map<String, String>> AgencyROE_TableFul = getTableData(driver, AgencyRoe_TableHeader,
							AgencyRoe_TableRow);

					String USD_Value = getValueByFirstColumnAndHeader(AgencyROE_TableFul, Agency_ROE_Currency_Header,
							"USD", Agency_ROE_Header);
					USD_AmountValue = getNumberValue(USD_Value);
					String AgencyMasterValues = getValueByFirstColumnAndHeader(AgencyROE_TableFul,
							Agency_ROE_Currency_Header, Agency_ROE_ValueExp, Agency_ROE_Header);
					AgencyMaster_Amount = getNumberValue(AgencyMasterValues);

					String AgencyValues = getValueByFirstColumnAndHeader(AgencyROE_TableFul, Agency_ROE_Currency_Header,
							CurrencyStatus, Agency_ROE_Header);
					Agency_Amount = getNumberValue(AgencyValues);

					waitForElement(driver, Close_Current_tab);
					click(driver, Close_Current_tab);
				}
				double toleranceAmounut = Double.parseDouble(Tolerance_Value);
				waitForElement(driver, TableGrid_ISR);
				double Exp_Amount_Invoice = getNumberValue(AmountValue_Invoice);
				List<String> columns = splitAndExpand(Amount_Validation_Header_Status);
				for (String col : columns) {
					String value = getFirstValueByHeader(StatusReport_TableData, col);
					System.out.println("col  :  " + col);
					System.out.println("value  :  " + value);
					double AmountValue = getNumberValue(value);
					if (col.equals("Invoice Amount")) {
						if (Exp_Amount_Invoice == AmountValue) {
							System.out.println(col + " Matched for " + CurrencyStatus + "  Agency : "
									+ Agency_ROE_ValueExp + " || Expected value was : " + Exp_Amount_Invoice
									+ " || Actual value was : " + AmountValue);
							Extent_pass(driver,
									col + " Matched for " + CurrencyStatus + " || Expected value was : "
											+ Exp_Amount_Invoice + " || Actual value was : " + AmountValue,
									test, test1);
						} else {
							System.out.println(col + " Not Matched for " + CurrencyStatus + "  Agency : "
									+ Agency_ROE_ValueExp + " || Expected value was : " + Exp_Amount_Invoice
									+ " || Actual value was : " + AmountValue);
							Extent_fail(driver,
									col + " Not Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
											+ " || Expected value was : " + Exp_Amount_Invoice
											+ " || Actual value was : " + AmountValue,
									test, test1);
						}
					} else if (col.equals("Invoice Amount In USD")) {
						double usdAmountExp = Exp_Amount_Invoice * (USD_AmountValue / Agency_Amount);
						usdAmountExp = Double.parseDouble(String.format("%.2f", usdAmountExp));
						if (compareAmounts(usdAmountExp, AmountValue, toleranceAmounut)) {
							System.out.println(col + " Matched for " + CurrencyStatus + "  Agency : "
									+ Agency_ROE_ValueExp + " || Expected value was : " + usdAmountExp
									+ " || Actual value was : " + AmountValue);
							Extent_pass(driver,
									col + " Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
											+ " || Expected value was : " + usdAmountExp + " || Actual value was : "
											+ AmountValue,
									test, test1);
						} else {
							System.out.println(col + " Not Matched for " + CurrencyStatus + "  Agency : "
									+ Agency_ROE_ValueExp + " || Expected value was : " + usdAmountExp
									+ " || Actual value was : " + AmountValue);
							Extent_fail(driver,
									col + " Not Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
											+ " || Expected value was : " + usdAmountExp + " || Actual value was : "
											+ AmountValue,
									test, test1);
						}
					} else if (col.equals("Invoice Amount In Home")) {
						Extent_cal(test, test1, "Find the Home Currnecy from agency master - Start");

						if (CurrencyStatus.equals(Agency_ROE_ValueExp)) {

							Extent_cal(test, test1,
									"Case 1: If Invoice currency and Agency master Currency Same Directly Paste the Invoice Amount Value in Invoice Amount in Home Currency - Start");
							if (Exp_Amount_Invoice == AmountValue) {
								System.out.println(col + " Matched for " + CurrencyStatus + "  Agency : "
										+ Agency_ROE_ValueExp + " || Expected value was : " + Exp_Amount_Invoice
										+ " || Actual value was : " + AmountValue);
								Extent_pass(driver,
										col + " Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
												+ " || Expected value was : " + Exp_Amount_Invoice
												+ " || Actual value was : " + AmountValue,
										test, test1);
							} else {
								System.out.println(col + " Not Matched for " + CurrencyStatus + "  Agency : "
										+ Agency_ROE_ValueExp + " || Expected value was : " + Exp_Amount_Invoice
										+ " || Actual value was : " + AmountValue);
								Extent_fail(driver,
										col + " Not Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
												+ " || Expected value was : " + Exp_Amount_Invoice
												+ " || Actual value was : " + AmountValue,
										test, test1);
							}
							Extent_cal(test, test1,
									"Case 1: If Invoice currency and Agency master Currency Same Directly Paste the Invoice Amount Value in Invoice Amount in Home Currency - End");

						} else if (CurrencyStatus.equalsIgnoreCase("USD")) {

							Extent_cal(test, test1,
									"Case2 : If Invoice currency and Agency master Currency Different follow below, \r\n"
											+ "if agency master currency is USD Follow Below steps -  Start");
							double expHomeAmount = Exp_Amount_Invoice * AgencyMaster_Amount;
							if (compareAmounts(expHomeAmount, AmountValue, toleranceAmounut)) {
								System.out.println(col + " Matched for " + CurrencyStatus + "  Agency : "
										+ Agency_ROE_ValueExp + " || Expected value was : " + expHomeAmount
										+ " || Actual value was : " + AmountValue);
								Extent_pass(driver,
										col + " Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
												+ " || Expected value was : " + expHomeAmount
												+ " || Actual value was : " + AmountValue,
										test, test1);
							} else {
								System.out.println(col + " Not Matched for " + CurrencyStatus + "  Agency : "
										+ Agency_ROE_ValueExp + " || Expected value was : " + expHomeAmount
										+ " || Actual value was : " + AmountValue);
								Extent_fail(driver,
										col + " Not Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
												+ " || Expected value was : " + expHomeAmount
												+ " || Actual value was : " + AmountValue,
										test, test1);
							}
							Extent_cal(test, test1,
									"Case2 : If Invoice currency and Agency master Currency Different follow below, \r\n"
											+ "if agency master currency is USD Follow Below steps -  End");
						} else {
							Extent_cal(test, test1,
									"Case2 A : if agency master currency is Third Party(Not USD and Not Invoice Currency) Follow Below steps  - Start");

							double expHomeAmount = Exp_Amount_Invoice * (AgencyMaster_Amount / Agency_Amount);
							if (compareAmounts(expHomeAmount, AmountValue, toleranceAmounut)) {
								System.out.println(col + " Matched for " + CurrencyStatus + "  Agency : "
										+ Agency_ROE_ValueExp + " || Expected value was : " + expHomeAmount
										+ " || Actual value was : " + AmountValue);
								Extent_pass(driver,
										col + " Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
												+ " || Expected value was : " + expHomeAmount
												+ " || Actual value was : " + AmountValue,
										test, test1);
							} else {
								System.out.println(col + " Not Matched for " + CurrencyStatus + "  Agency : "
										+ Agency_ROE_ValueExp + " || Expected value was : " + expHomeAmount
										+ " || Actual value was : " + AmountValue);
								Extent_fail(driver,
										col + " Not Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
												+ " || Expected value was : " + expHomeAmount
												+ " || Actual value was : " + AmountValue,
										test, test1);
							}
							Extent_cal(test, test1,
									"Case2 A : if agency master currency is Third Party(Not USD and Not Invoice Currency) Follow Below steps  - End");

						}
						Extent_cal(test, test1, "Find the Home Currnecy from agency master - End");
					}

					if (columnHeaders.contains("Balance")) {
						String BalanceAmount_Invoice = InvoiceTableValues.get(key).get("Balance");
						double Exp_BalaceAmount_Invoice = getNumberValue(BalanceAmount_Invoice);

						if (col.equals("Balance Amount")) {
							if (Exp_BalaceAmount_Invoice == AmountValue) {
								System.out.println(col + " Matched for " + CurrencyStatus + "  Agency : "
										+ Agency_ROE_ValueExp + " || Expected value was : " + Exp_BalaceAmount_Invoice
										+ " || Actual value was : " + AmountValue);
								Extent_pass(driver,
										col + " Matched for " + CurrencyStatus + " || Expected value was : "
												+ Exp_BalaceAmount_Invoice + " || Actual value was : " + AmountValue,
										test, test1);
							} else {
								System.out.println(col + " Not Matched for " + CurrencyStatus + "  Agency : "
										+ Agency_ROE_ValueExp + " || Expected value was : " + Exp_BalaceAmount_Invoice
										+ " || Actual value was : " + AmountValue);
								Extent_fail(driver,
										col + " Not Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
												+ " || Expected value was : " + Exp_BalaceAmount_Invoice
												+ " || Actual value was : " + AmountValue,
										test, test1);
							}
						} else if (col.equals("Balance Amount In USD")) {
							double usdAmountExp = Exp_BalaceAmount_Invoice * (USD_AmountValue / AgencyMaster_Amount);
							usdAmountExp = Double.parseDouble(String.format("%.2f", usdAmountExp));
							if (compareAmounts(usdAmountExp, AmountValue, toleranceAmounut)) {
								System.out.println(col + " Matched for " + CurrencyStatus + "  Agency : "
										+ Agency_ROE_ValueExp + " || Expected value was : " + usdAmountExp
										+ " || Actual value was : " + AmountValue);
								Extent_pass(driver,
										col + " Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
												+ " || Expected value was : " + usdAmountExp + " || Actual value was : "
												+ AmountValue,
										test, test1);
							} else {
								System.out.println(col + " Not Matched for " + CurrencyStatus + "  Agency : "
										+ Agency_ROE_ValueExp + " || Expected value was : " + usdAmountExp
										+ " || Actual value was : " + AmountValue);
								Extent_fail(driver,
										col + " Not Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
												+ " || Expected value was : " + usdAmountExp + " || Actual value was : "
												+ AmountValue,
										test, test1);
							}
						} else if (col.equals("Balance Amount In Home")) {
							if (CurrencyStatus.equals(Agency_ROE_ValueExp)) {
								Extent_cal(test, test1,
										"Case 1: If Invoice currency and Agency master Currency Same Directly Paste the Invoice Amount Value in Invoice Amount in Home Currency - Start");
								if (Exp_BalaceAmount_Invoice == AmountValue) {
									System.out.println(col + " Matched for " + CurrencyStatus + "  Agency : "
											+ Agency_ROE_ValueExp + " || Expected value was : "
											+ Exp_BalaceAmount_Invoice + " || Actual value was : " + AmountValue);
									Extent_pass(driver,
											col + " Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
													+ " || Expected value was : " + Exp_BalaceAmount_Invoice
													+ " || Actual value was : " + AmountValue,
											test, test1);
								} else {
									System.out.println(col + " Not Matched for " + CurrencyStatus + "  Agency : "
											+ Agency_ROE_ValueExp + " || Expected value was : "
											+ Exp_BalaceAmount_Invoice + " || Actual value was : " + AmountValue);
									Extent_fail(driver, col + " Not Matched for " + CurrencyStatus + "  Agency : "
											+ Agency_ROE_ValueExp + " || Expected value was : "
											+ Exp_BalaceAmount_Invoice + " || Actual value was : " + AmountValue, test,
											test1);
								}
								Extent_cal(test, test1,
										"Case 1: If Invoice currency and Agency master Currency Same Directly Paste the Invoice Amount Value in Invoice Amount in Home Currency - End");

							} else if (CurrencyStatus.equalsIgnoreCase("USD")) {

								Extent_cal(test, test1,
										"Case2 : If Invoice currency and Agency master Currency Different follow below, \r\n"
												+ "if agency master currency is USD Follow Below steps -  Start");
								double expHomeAmount = Exp_BalaceAmount_Invoice * AgencyMaster_Amount;
								if (compareAmounts(expHomeAmount, AmountValue, toleranceAmounut)) {
									System.out.println(col + " Matched for " + CurrencyStatus + "  Agency : "
											+ Agency_ROE_ValueExp + " || Expected value was : " + expHomeAmount
											+ " || Actual value was : " + AmountValue);
									Extent_pass(driver,
											col + " Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
													+ " || Expected value was : " + expHomeAmount
													+ " || Actual value was : " + AmountValue,
											test, test1);
								} else {
									System.out.println(col + " Not Matched for " + CurrencyStatus + "  Agency : "
											+ Agency_ROE_ValueExp + " || Expected value was : " + expHomeAmount
											+ " || Actual value was : " + AmountValue);
									Extent_fail(driver,
											col + " Not Matched for " + CurrencyStatus + "  Agency : "
													+ Agency_ROE_ValueExp + " || Expected value was : " + expHomeAmount
													+ " || Actual value was : " + AmountValue,
											test, test1);
								}
								Extent_cal(test, test1,
										"Case2 : If Invoice currency and Agency master Currency Different follow below, \r\n"
												+ "if agency master currency is USD Follow Below steps -  End");
							} else {
								Extent_cal(test, test1,
										"Case2 A : if agency master currency is Third Party(Not USD and Not Invoice Currency) Follow Below steps  - Start");

								double expHomeAmount = Exp_BalaceAmount_Invoice * (AgencyMaster_Amount / Agency_Amount);
								if (compareAmounts(expHomeAmount, AmountValue, toleranceAmounut)) {
									System.out.println(col + " Matched for " + CurrencyStatus + "  Agency : "
											+ Agency_ROE_ValueExp + " || Expected value was : " + expHomeAmount
											+ " || Actual value was : " + AmountValue);
									Extent_pass(driver,
											col + " Matched for " + CurrencyStatus + "  Agency : " + Agency_ROE_ValueExp
													+ " || Expected value was : " + expHomeAmount
													+ " || Actual value was : " + AmountValue,
											test, test1);
								} else {
									System.out.println(col + " Not Matched for " + CurrencyStatus + "  Agency : "
											+ Agency_ROE_ValueExp + " || Expected value was : " + expHomeAmount
											+ " || Actual value was : " + AmountValue);
									Extent_fail(driver,
											col + " Not Matched for " + CurrencyStatus + "  Agency : "
													+ Agency_ROE_ValueExp + " || Expected value was : " + expHomeAmount
													+ " || Actual value was : " + AmountValue,
											test, test1);
								}
								Extent_cal(test, test1,
										"Case2 A : if agency master currency is Third Party(Not USD and Not Invoice Currency) Follow Below steps  - End");
							}
						}

					}
				}

			} else {

				statusHeaderList = splitAndExpand(Invoice_Status_Table_Headers);

				Map<String, String> headerMapping = new HashMap<>();
				headerMapping.put("Inv Number", "Invoice Number");
				headerMapping.put("Category", "Invoice Category");
				headerMapping.put("Inv Due Date", "Invoice Due Date");
				headerMapping.put("Inv Currency", "Invoice Currency");
				headerMapping.put("Inv Date", "Invoice Date");

				headerMapping.put("Balance", "Balance Amount");
				headerMapping.put("Customer Name", "Customer Name");
				headerMapping.put("Customer Code", "Customer Code");
				headerMapping.put("Invoice Status", "Invoice Status");
				headerMapping.put("BL Number", "BL Number");

				statusHeaderList = splitAndExpand(Invoice_Status_Table_Headers);
				Map<String, Map<String, String>> rowValues = getRowValuesByHeaders(StatusReport_TableData,
						statusHeaderList, key);

				Map<String, String> Act = rowValues.get(key);
				System.out.println("Exp Status rowValues  : " + expectedList);
				System.out.println("Act Status rowValues  : " + Act);
				List<String> filterdetailHeader;
				if (Invoice_Save_Type.equalsIgnoreCase("DRAFT")) {
					filterdetailHeader = splitAndExpand(Invoice_Status_Filters_Draft);
				} else {
					filterdetailHeader = splitAndExpand(Invoice_Status_Filters_New);
				}
				statusHeaderList.addAll(filterdetailHeader);
				String Act_Tabledata = TableDataForReport(driver, StatusReport_TableData,
						"Invoice Status Report Table Data", statusHeaderList);

				if (CompareMapValues(expectedList, Act)) {
					System.out.println(
							"Matched || Expected value was : " + expectedList + " || Actual value was : " + Act);
					Extent_pass(driver,
							"Matched || Expected value was : " + expectedList + " || Actual value was : " + Act, test,
							test1);
					Extent_pass(driver,
							"Matched || Invoice Table data was : \n" + "<pre>" + AmountValuesExp_Tabledata
									+ "</pre> \n " + "|| Status Report Table data was : \n" + "<pre>" + Act_Tabledata
									+ "</pre>",
							test, test1);
				} else {
					System.out.println(
							"Not Matched || Expected value was : " + expectedList + " || Actual value was : " + Act);
					Extent_fail(driver,
							"Not Matched || Expected value was : " + expectedList + " || Actual value was : " + Act,
							test, test1);
				}

			}
		}

		Step_End(5, "Verify that below Invoice Number,\r\n" + "Invoice Date,\r\n" + "Invoice Status\r\n"
				+ "Customer Code,\r\n" + "Customer Name\r\n" + "Vessel,Voyage,Bound,\r\n" + "Invoice Due Date\r\n"
				+ "BL Number\r\n" + "ETD\r\n" + "ETA\r\n" + "Invoice Currency\r\n" + "Invoice Amount", test, test1);

		if (Delete_Invoice.equalsIgnoreCase("Yes")) {
			Extent_cal(test, test1, "Delete / Reverse Invoice - Start");
			if (!Invoice_Save_Type.equalsIgnoreCase("DRAFT")) {
				moduleNavigate(driver, Invoice_Reversel_Module);

				newButton(driver);

				waitForElement(driver, invoiceNo_SearchButton);
				click(driver, invoiceNo_SearchButton);

				globalValueSearchWindow(driver, Reversal_Condition, Reversal_Filter_Type, BL_Number_input, "", "", "",
						"");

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
							"Matched || Expected : " + Reversal_Invoice_Popup + "  || Actual : " + ReversalMessage);
					Extent_fail(driver,
							"Matched || Expected : " + Reversal_Invoice_Popup + "  || Actual : " + ReversalMessage,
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
