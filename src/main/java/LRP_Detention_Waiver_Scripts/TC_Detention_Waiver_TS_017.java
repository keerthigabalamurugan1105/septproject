package LRP_Detention_Waiver_Scripts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import commonMethods.Keywords;



public class TC_Detention_Waiver_TS_017 extends Keywords {

	public void Detention_Waiver_TS_017(WebDriver driver, ExtentTest test, ExtentTest test1, String selected_dataset,Map<String, String> Excel_data,String url)
			throws EncryptedDocumentException, InvalidFormatException, IOException {

		String testcase_Name = "TC_Detention_Waiver_TS_017";
		
		

		String Username = Excel_data.get("Username");
		String Password = Excel_data.get("Password");
		String AgencyName = Excel_data.get("AgencyName");
		String Detention_Module = Excel_data.get("Detention_Module");
		String BookingSearch_Condition = Excel_data.get("BookingSearch_Condition");
		String BookingSearch_Option = Excel_data.get("BookingSearch_Option");
		String Booking_number = Excel_data.get("Booking_number");
		String WaiverOption = Excel_data.get("WaiverOption");
		String coloum_Header = Excel_data.get("coloum_Header");
		Extent_Start(testcase_Name, test, test1);
		navigateUrl(driver, url);

		LRP_Login(driver, Username, Password);

		SwitchProfile(driver, AgencyName);

		verifyMainMenu(driver);

		moduleNavigate(driver, Detention_Module);

		Step_Start(1, "Click on New Button", test, test1);

		newButton(driver);

		String Waiveroption = String.format(DW_WaiverOption, WaiverOption);
		waitForElement(driver, DW_WaiverFor);
		click(driver, DW_WaiverFor);

		waitForElement(driver, Waiveroption);
		click(driver, Waiveroption);

		Step_End(1, "Click on New Button", test, test1);

		Step_Start(2, "Click on BL No Search Field", test, test1);

		waitForElement(driver, DW_BookingNo_Search);
		click(driver, DW_BookingNo_Search);

		Step_End(2, "Click on BL No Search Field", test, test1);

		Step_Start(3, "Input your Confirm BL No", test, test1);

		globalValueSearchWindow(driver, BookingSearch_Condition, BookingSearch_Option, Booking_number, "", "", "", "");

		Step_End(3, "Input your Confirm BL No", test, test1);

		Step_Start(4, "Click on show Button", test, test1);

		waitForElement(driver, DW_Show);
		click(driver, DW_Show);
		Step_End(4, "Click on show Button", test, test1);
		
		scrollBottom(driver);
		reArrangeAG_GridColumnsNew(driver, DW_coloum_button, coloum_Header);
		
	
		Step_Start(5,
				"Verify that Gross Local Amount,Net Local Amount,Net Tariff Amount of total and Each container amount Sum AMount has to Match.\r\n"
						+ "",
				test, test1);
		List<WebElement> amount1 = listOfElements(driver, Gress_Local_Amount);

		List<Double> amountValues = new ArrayList<>();

		if (amount1.size() > 1) {
			for (int i = 0; i < amount1.size() - 1; i++) {
				// Get the text of the current element
				String amountText = amount1.get(i).getText();

				try {
					double amount = getNumberValue(amountText);
					amountValues.add(amount); // Add the amount to the list
					System.out.println("Amount: " + amountText);
				} catch (NumberFormatException e) {
					// Handle invalid text (e.g., if it's not a number)
					System.out.println("Invalid amount value: " + amountText);
				}
			}

			String lastAmountValue = amount1.get(amount1.size() - 1).getText();
			double lastAmount_ = getNumberValue(lastAmountValue);
			amount1.get(amount1.size() - 1).click();
			double totalAmount = 0.0;
			for (Double value : amountValues) {
				totalAmount += value; // Sum up the amounts
			}

			// Print the total amount
			System.out.println("Total Amount (Sum): " + totalAmount);

			if (lastAmount_ == totalAmount) {
				System.out.println("Gross Local Amount was Matched || Expected value was : " + totalAmount
						+ " || Actual value was : " + lastAmount_);
				Extent_pass(driver, "Gross Local Amount was Matched || Expected value was : " + totalAmount
						+ " || Actual value was : " + lastAmount_, test, test1);
			} else {
				System.out.println("Gross Local Amount was Not Matched || Expected value was : " + totalAmount
						+ " || Actual value was : " + lastAmount_);
				Extent_fail(driver, "Gross Local Amount was Not Matched || Expected value was : " + totalAmount
						+ " || Actual value was  : " + lastAmount_, test, test1);
			}

		}

		scrollDownByHeight(driver, Scroll_DW_length);

		List<WebElement> amount11 = listOfElements(driver, net_tariffic_Amount);

		List<Double> amountValues1 = new ArrayList<>();

		if (amount11.size() > 1) {
			for (int i = 0; i < amount11.size() - 1; i++) {
				// Get the text of the current element
				String amountText = amount11.get(i).getText();

				try {
					double amount = getNumberValue(amountText);
					amountValues1.add(amount); // Add the amount to the list
					System.out.println("Amount: " + amountText);
				} catch (NumberFormatException e) {
					// Handle invalid text (e.g., if it's not a number)
					System.out.println("Invalid amount value: " + amountText);
				}
			}

			String lastAmountValue = amount11.get(amount11.size() - 1).getText();
			double lastAmount_ = getNumberValue(lastAmountValue);
			amount11.get(amount11.size() - 1).click();

			double totalAmount = 0.0;
			for (Double value : amountValues1) {
				totalAmount += value; // Sum up the amounts
			}

			// Print the total amount
			System.out.println("Total Amount (Sum): " + totalAmount);

			if (lastAmount_ == totalAmount) {
				System.out.println("Net Tariff Amount was Matched || Expected value was : " + totalAmount
						+ " || Actual value was : " + lastAmount_);
				Extent_pass(driver, "Net Tariff Amount was Matched || Expected value was : " + totalAmount
						+ " || Actual value was : " + lastAmount_, test, test1);
			} else {
				System.out.println("Net Tariff Amount was Not Matched || Expected value was : " + totalAmount
						+ " || Actual value was : " + lastAmount_);
				Extent_fail(driver, "Net Tariff Amount was Not Matched || Expected value was : " + totalAmount
						+ " || Actual value was  : " + lastAmount_, test, test1);
			}

		}
		List<WebElement> amount111 = listOfElements(driver, net_local_Amount);

		List<Double> amountValues11 = new ArrayList<>();

		if (amount111.size() > 1) {
			for (int i = 0; i < amount111.size() - 1; i++) {
				// Get the text of the current element
				String amountText = amount111.get(i).getText();

				try {
					double amount = getNumberValue(amountText);
					amountValues11.add(amount); // Add the amount to the list
					System.out.println("Amount: " + amountText);
				} catch (NumberFormatException e) {
					// Handle invalid text (e.g., if it's not a number)
					System.out.println("Invalid amount value: " + amountText);
				}
			}

			String lastAmountValue = amount111.get(amount111.size() - 1).getText();
			double lastAmount_ = getNumberValue(lastAmountValue);

			double totalAmount = 0.0;
			for (Double value : amountValues11) {
				totalAmount += value; // Sum up the amounts
			}

			// Print the total amount
			System.out.println("Total Amount (Sum): " + totalAmount);

			if (lastAmount_ == totalAmount) {
				System.out.println("Net Local Amount was Matched || Expected value was : " + totalAmount
						+ " || Actual value was : " + lastAmount_);
				Extent_pass(driver, "Net Local Amount was Matched || Expected value was : " + totalAmount
						+ " || Actual value was : " + lastAmount_, test, test1);
			} else {
				System.out.println("Net Local Amount was Not Matched || Expected value was : " + totalAmount
						+ " || Actual value was : " + lastAmount_);
				Extent_fail(driver, "Net Local Amount was Not Matched || Expected value was : " + totalAmount
						+ " || Actual value was  : " + lastAmount_, test, test1);
			}

		}
		scrollDownByHeight(driver, Scroll_DW_length);

		Step_End(5,
				"Verify that Gross Local Amount,Net Local Amount,Net Tariff Amount of total and Each container amount Sum AMount has to Match.\r\n"
						+ "",
				test, test1);

		Extent_completed(testcase_Name, test, test1);

	}
}
