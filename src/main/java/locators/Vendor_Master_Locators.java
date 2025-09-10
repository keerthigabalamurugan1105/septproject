package locators;

import java.util.Map;

import commonMethods.Testcases;
import commonMethods.Utils;

public interface Vendor_Master_Locators {
	Map<String, String> ExcelData = Utils.getDataAsMap(Testcases.conection_vale, "Vendor_Master",
			"Reference_Name", Testcases.environmentName);
	
	public static String new_Button_VM = ExcelData.get("new_Button_VM");
	public static String Paymemnt_Method_VM = ExcelData.get("Paymemnt_Method_VM");
	public static String HQ_RadioButton_VM = ExcelData.get("HQ_RadioButton_VM");
	public static String Disbursement_RadioButton_VM = ExcelData.get("Disbursement_RadioButton_VM");
	public static String Vendor_Master_Eye_icon = ExcelData.get("Vendor_Master_Eye_icon");
	public static String Vendor_Master_Status = ExcelData.get("Vendor_Master_Status");
	public static String Vendor_Master_Open_Approved_Status = ExcelData.get("Vendor_Master_Open_Approved_Status");
	public static String Vendor_Master_Status_Box = ExcelData.get("Vendor_Master_Status_Box");
 
    
}
