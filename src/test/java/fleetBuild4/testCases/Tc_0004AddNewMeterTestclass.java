package fleetBuild4.testCases;

import org.testng.annotations.Test;

import fleetBuild4.pageObjects.AddMeterObjects;
import fleetBuild4.pageObjects.AddNewPageObjects;

public class Tc_0004AddNewMeterTestclass extends BaseClass {

	@Test
	public void addMeter() throws InterruptedException {
		
		log.info("========== Add Meter Test Case Started ==========");

		AddNewPageObjects addnew = new AddNewPageObjects(driver);
		addnew.clkFleet();
		log.info("Clicked on 'Fleet' module.");
		addnew.clkAddnew();
		log.info("Clicked on 'Add New' button.");

		AddMeterObjects addMeter = new AddMeterObjects(driver);
		addMeter.clickAddMeter();
		log.info("Clicked on 'Add Meter' button.");

		addMeter.enterMeterName("Meter123");
		log.info("Entered Meter Name: Meter123");

		addMeter.enterMeterNo("MTR456");
		log.info("Entered Meter Number: MTR456");

		addMeter.enterDate("02-07-2026");
		log.info("Entered Date: 02-07-2026");

		addMeter.enterMeterPurchasedCost("5000");
		log.info("Entered Meter Purchased Cost: 5000");

		addMeter.enterInitialReading("1000");
		log.info("Entered Initial Reading: 1000");

		addMeter.enterPurchaseOrderNo("PO78910");
		log.info("Entered Purchase Order Number: PO78910");

		addMeter.enterRemarks("New meter for vehicle tracking");
		log.info("Entered Remarks: New meter for vehicle tracking");

		pageDown();

//		addMeter.clk_vendorNameDpdown();
//		log.info("Clicked on 'Vendor Name' dropdown.");
//		
//		String actual = addnew.getvendorMobile();
//		Assert.assertEquals(actual, "9876543210", "Vendor mobile number is not matching");
//		
//		addMeter.clk_forwardTo_approvalbrn();
//		log.info("Clicked on 'Forward to Approval' button.");
		
		
		
		
		//addMeter.clk_uploadbtn("C:\\Users\\Administrator\\Pictures\\Screenshots\\distribute.png");
		
		addMeter.clk_forwardTo_approvalbrn();
		log.info("Clicked on 'Forward to Approval' button.");
		
		
		
		log.info("========== Add Meter Test Case Completed Successfully ==========");
		
		

	}
}
