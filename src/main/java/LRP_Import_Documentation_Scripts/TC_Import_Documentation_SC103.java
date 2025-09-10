package LRP_Import_Documentation_Scripts;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Import_Documentation_SC103 extends Keywords {


	public void Import_Documentation_SC103(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url) {
		String testcase_Name="TC_Import_Documentation_SC103";
		
		



		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String import_Doc_Module_Search = Excel_data.get("Import_Doc_Module_Search");
		String global_Module_Search = Excel_data.get("Global_Module_Search");
		String global_Attribute_Data = Excel_data.get("Global_Attribute_Data");
		String global_Value = Excel_data.get("Global_Value");
		String default_value = Excel_data.get("default_value");

		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);
		Extent_cal(test, test1, "Checking the visibility of Main menu");
		
		verifyMainMenu(driver);
		
	    setGlobalConfiguration(driver, global_Module_Search, global_Attribute_Data, global_Value);
	
		moduleNavigate(driver, import_Doc_Module_Search);
		Step_End(7, "open the Import Documentation.", test, test1);
		
		Step_Start(8, "In Import documentation module import invoice button has to be shown .", test, test1);

		waitForDisplay(driver, import_Invoice_Btn);
		if(isDisplayed(driver, import_Invoice_Btn)) {
			System.out.println("Expected : Import invoice button Should be display || Actual : Import invoice button is displayed");
			Extent_pass(driver, "Expected : Import invoice button Should be display || Actual : Import invoice button is displayed", test, test1);
		}else {
			System.out.println("Expected : Import invoice button Should be display || Actual : Import invoice button is not displayed");
			Extent_fail(driver, "Expected : Import invoice button Should be display || Actual : Import invoice button is not displayed", test, test1);
		}
		
		Step_End(8, "In Import documentation module import invoice button has to be shown .", test, test1);

		
		//reset to default
		
		reSetGlobalConfiguration(driver, "Yes", global_Module_Search, global_Attribute_Data, default_value);
		
		Extent_completed(testcase_Name, test, test1);
	}
}
