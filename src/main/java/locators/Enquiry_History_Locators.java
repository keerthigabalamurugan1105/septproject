package locators;

import java.util.Map;
import commonMethods.Testcases;
import commonMethods.Utils;

public interface Enquiry_History_Locators{
	
	Map<String, String> ExcelData = Utils.getDataAsMap(Testcases.conection_vale, "Enquiry_History_Locators", "Reference_Name", Testcases.environmentName);
	
	public static String Suppress_Details = ExcelData.get("Suppress_Details");
	public static String CHSC_Value = ExcelData.get("CHSC_Value");
	public static String P_enquiryHistory_Page = ExcelData.get("P_enquiryHistory_Page");
	public static String P_equipmentNo_RadioBtn = ExcelData.get("P_equipmentNo_RadioBtn");
	public static String P_equipment_TxtField = ExcelData.get("P_equipment_TxtField");
	public static String P_equipment_SearchIcon = ExcelData.get("P_equipment_SearchIcon");
	public static String P_show_Btn = ExcelData.get("P_show_Btn");
	public static String P_equipmentNo_Details = ExcelData.get("P_equipmentNo_Details");
	public static String selectEquipment = ExcelData.get("selectEquipment");
	public static String Equipment_Number = ExcelData.get("Equipment_Number");
	public static String Tool_Bar_EH = ExcelData.get("Tool_Bar_EH");
	public static String Condition_Filter_EH = ExcelData.get("Condition_Filter_EH");
	public static String Movement_Filter_EH = ExcelData.get("Movement_Filter_EH");
	public static String movement_Value = ExcelData.get("movement_Value");
	public static String Row_List = ExcelData.get("Row_List");
	public static String Equip_Type_Select = ExcelData.get("Equip_Type_Select");
	public static String Radio_Btn_Select = ExcelData.get("Radio_Btn_Select");
	public static String Date_select = ExcelData.get("Date_select");
	public static String deleted_Value = ExcelData.get("deleted_Value");
	public static String grid_element = ExcelData.get("grid_element");
	public static String P_BLNo_EquipNo = ExcelData.get("P_BLNo_EquipNo");
	public static String P_show_DltRec_ChkBox = ExcelData.get("P_show_DltRec_ChkBox");
	public static String P_deleted_Moves = ExcelData.get("P_deleted_Moves");
	public static String P_Grid_NoOfRetrived = ExcelData.get("P_Grid_NoOfRetrived");
	public static String P_BLNo_ActType = ExcelData.get("P_BLNo_ActType");
	public static String P_equipNo_MultiDetail = ExcelData.get("P_equipNo_MultiDetail");
	public static String AResetButton = ExcelData.get("AResetButton");
	public static String P_suppressAct_CheckBox = ExcelData.get("P_suppressAct_CheckBox");
	public static String P_Show_Top_CheckBox = ExcelData.get("P_Show_Top_CheckBox");
	public static String P_Show_Top_Field = ExcelData.get("P_Show_Top_Field");
	public static String movementcode = ExcelData.get("movementcode");
	public static String P_bookNo_RadioBtn = ExcelData.get("P_bookNo_RadioBtn");
	public static String P_bookingNo_Text = ExcelData.get("P_bookingNo_Text");
	public static String Scruoll = ExcelData.get("Scruoll");
	public static String P_BLNo_RadioBtn = ExcelData.get("P_BLNo_RadioBtn");
	public static String Grid_Movement_Codes = ExcelData.get("Grid_Movement_Codes");
	public static String P_equip_MultiSelect_CheckBox = ExcelData.get("P_equip_MultiSelect_CheckBox");
	public static String P_multiSel_SearchNo_Popup = ExcelData.get("P_multiSel_SearchNo_Popup");
	public static String P_multiSel_Search_SelBtn = ExcelData.get("P_multiSel_Search_SelBtn");
	public static String Equip_Search_Field = ExcelData.get("Equip_Search_Field");
	public static String Equip_Type_DD = ExcelData.get("Equip_Type_DD");
	public static String EquipmentActivity_ToolPannel = ExcelData.get("EquipmentActivity_ToolPannel");
	public static String EquipmentActivity_ConditionFilter = ExcelData.get("EquipmentActivity_ConditionFilter");
	public static String EquipmentActivity_ActivityCode_Tf = ExcelData.get("EquipmentActivity_ActivityCode_Tf");
//	// TC_Enquiry_History_TS023:
//		public static String Suppress_Details = "EquipmentNo_Details >(//div[text()='CHSC']//..)[1]";
//		public static String CHSC_Value = "EquipmentNo_Details >//div[text()='CHSC']";
////		public static String P_homePage = "Home_page >//*[@id='ui-id-1']";
////		public static String P_search_Bar = "Search_Bar >//*[@id='nfr_topbar_autocomp_input']";  	//unused
////		public static String P_enquiryHistory = "EnquiryHistory >//span[text()='Enquiry History']";  	//unused
////		public static String P_enquiryHistory_Page = "EnquiryHistory_Page >(//label[contains(text(),'Enquiry History')])[1]";	//old
//	public static String P_enquiryHistory_Page = "EnquiryHistory_Page >//li[@moduleid='CEN']//label[contains(text(),'Enquiry History')]";	// text contains space	//new
//
//		public static String P_equipmentNo_RadioBtn = "EquipmentNo_RadioBtn >//div[@id='CEN-CEN_chkSingleContNo']";
//		public static String P_equipment_TxtField = "EquipmentNo_TxtField >//input[@id='CEN-CEN_txtfinalscr']";
//		public static String P_equipment_SearchIcon = "EquipmentNo_SearchIcon >//input[@id='CEN-CEN_txtfinalscr']//following-sibling::button";
//		public static String P_show_Btn = "Show_Btn >//button[@id='CEN-CEN_btnBLShow']";
////		public static String P_searchNo_Popup = "SearchNo_Popup >//label[@id='nfr_sch_twocolumn_header']";  	//unused
////		public static String P_select_Btn = "Select_Btn >//button[@id='nfr-twocol-select-button']";  	//unused
////		public static String P_movement_Code = "Movement_Code >//div[@ref='eLabel']//span[contains(text(),'Movement Code')]";  	//unused
//		public static String P_equipmentNo_Details = "EquipmentNo_Details >(//div[@id='CEN-CEN_dsGrid1_tbl']//div[@row-index]//div[@col-id='activityname'])[1]";
////		public static String P_logout_Btn = "Logout_Btn >//a[@id='nfr_topbar_logout']";  	//unused
////		public static String P_logout_PopUp = "Logout_PopUp >//div[@id='nfr_main_logout_dlg' and contains(@style,'display:                     block')]//span[text()='Logout']";  	//unused
////		public static String P_logout_YesBtn = "Logout_YesBtn >//div[@id='nfr_main_logout_dlg' and contains(@style,'display: block')]//following::input[contains(@value,'Yes')]";  	//unused
////		public static String P_Act_Def_Next_Page = "Act_Def_Next_Page >(//a[contains(@aria-label,'Next Page')])[1]";  	//unused
//		public static String selectEquipment ="selectEquipment>//div[text()='%s']";
//		public static String Equipment_Number ="Equipment_Number>(//div[text()='Equipment No:'])//following::div[1]";
//		public static String Tool_Bar_EH ="Tool_Bar_EH>//div[@id='CEN-CEN_dsGrid1_nfr_toolpanel_li_id']";
//		public static String Condition_Filter_EH ="Condition_Filter_EH>//a[@id='CEN-CEN_dsGrid1_conditionFilter_id']";
//		public static String Movement_Filter_EH ="Movement_Filter_EH>//input[@aria-label='Movement Code Filter Input']";
//		public static String movement_Value = "movement_Value>//div[@ref='leftContainer']//div[@role='row' and @row-index='%s']//div[text()='Equipment No:']//following-sibling::div[1]";
//		public static String Row_List = "Row_List>//div[@ref='leftContainer']//div[@role='row']";
//		public static String Equip_Type_Select ="Equip_Type_Select>//li[text()='%s']";
//		
////		public static String Radio_Btn_Select = "Radio_Btn_Select>//label[text()='%s']//preceding::div[1]";		//old
//		public static String Radio_Btn_Select = "Radio_Btn_Select>//label[text()='Book No.']//preceding::div[contains(@class,'radiobutton')][1]";	 	// There is no unique attribute value	//new
//
//		// TC_Enquiry_History_TS024:
//		public static String Date_select ="date_select>//a[text()='%s']";
//		public static String deleted_Value = "deleted_Value>//div[text()='%s']";
//		public static String grid_element ="grid_element>//td[text()='%s']";
//		public static String P_BLNo_EquipNo = "BLNo_EquipNo >((//div[@id='CEN-CEN_dsGrid1_tbl']//div[@ref='leftContainer'])//following::div[@col-id='activityname'])[1]";
//		public static String P_show_DltRec_ChkBox = "Show_DltRec_ChkBox >//div[@id='CEN-CEN_chkdeleted']//div[2]";
//		public static String P_deleted_Moves = "Deleted_Moves >(//div[@id='CEN-CEN_dsGrid1_tbl']//div[@ref='leftContainer']//div[@role='row'])[7]//div[1]";
//		public static String P_Grid_NoOfRetrived = "Grid_NoOfRetrived >//label[@id='CEN-CEN_lblContCount']";
//		public static String P_BLNo_ActType = "BLNo_ActType >((//div[@id='CEN-CEN_dsGrid1_tbl']//div[@ref='leftContainer'])//following::div[@col-id='stockStatus'])[1]";
//		// TC_Enquiry_History_TS025:
//		public static String P_equipNo_MultiDetail = "EquipNo_MultiDetail >(//div[@id='CEN-CEN_dsGrid1_tbl']//div[@ref='leftContainer']/div/div)[17]";
//		public static String AResetButton = "AResetButton>//button[@id='EDB-EDB_buttonReset']";
//		public static String P_suppressAct_CheckBox = "SuppressAct_CheckBox >//div[@id='CEN-CEN_chksubpres']//div[2]";
//		public static String P_Show_Top_CheckBox = "SuppressAct_CheckBox >//div[@id='CEN-CEN_chkshow20move']//div[2]";
//		public static String P_Show_Top_Field = "SuppressAct_CheckBox >//input[@id='CEN-CEN_txtTopmoves']";
//		// TC_Enquiry_History_TS026:
//		public static String movementcode ="movementcode>(//*[@row-id='%s']//div[@col-id='docRefNo'])";
//		public static String P_bookNo_RadioBtn = "BookNo_RadioBtn >//div[@id='CEN-CEN_chkSingleBookNo']";
//		public static String P_bookingNo_Text = "BookingNo_Text >(//span[contains(text(),'Booking No.')]//following::div[contains(text(),'%s')])[1]"; 	// There is no unique attribute value
//		public static String Scruoll = "Scruoll >(//div[@class='ag-body-horizontal-scroll-viewport'])[1]";
//		// TC_Enquiry_History_TS027:
//		public static String P_BLNo_RadioBtn = "BLNo_RadioBtn >//div[@id='CEN-CEN_chkSingleBLNo']";
//		public static String Grid_Movement_Codes = "Grid_Movement_Codes >//div[@row-index='%s']//div[@col-id='actType']";
//
//		// TC_Enquiry_History_TS028:
//
//		public static String P_equip_MultiSelect_CheckBox = "multiSelect_CheckBox >//label[text()='Multi Select']//preceding::div[1]";
//		public static String P_multiSel_SearchNo_Popup = "MultiSel_SearchNo_Popup >//label[@id='nfr_sch_mu_header']";
//		public static String P_multiSel_Search_SelBtn = "P_multiSel_Search_SelBtn >//button[@id='multicol_okbtn']";
//		public static String Equip_Search_Field = "Equip_Search_Field >//input[@aria-label='Equipment No. Filter Input'";
//		public static String Equip_Type_DD = "Equip_Type_DD >//label[@id='CEN-CEN_lblEquipmentType_label']";
//
//		public static String EquipmentActivity_ToolPannel="EquipmentActivity_ToolPannel>//div[@id='CAV-CAV_dsGridConActy_nfr_toolpanel_li_id']";
//		public static String EquipmentActivity_ConditionFilter="EquipmentActivity_ConditionFilter>//a[@id='CAV-CAV_dsGridConActy_conditionFilter_id']";
//		public static String EquipmentActivity_ActivityCode_Tf="EquipmentActivity_ActivityCode_Tf>//input[@aria-label='Activity Code Filter Input']";
//		public static String kFirstOPtion1="FirstOPtion>(//div[@row-index='0'])[2]";  	//unused
		
}
