package LRP_Import_Invoice_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC039 extends Keywords {

	public void Import_Invoice_SC039(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws Exception {

		String testcase_Name = "TC_Import_Invoice_SC039";
		
		


		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser").trim();
		String uninvoiced_BL_Report_Module = Excel_data.get("Uninvoiced_BL_Report_Module");
		String Condition = Excel_data.get("Condition");
		String blType = Excel_data.get("BL_Type");
		String date_Input = Excel_data.get("Date");
		String scope = Excel_data.get("Scope");
		String service_input = Excel_data.get("service_input");
		String vessel_code_input = Excel_data.get("vessel_code_input");
		String voyage_code = Excel_data.get("voyage_code_input");
		String agency_Code = Excel_data.get("Agency_Code");
		String bl_RadioButton = Excel_data.get("BL_RadioButton");
		String MCN_RadioButton = Excel_data.get("MCN_RadioButton");
		String exclude_Checkbox = Excel_data.get("Exclude_Checkbox");
		String agency_Line = Excel_data.get("Agency_Line");
		String datePicker = Excel_data.get("DatePicker");

		String PLA_Code = Excel_data.get("PLA_Code");
		String POL_Code = Excel_data.get("POL_Code");
		String POD_code = Excel_data.get("POD_code");
		String PLD_Code = Excel_data.get("PLD_Code");
		String bl_Number = Excel_data.get("BL_Number");
		String columnHeaders = Excel_data.get("ColumnHeaders_All");

		String module_BillOfLading = Excel_data.get("Module_BillOfLading");
		String MCN_Module = Excel_data.get("MCN_Module");
		String Select_Search_Type_MCN = Excel_data.get("Select_Search_Type_MCN");
		String Select_Search_Type_BOL = Excel_data.get("Select_Search_Type_BOL");
		String globalSearchCondition = Excel_data.get("GlobalSearchCondition");

		String BOL_Table_Name = Excel_data.get("BOL_Table_Name");
		String BOL_Table_Headers = Excel_data.get("BOL_Table_Headers");
		String BOL_ChargesTable_Name = Excel_data.get("BOL_ChargesTable_Name");
		String BOL_Charges_Table_Headers = Excel_data.get("BOL_Charges_Table_Headers");

		String MCN_Table_Name = Excel_data.get("MCN_Table_Name");
		String ColumnHeaders_MCN = Excel_data.get("ColumnHeaders_MCN");
		String MCN_ChargesTable_Name = Excel_data.get("MCN_ChargesTable_Name");
		String MCN_Charges_Table_Header = Excel_data.get("MCN_Charges_Table_Headers");

		String ServiceCode_Header = Excel_data.get("ServiceCode_Header");
		String VesselCode_Header = Excel_data.get("VesselCode_Header");
		String Voyage_Header = Excel_data.get("Voyage_Header");
		String PLA_Header = Excel_data.get("PLA_Header");
		String POL_Header = Excel_data.get("POL_Header");
		String POD_Header = Excel_data.get("POD_Header");
		String PLD_Header = Excel_data.get("PLD_Header");

		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);

		verifyMainMenu(driver);

		if (agency_Line.equals("Agency")) {

			Step_Start(1, "If it is Agency Switch the agency mentioned in Test Data  then follow below steps,", test,
					test1);

			SwitchProfile(driver, AgencyUser);

			Step_End(1, "If it is Agency Switch the agency mentioned in Test Data  then follow below steps,", test,
					test1);

		} else {
			Step_Start(1, "if it is Line No need to switch agency u can Directly Open Module and go below", test,
					test1);

			System.out.println("Switched to Line");
			Extent_pass(driver, "Switched to Line", test, test1);

			Step_End(1, "if it is Line No need to switch agency u can Directly Open Module and go below", test, test1);

		}

		Step_Start(2, "Open Uninvoiced BL Report", test, test1);

		moduleNavigate(driver, uninvoiced_BL_Report_Module);

		Step_End(2, "Open Uninvoiced BL Report", test, test1);

		Step_Start(3, "CLick on New Button,", test, test1);

		newButton(driver);

		Step_End(3, "CLick on New Button,", test, test1);
		Step_Start(4, "Select BL type (ALL/Export/Import) it has to be from Test Data,", test, test1);

		waitForElement(driver, bl_Type_Dropdown_UIB);
		click(driver, bl_Type_Dropdown_UIB);

		String select_blType = String.format(bl_Type_Dropdown_Option_UIB, blType);
		waitForElement(driver, select_blType);
		click(driver, select_blType);

		Step_End(4, "Select BL type (ALL/Export/Import) it has to be from Test Data,", test, test1);
		Step_Start(5, "Select the Date (Refer from Test Data- if Date Not Give do pass Any date)", test, test1);

		if (!date_Input.equals("")) {
			if (datePicker.equalsIgnoreCase("Yes")) {
				selectDatePicker(driver, date_UIB, date_Input);

			} else {
				click(driver, date_UIB);
				clear(driver, date_UIB);
				waitForElement(driver, date_UIB);
				sendKeys(driver, date_UIB, date_Input);
			}
		}

		Step_End(5, "Select the Date (Refer from Test Data- if Date Not Give do pass Any date)", test, test1);
		Step_Start(6,
				"Select BL/MCN Radio button(refer from Test data, Which is Applicable for only Export and Import if nothing entered to click anything)",
				test, test1);

		if (!blType.equalsIgnoreCase("All")) {

			if (bl_RadioButton.equalsIgnoreCase("Yes")) {

				waitForElement(driver, bl_RadioButton_UIB);
				click(driver, bl_RadioButton_UIB);

			} else if (MCN_RadioButton.equalsIgnoreCase("Yes")) {

				waitForElement(driver, mcn_RadioButton_UIB);
				click(driver, mcn_RadioButton_UIB);
			}
		}

		Step_End(6,
				"Select BL/MCN Radio button(refer from Test data, Which is Applicable for only Export and Import if nothing entered to click anything)",
				test, test1);
		Step_Start(7, "Select Agency Scope(refer from test data-ALL/Region/Corporate Agency/Agency)", test, test1);

		waitForElement(driver, scope_Dropdown_UIB);
		click(driver, scope_Dropdown_UIB);

		String select_Scope = String.format(scope_Dropdown_Options_UIB, scope);
		waitForElement(driver, select_Scope);
		click(driver, select_Scope);

		Step_End(7, "Select Agency Scope(refer from test data-ALL/Region/Corporate Agency/Agency)", test, test1);
		Step_Start(8,
				"Select(+)Button, keep multiple selection as well, (For ALL option No need to Pass any code//Region/Corporate Agency/Agency then pass the code that has to be refer)",
				test, test1);

		if (agency_Line.equals("Line")) {
			if (scope.equalsIgnoreCase("Agency")) {
				waitForElement(driver, scope_Add_Button_UIB);
				click(driver, scope_Add_Button_UIB);

				twoColumnSearchWindow(driver, select_blType, Condition, agency_Code);
			}

			if (scope.equalsIgnoreCase("Region")) {
				waitForElement(driver, scope_Add_Button);
				click(driver, scope_Add_Button);

				twoColumnSearchWindow(driver, select_blType, Condition, agency_Code);
			}

			if (scope.equalsIgnoreCase("Corporate Agency")) {
				waitForElement(driver, scope_Add_Button);
				click(driver, scope_Add_Button);

				twoColumnSearchWindow(driver, select_blType, Condition, agency_Code);
			}

		}

		Step_End(8,
				"Select(+)Button, keep multiple selection as well, (For ALL option No need to Pass any code//Region/Corporate Agency/Agency then pass the code that has to be refer)",
				test, test1);
		Step_Start(9,
				"Keep below is optional,(But need in Test Data)\r\n" + "Service,Vessel,Voyage,Bound,PLA,,POL,POD,PLD",
				test, test1);

		if (!service_input.equals("")) {
			waitForElement(driver, service_search_uninvoiced);
			click(driver, service_search_uninvoiced);

			twoColumnSearchWindow(driver, ServiceCode_Header, Condition, service_input);
		}
		if (!vessel_code_input.equals("")) {
			waitForElement(driver, vessels_search_uninvoiced);
			click(driver, vessels_search_uninvoiced);

			twoColumnSearchWindow(driver, VesselCode_Header, Condition, vessel_code_input);

		}
		if (!voyage_code.equals("")) {
			waitForElement(driver, voyage_search_uninvoiced);
			click(driver, voyage_search_uninvoiced);

			twoColumnSearchWindow(driver, Voyage_Header, Condition, voyage_code);
		}

		if (blType.equalsIgnoreCase("Export")) {
			if (!PLA_Code.equals("")) {
				waitForElement(driver, PLA_SearchButton_UIB);
				click(driver, PLA_SearchButton_UIB);

				twoColumnSearchWindow(driver, PLA_Header, Condition, PLA_Code);

			}
			if (!POL_Code.equals("")) {
				waitForElement(driver, POL_SearchButton_UIB);
				click(driver, POL_SearchButton_UIB);

				twoColumnSearchWindow(driver, POL_Header, Condition, POL_Code);
			}
		}
		if (blType.equalsIgnoreCase("Import")) {
			if (!POD_code.equals("")) {
				waitForElement(driver, POD_SearchButton_UIB);
				click(driver, POD_SearchButton_UIB);

				twoColumnSearchWindow(driver, POD_Header, Condition, POD_code);
			}
			if (!PLD_Code.equals("")) {
				waitForElement(driver, PLD_SearchButton_UIB);
				click(driver, PLD_SearchButton_UIB);

				twoColumnSearchWindow(driver, PLD_Header, Condition, PLD_Code);
			}
		}

		Step_End(9,
				"Keep below is optional,(But need in Test Data)\r\n" + "Service,Vessel,Voyage,Bound,PLA,,POL,POD,PLD",
				test, test1);

		if (exclude_Checkbox.equalsIgnoreCase("Yes")) {
			waitForElement(driver, exclude_Reversal_Checkbox_UIB);
			click(driver, exclude_Reversal_Checkbox_UIB);
		}

		Step_Start(4, "Click on show button,", test, test1);

		waitForElement(driver, show_button_uninvoiced);
		click(driver, show_button_uninvoiced);

		waitForElement(driver, bl_Type_Field);
		String actualBL_Type = getText(driver, bl_Type_Field);
		System.out.println("actualBL_Type : " + actualBL_Type);

		Step_End(4, "Click on show button,", test, test1);
		Step_Start(5, "Filter the BL NO in BL/MCN NO Column.", test, test1);

		waitForElement(driver, MoreOption_Grid);
		click(driver, MoreOption_Grid);

		waitForElement(driver, conditionFilter_UIB);
		click(driver, conditionFilter_UIB);

		if (blType.endsWith("All")) {
			waitForElement(driver, bl_MCN_Filter_UIB);
			sendKeys(driver, bl_MCN_Filter_UIB, bl_Number);

		} else {
			if (bl_RadioButton.equalsIgnoreCase("Yes")) {

				waitForElement(driver, bl_Number_Filter_UIB);
				sendKeys(driver, bl_Number_Filter_UIB, bl_Number);

			} else if (MCN_RadioButton.equalsIgnoreCase("Yes")) {

				waitForElement(driver, MCN_Filter_UIB);
				sendKeys(driver, MCN_Filter_UIB, bl_Number);
			}

		}

		String actualInvoiceType = "";
		String actual_BL_MCN_Number = "";

		if (actualBL_Type.equals("All")) {

			waitForElement(driver, invoiceType_GridCell_UIB);
			actualInvoiceType = getText(driver, invoiceType_GridCell_UIB);
			System.out.println("actualInvoiceType : " + actualInvoiceType);

		}

		Step_End(5, "Filter the BL NO in BL/MCN NO Column.", test, test1);
		Step_Start(6,
				"go to Columns Shipment type, Line Revenue–OFR,Line Revenue–Others,Agency Revenue, Total Revenue and Customer Code ,Copy the Details.",
				test, test1);

		waitForElement(driver, unInvoiced_BL_Grid_Rows);
		List<WebElement> totalRows = listOfElements(driver, unInvoiced_BL_Grid_Rows);
		int row_Size = totalRows.size();

		if (bl_RadioButton.equalsIgnoreCase("Yes")) {

			String lastRow = String.format(bl_MCN_GridCell_UIB, row_Size);
			waitForElement(driver, lastRow);
			actual_BL_MCN_Number = getText(driver, lastRow);
			System.out.println("actual_BL_MCN_Number : " + actual_BL_MCN_Number);
		} else if (MCN_RadioButton.equalsIgnoreCase("Yes")) {

			String lastRow = String.format(MCN_GridCell_UIB, row_Size);
			waitForElement(driver, lastRow);
			actual_BL_MCN_Number = getText(driver, lastRow);
			System.out.println("actual_BL_MCN_Number : " + actual_BL_MCN_Number);
		}

		waitForElement(driver, grid_Columns_Button_UIB);
		click(driver, grid_Columns_Button_UIB);

		click(driver, II_column_All_Select_CheckBox);

		List<String> column_Headers = splitAndExpand(columnHeaders);
		for (int i = 0; i < column_Headers.size(); i++) {
			String column = column_Headers.get(i);
			click(driver, Column_Search_Input);
			clear(driver, Column_Search_Input);
			sendKeys(driver, Column_Search_Input, column);

			click(driver, II_column_All_Select_CheckBox);

		}
		waitForElement(driver, grid_Columns_Button_UIB);
		click(driver, grid_Columns_Button_UIB);

		waitForElement(driver, customerCode_GridCell_UIB);
		String actual_CustomerCode = getText(driver, customerCode_GridCell_UIB);
		System.out.println("actual_CustomerCode : " + actual_CustomerCode);

		waitForElement(driver, lineRevenue_OFR_GridCell_UIB);
		String actual_LineRevenue_OFR_UIB = getText(driver, lineRevenue_OFR_GridCell_UIB);
		System.out.println("actual_LineRevenue_OFR : " + actual_LineRevenue_OFR_UIB);
		String actual_Line_Revenue_OFR_STR = actual_LineRevenue_OFR_UIB.replace(",", "");
		double actual_LineRevenue_OFR = Double.parseDouble(actual_Line_Revenue_OFR_STR);

		waitForElement(driver, lineRevenue_Others_GridCell_UIB);
		String actual_LineRevenue_UIB = getText(driver, lineRevenue_Others_GridCell_UIB);
		System.out.println("actual_LineRevenue : " + actual_LineRevenue_UIB);
		String actual_Line_Revenue_STR = actual_LineRevenue_UIB.replace(",", "");
		double actual_Line_Revenue = Double.parseDouble(actual_Line_Revenue_STR);

		waitForElement(driver, agencyRevenue_GridCell_UIB);
		String actual_AgencyRevenue = getText(driver, agencyRevenue_GridCell_UIB);
		System.out.println("actual_AgencyRevenue : " + actual_AgencyRevenue);
		String actual_Agency_Revenue_STR = actual_AgencyRevenue.replace(",", "");
		double actual_Agency_Revenue = Double.parseDouble(actual_Agency_Revenue_STR);

		horizontalscroll(driver, total_Revenue_GridCell_UIB, 2000);

		waitForElement(driver, total_Revenue_GridCell_UIB);
		String actual_TotalRevenue = getText(driver, total_Revenue_GridCell_UIB);
		System.out.println("actual_TotalRevenue : " + actual_TotalRevenue);
		String act_TotalRevenue = actual_TotalRevenue.replace(",", "");
		double actual_TotalRevenue_UIB = Double.parseDouble(act_TotalRevenue);

		Step_End(6,
				"go to Columns Shipment type, Line Revenue–OFR,Line Revenue–Others,Agency Revenue, Total Revenue and Customer Code ,Copy the Details.",
				test, test1);

		Extent_call(test, test1, "In BL/MCN No column has Only the BL NO then Open BL of lading module,");

		if (!actual_BL_MCN_Number.contains("<-->")) { // AE00216200<-->AE00216200CV3

			scrollTop(driver);

			Step_Start(7, "Open Bill of Lading module", test, test1);

			Extent_cal(test, test1, module_BillOfLading);
			moduleNavigate(driver, module_BillOfLading);

			Step_End(7, "Open Bill of Lading module", test, test1);
			Step_Start(8, "Load the same BL Number", test, test1);

			click(driver, SearchButton_Toolbar);
			waitForElement(driver, SearchButton_Toolbar);

			globalValueSearchWindow(driver, globalSearchCondition, Select_Search_Type_BOL, bl_Number, "", "", "", "");

			Step_End(8, "Load the same BL Number", test, test1);
			Step_Start(9, "Go to Customer Tab,", test, test1);

			waitForElement(driver, blNo_Textfield_BOL);
			String actual_BL_Number_BOL = getAttribute(driver, blNo_Textfield_BOL, "value");
			System.out.println("actual_BL_Number_BOL : " + actual_BL_Number_BOL);

			waitForElement(driver, bookNo_Textfield_BOL);
			String actual_Book_Number_BOL = getAttribute(driver, bookNo_Textfield_BOL, "value");
			System.out.println("actual_Book_Number_BOL : " + actual_Book_Number_BOL);

			waitForElement(driver, BL_customerTab);
			click1(driver, BL_customerTab);

			Step_End(9, "Go to Customer Tab,", test, test1);
			Step_Start(10, "Compare Values Customer Code Code of AP. and uninvoiced BL Report", test, test1);

			waitForElement(driver, BL_Customer_Table_Row);

			List<Map<String, String>> BL_Customer_Tabledata = getTableData(driver, BL_Customer_Table_Header,
					BL_Customer_Table_Row);
			List<String> BL_columnheaders = splitAndExpand(BOL_Table_Headers);
			String BL_Tabledata = TableDataForReport(driver, BL_Customer_Tabledata, BOL_Table_Name, BL_columnheaders);

			List<String> customerCode_AP = getValuesByFirstColumnAndHeader(BL_Customer_Tabledata, "Customer Type", "AP",
					"Customer code");

			String AP_Customer_Code = customerCode_AP.get(0);
			System.out.println("AP_Customer_Code : " + AP_Customer_Code);

			if (isDisplayed(driver, BL_Customer_Table_Row)) {
				Extent_pass(driver, "Passed || Customer tab in bill of lading module : \n" + "<pre>" + BL_Tabledata
						+ "</pre>" + "|| Actual : \n" + "<pre>" + BL_Tabledata + "</pre>", test, test1);
			} else {
				Extent_fail(driver, "Failed || Customer tab in bill of lading module is not displayed", test, test1);
			}

			if (AP_Customer_Code.equals(actual_CustomerCode)) {
				System.out.println("Matched || AP Customer Code in Uninvoiced BL Report : " + actual_CustomerCode
						+ " || AP Customer Code in Bill of Lading : " + AP_Customer_Code);
				Extent_pass(driver, "Matched || AP Customer Code in Uninvoiced BL Report : " + actual_CustomerCode
						+ " || AP Customer Code in Bill of Lading : " + AP_Customer_Code, test, test1);
			} else {
				System.out.println("Not Matched || AP Customer Code in Uninvoiced BL Report : " + actual_CustomerCode
						+ " || AP Customer Code in Bill of Lading : " + AP_Customer_Code);
				Extent_fail(driver, "Not Matched || AP Customer Code in Uninvoiced BL Report : " + actual_CustomerCode
						+ " || AP Customer Code in Bill of Lading : " + AP_Customer_Code, test, test1);
			}

			Step_End(10, "Compare Values Customer Code Code of AP. and uninvoiced BL Report", test, test1);

			Extent_call(test, test1, "Compare Values For Line Revenue–OFR");

			Step_Start(11, "Go to charges tab.", test, test1);

			waitForElement(driver, billOfLading_ChargesTab);
			click(driver, billOfLading_ChargesTab);

			waitForElement(driver, chargesTab_Rows_BOL);

			List<Map<String, String>> billOfLading_Charges = getTableDatawithscroll(driver, chargesTab_Coloumns_BOL,
					chargesTab_Rows_BOL, billOfLading_ChargesTab_Scroll, 80, -2500);
			List<String> BL_columnheaders_Charges = splitAndExpand(BOL_Charges_Table_Headers);
			String BL_Charges_Tabledata = TableDataForReport(driver, billOfLading_Charges, BOL_ChargesTable_Name,
					BL_columnheaders_Charges);

			Step_End(11, "Go to charges tab.", test, test1);

			Step_Start(12,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and Charge code has OFR GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL.",
					test, test1);

			Extent_call(test, test1, "Compare Values For Line Revenue–OFR.");

			double amount_BOL = 0;

			if (blType.equals("Export") || actualInvoiceType.equals("Export Invoice")) {

				Extent_pass(driver, "Shipment type is Export Invoice", test, test1);
				amount_BOL = getValuesByFirstTwoColumnAndHeader(billOfLading_Charges, "Charge Code", "OFR",
						"Payment Mode", "Prepaid", "Amount In USD");

				if (amount_BOL == 0) {
					amount_BOL = 0.00;
				}

				System.out.println("amount_BOL : " + amount_BOL);
			}

			Step_End(12,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and Charge code has OFR GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL.",
					test, test1);

			Step_Start(13,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and Charge code has OFR GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL.",
					test, test1);

			if (blType.equals("Import") || actualInvoiceType.equals("Import Invoice")) {

				Extent_pass(driver, "Shipment type is Import Invoice", test, test1);

				amount_BOL = getValuesByFirstTwoColumnAndHeader(billOfLading_Charges, "Charge Code", "OFR",
						"Payment Mode", "Collect", "Amount In USD");

				if (amount_BOL == 0) {
					amount_BOL = 0.00;
				}

				System.out.println("amount_BOL : " + amount_BOL);
			}

			Step_End(13,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and Charge code has OFR GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL.",
					test, test1);
			Step_Start(14,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and Charge code has OFR GO to Amount in USD and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL ",
					test, test1);

			if (actualInvoiceType.equals("Cross Invoice")) {

				Extent_pass(driver, "Shipment type is Cross Invoice", test, test1);

				amount_BOL = getValuesByFirstTwoColumnAndHeader(billOfLading_Charges, "Charge Code", "OFR",
						"Payment Mode", "PayAt-Prepaid", "Amount In USD");

				if (amount_BOL == 0) {
					amount_BOL = 0.00;
				}

				System.out.println("amount_BOL : " + amount_BOL);
			}

			if (actual_LineRevenue_OFR == amount_BOL) {
				System.out.println("Matched || Bill of lading Line Revevenue OFR : " + actual_LineRevenue_OFR
						+ " || Line Revevenue OFR in Uninvoiced BL Report : " + amount_BOL);
				Extent_pass(driver, "Matched || Bill of lading Line Revevenue OFR : " + actual_LineRevenue_OFR
						+ " || Line Revevenue OFR in Uninvoiced BL Report : " + amount_BOL, test, test1);
			} else {
				System.out.println("Not Matched || Bill of lading Line Revevenue OFR : " + actual_LineRevenue_OFR
						+ " || Line Revevenue OFR in Uninvoiced BL Report : " + amount_BOL);
				Extent_fail(driver, "Not Matched || Bill of lading Line Revevenue OFR : " + actual_LineRevenue_OFR
						+ " || Line Revevenue OFR in Uninvoiced BL Report : " + amount_BOL, test, test1);
			}

			Step_End(14,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and Charge code has OFR GO to Amount in USD and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL",
					test, test1);

			Step_Start(15,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and and charge Mode as N and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);

			Extent_call(test, test1, "Compare Values For Line Revenue–Others.");

			double amount_BOL_LRO = 0;

			if (blType.equals("Export") || actualInvoiceType.equals("Export Invoice")) {

				Extent_pass(driver, "Shipment type is Export Invoice", test, test1);

				amount_BOL_LRO = getValuesByFirstTwoColumnAndHeader(billOfLading_Charges, "Charge Code", "OFR",
						"Payment Mode", "Prepaid", "Charge Type", "M", "Amount In USD");

				if (amount_BOL_LRO == 0) {
					amount_BOL_LRO = 0.00;
				}

				System.out.println("Line Revenue - Others Amount : " + amount_BOL_LRO);
			}

			Step_End(15,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and and charge Mode as N and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);

			Step_Start(16,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and and charge Mode as N  and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable  system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);

			if (blType.equals("Import") || actualInvoiceType.equals("Import Invoice")) {

				Extent_pass(driver, "Shipment type is Import Invoice", test, test1);

				amount_BOL_LRO = getValuesByFirstTwoColumnAndHeader(billOfLading_Charges, "Charge Code", "OFR",
						"Payment Mode", "Collect", "Charge Type", "M", "Amount In USD");

				if (amount_BOL_LRO == 0) {
					amount_BOL_LRO = 0.00;
				}

				System.out.println("Line Revenue - Others Amount : " + amount_BOL_LRO);
			}

			Step_End(16,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and and charge Mode as N  and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable  system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);
			Step_Start(17,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and and charge Mode as N  and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable  system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);

			if (actualInvoiceType.equals("Cross Invoice")) {

				Extent_pass(driver, "Shipment type is Cross Invoice", test, test1);

				amount_BOL_LRO = getValuesByFirstTwoColumnAndHeader(billOfLading_Charges, "Charge Code", "OFR",
						"Payment Mode", "PayAt-Prepaid", "Charge Type", "M", "Amount In USD");

				if (amount_BOL_LRO == 0) {
					amount_BOL_LRO = 0.00;
				}

				System.out.println("Line Revenue - Others Amount : " + amount_BOL_LRO);
			}

			if (actual_Line_Revenue == amount_BOL_LRO) {
				System.out.println("Matched || Bill of lading Line Revevenue Others : " + actual_Line_Revenue
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + amount_BOL_LRO);
				Extent_pass(driver, "Matched || Bill of lading Line Revevenue Others : " + actual_Line_Revenue
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + amount_BOL_LRO, test, test1);
			} else {
				System.out.println("Not Matched || Bill of lading Line Revevenue Others : " + actual_Line_Revenue
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + amount_BOL_LRO);
				Extent_fail(driver, "Not Matched || Bill of lading Line Revevenue Others : " + actual_Line_Revenue
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + amount_BOL_LRO, test, test1);
			}

			Step_End(17,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and and charge Mode as N  and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable  system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);

			double amount_BOL_AR = 0;

			Step_Start(18,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL.",
					test, test1);

			Extent_call(test, test1, "Compare Values For Agency Revenue");

			if (blType.equals("Export") || actualInvoiceType.equals("Export Invoice")) {

				Extent_pass(driver, "Shipment type is Export Invoice", test, test1);

				amount_BOL_AR = getValuesByFirstTwoColumnAndHeader(billOfLading_Charges, "Charge Code", "OFR",
						"Payment Mode", "Prepaid", "Charge Type", "N", "Amount In USD");

				if (amount_BOL_AR == 0) {
					amount_BOL_AR = 0.00;
				}

				System.out.println("amount_BOL : " + amount_BOL_AR);
			}

			Step_End(18,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL.",
					test, test1);
			Step_Start(19,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and  charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL.",
					test, test1);

			if (blType.equals("Import") || actualInvoiceType.equals("Import Invoice")) {

				Extent_pass(driver, "Shipment type is Import Invoice", test, test1);

				amount_BOL_AR = getValuesByFirstTwoColumnAndHeader(billOfLading_Charges, "Charge Code", "OFR",
						"Payment Mode", "Collect", "Charge Type", "N", "Amount In USD");

				if (amount_BOL_AR == 0) {
					amount_BOL_AR = 0.00;
				}

				System.out.println("amount_BOL : " + amount_BOL_AR);
			}

			Step_End(19,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and  charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL.",
					test, test1);
			Step_Start(20,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and  charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL",
					test, test1);

			if (actualInvoiceType.equals("Cross Invoice")) {

				Extent_pass(driver, "Shipment type is Cross Invoice", test, test1);

				amount_BOL_AR = getValuesByFirstTwoColumnAndHeader(billOfLading_Charges, "Charge Code", "OFR",
						"Payment Mode", "PayAt-Prepaid", "Charge Type", "N", "Amount In USD");

				if (amount_BOL_AR == 0) {
					amount_BOL_AR = 0.00;
				}

				System.out.println("amount_BOL : " + amount_BOL_AR);
			}

			if (actual_Agency_Revenue == amount_BOL_AR) {
				System.out.println("Matched || Agency Revenue Bill of lading  : " + amount_BOL_AR
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + actual_Agency_Revenue);
				Extent_pass(driver,
						"Matched || Agency Revenue Bill of lading  : " + amount_BOL_AR
								+ " || Line Revevenue Others in Uninvoiced BL Report : " + actual_Agency_Revenue,
						test, test1);
			} else {
				System.out.println("Not Matched || Agency Revenue Bill of lading : " + amount_BOL_AR
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + actual_Agency_Revenue);
				Extent_fail(driver,
						"Not Matched || Agency Revenue Bill of lading : " + amount_BOL_AR
								+ " || Line Revevenue Others in Uninvoiced BL Report : " + actual_Agency_Revenue,
						test, test1);
			}
			Step_End(20,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and  charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL",
					test, test1);

			List<String> amount_In_USD = getValuesByHeader(billOfLading_Charges, "Amount In USD");

			Step_Start(21,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);

			Extent_call(test, test1, "Compare Values For Total Revenue .");

			if (blType.equals("Export") || actualInvoiceType.equals("Export Invoice")) {

				Extent_pass(driver, "Shipment type is Export Invoice", test, test1);

				amount_In_USD = getValuesByFirstColumnAndHeader(billOfLading_Charges, "Payment Mode", "Prepaid",
						"Amount In USD");

				if (amount_In_USD.size() == 0) {
					amount_In_USD.add("0.00");
				}

				System.out.println("amount_In_USD : " + amount_In_USD);
			}

			Step_End(21,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);
			Step_Start(22,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);

			if (blType.equals("Import") || actualInvoiceType.equals("Import Invoice")) {

				Extent_pass(driver, "Shipment type is Import Invoice", test, test1);

				amount_In_USD = getValuesByFirstColumnAndHeader(billOfLading_Charges, "Payment Mode", "Collect",
						"Amount In USD");

				if (amount_In_USD.size() == 0) {
					amount_In_USD.add("0.00");
				}

				System.out.println("amount_In_USD : " + amount_In_USD);
			}

			Step_End(22,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);
			Step_Start(23,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);

			if (actualInvoiceType.equals("Cross Invoice")) {

				Extent_pass(driver, "Shipment type is Cross Invoice", test, test1);

				amount_In_USD = getValuesByFirstColumnAndHeader(billOfLading_Charges, "Payment Mode", "PayAt-Prepaid",
						"Amount In USD");

				if (amount_In_USD.size() == 0) {
					amount_In_USD.add("0.00");
				}

				System.out.println("amount_In_USD : " + amount_In_USD);
			}

			double totalRevenue_BOL = 0;
			for (int i = 0; i < amount_In_USD.size(); i++) {

				String actValue = (amount_In_USD.get(i)).replace(",", "");
				totalRevenue_BOL = totalRevenue_BOL + Double.parseDouble(actValue);
			}

			if (actual_TotalRevenue_UIB == totalRevenue_BOL) {
				System.out.println("Matched || Total Revenue Bill of lading  : " + totalRevenue_BOL
						+ " || Total Revevenue in Uninvoiced BL Report : " + actual_TotalRevenue_UIB);
				Extent_pass(driver,
						"Matched || Total Revenue Bill of lading  : " + totalRevenue_BOL
								+ " || Total Revevenue in Uninvoiced BL Report : " + actual_TotalRevenue_UIB,
						test, test1);
			} else {
				System.out.println("Not Matched || Total Revenue Bill of lading : " + totalRevenue_BOL
						+ " || Total Revevenue in Uninvoiced BL Report : " + actual_TotalRevenue_UIB);
				Extent_fail(driver,
						"Not Matched || Total Revenue Bill of lading : " + totalRevenue_BOL
								+ " || Total Revevenue in Uninvoiced BL Report : " + actual_TotalRevenue_UIB,
						test, test1);
			}

			if (isDisplayed(driver, chargesTab_Rows_BOL)) {
				Extent_pass(driver, "Passed || charges tab : \n" + "<pre>" + BL_Charges_Tabledata + "</pre>"
						+ "|| Actual : \n" + "<pre>" + BL_Charges_Tabledata + "</pre>", test, test1);
			} else {
				Extent_fail(driver, "Failed || charges tab not displayed", test, test1);
			}

			Step_End(23,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);

		} else if (actual_BL_MCN_Number.contains("<-->") || MCN_RadioButton.equalsIgnoreCase("Yes")) {

			Extent_call(test, test1, "\r\n"
					+ "In BL/MCN No Column has Both BL and MCN No then Open MCN Module(In-case of multiple MCN system has to go to latest MCN");

			String actual_Number[] = actual_BL_MCN_Number.split(">");
			String actual_BL_MCN_Number_UIB = actual_Number[1];
			System.out.println("actual_BL_MCN_Number_UIB : " + actual_BL_MCN_Number_UIB);

			scrollTop(driver);
			Extent_cal(test, test1, MCN_Module);
			moduleNavigate(driver, MCN_Module);

			waitForElement(driver, SearchButton_Toolbar);

			click(driver, SearchButton_Toolbar);
			waitForElement(driver, globalSearch_Condition_Dropdown1);

			globalValueSearchWindow(driver, globalSearchCondition, Select_Search_Type_MCN, actual_BL_MCN_Number_UIB, "",
					"", "", "");

			Step_Start(7, "Go to Customer Tab,", test, test1);

			waitForElement(driver, customer_Tab_MCN);
			click(driver, customer_Tab_MCN);

			Step_End(7, "Go to Customer Tab,", test, test1);
			Step_Start(8, "Compare Values Customer Code Code of AP. and uninvoiced BL Report", test, test1);

			waitForElement(driver, MCN_Customer_Table_Rows);

			List<Map<String, String>> MCN_Customer_Tabledata = getTableData(driver, MCN_Customer_Table_Headers,
					MCN_Customer_Table_Rows);
			List<String> MCN_columnheaders = splitAndExpand(ColumnHeaders_MCN);
			String MCN_Tabledata = TableDataForReport(driver, MCN_Customer_Tabledata, MCN_Table_Name,
					MCN_columnheaders);// Assuming you have these lists

			List<String> customerCode_AP = getValuesByFirstColumnAndHeader(MCN_Customer_Tabledata, "Customer Type",
					"AP", "Customer Code");

			String AP_Customer_Code = customerCode_AP.get(0);
			System.out.println("AP_Customer_Code : " + AP_Customer_Code);

			if (isDisplayed(driver, MCN_Customer_Table_Rows)) {
				Extent_pass(driver, "Passed || Customer tab in MCN : \n" + "<pre>" + MCN_Tabledata, test, test1);
			} else {
				Extent_fail(driver, "Failed || Customer tab in MCN is not displayed", test, test1);
			}

			if (AP_Customer_Code.equals(actual_CustomerCode)) {
				System.out.println("Matched || AP Customer Code in Uninvoiced BL Report : " + actual_CustomerCode
						+ " || AP Customer Code in MCN : " + AP_Customer_Code);
				Extent_pass(driver, "Matched || AP Customer Code in Uninvoiced BL Report : " + actual_CustomerCode
						+ " || AP Customer Code in MCN : " + AP_Customer_Code, test, test1);
			} else {
				System.out.println("Not Matched || AP Customer Code in Uninvoiced BL Report : " + actual_CustomerCode
						+ " || AP Customer Code in MCN : " + AP_Customer_Code);
				Extent_fail(driver, "Not Matched || AP Customer Code in Uninvoiced BL Report : " + actual_CustomerCode
						+ " || AP Customer Code in MCN : " + AP_Customer_Code, test, test1);
			}

			Step_End(8, "Compare Values Customer Code Code of AP. and uninvoiced BL Report", test, test1);

//		Charges tab
			Step_Start(9, "Go to  charges tab.", test, test1);

			waitForElement(driver, Manifest_Charges_Tab);
			click(driver, Manifest_Charges_Tab);
			waitForElement(driver, MCN_Charges_Table_Rows);

			Step_End(9, "Go to  charges tab.", test, test1);

			List<Map<String, String>> MCN_Charges = getTableData(driver, MCN_Charges_Table_Headers,
					MCN_Charges_Table_Rows);
			List<String> MCN_columnheaders_Charges = splitAndExpand(MCN_Charges_Table_Header);
			String MCN_Charges_Tabledata = TableDataForReport(driver, MCN_Charges, MCN_ChargesTable_Name,
					MCN_columnheaders_Charges);

			if (isDisplayed(driver, MCN_Customer_Table_Rows)) {
				Extent_pass(driver,
						"Passed || Expected result is : Charges tab in MCN should be displayed || Actual result is : Charges tab in MCN : \n"
								+ "<pre>" + MCN_Charges_Tabledata,
						test, test1);
			} else {
				Extent_fail(driver,
						"Failed || Expected result is : Charges tab in MCN should be displayed || Actual result is :  Charges tab in MCN is not displayed",
						test, test1);
			}

//	Line Revenue–OFR

			Step_Start(10,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and Charge code has OFR GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL.",
					test, test1);

			Extent_call(test, test1, "Compare Values For Line Revenue–OFR.");

			double amount_MCN = 0;

			if (blType.equals("Export") || actualInvoiceType.equals("Export Invoice")) {

				Extent_pass(driver, "Shipment type is Export Invoice", test, test1);

				amount_MCN = getValuesByFirstTwoColumnAndHeader(MCN_Charges, "Charge Code", "OFR", "Payment Mode",
						"Prepaid", "Amount in USD");

				if (amount_MCN == 0) {
					amount_MCN = 0.00;
				}

				System.out.println("amount_BOL : " + amount_MCN);
			}

			Step_End(10,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and Charge code has OFR GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL.",
					test, test1);

			Step_Start(11,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and Charge code has OFR GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL.",
					test, test1);

			if (blType.equals("Import") || actualInvoiceType.equals("Import Invoice")) {

				Extent_pass(driver, "Shipment type is Import Invoice", test, test1);

				amount_MCN = getValuesByFirstTwoColumnAndHeader(MCN_Charges, "Charge Code", "OFR", "Payment Mode",
						"Collect", "Amount in USD");

				if (amount_MCN == 0) {
					amount_MCN = 0.00;
				}

				System.out.println("amount_BOL : " + amount_MCN);
			}

			Step_End(11,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and Charge code has OFR GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL.",
					test, test1);
			Step_Start(12,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and Charge code has OFR GO to Amount in USD and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL ",
					test, test1);

			if (actualInvoiceType.equals("Cross Invoice")) {

				Extent_pass(driver, "Shipment type is Cross Invoice", test, test1);

				amount_MCN = getValuesByFirstTwoColumnAndHeader(MCN_Charges, "Charge Code", "OFR", "Payment Mode",
						"PayAt", "Amount in USD");

				if (amount_MCN == 0) {
					amount_MCN = 0.00;
				}

				System.out.println("amount_BOL : " + amount_MCN);
			}

			if (actual_LineRevenue_OFR == amount_MCN) {
				System.out.println("Matched || MCN Line Revevenue OFR : " + actual_LineRevenue_OFR
						+ " || Line Revevenue OFR in Uninvoiced BL Report : " + amount_MCN);
				Extent_pass(driver, "Matched || MCN Line Revevenue OFR : " + actual_LineRevenue_OFR
						+ " || Line Revevenue OFR in Uninvoiced BL Report : " + amount_MCN, test, test1);
			} else {
				System.out.println("Not Matched || MCN Line Revevenue OFR : " + actual_LineRevenue_OFR
						+ " || Line Revevenue OFR in Uninvoiced BL Report : " + amount_MCN);
				Extent_fail(driver, "Not Matched || MCN Line Revevenue OFR : " + actual_LineRevenue_OFR
						+ " || Line Revevenue OFR in Uninvoiced BL Report : " + amount_MCN, test, test1);
			}

			Step_End(12,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and Charge code has OFR GO to Amount in USD and compare both Uninvoiced  report and BL. If multiple OFR charge is avaiable system has to sum and compare Line Revenue–OFR valuesin uninvoiced BL",
					test, test1);

//	 Line Revenue–Others

			Step_Start(13,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and and charge Mode as N and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);

			Extent_call(test, test1, "Compare Values For Line Revenue–Others.");
			double amount_MCN_LRO = 0;

			if (blType.equals("Export") || actualInvoiceType.equals("Export Invoice")) {

				Extent_pass(driver, "Shipment type is Export Invoice", test, test1);

				amount_MCN_LRO = getValuesByFirstTwoColumnAndHeader(MCN_Charges, "Charge Code", "OFR", "Payment Mode",
						"Prepaid", "Charge Type", "M", "Amount in USD");

				if (amount_MCN_LRO == 0) {
					amount_MCN_LRO = 0.00;
				}

				System.out.println("Line Revenue - Others Amount : " + amount_MCN_LRO);
			}

			Step_End(13,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and and charge Mode as N and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);

			Step_Start(14,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and and charge Mode as N  and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable  system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);

			if (blType.equals("Import") || actualInvoiceType.equals("Import Invoice")) {

				Extent_pass(driver, "Shipment type is Import Invoice", test, test1);

				amount_MCN_LRO = getValuesByFirstTwoColumnAndHeader(MCN_Charges, "Charge Code", "OFR", "Payment Mode",
						"Collect", "Charge Type", "M", "Amount in USD");

				if (amount_MCN_LRO == 0) {
					amount_MCN_LRO = 0.00;
				}

				System.out.println("Line Revenue - Others Amount : " + amount_MCN_LRO);
			}

			Step_End(14,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and and charge Mode as N  and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable  system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);
			Step_Start(15,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and and charge Mode as N  and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable  system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);

			if (actualInvoiceType.equals("Cross Invoice")) {

				Extent_pass(driver, "Shipment type is Cross Invoice", test, test1);

				amount_MCN_LRO = getValuesByFirstTwoColumnAndHeader(MCN_Charges, "Charge Code", "OFR", "Payment Mode",
						"PayAt", "Charge Type", "M", "Amount in USD");

				if (amount_MCN_LRO == 0) {
					amount_MCN_LRO = 0.00;
				}

				System.out.println("Line Revenue - Others Amount : " + amount_MCN_LRO);
			}

			if (actual_Line_Revenue == amount_MCN_LRO) {
				System.out.println("Matched || MCN Line Revevenue Others : " + actual_Line_Revenue
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + amount_MCN_LRO);
				Extent_pass(driver, "Matched || MCN Line Revevenue Others : " + actual_Line_Revenue
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + amount_MCN_LRO, test, test1);
			} else {
				System.out.println("Not Matched || MCN Line Revevenue Others : " + actual_Line_Revenue
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + amount_MCN_LRO);
				Extent_fail(driver, "Not Matched || MCN Line Revevenue Others : " + actual_Line_Revenue
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + amount_MCN_LRO, test, test1);
			}

			Step_End(15,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and and charge Mode as N  and Ignore OFR  AMT GO to Amount in USD .\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charges is avaiable  system has to sum and compare Line Revenue–Others values in uninvoiced BL.",
					test, test1);

//	Agency Revenue

			Step_Start(16,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL.",
					test, test1);

			Extent_call(test, test1, "Compare Values For Agency Revenue");

			double amount_MCN_AR = 0;

			if (blType.equals("Export") || actualInvoiceType.equals("Export Invoice")) {

				Extent_pass(driver, "Shipment type is Export Invoice", test, test1);

				amount_MCN_AR = getValuesByFirstTwoColumnAndHeader(MCN_Charges, "Charge Code", "OFR", "Payment Mode",
						"Prepaid", "Charge Type", "N", "Amount in USD");

				if (amount_MCN_AR == 0) {
					amount_MCN_AR = 0.00;
				}

				System.out.println("amount_MCN : " + amount_MCN_AR);
			}

			Step_End(16,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid and charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL.",
					test, test1);
			Step_Start(17,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and  charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL.",
					test, test1);

			if (blType.equals("Import") || actualInvoiceType.equals("Import Invoice")) {

				Extent_pass(driver, "Shipment type is Import Invoice", test, test1);

				amount_MCN_AR = getValuesByFirstTwoColumnAndHeader(MCN_Charges, "Charge Code", "OFR", "Payment Mode",
						"Collect", "Charge Type", "N", "Amount in USD");

				if (amount_MCN_AR == 0) {
					amount_MCN_AR = 0.00;
				}

				System.out.println("amount_MCN : " + amount_MCN_AR);
			}

			Step_End(17,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect and  charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL.",
					test, test1);
			Step_Start(18,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and  charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL",
					test, test1);

			if (actualInvoiceType.equals("Cross Invoice")) {

				Extent_pass(driver, "Shipment type is Cross Invoice", test, test1);

				amount_MCN_AR = getValuesByFirstTwoColumnAndHeader(MCN_Charges, "Charge Code", "OFR", "Payment Mode",
						"PayAt", "Charge Type", "N", "Amount in USD");

				if (amount_MCN_AR == 0) {
					amount_MCN_AR = 0.00;
				}

				System.out.println("amount_MCN : " + amount_MCN_AR);
			}

			if (actual_Agency_Revenue == amount_MCN_AR) {
				System.out.println("Matched || Agency Revenue MCN  : " + amount_MCN_AR
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + actual_Agency_Revenue);
				Extent_pass(driver,
						"Matched || Agency Revenue MCN  : " + amount_MCN_AR
								+ " || Line Revevenue Others in Uninvoiced BL Report : " + actual_Agency_Revenue,
						test, test1);
			} else {
				System.out.println("Not Matched || Agency Revenue MCN : " + amount_MCN_AR
						+ " || Line Revevenue Others in Uninvoiced BL Report : " + actual_Agency_Revenue);
				Extent_fail(driver,
						"Not Matched || Agency Revenue MCN : " + amount_MCN_AR
								+ " || Line Revevenue Others in Uninvoiced BL Report : " + actual_Agency_Revenue,
						test, test1);
			}

			Step_End(18,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat and  charge Mode as N GO to Amount in USD.\r\n"
							+ "and compare both Uninvoiced  report and BL. If multiple charge Mode as N is avaiable system has to sum and compare Agency Revenue values in uninvoiced BL",
					test, test1);

//		Total Revenue

			Step_Start(19,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);

			Extent_call(test, test1, "Compare Values For Total Revenue .");

			List<String> amount_In_USD = getValuesByHeader(MCN_Charges, "Amount In USD");

			if (blType.equals("Export") || actualInvoiceType.equals("Export Invoice")) {

				Extent_pass(driver, "Shipment type is Export Invoice", test, test1);

				amount_In_USD = getValuesByFirstColumnAndHeader(MCN_Charges, "Payment Mode", "Prepaid",
						"Amount in USD");

				if (amount_In_USD.size() == 0) {
					amount_In_USD.add("0.00");
				}

				System.out.println("amount_In_USD : " + amount_In_USD);
			}

			Step_End(19,
					"Shipment type has Export Invoice Find the Payment Mode Values as Prepaid GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);
			Step_Start(20,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);

			if (blType.equals("Import") || actualInvoiceType.equals("Import Invoice")) {

				Extent_pass(driver, "Shipment type is Import Invoice", test, test1);

				amount_In_USD = getValuesByFirstColumnAndHeader(MCN_Charges, "Payment Mode", "Collect",
						"Amount in USD");

				if (amount_In_USD.size() == 0) {
					amount_In_USD.add("0.00");
				}

				System.out.println("amount_In_USD : " + amount_In_USD);
			}

			Step_End(20,
					"Shipment type has Import Invoice Find the Payment Mode Values as Collect GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);
			Step_Start(21,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);

			if (actualInvoiceType.equals("Cross Invoice")) {

				Extent_pass(driver, "Shipment type is Cross Invoice", test, test1);

				amount_In_USD = getValuesByFirstColumnAndHeader(MCN_Charges, "Payment Mode", "PayAt", "Amount in USD");

				if (amount_In_USD.size() == 0) {
					amount_In_USD.add("0.00");
				}

				System.out.println("amount_In_USD : " + amount_In_USD);
			}

			double totalRevenue_MCN = 0;
			for (int i = 0; i < amount_In_USD.size(); i++) {

				String actValue = (amount_In_USD.get(i)).replace(",", "");
				totalRevenue_MCN = totalRevenue_MCN + Double.parseDouble(actValue);
			}

			if (actual_TotalRevenue_UIB == totalRevenue_MCN) {
				System.out.println("Matched || Total Revenue MCN  : " + totalRevenue_MCN
						+ " || Total Revevenue in Uninvoiced BL Report : " + actual_TotalRevenue_UIB);
				Extent_pass(driver,
						"Matched || Total Revenue MCN  : " + totalRevenue_MCN
								+ " || Total Revevenue in Uninvoiced BL Report : " + actual_TotalRevenue_UIB,
						test, test1);
			} else {
				System.out.println("Not Matched || Total Revenue MCN : " + totalRevenue_MCN
						+ " || Total Revevenue in Uninvoiced BL Report : " + actual_TotalRevenue_UIB);
				Extent_fail(driver,
						"Not Matched || Total Revenue MCN : " + totalRevenue_MCN
								+ " || Total Revevenue in Uninvoiced BL Report : " + actual_TotalRevenue_UIB,
						test, test1);
			}

			Step_End(21,
					"Shipment type has Cross Invoice Find the Payment Mode Values as Payat GO to Amount in USD.\r\n"
							+ "Sum all the Amount and compare both Uninvoiced  report and BL.",
					test, test1);

		}

		Extent_completed(testcase_Name, test, test1);

	}

}
