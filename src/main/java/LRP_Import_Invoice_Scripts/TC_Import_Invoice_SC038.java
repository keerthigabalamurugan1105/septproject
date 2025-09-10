package LRP_Import_Invoice_Scripts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC038 extends Keywords {

	public void Import_Invoice_SC038(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws Exception {

		String testcase_Name = "TC_Import_Invoice_SC038";
		
		


		String username = Excel_data.get("Username");
		String pass_word = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");

		String Invoice_Number = Excel_data.get("Invoice_Number");
		String Select_Invoice_Mode = Excel_data.get("Select_Invoice_Mode");

		String BL_Filter_Type = Excel_data.get("BL_Filter_Type");
		String BL_Condition = Excel_data.get("BL_Condition");
		String BL_Number_input = Excel_data.get("BL_Number_input");

		String Invoice_Validation_Row = Excel_data.get("Invoice_Validation_Row");
		String Invoice_Headers_Validate = Excel_data.get("Invoice_Headers_Validate");

		String Service_Details_Headers = Excel_data.get("Service_Details_Headers");
		String Service_Details_Validation = Excel_data.get("Service_Details_Validation");

		String Agency_Master_Module_ = Excel_data.get("Agency_Master_Module_");
		String Agency_Master_Filter_type = Excel_data.get("Agency_Master_Filter_type");
		String Agency_Master_Filter_Condition = Excel_data.get("Agency_Master_Filter_Condition");

		String Invoice_Status_Module = Excel_data.get("Invoice_Status_Module");
		String Invoice_Status_Table_Headers = Excel_data.get("Invoice_Status_Table_Headers");
		String Invoice_Status_Filters_New = Excel_data.get("Invoice_Status_Filters_New");
		String Service_Headers_Invoice_Status = Excel_data.get("Service_Headers_Invoice_Status");

		String Amount_Detail_Validation = Excel_data.get("Amount_Detail_Validation");
		String Amount_Validation_Header_Status = Excel_data.get("Amount_Validation_Header_Status");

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

		String Invoice_ModuleType = Excel_data.get("Invoice_ModuleType");
		String Tolerance_Value = Excel_data.get("Tolerance_Value");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		LRP_Login(driver, username, pass_word);
		verifyMainMenu(driver);

		SwitchProfile(driver, AgencyUser);

		Step_Start(1, "Open Invoice Module", test, test1);

		moduleNavigate(driver, Invoice_ModuleType);
		waitForElement(driver, SearchButton_Toolbar);

		Step_End(1, "Open Invoice Module", test, test1);

		Step_Start(2, "Select the Invoice Mode", test, test1);
		waitForElement(driver, Invoice_Mode_Input_All);
		click(driver, Invoice_Mode_Input_All);

		String modeSelect = String.format(DropDown_Select, Select_Invoice_Mode);
		;
		waitForElement(driver, modeSelect);
		click(driver, modeSelect);
		Step_End(2, "Select the Invoice Mode", test, test1);

		Step_Start(3, " Click Search Button and Load the BL", test, test1);
		waitForElement(driver, SearchButton_Toolbar);
		click(driver, SearchButton_Toolbar);

		globalValueSearchWindow1(driver, BL_Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

		waitForElement(driver, Invoice_Filter_Input);
		click(driver, Invoice_Filter_Input);
		sendKeys(driver, Invoice_Filter_Input, Invoice_Number);

		Step_Start(4,
				" Verify that Invoice not in VOID status - If it is VOID Exist and Msg to delivered as Data is not Correct",
				test, test1);

		waitForElement(driver, Invoice_StatusHeader);
		String columnnum = getAttribute(driver, Invoice_StatusHeader, "aria-colindex");
		String statusColum = String.format(Invoice_StatusColumn, columnnum);
		waitForElement(driver, statusColum);
		String StatusValue = getText(driver, statusColum);

		if (StatusValue.equalsIgnoreCase("VOID")) {
			System.out.println("Invoice status is VOID, please check the input ");
			Extent_FailNew(driver, "Invoice status is VOID, please check the input ", test, test1);
		}
		Step_End(4,
				" Verify that Invoice not in VOID status - If it is VOID Exist and Msg to delivered as Data is not Correct",
				test, test1);
		waitForElement(driver, retrivedGlobalValue);
		click(driver, retrivedGlobalValue);
		waitForElement(driver, SelectButton);
		click(driver, SelectButton);
		Step_End(3, " Click Search Button and Load the BL", test, test1);

		Extent_cal(test, test1, "Get All the Details from Invoice Module  - start");

		List<String> InvoiceSelectRow = splitAndExpand(Invoice_Validation_Row);
		Map<String, Map<String, String>> InvoiceTableValues = new HashMap<String, Map<String, String>>();

		Map<String, String> ServiceDetails = new HashMap<String, String>();

		String ServiceValue;
		String VesselValue;
		String VoyageValue;
		if (Invoice_ModuleType.equals("Export Invoice")) {
			waitForElement(driver, Service_Field_Export);
			ServiceValue = getAttribute(driver, Service_Field_Export, "value");
		} else {
			waitForElement(driver, service_Txtfield_All);
			ServiceValue = getAttribute(driver, service_Txtfield_All, "value");
		}

		if (Invoice_ModuleType.equals("Invoice")) {
			waitForElement(driver, Vessel_TxtField_Invoice);
			VesselValue = getAttribute(driver, Vessel_TxtField_Invoice, "value");
		} else {
			waitForElement(driver, vessel_Txtfield_All);
			VesselValue = getAttribute(driver, vessel_Txtfield_All, "value");
		}

		if (Invoice_ModuleType.equals("Invoice")) {
			VoyageValue = getAttribute(driver, voyage_Txtfield_Invoice, "value");
		} else {
			VoyageValue = getAttribute(driver, voyage_Txtfield_All, "value");
		}

		String BoundValue = getText(driver, BoundInput_All);
		String POL_Value;
		if (Invoice_ModuleType.equals("Invoice")) {
			POL_Value = getAttribute(driver, POL_Input_Invoice, "value");
		} else {
			POL_Value = getText(driver, POL_Input_All);
		}

		String POL_TerminalValue = getText(driver, POLTerminal_Input_All);
		String PODValue = getText(driver, POD_Input_All);
		String POD_TerminalValue = getText(driver, PODTerminal_Input_All);
		String Call_IdValue;
		if (Invoice_ModuleType.equals("Invoice")) {
			Call_IdValue = getAttribute(driver, Call_Id_Input_Invoice, "value");
		} else {
			Call_IdValue = getText(driver, Call_Id_Input_All);
		}
		String ETAValue = getText(driver, ETA_Date_Input_All);

		BL_Number_input = getAttribute(driver, BL_Number_Input_All, "value");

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
			} else if (head.equals("ETD")) {
				ServiceDetails.put(head, ETAValue);
			}
		}

		List<String> ROE_Values = new ArrayList<String>();

		List<String> columnHeaders = splitAndExpand(Invoice_Headers_Validate);
		for (String rowCount : InvoiceSelectRow) {
			String SelectRowValidate = String.format(Invoice_Row_AllPage, rowCount);
			waitForElement(driver, Invoice_Table_Header_All);
			List<Map<String, String>> tabledata1 = getTableData(driver, Invoice_Table_Header_All, SelectRowValidate);
			Map<String, Map<String, String>> rowValues = getRowValuesByHeaders(tabledata1, columnHeaders, rowCount);

			if (!Select_Invoice_Mode.equals("Manifest Corrector Invoice")) {
				rowValues.get(rowCount).put("BL Number", BL_Number_input);
			} else {
				rowValues.get(rowCount).put("MCN Number", BL_Number_input);
			}

			String ROE_Value = getFirstValueByHeader(tabledata1, "ROE Type");
			ROE_Values.add(ROE_Value);

			InvoiceTableValues.putAll(rowValues);
		}

		List<Map<String, String>> TabledataFull = getTableData(driver, Invoice_Table_Header_All, Invoice_Table_Row_All);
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

		Step_Start(5, "Go to Invoice status Report", test, test1);
		moduleNavigate(driver, Invoice_Status_Module);
		waitForElement(driver, NewButton_ToolBar);
		Step_End(5, "Go to Invoice status Report", test, test1);

		Step_Start(6, "select from and To date as per Invoice Date", test, test1);

		waitForElement(driver, FromDate_ISR);
		selectDatePicker(driver, FromDate_ISR, StartDate);

		waitForElement(driver, ToDate_ISR);

		selectDatePicker(driver, ToDate_ISR, EndDate);
		Step_End(6, "select from and To date as per Invoice Date", test, test1);

		Step_Start(7, "click on show Button", test, test1);

		waitForElement(driver, ShowButton_ISR);
		click(driver, ShowButton_ISR);

		Step_End(7, "click on show Button", test, test1);

		Step_Start(8, "Verify that below Invoice Number,\r\n" + "Invoice Date,\r\n" + "Invoice Status\r\n"
				+ "Customer Code,\r\n" + "Customer Name\r\n" + "Vessel,Voyage,Bound,\r\n" + "Invoice Due Date\r\n"
				+ "BL Number\r\n" + "ETD\r\n" + "ETA\r\n" + "Invoice Currency\r\n" + "Invoice Amount", test, test1);
		waitForElement(driver, TableGrid_ISR);
		List<String> FilterHeadersName = splitAndExpand(Invoice_Status_Filters_New);

		waitForElement(driver, II_Status_Column);
		click(driver, II_Status_Column);

		waitForElement(driver, Column_Search_Input);
		click(driver, SelectAll_Column_CheckBox);

		for (String FilterHeader : FilterHeadersName) {
			waitForElement(driver, Column_Search_Input);
			clear(driver, Column_Search_Input);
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
		} else {
			List<String> columns = splitAndExpand(Invoice_Status_Table_Headers);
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
				} else if (Select_Invoice_Mode.equals("Manifest Corrector Invoice")) {
					waitForElement(driver, MCN_NumberFilter_Input);
					clear(driver, MCN_NumberFilter_Input);
					sendKeys(driver, MCN_NumberFilter_Input, BL_Number_input);
				}
			}

			waitForElement(driver, TableGrid_ISR);
			waitForElement(driver, statusReporttableRow);
			List<Map<String, String>> StatusReport_TableData = extractTableDataByColumnWithoutScroll(driver, TableGrid_ISR);
			System.out.println("StatusReport_TableData : " + StatusReport_TableData);
			List<String> statusHeaderList;
			if (Service_Details_Validation.equals("Yes")) {
				statusHeaderList = splitAndExpand(Service_Headers_Invoice_Status);
				Map<String, Map<String, String>> rowValues = getRowValuesByHeaders(StatusReport_TableData,
						statusHeaderList, key);

				Map<String, String> Act = rowValues.get(key);
				System.out.println("Exp Status rowValues  : " + ServiceDetails);
				System.out.println("Act Status rowValues  : " + Act);
				List<String> filterdetailHeader1 = splitAndExpand(Invoice_Status_Filters_New);

				statusHeaderList.addAll(filterdetailHeader1);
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

					globalValueSearchWindow1(driver, Voyage_ROE_Filter_Condition, Voyage_ROE_Filter_type, VesselValue,
							"", "", "", "");

					waitForElement(driver, voyage_code_input);
					sendKeys(driver, voyage_code_input, VoyageValue);
					waitForElement(driver, retrivedGlobalValue);
					click(driver, retrivedGlobalValue);
					waitForElement(driver, SelectButton);
					click(driver, SelectButton);

					waitForElement(driver, Voyage_Roe_Table);
					List<Map<String, String>> VoyageROE_TableFul = extractTableDataDirect2(driver, Voyage_Roe_Table);
					String USD_Value = getValueByFirstColumnAndHeader(VoyageROE_TableFul, Voyage_Currency_Header, "USD",
							Voyage_ROE_Header);
					USD_AmountValue = getNumberValue1(USD_Value);
					String AgencyMasterValues = getValueByFirstColumnAndHeader(VoyageROE_TableFul,
							Voyage_Currency_Header, Agency_ROE_ValueExp, Voyage_ROE_Header);
					AgencyMaster_Amount = getNumberValue1(AgencyMasterValues);

					String AgencyValues = getValueByFirstColumnAndHeader(VoyageROE_TableFul, Voyage_Currency_Header,
							CurrencyStatus, Voyage_ROE_Header);
					Agency_Amount = getNumberValue1(AgencyValues);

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
					USD_AmountValue = getNumberValue1(USD_Value);
					String AgencyMasterValues = getValueByFirstColumnAndHeader(AgencyROE_TableFul,
							Agency_ROE_Currency_Header, Agency_ROE_ValueExp, Agency_ROE_Header);
					AgencyMaster_Amount = getNumberValue1(AgencyMasterValues);

					String AgencyValues = getValueByFirstColumnAndHeader(AgencyROE_TableFul, Agency_ROE_Currency_Header,
							CurrencyStatus, Agency_ROE_Header);
					Agency_Amount = getNumberValue1(AgencyValues);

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
							double usdAmountExp = Exp_BalaceAmount_Invoice * (USD_AmountValue / Agency_Amount);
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
				headerMapping.put("MCN Number", "Invoiced MCN Reference");

				statusHeaderList = splitAndExpand(Invoice_Status_Table_Headers);
				Map<String, Map<String, String>> rowValues = getRowValuesByHeaders(StatusReport_TableData,
						statusHeaderList, key);

				Map<String, String> Act = rowValues.get(key);
				System.out.println("Exp Status rowValues  : " + expectedList);
				System.out.println("Act Status rowValues  : " + Act);
				filterdetailHeader = splitAndExpand(Invoice_Status_Filters_New);

				statusHeaderList.addAll(filterdetailHeader);
				String Act_Tabledata = TableDataForReport(driver, StatusReport_TableData,
						"Invoice Status Report Table Data", statusHeaderList);

				if (compareMapsNew(expectedList, Act, headerMapping)) {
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

		Step_End(8, "Verify that below Invoice Number,\r\n" + "Invoice Date,\r\n" + "Invoice Status\r\n"
				+ "Customer Code,\r\n" + "Customer Name\r\n" + "Vessel,Voyage,Bound,\r\n" + "Invoice Due Date\r\n"
				+ "BL Number\r\n" + "ETD\r\n" + "ETA\r\n" + "Invoice Currency\r\n" + "Invoice Amount", test, test1);

	}

}
