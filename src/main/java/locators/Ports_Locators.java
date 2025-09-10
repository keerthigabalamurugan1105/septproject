package locators;

import java.util.Map;

import commonMethods.Testcases;
import commonMethods.Utils;

public interface Ports_Locators {
	Map<String, String> ExcelData = Utils.getDataAsMap(Testcases.conection_vale, "Ports",
			"Reference_Name", Testcases.environmentName);

	public static String Statusforport = ExcelData.get("Statusforport");
	public static String Ports_Agency_text_Field = ExcelData.get("Ports_Agency_text_Field");
	public static String EUR_1875_Port_Checkbox = ExcelData.get("EUR_1875_Port_Checkbox");
	public static String Agency_Input_Ports = ExcelData.get("Agency_Input_Ports");

}
