package locators;

public interface Capacity_Allocation {
	public static String CA_Service="CA_Service>//button[@id='AAL-AAL_btnServiceV']";
	public static String CA_From_Date ="CA_From_Date>//input[@id='AAL-AAL_btnfromdate_input']";
	public static String CA_To_Date ="CA_To_Date>//input[@id='AAL-AAL_btntodate_input']";
	public static String CA_Show_Button ="CA_Show_Button>//button[@id='AAL-AAL__btnshowcycles']";
	public static String CA_Vessel_Name ="CA_Vessel_Name>//div[@col-id='vesselName' and @role='gridcell']";
	public static String CA_Ports_Capacity ="CA_Ports_Capacity>//li[@id='aal_tabPortsCapacity']";
	public static String CA_Filter_Button ="CA_Filter_Button>(//a[@id='AAL-AAL_dsVesselGrid_conditionFilter_id'])[2]";
	public static String CA_Port_Input_Filed ="CA_Port_Input_Filed>//input[@aria-label='Port Filter Input']";
	public static String CA_Allocated_Last_option ="CA_Allocated_Last_option>(//div[@id='aal_maintable']//tbody//td/a[text()='Allocated'])[last()]//following::a[text()='View'][1]";
	public static String CA_Agency_Allocation="CA_Agency_Allocation>//li[@id='aal_tabAgencyLocation']";
	public static String CA_Agency_Load_Input_Field ="CA_Agency_Load_Input_Field>//input[@aria-label='Load Port Filter Input']";
	public static String CA_INNSA="INNSA>//div[text()='INNSA' and @col-id='Load Port']";
	public static String CA_TeusValue = "CA_TeusValue>//div[text()='INNSA' and @col-id='Load Port']//following::div[@col-id='Total']";
	public static String CA_Svm_Allcation_W_Value ="CA_Svm_Allcation_W_Value>((//div[text()='SVM' and @col-id='oprCode'])[2]//following::div[@col-id='slotsW'])[2]";
    public static String CA_SVM_WT_Value="CA_SVM_WT_Value>(//div[text()='SVM' and @col-id='oprCode'])[2]//following::div[@col-id='wtAllnW'][1]";
	public static String CA_SSL_Alllocation_W_Value ="CA_SSL_Alllocation_W_Value>((//div[text()='SSL' and @col-id='oprCode'])[2]//following::div[@col-id='slotsW'])[2]";
	public static String CA_SVM_Tons_value="CA_SVM_Tons_value>((//div[text()='SVM' and @col-id='oprCode'])[2]//following::div[@col-id='wtAllnW'])[1]";
	public static String CA_SSL_Tons_Value ="CA_SSL_Tons_Value>((//div[text()='SVM' and @col-id='oprCode'])[2]//following::div[@col-id='wtAllnW'])[2]";
	public static String CA_Allocated_Details ="CA_Allocated_Details>//div[@id='AAL-AAL_dsAllocateGrid_tbl']";
	public static String CA_SVM_Amount="CA_SVM_Amount>//div[@id='AAL-AAL_dsAllocateGrid_tbl']//div[text()='SVM' and @col-id='oprCode']//following::div[@col-id='wtAllnW'][1]";
	public static String CA_SSL_Amount ="CA_SSL_Amount>//div[@id='AAL-AAL_dsAllocateGrid_tbl']//div[text()='SVM' and @col-id='oprCode']//following::div[@col-id='wtAllnW'][2]";
	public static String CA_SVM_Tues ="CA_TSVM_Tues>//div[@id='AAL-AAL_dsAllocateGrid_tbl']//div[text()='SVM' and @col-id='oprCode']//following::div[@col-id='slotsW'][1]";
	public static String CA_SSL_Tues ="CA_TSVM_Tues>//div[@id='AAL-AAL_dsAllocateGrid_tbl']//div[text()='SVM' and @col-id='oprCode']//following::div[@col-id='slotsW'][2]";
	public static String CA_Allocation_Aejea_Amounts ="CA_Allocation_amount>//div[@id='AAL-AAL_dsAgencyGrid']//div[@row-index='1']//div[@col-id='AEJEA']";
	public static String CA_Allocation_Amount="CA_Allocation_amount>//div[@id='AAL-AAL_dsAgencyGrid']//div[@row-index='0']//div[@col-id='AEJEA']";
	
	//unsed
	
//	public static String CA_Agency_Filter_Button ="CA_Agency_Filter_Button>(//a[@id='AAL-AAL_dsAgencyGrid_conditionFilter_id'])[2]";
	
	
}
