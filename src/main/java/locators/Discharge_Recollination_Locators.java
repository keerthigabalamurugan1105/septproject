package locators;

import java.util.Map;

import commonMethods.Testcases;
import commonMethods.Utils;

public interface Discharge_Recollination_Locators {
	
	Map<String, String> ExcelData = Utils.getDataAsMap(Testcases.conection_vale, "Discharge_Recollination", "Reference_Name", Testcases.environmentName);

	public static String BL_Number_Columns_DR = ExcelData.get("BL_Number_Columns_DR");
	public static String DisRecServiceInput = ExcelData.get("DisRecServiceInput");
	public static String Plan_Option = ExcelData.get("Plan_Option");
	public static String Plan_Option_Select = ExcelData.get("Plan_Option_Select");
	
	public static String Total_Records = ExcelData.get("Total_Records");
	public static String DR_Scroll = ExcelData.get("DR_Scroll");
	public static String Cargo_type_Value = ExcelData.get("Cargo_type_Value");
	public static String service_Searchfield_DRC = ExcelData.get("service_Searchfield_DRC");
	public static String download_BL_Button_DRC = ExcelData.get("download_BL_Button_DRC");
	public static String importDocumentation_Button_DRC = ExcelData.get("importDocumentation_Button_DRC");
	public static String service_Details_ScrollBar_DRC = ExcelData.get("service_Details_ScrollBar_DRC");
	public static String DisRecServiceInput_DRL = ExcelData.get("DisRecServiceInput_DRL");
	public static String Service_Searchfield_DRL = ExcelData.get("Service_Searchfield_DRL");
	public static String Download_BL_Button_DRL = ExcelData.get("Download_BL_Button_DRL");
	public static String ImportDocumentation_Button_DRL = ExcelData.get("importDocumentation_Button_DRC");
	//
	public static String Total_Records_DR = ExcelData.get("Total_Records_DR");
	public static String Service_records_count_DR = ExcelData.get("Service_records_count_DR");
	public static String Pagesize_option_DR= ExcelData.get("Pagesize_option_DR");
	public static String Pagesize_option_select_DR = ExcelData.get("Pagesize_option_select_DR");
	public static String VesselTable_List_DR = ExcelData.get("VesselTable_List_DR");
	public static String Click_page2_DR = ExcelData.get("Click_page2_DR");
	public static String BLNumber_Header_DR= ExcelData.get("BLNumber_Header_DR");
	public static String MoreOption_Button_DR= ExcelData.get("MoreOption_Button_DR");
	public static String ExcelButton_DR= ExcelData.get("ExcelButton_DR");
	public static String BL_Column_DR= ExcelData.get("BL_Column_DR");
	
	public static String GridColumnCount_DR= ExcelData.get("GridColumnCount_DR");
	public static String GridHeaders_DR= ExcelData.get("GridHeaders_DR");
	public static String GridScroll_DR= ExcelData.get("GridScroll_DR");
	public static String Pagecount_DR= ExcelData.get("Pagecount_DR");
	public static String Total_records_count_DR= ExcelData.get("Total_records_count_DR");
	public static String Discharge_recon_cocloum_click = ExcelData.get("Discharge_recon_cocloum_click");
	public static String Clickcheckbox_DR = ExcelData.get("Clickcheckbox_DR");
	public static String DoHoldStatus_DR = ExcelData.get("DoHoldStatus_DR");
	public static String popup_Message_Ok_Button = ExcelData.get("popup_Message_Ok_Button");
	public static String Bl_Searchbutton_DR = ExcelData.get("Bl_Searchbutton_DR");
	public static String BL_Filter_DR = ExcelData.get("BL_Filter_DR");

	public static String Bl_Number_input_re_con_row_click = ExcelData.get("Bl_Number_input_re_con_row_click");
	public static String Changedeliverytype_DR = ExcelData.get("Changedeliverytype_DR");
	public static String Deliverytype_fieldinput_DR = ExcelData.get("Deliverytype_fieldinput_DR");
	public static String Select_deliverytype_DR = ExcelData.get("Select_deliverytype_DR");
	public static String Updateclick_DR = ExcelData.get("Updateclick_DR");
	public static String Changedeliverytype_button_DR = ExcelData.get("Changedeliverytype_button_DR");
	public static String verify_deliverytype_DR = ExcelData.get("verify_deliverytype_DR");

	
}
