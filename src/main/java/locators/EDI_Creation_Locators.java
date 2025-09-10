package locators;

import java.util.Map;

import commonMethods.Testcases;
import commonMethods.Utils;

public interface EDI_Creation_Locators {

	
	Map<String, String> ExcelData = Utils.getDataAsMap(Testcases.conection_vale, "EDI_Creation", "Reference_Name", Testcases.environmentName);

	public static String Partner_ID_Search_Btn_EDI_Creation = ExcelData.get("Partner_ID_Search_Btn_EDI_Creation");
	public static String Partner_Name_Input_EDI_Creation = ExcelData.get("Partner_Name_Input_EDI_Creation");
	public static String EDI_ID_Search_Btn_EDI_Creation = ExcelData.get("EDI_ID_Search_Btn_EDI_Creation");
	public static String EDI_ID_Input_EDI_Creation = ExcelData.get("EDI_ID_Input_EDI_Creation");
	public static String Direction_Input_EDI_Creation = ExcelData.get("Direction_Input_EDI_Creation");
	public static String Direction_SelectOptions_EDI_Creation = ExcelData.get("Direction_SelectOptions_EDI_Creation");
	public static String EDI_Format_Input_EDI_Creation = ExcelData.get("EDI_Format_Input_EDI_Creation");
	public static String EDI_Format_SelectOptions_EDI_Creation = ExcelData.get("EDI_Format_SelectOptions_EDI_Creation");
	public static String GroupCode_Input_EDI_Creation = ExcelData.get("GroupCode_Input_EDI_Creation");
	public static String GroupCode_SelectOptions_EDI_Creation = ExcelData.get("GroupCode_SelectOptions_EDI_Creation");
	public static String Version_Input_EDI_Creation = ExcelData.get("Version_Input_EDI_Creation");
	public static String Version_SelectOption_EDI_Creation = ExcelData.get("Version_SelectOption_EDI_Creation");
	public static String Category_Search_Btn_EDI_Creation = ExcelData.get("Category_Search_Btn_EDI_Creation");
	public static String Office_Type_Input_EDI_Creation = ExcelData.get("Office_Type_Input_EDI_Creation");
	public static String OffficeType_SelectOption_EDI_Creation = ExcelData.get("OffficeType_SelectOption_EDI_Creation");
	public static String Agency_Code_Search_Btn_EDI_Creation = ExcelData.get("Agency_Code_Search_Btn_EDI_Creation");
	public static String Status_Input_EDI_Creation = ExcelData.get("Status_Input_EDI_Creation");
	public static String Status_SelectOption_EDI_Creation = ExcelData.get("Status_SelectOption_EDI_Creation");
	public static String Prefix_Input_EDI_Creation = ExcelData.get("Prefix_Input_EDI_Creation");
	public static String Prefix_SelectOption_EDI_Creation = ExcelData.get("Prefix_SelectOption_EDI_Creation");
	public static String Next_Button_EDI_Creation = ExcelData.get("Next_Button_EDI_Creation");
	public static String Confirmation_Section_EDI_Creation = ExcelData.get("Confirmation_Section_EDI_Creation");
	public static String Confirm_Button_EDI_Creation = ExcelData.get("Confirm_Button_EDI_Creation");
	public static String SettingBtn_EDI_Creation = ExcelData.get("SettingBtn_EDI_Creation");
	public static String ModeSelect_Input_EDI_Creation = ExcelData.get("ModeSelect_Input_EDI_Creation");
	public static String ModeSelectOption_EDI_Creation = ExcelData.get("ModeSelectOption_EDI_Creation");
	public static String Minute_Input_EDI_Creation = ExcelData.get("Minute_Input_EDI_Creation");
	public static String Apply_Button_EDI_Creation = ExcelData.get("Apply_Button_EDI_Creation");
	public static String Table_EDI_List = ExcelData.get("Table_EDI_List");
	public static String Mode_Column_EDI_List = ExcelData.get("Mode_Column_EDI_List");
	public static String EDI_ID_Filter_Input = ExcelData.get("EDI_ID_Filter_Input");
	public static String PartnerCode_Confirm_EDI_Creation = ExcelData.get("PartnerCode_Confirm_EDI_Creation");
	public static String PartnerName_Confirm_EDI_Creation = ExcelData.get("PartnerName_Confirm_EDI_Creation");
	public static String EDIName_Confirm_EDI_Creation = ExcelData.get("EDIName_Confirm_EDI_Creation");
	public static String EDI_Format_Confirm_EDI_Creation = ExcelData.get("EDI_Format_Confirm_EDI_Creation");
	public static String EDI_ID_Value_EDI_Creation = ExcelData.get("EDI_ID_Value_EDI_Creation");
	public static String Status_Confirm_EDI_Creation = ExcelData.get("Status_Confirm_EDI_Creation");
	public static String Agency_Confirm_EDI_Creation = ExcelData.get("Agency_Confirm_EDI_Creation");
	public static String GenerationMode_Confirm_EDI_Creation = ExcelData.get("GenerationMode_Confirm_EDI_Creation");
	public static String Skip_To_LastCheckbox_EDI_Creation = ExcelData.get("Skip_To_LastCheckbox_EDI_Creation");

	
	//old
//	public static String PartnerCode_Confirm_EDI_Creation="Partner Code>//td[contains(text(),'Partner Code :')]//ancestor::tr[1]//td[2]"; // old
//	public static String PartnerName_Confirm_EDI_Creation="Partner Name >//td[contains(text(),'Partner Name :')]//ancestor::tr[1]//td[2]";  // old
//	public static String EDIName_Confirm_EDI_Creation="EDI Name >//td[contains(text(),'EDI Name :')]//ancestor::tr[1]//td[2]"; // old	
//	public static String EDI_Format_Confirm_EDI_Creation="EDI Format >//td[contains(text(),'EDI Format :')]//ancestor::tr[1]//td[2]";  //old
//	public static String GenerationMode_Confirm_EDI_Creation="Generation Mode >//td[contains(text(),'Generation Mode :')]//ancestor::tr[1]//td[2]"; // old
//	public static String Agency_Confirm_EDI_Creation="Applicable Agency >//td[contains(text(),'Applicable Agency :')]//ancestor::tr[1]//td[2]";  //old
//	public static String Status_Confirm_EDI_Creation="Status >//td[contains(text(),'Status :')]//ancestor::tr[1]//td[2]";  //old
//	public static String EDI_ID_Value_EDI_Creation="EDI Value>//td[contains(text(),'EDI ID :')]//ancestor::tr[1]//td[2]";  //old	
	
	
	
	
}
