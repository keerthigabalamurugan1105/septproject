package LRP_Import_Documentation_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import commonMethods.Keywords;



import java.util.List;


public class TC_Import_Documentation_SC038 extends Keywords {

	public void Import_Documentation_SC038(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {

		String testcase_Name="TC_Import_Documentation_SC038";

		


		
		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String agencyUser = Excel_data.get("agencyUser");	
		String Module_Search = Excel_data.get("Module_Search");	
		String Customer_Updated_Popup= Excel_data.get("Customer_Updated_Popup");	
		String Delete_Updated_popup = Excel_data.get("Delete_Updated_popup");
		String Delete_Updated_popup_Confirmation = Excel_data.get("Delete_Updated_popup_Confirmation");
		String bl_Number= Excel_data.get("bl_Number");	
		String first_service_data = Excel_data.get("first_service_data");
		String Vessels = Excel_data.get("Vessels");
		String Voyagenumber1 = Excel_data.get("Voyagenumber1");
		String Boundinput = Excel_data.get("Boundinput");
		String portCode = Excel_data.get("portCode");
		String terminalCode = Excel_data.get("terminalCode");
		String BL_Retrive_Option=Excel_data.get("BL_Retrive_Option");
		String select_customers=Excel_data.get("select_customers");
		String Customer_Code_datas=Excel_data.get("Customer_Code_datas");
		String customer_name_datas=Excel_data.get("customer_name_datas");
		String address2_datas=Excel_data.get("address2_datas");
		String address1_datas=Excel_data.get("address1_datas");
		String post_box_no_datas=Excel_data.get("post_box_no_datas");
		String city_datas=Excel_data.get("city_datas");
		String country_datas=Excel_data.get("country_datas");
		String zip_datas=Excel_data.get("zip_datas");
		String phone_datas=Excel_data.get("phone_datas");
		String fax_datas=Excel_data.get("fax_datas");
		String email_datas=Excel_data.get("email_datas");
		String search_by_cust_code=Excel_data.get("search_by_cust_code");
		String headers_to_print=Excel_data.get("headers_to_print");
		String do_you_want_to_delete=Excel_data.get("do_you_want_to_delete");
		String BL_Condition = Excel_data.get("BL_Condition");
		String condition_filter = Excel_data.get("condition_filter");

		String ImportDoc_Select_Type1=Excel_data.get("ImportDoc_Select_Type1");
		String ImportDoc_Select_Type2=Excel_data.get("ImportDoc_Select_Type2");
		String ImportDoc_Select_Type3=Excel_data.get("ImportDoc_Select_Type3");
		String ImportDoc_Select_Value2=Excel_data.get("ImportDoc_Select_Value2");
		String ImportDoc_Select_Value3=Excel_data.get("ImportDoc_Select_Value3");
		
		String CustomerCode_Select_Type2=Excel_data.get("CustomerCode_Select_Type2");
		String CustomerCode_Select_Value2=Excel_data.get("CustomerCode_Select_Value2");
		String CustomerCode_Select_Type3=Excel_data.get("CustomerCode_Select_Type3");
		String CustomerCode_Select_Value3=Excel_data.get("CustomerCode_Select_Value3");
		
		String Country_Code_Header=Excel_data.get("Country_Code_Header");

		String Label_Select_1 = Excel_data.get("Label_Select_1");
		String Label_Select_2 = Excel_data.get("Label_Select_2");
		String Local_Check_Box_Select = Excel_data.get("Local_Check_Box_Select");
		String Transhipment_Check_Box_Select = Excel_data.get("Transhipment_Check_Box_Select");
		
		
		String condition=Excel_data.get("condition");
		String pol_Value=Excel_data.get("pol_Value");
		String POL_Search_Header=Excel_data.get("POL_Search_Header");
		String BL_Number_Header=Excel_data.get("BL_Number_Header");
		String select_Option_1 = String.format(DropDown_Select, Label_Select_1);
		String select_Option_2 = String.format(DropDown_Select, Label_Select_2);
		
		Extent_Start(testcase_Name, test, test1);

		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);
		
		
		
		System.out.println("***Switch the Profile Start ***");
		
		Extent_call(test, test1,"********** Switch the Profile Start **********");

		verifyMainMenu(driver);

		Step_Start(1, "1. Switch to agency", test, test1);

		SwitchProfile(driver, agencyUser);

		System.out.println("********** Switch the Profile End **********");
		Extent_call(test, test1,"********** Switch the Profile End **********");


		Step_End(1, "1. Switch to agency", test, test1);

		Step_Start(2, "open the import documentation module", test, test1);

		moduleNavigate(driver, Module_Search);

		Step_End(2, "open the import documentation module", test, test1);


		Step_Start(3, " 2.load the saved bl in search field", test, test1);

		if(BL_Retrive_Option.equalsIgnoreCase("By_BL")) {
	
			click(driver, SearchButton_Toolbar);
			waitForElement(driver, SearchButton_Toolbar );
			
			globalValueSearchWindow(driver, BL_Condition, ImportDoc_Select_Type1, bl_Number, ImportDoc_Select_Type2, ImportDoc_Select_Value2, ImportDoc_Select_Type3, ImportDoc_Select_Value3);

			waitForElement(driver, BL_status_IMP_DOC);
			String house_BL_Status = getText(driver, BL_status_IMP_DOC).trim();
			if(house_BL_Status.contains("NEW")) {
				
				waitForElement(driver, SaveButton_ToolBar);
				click(driver,SaveButton_ToolBar);
				waitForElement(driver, popup_Message_Ok_Button);
				click(driver,popup_Message_Ok_Button);
			}
			

		}else if(BL_Retrive_Option.equalsIgnoreCase("By_Service")) {
			
			newButton(driver);
			
			waitForElement(driver, ServiceInput_IMD );
			sendKeys(driver, ServiceInput_IMD , first_service_data);
			
			waitForElement(driver, grid_vesselcode_IMP_DOC);
			sendKeys(driver, grid_vesselcode_IMP_DOC ,Vessels);
		
			waitForElement(driver, grid_voyagecode_IMP_DOC);
			sendKeys(driver, grid_voyagecode_IMP_DOC , Voyagenumber1);
		
			waitForElement(driver, grid_bound_IMP_DOC);
			sendKeys(driver, grid_bound_IMP_DOC, Boundinput);
		
			waitForElement(driver, grid_portcodeIMP_DOC);
			sendKeys(driver, grid_portcodeIMP_DOC , portCode);
		
			horizontalscroll(driver, grid_scroll, 300);		
			click(driver, grid_terminal_IMP_DOC);
			sendKeys(driver, grid_terminal_IMP_DOC , terminalCode);
			waitForElement(driver, Select_Service_Details);
			click(driver, Select_Service_Details);
			
			waitForElement(driver, grid_selectbtn_IMP_DOC);
			click(driver, grid_selectbtn_IMP_DOC);
			
			scrollTop(driver);
			scrollTop(driver);
			if(!pol_Value.equals("")) {
				waitForElement(driver, POLSearch);
				click(driver, POLSearch);
				twoColumnMultipleSearchWindow(driver, POL_Search_Header, condition, pol_Value);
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
			
			twoColumnMultipleSearchWindow(driver, BL_Number_Header, condition, bl_Number);
			
			waitForElement(driver, BL_status_IMP_DOC);
			String house_BL_Status = getText(driver, BL_status_IMP_DOC).trim();
			if(house_BL_Status.contains("NEW")) {
				
				waitForElement(driver, SaveButton_ToolBar);
				click(driver,SaveButton_ToolBar);
				waitForElement(driver, popup_Message_Ok_Button);
				click(driver,popup_Message_Ok_Button);
			}
			
			Step_End(1, "In Import Documentation Retrieve the New bill using tool bar search.", test, test1);
		}

		Step_End(3, " 2.load the saved bl in search field", test, test1);


		Step_Start(4, "click the Edit button.", test, test1);

		
		
		waitForElement(driver, Edit_Button_toolBar);
		click(driver, Edit_Button_toolBar);

		Step_End(4, "click the Edit button.", test, test1);

		Step_Start(5, "Go to the Customers tab.", test, test1);

		scrollBottom(driver);

		waitForElement(driver, Customer_Tab_IMD);
		safeclick(driver, Customer_Tab_IMD);

		Step_End(5, "Go to the Customers tab.", test, test1);

		List<String> customers = splitAndExpand(select_customers);
		for(int i=0;i<customers.size();i++) {
			
			List<String> Customer_Code_data = splitAndExpand(Customer_Code_datas);
			List<String> customer_name_data = splitAndExpand(customer_name_datas);
			List<String> address1_data = splitAndExpand(address1_datas);
			List<String> address2_data = splitAndExpand(address2_datas);
			List<String> post_box_no_data = splitAndExpand(post_box_no_datas);
			List<String> email_data = splitAndExpand(email_datas);
			List<String> fax_data = splitAndExpand(fax_datas);
			List<String> phone_data = splitAndExpand(phone_datas);
			List<String> zip_data = splitAndExpand(zip_datas);
			List<String> country_data = splitAndExpand(country_datas);
			List<String> city_data = splitAndExpand(city_datas);
			
			String customer_code = Customer_Code_data.get(i);
			String customer_name = customer_name_data.get(i);
			String address1 = address1_data.get(i);
			String address2 = address2_data.get(i);
			String post_box_no = post_box_no_data.get(i);
			String email = email_data.get(i);
			String fax = fax_data.get(i);
			String phone = phone_data.get(i);
			String zip = zip_data.get(i);
			String country = country_data.get(i);
			String city = city_data.get(i);
			
			String customer_row_to_click=String.format(customer_row, customers.get(i));
			
			Step_Start(4, "Select and  double click the consignee customer", test, test1);

			waitForElement(driver, customer_row_to_click);
			doubleClick(driver, customer_row_to_click);
			
			Step_Start(5, "customer details fetched in customers field", test, test1);
			
			waitForElement(driver, customer_textfield);
			
			if(!verifyElementHasValueAttribute(driver, customer_textfield)) {
				
				doubleClick(driver, customer_row_to_click);
				
			}
			
			Step_End(5, "customer details fetched in customers field", test, test1);
			Step_End(4, "Select and  double click the consignee customer", test, test1);

			Step_Start(6, "Change the customer using search field", test, test1);
			
			//1
			if(!customer_code.equals(" ")) {
				
				waitForElement(driver, Customer_Search_Button);
				click(driver, Customer_Search_Button);
				
				globalValueSearchWindow(driver, BL_Condition, search_by_cust_code, customer_code, CustomerCode_Select_Type2, CustomerCode_Select_Value2, CustomerCode_Select_Type3, CustomerCode_Select_Value3);
				
			}
			Step_End(6, "Change the customer using search field", test, test1);

			Step_Start(7, "select the customer and add the grid.", test, test1);

			//2customer name
			
			if(!customer_name.equals(" ")) {
				
				waitForElement(driver, customer_name_textfield);
				clearAndType(driver, customer_name_textfield, customer_name);
			}
			Step_End(7, "select the customer and add the grid.", test, test1);

			// 3address1
			if (!address1.equals(" ")) {

				waitForElement(driver, Customer_Address1_TF);
				clearAndType(driver, Customer_Address1_TF, address1);
			}

			// 4address2

			if (!address2.equals(" ")) {

				waitForElement(driver, Customer_Address2_TF);
				clearAndType(driver, Customer_Address2_TF, address2);
			}

			// 5postbox number

			if (!post_box_no.equals(" ")) {

				waitForElement(driver, Customer_Po_Box_No);
				clearAndType(driver, Customer_Po_Box_No, post_box_no);
			}

			// 6city
			if(!city.equals(" ")) {
				
				waitForElement(driver, Customer_City_TF);
				clearAndType(driver, Customer_City_TF, city);
			}

			//7country
			if(!country.equals(" ")) {
				waitForElement(driver, Customer_Country_Search_Button);
				click(driver, Customer_Country_Search_Button);
				twoColumnMultipleSearchWindow(driver, Country_Code_Header, condition_filter, country);
			}
			
			
			//8zip
			if(!zip.equals(" ")) {
				waitForElement(driver, Customer_Zip_Code);
				clear(driver, Customer_Zip_Code);
				sendKeys(driver, Customer_Zip_Code, zip);
			}
			
			
			//9phone
			
			if(!phone.equals(" ")) {
				clear(driver, Customer_Phone_TF);
				sendKeys(driver, Customer_Phone_TF, phone);
			}
				
				
			//10fax
			if(!fax.equals(" ")) {
				clear(driver, Customer_Fax_TF);
				sendKeys(driver, Customer_Fax_TF, fax);
			}
				
			//11mail
			
			if(!email.equals(" ")) {
				clear(driver, Customer_Mail_TF);
				sendKeys(driver, Customer_Mail_TF, email);
			}
			
			
			waitForElement(driver, Customer_Edit_Button);
			click(driver, Customer_Edit_Button);
			
		}
		
		Step_Start(9, "select the customer and add the grid.", test, test1);

		scrollTop(driver);

		waitForElement(driver, SaveButton_ToolBar);
		click(driver, SaveButton_ToolBar);

		Step_End(9, "select the customer and add the grid.", test, test1);

		Step_Start(10, "once saved the import documentation system has validate import documentation is Updated", test, test1);
		waitForPopup(driver, popup_Message, Customer_Updated_Popup);
		String Cus_Updated_Popup=getText(driver, popup_Message);
		if (Customer_Updated_Popup.equals(Cus_Updated_Popup)) {
			System.out.println("Matched || Expected Popup was : " + Customer_Updated_Popup + " || Actual Popup was : " + Cus_Updated_Popup);
			Extent_pass(driver, "Matched || Expected Popup was : " + Customer_Updated_Popup + " || Actual Popup was : " + Cus_Updated_Popup, test,
					test1);

		} else {
			System.out.println("Not Matched || Expected Popup was : " + Customer_Updated_Popup + " || Actual Popup was : " + Cus_Updated_Popup);
			Extent_fail(driver, "Not Matched || Expected Popup was : " + Customer_Updated_Popup + " || Actual Popup was : " + Cus_Updated_Popup,
					test, test1);
		}

		waitForElement(driver, popup_Message_Ok_Button);
		click(driver, popup_Message_Ok_Button);
		
		Step_End(10, "Once saved the import Documentation existing customer details has to be shown in last grid. ", test, test1);


		Step_Start(11, " Verify that customer code is given via Data sheet that has to verified.", test, test1);

		waitForElement(driver, Customer_Table_Header);
		List<Map<String, String>> ID_Customer_Tabledata = getTableData(driver, Customer_Table_Header, Customer_Table_Row);
		
		List<String> print_headers = splitAndExpand(headers_to_print);
		
		for(int i=0;i<customers.size();i++) {
		List<String> customers_rows = getValuesByColumnHeaders(ID_Customer_Tabledata, "Customer Type", customers.get(i), print_headers);
		
		System.out.println(customers_rows);
		
		}
		
		String final_table = TableDataForReport(driver, ID_Customer_Tabledata, "final table", print_headers);
		
		System.out.println(final_table);
		
		Extent_pass(driver,"<pre>" +final_table + "</pre>", test, test1);
		
		Step_End(11, " Verify that customer code is given via Data sheet that has to verified.", test, test1);
		
		Extent_call(test, test1, "once saved the import documentation  new ,search,edit and delete icon has shown in tool bar");

		waitForDisplay(driver, NewButton_ToolBar);
		if(isDisplayed(driver, NewButton_ToolBar)) {
			System.out.println("Expected Result :  New button Should be displayed in the Toolbar ||  Actual : New button is displayed in the Toolbar");
			Extent_pass(driver, "Expected Result :  New button Should be displayed in the Toolbar ||  Actual : New button is displayed in the Toolbar", test, test1);
		}else {
			System.out.println("Expected Result :  New button Should be displayed in the Toolbar ||  Actual : New button is not displayed in the Toolbar");
			Extent_fail(driver, "Expected Result :  New button Should be displayed in the Toolbar ||  Actual : New button is not displayed in the Toolbar", test, test1);
		}
		
		if(isDisplayed(driver, SearchButton_Toolbar)) {
			System.out.println("Expected Result :  Search button Should be displayed in the Toolbar ||  Actual : Search button is displayed in the Toolbar");
			Extent_pass(driver, "Expected Result :  Search button Should be displayed in the Toolbar ||  Actual : Search button is displayed in the Toolbar", test, test1);
		}else {
			System.out.println("Expected Result :  Search button Should be displayed in the Toolbar ||  Actual : Search button is not displayed in the Toolbar");
			Extent_fail(driver, "Expected Result :  Search button Should be displayed in the Toolbar ||  Actual : Search button is not displayed in the Toolbar", test, test1);
		}
		
		if(isDisplayed(driver, Edit_Button_toolBar)) {
			System.out.println("Expected Result :  Edit button Should be displayed in the Toolbar ||  Actual : Edit button is displayed in the Toolbar");
			Extent_pass(driver, "Expected Result :  Edit button Should be displayed in the Toolbar ||  Actual : Edit button is displayed in the Toolbar", test, test1);
		}else {
			System.out.println("Expected Result :  Edit button Should be displayed in the Toolbar ||  Actual : Edit button is not displayed in the Toolbar");
			Extent_fail(driver, "Expected Result :  Edit button Should be displayed in the Toolbar ||  Actual : Edit button is not displayed in the Toolbar", test, test1);
		}
		
	    if(isDisplayed(driver, Delete_button_toolBar)) {
	    	System.out.println("Expected Result :  Delete button Should be displayed in the Toolbar ||  Actual : Delete button is displayed in the Toolbar");
			Extent_pass(driver, "Expected Result :  Delete button Should be displayed in the Toolbar ||  Actual : Delete button is displayed in the Toolbar", test, test1);
		}else {
			System.out.println("Expected Result :  Delete button Should be displayed in the Toolbar ||  Actual : Delete button is not displayed in the Toolbar");
			Extent_fail(driver, "Expected Result :  Delete button Should be displayed in the Toolbar ||  Actual : Delete button is not displayed in the Toolbar", test, test1);
		}


		Step_Start(12, " click the delete icon and system has validate( Do you want to delete import documentation ?YES or NO)", test, test1);

		scrollTop(driver);
		if(do_you_want_to_delete.equalsIgnoreCase("yes")) {
			waitForElement(driver, Delete_button_toolBar);
			click(driver, Delete_button_toolBar);
	
			waitForPopup(driver, popup_Message, Delete_Updated_popup);
			String Delete_Popup_Msg=getText(driver, popup_Message);
			if (Delete_Updated_popup.equals(Delete_Popup_Msg)) {
				System.out.println("Matched || Expected Popup was : " + Delete_Updated_popup + " || Actual Popup was : " + Delete_Popup_Msg);
				Extent_pass(driver, "Matched || Expected Popup was : " + Delete_Updated_popup + " || Actual Popup was : " + Delete_Popup_Msg, test,
						test1);
				waitForElement(driver, popup_Message_Yes_Button);
				click(driver, popup_Message_Yes_Button);
	
			} else {
				System.out.println("NotMatched || Expected Popup was : " + Delete_Updated_popup + " || Actual Popup was : " + Delete_Popup_Msg);
				Extent_fail(driver, "NotMatched || Expected Popup was : " + Delete_Updated_popup + " || Actual Popup was : " + Delete_Popup_Msg,
						test, test1);
			}
	
	
			Step_End(12, " click the delete icon and system has validate( Do you want to delete import documentation ?YES or NO)", test, test1);
	
			Step_Start(13, "click the yes and system has validate import dcoumentation is deleted .)", test, test1);
	
	
			waitForPopup(driver, popup_Message, Delete_Updated_popup_Confirmation);
			String Delete_Popup_Msg_updated=getText(driver, popup_Message);
			if (Delete_Updated_popup_Confirmation.equals(Delete_Popup_Msg_updated)) {
				System.out.println("Matched || Expected Popup was : " + Delete_Updated_popup_Confirmation + " || Actual Popup was : " + Delete_Popup_Msg_updated);
				Extent_pass(driver, "Matched || Expected Popup was : " + Delete_Updated_popup_Confirmation + " || Actual Popup was : " + Delete_Popup_Msg_updated, test,
						test1);
				waitForElement(driver, popup_Message_Ok_Button);
				safeclick(driver, popup_Message_Ok_Button);
	
			} else {
				System.out.println("NotMatched || Expected Popup was : " + Delete_Updated_popup_Confirmation + " || Actual Popup was : " + Delete_Popup_Msg_updated);
				Extent_fail(driver, "NotMatched || Expected Popup was : " + Delete_Updated_popup_Confirmation + " || Actual Popup was : " + Delete_Popup_Msg_updated,
						test, test1);
			}	
			Step_End(13, "click the yes and system has validate import dcoumentation is deleted .)", test, test1);
		}

		Extent_completed(testcase_Name, test, test1);
		

	}
}

