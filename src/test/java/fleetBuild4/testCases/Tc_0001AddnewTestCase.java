package fleetBuild4.testCases;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import fleetBuild4.pageObjects.AddNewPageObjects;

public class Tc_0001AddnewTestCase extends BaseClass {

	@Test
	public void addNewfleet() {

		AddNewPageObjects addnew = new AddNewPageObjects(driver);
		addnew.clkFleet();
		log.info("clicked on fleet module..");
		addnew.clkAddnew();
		log.info("clicked on add new button..");
		addnew.clkTyre();
		log.info("clicked on add new tyre...");
		addnew.clk_branchdpdown("VASUDHA BHAVAN MADINAGUDA DAYS");
		log.info("cliekced on branch dpdown");
		addnew.clk_manfacturerDpdown("MRF TYRES");
		log.info("selected manfacturer from dpdown..");
		
		log.info("========== Tyre Model Validation Started ==========");
		String inputTyreModule = "MRF@ZVTS#215$75";
		log.info("Entering Tyre Model: {}", inputTyreModule);
		String actualValue = addnew.enterTyreModuleAndGetValue(inputTyreModule);
		 log.info("Actual Tyre Model Value: {}", actualValue);
		Assert.assertTrue(actualValue.length() <= 50,
		        "Tyre Model accepts more than 50 characters.");
		 log.info("Tyre Model length validation passed.");
		Assert.assertTrue(actualValue.matches("[A-Za-z0-9./\\- ]+"),
		        "Tyre Model contains invalid characters.");
		log.info("Tyre Model character validation passed.");
		log.info("========== Tyre Model Validation Completed Successfully ==========");
		
		addnew.clk_modelYearDpdown("2010");
		log.info("selected model year from dpdown..");
		
		
		log.info("========== Tyre Number Maximum Length Validation Started ==========");
		String inputTyreNo = "123456789012345678901234567abcdefghijklmnopqrstuvwxyz1234567890";
		log.info("Entering Tyre Number: {}", inputTyreNo);
		String actualValuee = addnew.enterTyreNoAndGetValue(inputTyreNo);
		log.info("Actual Tyre Number Value: {}", actualValuee);
		log.info("Actual Length: {}", actualValuee.length());

		// Validate maximum length (12 characters)
		Assert.assertTrue(actualValuee.length() <= 12,
		        "Tyre Number accepts more than 12 characters.");
		log.info("Verified that Tyre Number does not accept more than 12 characters.");
		log.info("========== Tyre Number Maximum Length Validation Completed Successfully ==========");
		
		addnew.clk_tyresizeDpdown();
		log.info("selected tyre size from dpdown..");
		addnew.clk_tyretypeDpdown();
		log.info("selected tyre type option from dpdown..");
		addnew.enter_warrantyperiodmonths("12");
		log.info("entered warranty period months..");
		addnew.enter_warrantyperiodkms("10000");
		addnew.clk_purchasedByDpdown();
		log.info("selected purchased by option from dpdown..");
		addnew.enter_poNo("2343212343");
		log.info("entered po number..");
		addnew.enter_purchasedCost("10000");
		log.info("entered purchased cost..");
		addnew.clk_maintainedByDpdown();
		log.info("selected maintained by option from dpdown..");
		addnew.enter_specifications("hiiiiiiiiiiiiiiiiiiiiiii");
		log.info("entered specifications..");
		//scrollDownByPixels(1000);
		pageDown();
		log.info("scrolled down by 500 pixels..");
		addnew.clk_vendorNameDpdown();
		log.info("selected vendor name from dpdown..");
		String actual=addnew.getvendorMobile();
		Assert.assertEquals(actual, "8666666666", "Vendor mobile number is not matching");
		log.info("verified vendor mobile number is matching..");
		addnew.clk_forwardTo_approvalbrn();
		log.info("clicked on forward to approval button..");
		 
		
		
		
		
		
		
		
		

	}

}
