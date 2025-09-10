package locators;

import java.util.Map;

import commonMethods.Testcases;
import commonMethods.Utils;

public interface Global_Configuration_Locators{
	Map<String, String> ExcelData = Utils.getDataAsMap(Testcases.conection_vale, "Global_Configuration", "Reference_Name", Testcases.environmentName);
public static String Filter_Menu = ExcelData.get("Filter_Menu");
	public static String Condition_Filter_Button = ExcelData.get("Condition_Filter_Button");
	public static String Attribute_Filter = ExcelData.get("Attribute_Filter");
	public static String valueTextfield = ExcelData.get("valueTextfield");
	public static String Global_Configuration = ExcelData.get("Global_Configuration");
	public static String Global_FilterRow = ExcelData.get("Global_FilterRow");
	public static String global_row_Select = ExcelData.get("global_row_Select");

//	public static String Filter_Menu="Filter_Menu>//div[@id='GCN-GCN_Datagrid_nfr_toolpanel_li_id']";
//	public static String Condition_Filter_Button="Condition_Filter_Button>//a[@id='GCN-GCN_Datagrid_conditionFilter_id']";
//	public static String Attribute_Filter="Attribute_Filter>//input[@aria-label='Atrribute Filter Input']";
//	public static String valueTextfield="valueTextfield>//input[@id='GCN-GCN_txtVal']";
//	public static String Global_Configuration="Global_Configuration>//li[@data-item-label='Global Configuration']";
//	public static String Global_FilterRow="Global_FilterRow>//div[@id='GCN-GCN_Datagrid_tbl']//div[@row-index='0']";
//	public static String global_row_Select="global_row_Select>//div[@id='GCN-GCN_Datagrid_tbl']//div[@ref='eContainer']//div[@row-index='0']";
	//unused
//	public static String global_config_value1 = "global_config_value1>//div[text()='%s']";
//	public static String global_config_value2 = "global_config_value2>//div[text()='%s']";
//	public static String global_config_value3 = "global_config_value3>//div[text()='%s']";
//	public static String Global_EditBtn="Global_EditBtn>//label[text()='Global Configuration']//following::button[contains(@id,'btnTblEdit')]";
//	public static String Global_SaveBtn="Global_SaveBtn>//label[text()='Global Configuration']//following::button[contains(@id,'btnsave')]";
//	public static String firstTab_Edit="firstTab_Edit>(//button[contains(@id,'btnTblEdit')])[1]";
//	public static String globalConfiguration_Tab="globalConfiguration_Tab>//a[@role='presentation']/child::label[.='Global Configuration']";
//	public static String globalConfig_Save_Button="globalConfig_Save_Button>//button[contains(@id,'btnsave') and contains(@name,'GCN')]";
//	public static String globalConfig_Edit_Button="globalConfig_Edit_Button>//button[contains(@id,'btnTblEdit') and contains(@name,'GCN')]";
//	public static String global_Configuration_EditButton="global_Configuration_EditButton>//button[contains(@id,'btnTblEdit') and contains(@name,'GCN')]";
//	public static String global_Configuration_SaveButton="global_Configuration_SaveButton>//button[contains(@id,'btnsave') and contains(@name,'GCN')]";
}
