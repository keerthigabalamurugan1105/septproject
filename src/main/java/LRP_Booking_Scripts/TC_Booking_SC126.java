package LRP_Booking_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;
import commonMethods.Keywords;



public class TC_Booking_SC126 extends Keywords {

//Check whether in booking, based on BVS and VSA plugin configuration false if vessel allocation not done system not allow to save the booking
	
	public void Booking_SC126(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) throws Exception {

		String testCaseName="TC_Booking_SC126";

//		Get data from excel sheet
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String search_module = Excel_data.get("Module_Search");
		String agencyUser = Excel_data.get("agencyUser");
		String arg_party = Excel_data.get("arg_party");
		String origin = Excel_data.get("origin");
		String delivery = Excel_data.get("delivery");
		String rate_no = Excel_data.get("rate_no");
		String first_service_data = Excel_data.get("first_service_data");
		String Voyagenumber1 = Excel_data.get("Voyagenumber1");
		String Boundinput = Excel_data.get("Boundinput");
		String pluginConfigurationModule = Excel_data.get("PluginConfigurationModule");
		String pluginID = Excel_data.get("PluginID");
		String moduleID = Excel_data.get("ModuleID");
		String pluginEnableStatus = Excel_data.get("PluginEnableStatus");
		String pluginUpdatedPopup = Excel_data.get("PluginUpdatedPopup");
		String globalConfigurationModule = Excel_data.get("GlobalConfigurationModule");
		String globalAttribute = Excel_data.get("GlobalAttribute");
		String globalValue = Excel_data.get("GlobalValue");
		String quantityExceedsPopup = Excel_data.get("QuantityExceedsPopup");
		String defaultGlobalValue = Excel_data.get("DefaultGlobalValue");
		String Dstatus = Excel_data.get("Draftstatus");

		String No_Schedule_Popup = Excel_data.get("No_Schedule_Popup");

		navigateUrl(driver, url);
		
		Extent_Start(testCaseName, test, test1);

		
// Login
		LRP_Login(driver, Username, Password);

//	Switch the Profile
	SwitchProfile(driver, agencyUser);
		
// Global configuration
		Extent_cal(test, test1,"Global Configuration");
		Step_Start(1, "Set BVS Global Value 2 ", test, test1);
		
		//Instead of clicking the first module dropdown , this method select the module name by using excel test data
		
		setGlobalConfiguration(driver, globalConfigurationModule, globalAttribute, globalValue);
		
		
		
			Step_End(1, "Set BVS Global Value 2 ", test, test1);

		//Plugin Configuration module
		Extent_cal(test, test1,"Plugin Configuration");
		
		//Instead of clicking the first module dropdown , this method select the module name by using excel test data		
		
				moduleNavigate(driver, pluginConfigurationModule);
				
		//Plugin Configuration False

		Step_Start(2, "Set VSA plugin False", test, test1);
			
			waitForElement(driver, pluginConfiguration_Tab);
		
			waitForElement(driver, pluginIdFilter_Searchbox);
			sendKeys(driver, pluginIdFilter_Searchbox, pluginID);
			waitForElement(driver, BKGmoduleIdFilter_Searchbox);
			sendKeys(driver, BKGmoduleIdFilter_Searchbox, moduleID);
			
			waitForElement(driver, searched_pluginId);
			String actualPluginID=getText(driver, searched_pluginId);
			if(actualPluginID.equals(pluginID)) {
				Extent_pass(driver, pluginID+" plugin ID is available", test,test1);
				System.out.println(pluginID+" plugin ID is available");
				
				doubleClick(driver, searched_pluginId);
				waitForElement(driver, Edit_Button_toolBar);
				click(driver, Edit_Button_toolBar);
				
				waitForElement(driver, enable_Status_Dropdown);
				click(driver, enable_Status_Dropdown);
				
				String select_Status=String.format(DropDown_Select, pluginEnableStatus);
				waitForElement(driver, select_Status);
				click(driver, select_Status);
				
				scrollTop(driver);
				waitForElement(driver, SaveButton_ToolBar);
				click(driver, SaveButton_ToolBar);
				
		//   Verify Plugin Updated popup
				
				waitForPopup(driver, Popup_Message,pluginUpdatedPopup);
				String actualUpdatedPopupFalse=getText(driver, Popup_Message);
				System.out.println("actualUpdatedPopup:"+actualUpdatedPopupFalse);
				if(actualUpdatedPopupFalse.contains(pluginUpdatedPopup)){
					System.out.println("Matched || Expected popup: " + pluginUpdatedPopup + "|| Actual Popup:" + actualUpdatedPopupFalse);
					Extent_pass(driver, "Matched || Expected popup: " + pluginUpdatedPopup + "|| Actual Popup:" + actualUpdatedPopupFalse, test,test1);
				} else {
					System.out.println("Not Matched || Expected popup: " + pluginUpdatedPopup + "|| Actual Popup:" + actualUpdatedPopupFalse);
					Extent_fail(driver, "Not Matched || Expected popup: " + pluginUpdatedPopup + "|| Actual Popup:" + actualUpdatedPopupFalse, test,test1);
				}
			}else {
				System.out.println(pluginID+" plugin ID is unavailable");
				Extent_fail(driver, pluginID+" plugin ID is unavailable", test,test1);
			}
			
			Step_End(2, "Set VSA plugin False", test, test1);
	
		//Booking module
			
			//Instead of clicking the first module dropdown , this method select the module name by using excel test data		
			
			moduleNavigate(driver, search_module);
			
			Extent_cal(test, test1,"Booking");

			Step_Start(3, "Enter The Agreement Party", test, test1);
			
			waitForElement(driver, AgrPartyInput);
			sendKeys(driver, AgrPartyInput, arg_party);
			tab(driver);
			
			Step_End(3, "Enter The Agreement Party", test, test1);
			Step_Start(4, "Enter the POL and POD and select the Rates using Rates window", test, test1);
			
			waitForElement(driver, OrginInput);
			sendKeys(driver, OrginInput, origin);
			tab(driver);

			waitForElement(driver, DeliveryInput);
			sendKeys(driver, DeliveryInput, delivery);
			tab(driver);

	
	// Rates 	
			bookingRatesSelect(driver, rate_no, No_Schedule_Popup, first_service_data, Voyagenumber1, Boundinput);
			
			
			editSchedule(driver, first_service_data);

			selectRatesRouting(driver, No_Schedule_Popup, first_service_data, Voyagenumber1, Boundinput);

			
			Step_End(5, "Select the Routing & Select the Schedule", test, test1);
			Step_Start(6, "Save the booking in Draft", test, test1);
			
			waitForElement(driver, booking_status_field);
			String draft_status =String.format(booking_Status_Button, Dstatus);
			click(driver, draft_status);
		
			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			click1(driver, SaveButton_ToolBar);
			
			waitForElement(driver, popup_Message);
			click(driver, popup_Message_Ok_Button);
			String booknum = getAttribute(driver, Booking_No_Field, "value");
			System.out.println(booknum);
			Extent_pass(driver, "booknum :"+booknum, test, test1);
			
			Step_End(6, "Save the booking in Draft", test, test1);

			waitForElement(driver, Edit_Button_toolBar);
			click(driver, Edit_Button_toolBar);

			//		charges tab		
			waitForElement(driver, Charges_tab);
			click(driver, Charges_tab);

			waitForElement(driver, AutoRated);
			click(driver, AutoRated);

			//			Master tab		
			waitForElement(driver, master_tab);
			click(driver, master_tab);

			waitForElement(driver, Confirmed_Button);
			click(driver, Confirmed_Button);

			scrollTop(driver);
			waitForElement(driver, SaveButton_ToolBar);
			click1(driver, SaveButton_ToolBar);
			// verify the pop up for booking saved

			waitForPopup(driver, popup_Message,quantityExceedsPopup);
			String savepopACT = getText(driver, popup_Message);
			System.out.println(savepopACT);
			click(driver, popup_Message_Ok_Button);

			
			if (savepopACT.contains(quantityExceedsPopup)) {
				Extent_pass(driver, "Matched || Expected popup: "+quantityExceedsPopup+"|| Actual Popup:"+savepopACT , test,test1);
				System.out.println("Matched || Expected popup: "+quantityExceedsPopup+"|| Actual Popup:"+savepopACT);
			}else {
				System.out.println("Not Matched || Expected popup: "+quantityExceedsPopup+"|| Actual Popup:"+savepopACT);
				Extent_fail(driver, "Not Matched || Expected popup: "+quantityExceedsPopup+"|| Actual Popup:"+savepopACT , test,test1);
			}
			
			
//			Global configuration set as default
			
			setGlobalConfiguration(driver, globalConfigurationModule, globalAttribute, defaultGlobalValue);
			
			
				Extent_cal(test, test1,globalConfigurationModule);
	
			Step_Start(7, "Global configuration set as default", test, test1);
		
			
			Step_End(7, "Global configuration set as default", test, test1);
			Extent_completed(testCaseName, test, test1);
	
	
}
}
  