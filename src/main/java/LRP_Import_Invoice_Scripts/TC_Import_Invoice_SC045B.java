package LRP_Import_Invoice_Scripts;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Invoice_SC045B extends Keywords {
	public void Import_Invoice_SC045B(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name = "TC_Import_Invoice_SC045B";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyUser = Excel_data.get("AgencyUser");
		String customer_Code_Input = Excel_data.get("customer_Code_Input");
		String BL_Retrive_Option = Excel_data.get("BL_Retrive_Option");
		String BL_Filter_Type = Excel_data.get("BL_Filter_Type");
		String BL_Number_input = Excel_data.get("BL_Number_input");
		String Service_Code = Excel_data.get("Service_Code");
		String Vessel_Code = Excel_data.get("Vessel_Code");
		String Voyage_Number = Excel_data.get("Voyage_Number");
		String Bound_Input = Excel_data.get("Bound_Input");
		String Port_Code = Excel_data.get("Port_Code");
		String Terminal_Code = Excel_data.get("Terminal_Code");
		String Customer_Filter_Type = Excel_data.get("Customer_Filter_Type");
		String charges_to_add = Excel_data.get("charges_to_add");
		String currencies = Excel_data.get("currencies");
		String base_rate_unit = Excel_data.get("base_rate_unit_data");
		String containers = Excel_data.get("containers_to_add");
		String rates = Excel_data.get("rate_data");
		String quantity = Excel_data.get("quantity_data");
		String remarks_data = Excel_data.get("remarks_data");
		String saved_pop = Excel_data.get("saved_pop");
		String Invoice_Module = Excel_data.get("Invoice_Module");
		String Invoice_Mode_Option = Excel_data.get("Invoice_Mode_Option");
		String customer_Statement_Report_Module = Excel_data.get("customer_Statement_Report_Module");
		String Invoice_type_Input_Select = Excel_data.get("Invoice_type_Input_Select");
		String charge_type_Input_Select = Excel_data.get("charge_type_Input_Select");
		String scope_type_Input_Select = Excel_data.get("scope_type_Input_Select");
		String condition_Filter = Excel_data.get("condition_Filter");
		String Code_Input = Excel_data.get("Code_Input");
		String radio_Button_By_Input = Excel_data.get("radio_Button_By_Input");
		String customer_group_Input = Excel_data.get("customer_group_Input");
		String BL_Condition = Excel_data.get("BL_Condition");
		String customer_Search_Filter = Excel_data.get("customer_Search_Filter");
		String Service_Code_Input = Excel_data.get("Service_Code_Input");
		String Vessel_Code_Input = Excel_data.get("Vessel_Code_Input");
		String Voyage_Code_Input = Excel_data.get("Voyage_Code_Input");
		String port_Code_Input = Excel_data.get("port_Code_Input");
		String customer_name_Search_Filter = Excel_data.get("customer_name_Search_Filter");
		String customer_name_Input = Excel_data.get("customer_name_Input");
		String BL_Search_Filter = Excel_data.get("BL_Search_Filter");
		String From_date = Excel_data.get("From_date");
		String date_Picker = Excel_data.get("date_Picker");
		String To_date = Excel_data.get("To_date");
		String Input_Select_Radio_Button = Excel_data.get("Input_Select_Radio_Button");
		String checkBox_Aging_Bucket = Excel_data.get("checkBox_Aging_Bucket");
		String checkBox_Summary = Excel_data.get("checkBox_Summary");
		String Table_Headers = Excel_data.get("Table_Headers");
		String no_Record_Popup = Excel_data.get("no_Record_Popup");

		String Charge_Code_Header = Excel_data.get("Charge_Code_Header");
		String Currency_Code_Header = Excel_data.get("Currency_Code_Header");
		String Base_Rate_Unit_Header = Excel_data.get("Base_Rate_Unit_Header");
		String Container_Num_Header = Excel_data.get("Container_Num_Header");

		String ServiceHeader = Excel_data.get("ServiceHeader");
		String VesselHeader = Excel_data.get("VesselHeader");
		String Voyage_Header = Excel_data.get("Voyage_Header");
		String PortHeader = Excel_data.get("PortHeader");
		String Region_Code_Header = Excel_data.get("Region_Code_Header");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);
		LRP_Login(driver, Username, Password);
		verifyMainMenu(driver);

		SwitchProfile(driver, AgencyUser);
		Extent_call(test, test1, "Create Invoice");
		moduleNavigate(driver, Invoice_Module);

		Step_Start(1,
				"Select Agency Corrector Invoice/Cross/Manifest Corrector Invoice/Miscellaneous Invoice/Slot Invoice",
				test, test1);
		waitForElement(driver, invoice_Mode);
		click(driver, invoice_Mode);
		String invoice_Option = String.format(DropDown_Select, Invoice_Mode_Option);
		waitForElement(driver, invoice_Option);
		click(driver, invoice_Option);

		Step_End(1,
				"Select Agency Corrector Invoice/Cross/Manifest Corrector Invoice/Miscellaneous Invoice/Slot Invoice",
				test, test1);
		Extent_call(test, test1, "If New button Not Available Skip 2nd Step");
		Step_Start(2, "Click on New Button", test, test1);
		newButton(driver);
		Step_End(2, "Click on New Button", test, test1);

		if (BL_Retrive_Option.equalsIgnoreCase("By Customer")) {

			waitForElement(driver, In_customer_Search_Button);
			click(driver, In_customer_Search_Button);

			globalValueSearchWindow(driver, BL_Condition, Customer_Filter_Type, customer_Code_Input, "", "", "", "");

			waitForElement(driver, In_Show_BL_Button);
			click(driver, In_Show_BL_Button);
		} else {
			if (BL_Retrive_Option.equalsIgnoreCase("By BL Number")) {
				String retrival_Option = String.format(In_by_Select_Option, BL_Retrive_Option);
				waitForElement(driver, retrival_Option);
				click(driver, retrival_Option);
				Extent_call(test, test1,
						"If Agency Corrector Invoice/Cross/Manifest Corrector Invoice option Selected  user Can Able to select BY Vessel/ By BL option");
				Extent_call(test, test1, "If Selected BY Vessel Follow Below Steps");
				waitForElement(driver, In_bl_Search_Button);
				click(driver, In_bl_Search_Button);

				globalValueSearchWindow(driver, BL_Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

			} else if (BL_Retrive_Option.equalsIgnoreCase("By Vessel")) {
				Extent_call(test, test1,
						"If Agency Corrector Invoice/Cross/Manifest Corrector Invoice option Selected  user Can Able to select BY Vessel/ By BL option");
				Step_Start(3, "click the by vessel option", test, test1);
				String retrival_Option = String.format(In_by_Select_Option, BL_Retrive_Option);
				waitForElement(driver, retrival_Option);
				click(driver, retrival_Option);
				Step_End(3, "click the by vessel option", test, test1);
				Step_Start(4, "enter the service in service field", test, test1);
				waitForElement(driver, invoice_Service_Text_Field);
				sendKeys(driver, invoice_Service_Text_Field, Service_Code);
				Step_End(4, "enter the service in service field", test, test1);
				Step_Start(5, "automatically service details has to be populated based on the given service", test,
						test1);
				Step_Start(6, "select the service ,vessel and voyage details for that bl", test, test1);

				waitForElement(driver, vessels_code_input);
				sendKeys(driver, vessels_code_input, Vessel_Code);

				waitForElement(driver, voyage_code_input);
				sendKeys(driver, voyage_code_input, Voyage_Number);

				waitForElement(driver, bounnd_code_input);
				sendKeys(driver, bounnd_code_input, Bound_Input);

				waitForElement(driver, POL_PortCode_Input);
				sendKeys(driver, POL_PortCode_Input, Port_Code);

				horizontalscroll(driver, InvoiceGridScroll, 300);
				click(driver, POL_PortTerminal_Input);

				sendKeys(driver, POL_PortTerminal_Input, Terminal_Code);
				waitForElement(driver, service_grid_first_row);
				click(driver, service_grid_first_row);
				waitForElement(driver, service_select_btn);
				click(driver, service_select_btn);

				Step_End(5, "automatically service details has to be populated based on the given service", test,
						test1);
				Step_End(6, "select the service ,vessel and voyage details for that bl", test, test1);
				Step_Start(7, "before click the customer field", test, test1);

				waitForElement(driver, In_customer_Search_Button);
				click(driver, In_customer_Search_Button);
				Step_End(7, "before click the customer field", test, test1);
				Step_Start(8, "Enter the Customer From Test Data and Load It", test, test1);

				globalValueSearchWindow(driver, BL_Condition, Customer_Filter_Type, customer_Code_Input, "", "", "",
						"");

				Step_End(8, "Enter the Customer From Test Data and Load It", test, test1);
				Step_Start(9, "Click on show BL Button", test, test1);

				waitForElement(driver, In_Show_BL_Button);
				click(driver, In_Show_BL_Button);
				Step_End(9, "Click on show BL Button", test, test1);

			} else if (BL_Retrive_Option.equalsIgnoreCase("By BL") || BL_Retrive_Option.equalsIgnoreCase("By Book")) {
				Extent_call(test, test1,
						"Miscellaneous Invoice/Slot Invoice. selected user Can go by BOOK NO or By BL NO or Customer Options,(Provide these option From Test data)");
				String retrival_Option = String.format(In_by_Select_Option, BL_Retrive_Option);
				waitForElement(driver, retrival_Option);
				click(driver, retrival_Option);
				Step_Start(1, "Click on BL NO Search and Paste the BL in the search and then load the BL", test, test1);
				waitForElement(driver, In_bl_Search_Button);
				click(driver, In_bl_Search_Button);

				globalValueSearchWindow(driver, BL_Condition, BL_Filter_Type, BL_Number_input, "", "", "", "");

				Step_End(1, "Click on BL NO Search and Paste the BL in the search and then load the BL", test, test1);
				Extent_call(test, test1, "If the Customer Details loaded in the Grid go and follow Common Steps");
				waitForElement(driver, Actual_Cust_All);
				String customer_Value = getAttribute(driver, Actual_Cust_All, "value");
				if (customer_Value.equals("")) {
					Extent_call(test, test1, "If the customer Details not loade");
					Step_Start(1, "Click on Customer Search Fields", test, test1);
					waitForElement(driver, In_customer_Search_Button);
					click(driver, In_customer_Search_Button);
					Step_End(1, "Click on Customer Search Fields", test, test1);
					Step_Start(2, "Enter the Customer via test Data and load it", test, test1);

					globalValueSearchWindow(driver, BL_Condition, Customer_Filter_Type, customer_Code_Input, "", "", "",
							"");

					Step_End(2, "Enter the Customer via test Data and load it", test, test1);
					Step_Start(3, "Click on SHOW BL button", test, test1);
					waitForElement(driver, In_Show_BL_Button);
					click(driver, In_Show_BL_Button);
					Step_Start(3, "Click on SHOW BL button", test, test1);

				}
			}

		}

		Extent_call(test, test1, "Common Steps : ");

		Step_Start(1, "Go to charges tab", test, test1);

		waitForElement(driver, invoice_Addtional_Charges_Tab);
		click(driver, invoice_Addtional_Charges_Tab);

		Step_End(1, "Go to charges tab", test, test1);

		List<String> charges_to_select = splitAndExpand(charges_to_add, "/");

		for (int i = 0; i < charges_to_select.size(); i++) {
			List<String> currency = splitAndExpand(currencies, ",");
			List<String> base_rate_data = splitAndExpand(base_rate_unit, ",");
			List<String> remarks_datas = splitAndExpand(remarks_data, ",");
			List<String> quantity_data = splitAndExpand(quantity, ",");
			List<String> rate = splitAndExpand(rates, ",");
			List<String> container = splitAndExpand(containers, ",");
			String container_add = container.get(i);

			String charges_value = charges_to_select.get(i);
			String currency_data = currency.get(i);
			String base_rate = base_rate_data.get(i);
			String remarks = remarks_datas.get(i);
			String quantity_add = quantity_data.get(i);
			String rate_select = rate.get(i);
			// 2
			Step_Start(2,
					"Enter the Charge Code Currency, Base Rate, Rate(Rate Can be a Positive /Negative), QTY and Container NO (Optional)",
					test, test1);
			waitForElement(driver, invoice_Charge_Search_Button);
			click(driver, invoice_Charge_Search_Button);

			twoColumnSearchWindow(driver, Charge_Code_Header, condition_Filter, charges_value);

			// 3
			waitForElement(driver, invoice_Currency_Roe_Search_Button);
			click(driver, invoice_Currency_Roe_Search_Button);
			twoColumnSearchWindow(driver, Currency_Code_Header, condition_Filter, currency_data);

			// 4
			waitForElement(driver, invoice_Base_Rate_Search_Button);
			click(driver, invoice_Base_Rate_Search_Button);
			twoColumnSearchWindow(driver, Base_Rate_Unit_Header, condition_Filter, base_rate);

			// 5
			waitForElement(driver, invoice_Quantity_Text_Field);
			clear(driver, invoice_Quantity_Text_Field);
			sendKeys(driver, invoice_Quantity_Text_Field, quantity_add);
			// 6
			waitForElement(driver, invoice_Rate_Text_Field);
			click(driver, invoice_Rate_Text_Field);
			waitForElement(driver, invoice_Rate_Text_Field);
			clearAndType(driver, invoice_Rate_Text_Field, rate_select);
			click(driver, invoice_Rate_Text_Field);
			if (!container_add.equals("")) {
				waitForElement(driver, invoice_Container_Search_Button);
				click(driver, invoice_Container_Search_Button);
				twoColumnSearchWindow(driver, Container_Num_Header, condition_Filter, container_add);

			}

			waitForElement(driver, invoice_Remarks_Text_Field);
			click(driver, invoice_Remarks_Text_Field);
			sendKeys(driver, invoice_Remarks_Text_Field, remarks);
			Step_End(2,
					"Enter the Charge Code Currency, Base Rate, Rate(Rate Can be a Positive /Negative), QTY and Container NO (Optional)",
					test, test1);

			Step_Start(3, "Click on Add Button", test, test1);
			waitForElement(driver, invoice_Addtinal_Charges_Add_Button);
			click(driver, invoice_Addtinal_Charges_Add_Button);
			Step_End(3, "Click on Add Button", test, test1);

		}

		Step_Start(4, "Click on Issue Button", test, test1);

		waitForElement(driver, import_Invoice_Issued_Button);
		click1(driver, import_Invoice_Issued_Button);

		Step_End(4, "Click on Issue Button", test, test1);

		Step_Start(5, "Click on save Button", test, test1);

		waitForElement(driver, SaveButton_ToolBar);
		click1(driver, SaveButton_ToolBar);

		Step_End(5, "Click on save Button", test, test1);

		Step_Start(6, "Msg 'Invoice saved' then Click on ok", test, test1);

		waitForPopup(driver, popup_Message, saved_pop);

		String import_saved_act = getText(driver, popup_Message);
		System.out.println(import_saved_act);

		if (saved_pop.equals(import_saved_act)) {
			Extent_pass(driver,
					"Matched || Expected Draft Popup : " + saved_pop + " || Actual Draft Popup : " + import_saved_act,
					test, test1);
			System.out.println(
					"Matched || Expected Draft Popup : " + saved_pop + " || Actual Draft Popup : " + import_saved_act);
		} else {
			System.out.println("Not Matched || Expected Draft Popup : " + saved_pop + " || Actual Draft Popup : "
					+ import_saved_act);
			Extent_fail(driver, "Not Matched || Expected Draft Popup : " + saved_pop + " || Actual Draft Popup : "
					+ import_saved_act, test, test1);
		}

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);
		Step_End(6, "Msg 'Invoice saved' then Click on ok", test, test1);
		waitForElement(driver, invoice_Table_Headers);
		List<Map<String, String>> invoice_Table_Data = getTableData(driver, invoice_Table_Headers, invoice_Table_Rows);
		String inv_number = getFirstValueByHeader(invoice_Table_Data, "Inv Number");
		System.out.println("inv_number :" + inv_number);

		String inv_date = getFirstValueByHeader(invoice_Table_Data, "Inv Date");
		System.out.println("inv_date :" + inv_date);

		String inv_amount = getFirstValueByHeader(invoice_Table_Data, "Amount");
		System.out.println("inv_amount :" + inv_amount);

		String inv_cust_Code = getFirstValueByHeader(invoice_Table_Data, "Customer Code");
		System.out.println("inv_cust_Code: " + inv_cust_Code);

		scrollTop(driver);
		waitForElement(driver, Close_Current_tab);
		click(driver, Close_Current_tab);

		Step_Start(7, "Open the Module", test, test1);
		moduleNavigate(driver, customer_Statement_Report_Module);

		Step_End(7, "Open the Module", test, test1);

		newButton(driver);

		Step_Start(8, " Customer can be input using blow option,", test, test1);
		if (!Invoice_type_Input_Select.equals("")) {
			waitForElement(driver, customer_Statement_Invoice_Type_Dropdown);
			click(driver, customer_Statement_Invoice_Type_Dropdown);
			String Invoice_Type_Select = String.format(DropDown_Select, Invoice_type_Input_Select);
			waitForElement(driver, Invoice_Type_Select);
			click(driver, Invoice_Type_Select);
		}

		if (!charge_type_Input_Select.equals("")) {
			waitForElement(driver, customer_statement_Charge_Type_Dropdown);
			click(driver, customer_statement_Charge_Type_Dropdown);
			String charge_Type_Select = String.format(DropDown_Select, charge_type_Input_Select);
			waitForElement(driver, charge_Type_Select);
			click(driver, charge_Type_Select);
		}

		if (!scope_type_Input_Select.equals("")) {
			waitForElement(driver, customer_statement_Scope_Select);
			click(driver, customer_statement_Scope_Select);
			String scope_Type_Select = String.format(DropDown_Select, scope_type_Input_Select);
			waitForElement(driver, scope_Type_Select);
			click(driver, scope_Type_Select);
		}

		if (radio_Button_By_Input.equalsIgnoreCase("By Group")) {
			String by_Group_click = String.format(customer_Statement_Radio_Button, radio_Button_By_Input);
			waitForElement(driver, by_Group_click);
			click(driver, by_Group_click);

			waitForElement(driver, customer_Group_Name_Search_Button);
			click(driver, customer_Group_Name_Search_Button);

			globalValueSearchWindow(driver, BL_Condition, customer_Search_Filter, customer_group_Input, "", "", "", "");

			waitForElement(driver, customer_Group_Plus_button);
			click(driver, customer_Group_Plus_button);
		}

		if (radio_Button_By_Input.equalsIgnoreCase("By Customer")) {
			String by_Customer_click = String.format(customer_Statement_Radio_Button, radio_Button_By_Input);
			waitForElement(driver, by_Customer_click);
			click(driver, by_Customer_click);

			globalValueSearchWindow(driver, BL_Condition, customer_name_Search_Filter, customer_name_Input, "", "", "",
					"");

			waitForElement(driver, customer_Group_Plus_button);
			click(driver, customer_Group_Plus_button);

		}

		if (radio_Button_By_Input.equalsIgnoreCase("By Service")) {
			String by_Customer_click = String.format(customer_Statement_Radio_Button, radio_Button_By_Input);
			waitForElement(driver, by_Customer_click);
			click(driver, by_Customer_click);

			if (!Service_Code_Input.equals("")) {
				waitForElement(driver, Service_Search_Button);
				click(driver, Service_Search_Button);

				twoColumnSearchWindow(driver, ServiceHeader, condition_Filter, Service_Code_Input);
			}

			if (!Vessel_Code_Input.equals("")) {
				waitForElement(driver, Vessel_Search_Button);
				click(driver, Vessel_Search_Button);

				twoColumnSearchWindow(driver, VesselHeader, condition_Filter, Vessel_Code_Input);
			}

			if (!Voyage_Code_Input.equals("")) {
				waitForElement(driver, Voyage_Search_Button);
				click(driver, Voyage_Search_Button);
				twoColumnSearchWindow(driver, Voyage_Header, condition_Filter, Voyage_Code_Input);
			}

			if (!port_Code_Input.equals("")) {
				waitForElement(driver, port_Search_Button);
				click(driver, port_Search_Button);
				twoColumnSearchWindow(driver, PortHeader, condition_Filter, port_Code_Input);
			}
		}

		if (radio_Button_By_Input.equalsIgnoreCase("By BL")) {
			String by_Customer_click = String.format(customer_Statement_Radio_Button, radio_Button_By_Input);
			waitForElement(driver, by_Customer_click);
			click(driver, by_Customer_click);
			waitForElement(driver, BL_Plus_Button);
			click(driver, BL_Plus_Button);

			globalValueSearchWindow(driver, BL_Condition, BL_Search_Filter, BL_Number_input, "", "", "", "");

		}

		if (radio_Button_By_Input.equalsIgnoreCase("By Date")) {
			String by_Customer_click = String.format(customer_Statement_Radio_Button, radio_Button_By_Input);
			waitForElement(driver, by_Customer_click);
			click(driver, by_Customer_click);
		}

		if (!Code_Input.equals("")) {
			waitForElement(driver, customer_Statement_Report_Scope_Plus_Button);
			click(driver, customer_Statement_Report_Scope_Plus_Button);
			twoColumnSearchWindow(driver, Region_Code_Header, condition_Filter, Code_Input);

		}

		if (!From_date.equals("")) {
			waitForElement(driver, customer_Statement_From_Date);
			if (date_Picker.equalsIgnoreCase("Yes")) {
				selectDatePicker(driver, customer_Statement_From_Date, From_date);
			} else {
				waitForElement(driver, customer_Statement_From_Date);
				clearAndType(driver, customer_Statement_From_Date, From_date);
			}
		}

		if (!To_date.equals("")) {
			waitForElement(driver, customer_Statement_To_Date);
			if (date_Picker.equalsIgnoreCase("Yes")) {
				selectDatePicker(driver, customer_Statement_To_Date, To_date);
			} else {
				waitForElement(driver, customer_Statement_To_Date);
				clearAndType(driver, customer_Statement_To_Date, To_date);
			}
		}

		String input_Radio_Btn = String.format(input_Selection_Radio_Button, Input_Select_Radio_Button);
		waitForElement(driver, input_Radio_Btn);
		click(driver, input_Radio_Btn);

		checkBox(driver, Aging_Bucket_CheckBox, checkBox_Aging_Bucket);
		checkBox(driver, summary_CheckBox, checkBox_Summary);

		Step_End(8, " Customer can be input using blow option,", test, test1);

		Step_Start(9, "Click on show button,", test, test1);
		waitForElement(driver, customer_Statement_show_Button);
		click(driver, customer_Statement_show_Button);

		if (isdisplayed(driver, popup)) {
			String act_Popup = getText(driver, popup);
			if (no_Record_Popup.equals(act_Popup)) {
				System.out.println("Expected result : No popup message should display || Actual result is : "
						+ act_Popup + " Pop-up is Displayed. The Inputs Are Not Valid. Kindly provide valid inputs.");
				Extent_FailNew(driver,
						"Expected result : No popup message should display || Actual result is : " + act_Popup
								+ " Pop-up is Displayed. The Inputs Are Not Valid. Kindly provide valid inputs.",
						test, test1);
			}
		} else {
			Step_End(9, "Click on show button,", test, test1);
			List<String> Headers = splitAndExpand(Table_Headers);

			waitForElement(driver, customer_statement_Table);

			waitForElement(driver, AG_Grid_Columns_Button_DW);
			click(driver, AG_Grid_Columns_Button_DW);
			waitForElement(driver, Column_Search_Input);
			click(driver, AG_Grid_Column_All_Select_Checkbox_DW);

			for (String FilterHeader : Headers) {
				waitForElement(driver, Column_Search_Input);
				clear(driver, Column_Search_Input);
				waitForElement(driver, Column_Search_Input);
				sendKeys(driver, Column_Search_Input, FilterHeader);

				String checkbox = String.format(Select_Column_tableHead, FilterHeader);
				waitForElement(driver, checkbox);
				jsClick(driver, checkbox);
			}

			waitForElement(driver, Column_Menu_Bar_CSR);
			click(driver, Column_Menu_Bar_CSR);

			waitForElement(driver, MoreOption_Grid);
			click(driver, MoreOption_Grid);
			waitForElement(driver, condition_filter_customer_statement);
			click(driver, condition_filter_customer_statement);
			waitForElement(driver, invoice_num_TF);
			sendKeys(driver, invoice_num_TF, inv_number);

			Step_Start(10, "If Invoice is Created Verify Customer Code, Name, Invoice Amount, INvoice NO.", test,
					test1);
			waitForElement(driver, customer_statement_Table);
			List<Map<String, String>> customer_statement_TableData = extractTableDataByColumnWithoutScroll(driver,
					customer_statement_Table);

			String customer_code = getFirstValueByHeader(customer_statement_TableData, "Customer Code");
			System.out.println("customer_code" + customer_code);

			String customer_name = getFirstValueByHeader(customer_statement_TableData, "Customer Name");
			System.out.println("customer_name" + customer_name);

			String invoice_Num = getFirstValueByHeader(customer_statement_TableData, "Invoice No");
			System.out.println("invoice_Num" + invoice_Num);

			String invoice_date = getFirstValueByHeader(customer_statement_TableData, "Invoice Date");
			System.out.println("invoice_date" + invoice_date);

			String invoice_Amount = getFirstValueByHeader(customer_statement_TableData, "Invoice Amount");
			System.out.println("invoice_Amount" + invoice_Amount);

			if (inv_number.equals(invoice_Num)) {
				System.out.println("Matched || The Excpected Invoice Number is : " + inv_number
						+ " || The Actual Invoice Number Value From the Customer Statement Report is Table is : "
						+ invoice_Num);
				Extent_pass(driver, "Matched || The Excpected Invoice Number is : " + inv_number
						+ " || The Actual Invoice Number Value From the Customer Statement Report is Table is : "
						+ invoice_Num, test, test1);
			} else {
				System.out.println("Not Matched || The Excpected Invoice Number is : " + inv_number
						+ " || The Actual Invoice Number Value From the Customer Statement Report is Table is : "
						+ invoice_Num);
				Extent_fail(driver, "Not Matched || The Excpected Invoice Number is : " + inv_number
						+ " || The Actual Invoice Number Value From the Customer Statement Report is Table is : "
						+ invoice_Num, test, test1);
			}

			if (inv_cust_Code.equals(customer_code)) {
				System.out.println("Matched || The Excpected Customer Code is : " + inv_cust_Code
						+ " || The Actual Customer Code Value From the Customer Statement Report is Table is : "
						+ customer_code);
				Extent_pass(driver,
						"Matched || The Excpected Customer Code is : " + inv_cust_Code
								+ " || The Actual Customer Code Value From the Customer Statement Report is Table is : "
								+ customer_code,
						test, test1);
			} else {
				System.out.println("Not Matched || The Excpected Customer Code is : " + inv_cust_Code
						+ " || The Actual Customer Code Value From the Customer Statement Report is Table is : "
						+ customer_code);
				Extent_fail(driver,
						"Not Matched || The Excpected Customer Code is : " + inv_cust_Code
								+ " || The Actual Customer Code Value From the Customer Statement Report is Table is : "
								+ customer_code,
						test, test1);
			}

			if (inv_amount.equals(invoice_Amount)) {
				System.out.println("Matched || The Excpected Invoice amount is : " + inv_amount
						+ " || The Actual Invoice amount Value From the Customer Statement Report is Table is : "
						+ invoice_Amount);
				Extent_pass(driver, "Matched || The Excpected Invoice amount is : " + inv_amount
						+ " || The Actual Invoice amount Value From the Customer Statement Report is Table is : "
						+ invoice_Amount, test, test1);
			} else {
				System.out.println("Not Matched || The Excpected Invoice amount is : " + inv_amount
						+ " || The Actual Invoice amount Value From the Customer Statement Report is Table is : "
						+ invoice_Amount);
				Extent_fail(driver, "Not Matched || The Excpected Invoice amount is : " + inv_amount
						+ " || The Actual Invoice amount Value From the Customer Statement Report is Table is : "
						+ invoice_Amount, test, test1);
			}
			if (inv_date.equals(invoice_date)) {
				System.out.println("Matched || The Excpected Invoice Date is : " + inv_date
						+ " || The Actual Invoice Date Value From the Customer Statement Report is Table is : "
						+ invoice_date);
				Extent_pass(driver,
						"Matched || The Excpected Invoice Date is : " + inv_date
								+ " || The Actual Invoice Date Value From the Customer Statement Report is Table is : "
								+ invoice_date,
						test, test1);
			} else {
				System.out.println("Not Matched || The Excpected Invoice Date is : " + inv_date
						+ " || The Actual Invoice Date Value From the Customer Statement Report is Table is : "
						+ invoice_date);
				Extent_fail(driver,
						"Not Matched || The Excpected Invoice Date is : " + inv_date
								+ " || The Actual Invoice Date Value From the Customer Statement Report is Table is : "
								+ invoice_date,
						test, test1);
			}
			Step_End(10, "If Invoice is Created Verify Customer Code, Name, Invoice Amount, INvoice NO.", test, test1);
		}
		Extent_completed(testcase_Name, test, test1);

	}

}
