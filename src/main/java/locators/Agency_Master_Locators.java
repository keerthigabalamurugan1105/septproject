package locators;

import java.util.Map;

import commonMethods.Testcases;
import commonMethods.Utils;

public interface Agency_Master_Locators{

	Map<String, String> ExcelData = Utils.getDataAsMap(Testcases.conection_vale, "Agency_Master", "Reference_Name", Testcases.environmentName);

	public static String Agency_Type_Input_AM = ExcelData.get("Agency_Type_Input_AM");
	public static String AgencyType_option_AM = ExcelData.get("AgencyType_option_AM");
	public static String Controlling_Ports_AM = ExcelData.get("Controlling_Ports_AM");
	public static String Due_Date_AM = ExcelData.get("Due_Date_AM");
	public static String Agency_Code_Input_AM = ExcelData.get("Agency_Code_Input_AM");
	public static String Agency_Code_SearchBtn_AM = ExcelData.get("Agency_Code_SearchBtn_AM");
	public static String NetAgency_Input_AM = ExcelData.get("NetAgency_Input_AM");
	public static String Agency_Code_Filter_Input_AM = ExcelData.get("Agency_Code_Filter_Input_AM");
	public static String Agency_Name_Input_AM = ExcelData.get("Agency_Name_Input_AM");
	public static String CorporateNameInput = ExcelData.get("CorporateNameInput");
	public static String CarrierCode_search = ExcelData.get("CarrierCode_search");
	public static String Address_Input = ExcelData.get("Address_Input");
	public static String City_Input = ExcelData.get("City_Input");
	public static String CountrySearch = ExcelData.get("CountrySearch");
	public static String UNPort_Search = ExcelData.get("UNPort_Search");
	public static String CurrencyCode_Search = ExcelData.get("CurrencyCode_Search");
	public static String Ph_countryCode = ExcelData.get("Ph_countryCode");
	public static String PhoneNumber_input = ExcelData.get("PhoneNumber_input");
	public static String FaxCode_input = ExcelData.get("FaxCode_input");
	public static String Fax_input = ExcelData.get("Fax_input");
	public static String Email_input = ExcelData.get("Email_input");
	public static String InActive = ExcelData.get("InActive");
	public static String IN_ActiveCheckbox = ExcelData.get("IN_ActiveCheckbox");
	public static String Booking_Number_Input = ExcelData.get("Booking_Number_Input");
	public static String BookingActiveCheck = ExcelData.get("BookingActiveCheck");
	public static String AgencyCodeInput = ExcelData.get("AgencyCodeInput");
	public static String Search_Agency = ExcelData.get("Search_Agency");
	public static String AgencyTypeInput = ExcelData.get("AgencyTypeInput");
	public static String BranchCodeInput = ExcelData.get("BranchCodeInput");
	public static String BranchAgencyCode_Search = ExcelData.get("BranchAgencyCode_Search");
	public static String TypeDropdown = ExcelData.get("TypeDropdown");
	public static String SelectBranch = ExcelData.get("SelectBranch");
	public static String BranchName_Input = ExcelData.get("BranchName_Input");
	public static String Select_office = ExcelData.get("Select_office");


}
