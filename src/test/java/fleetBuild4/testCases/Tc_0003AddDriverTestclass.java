package fleetBuild4.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import fleetBuild4.pageObjects.AddDriverObjects;
import fleetBuild4.pageObjects.AddNewPageObjects;

public class Tc_0003AddDriverTestclass extends BaseClass {

	@Test
	public void addDriver() {

		AddNewPageObjects addnew = new AddNewPageObjects(driver);
		addnew.clkFleet();
		log.info("clicked on fleet module..");
		addnew.clkAddnew();

		AddDriverObjects addDriver = new AddDriverObjects(driver);
		addDriver.clkAddDriver();
		log.info("clicked on add driver button..");
		addDriver.clkBranch();
		log.info("clicked on branch dropdown and selected..");

		addDriver.enterName("John Doe");
		log.info("entered driver name..");
		addDriver.enterDateOfBirth("01-01-2000");
		log.info("entered driver date of birth..");
		addDriver.clkBloodGroup();
		log.info("clicked on blood group dropdown..");
		addDriver.enterJoiningDate("02-07-2026");
		log.info("entered joining date..");
		addDriver.enterAadharNumber("123456789012");
		log.info("entered aadhar number..");
		addDriver.enterPanNumber("ABCDE1234F");
		log.info("entered pan number..");
		addDriver.enterLicenseNumber("DL123456789012");
		log.info("entered license number..");
		addDriver.enterLicenseExpiry("10-01-2027");
		log.info("entered license expiry date..");
		addDriver.enterExperience("5");
		log.info("entered experience..");
		addDriver.enterBadgeNumber("12345");
		log.info("entered badge number..");
		addDriver.enterPhoneNumber("9876543210");
		log.info("entered phone number..");
		pageDown();
		addDriver.enterEmail("yasa@gmail.com");
		log.info("entered email..");
		// addDriver.clkMngrDropdown();
		log.info("clicked on manager dropdown..");
		addDriver.enterEmergencyPhone("9999999999");
		log.info("entered emergency phone number..");
		addDriver.enterPincode("500045");
		log.info("entered pincode..");

//		String actual=addDriver.getState();
//		Assert.assertEquals(actual, "TELANGANA", "State is not matching");
//		log.info("verified state is matching..");
//		
//		String actual1=addDriver.getDistrict();
//		Assert.assertEquals(actual1, "HYDERABAD", "District is not matching");
//		log.info("verified district is matching..");
//		
//		addDriver.clkCityDpdown();
//		log.info("clicked on city dropdown and selected..");

		addDriver.enterDoorNo("5-13");
		log.info("entered door number..");
		addDriver.enterStreet("Madhapur");
		log.info("entered street..");
		addDriver.enterLandmark("Near Park");
		log.info("entered landmark..");
		addDriver.enterHomePhoneNumber("876987689876");
		log.info("entered home phone number..");
		addDriver.clkforwardtofleetincharge();
		log.info("clicked on forward to fleet incharge button..");

	}

}
