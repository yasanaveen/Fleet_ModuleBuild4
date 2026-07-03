package fleetBuild4.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import fleetBuild4.pageObjects.AddBatteryObjects;
import fleetBuild4.pageObjects.AddNewPageObjects;

public class Tc_0002AddBatteryTestClass extends BaseClass {

	@Test
	public void addBattery() throws InterruptedException {

		log.info("========== Add Battery Test Case Started ==========");

		AddNewPageObjects addnew = new AddNewPageObjects(driver);
		addnew.clkFleet();
		log.info("Clicked on 'Fleet' module.");
		addnew.clkAddnew();
		log.info("Clicked on 'Add New' button.");

		AddBatteryObjects addBattery = new AddBatteryObjects(driver);
		addBattery.clkAddBattery();
		log.info("Clicked on 'Add Battery' button.");

		addBattery.enterBatteryModel("batteryModel123");
		log.info("Entered Battery Model: batteryModel123");

		addBattery.enterBatteryNo("batteryNo123");
		log.info("Entered Battery Number: batteryNo123");

		addBattery.enterBatteryCapacity("100Ah");
		log.info("Entered Battery Capacity: 100Ah");

		addBattery.enterWarrantyPeriod("24");
		log.info("Entered Warranty Period: 24 months");
		addBattery.enterPurchasedDate("02-07-2026");
		log.info("Entered Purchased Date: 02-07-2026");
		addBattery.enterPurchaseOrderNo("PO12345");
		log.info("Entered Purchase Order Number: PO12345");
		addBattery.enterPurchasedCost("15000");
		log.info("Entered Purchased Cost: 15000");

		addBattery.enterRemarks("Battery purchased for new vehicle");
		log.info("Entered Remarks: Battery purchased for new vehicle");
		pageDown();

		addBattery.clk_vendorNameDpdown();
		log.info("Clicked on 'Vendor Name' dropdown.");
		pageDown();

		String actual = addnew.getvendorMobile();
		Assert.assertEquals(actual, "9876543210", "Vendor mobile number is not matching");

		addBattery.clk_forwardTo_approvalbrn();
		log.info("Clicked on 'Forward to Approval' button.");

		log.info("========== Add Battery Test Case Completed Successfully ==========");
	}

}
