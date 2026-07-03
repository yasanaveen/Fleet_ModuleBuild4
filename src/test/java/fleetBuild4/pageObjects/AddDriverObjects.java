package fleetBuild4.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class AddDriverObjects {

	public WebDriver driver;
	public WaitUtill waitutill;

	public AddDriverObjects(WebDriver driver) {
		this.driver = driver;
		this.waitutill = new WaitUtill(driver);
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(xpath = "//*[text()='Add Driver']")
	WebElement clkAddDriver;
	
	@FindBy(xpath = "//button[@name='branch']")
	WebElement branch;
	@FindBy(xpath = "//*[contains(text(),'MADINAGUDA DAYS')]")
	WebElement selectBranch;

	@FindBy(xpath = "//input[@name='name']")
	WebElement txtName;

	@FindBy(xpath = "//input[@name='dob']")
	WebElement txtDateOfBirth;

	@FindBy(xpath = "//button[@name='bloodGroup']")
	WebElement ddlBloodGroup;
	@FindBy(xpath = "//*[@id='option-0']")
	WebElement selectBloodGroup;

	@FindBy(xpath = "//input[@name='joiningDate']")
	WebElement txtJoiningDate;

	@FindBy(xpath = "//input[@name='aadharNumber']")
	WebElement txtAadharNumber;

	@FindBy(xpath = "//input[@name='panNumber']")
	WebElement txtPanNumber;

	@FindBy(xpath = "//button[@name='licenseType']")
	WebElement ddlLicenseType;

	@FindBy(xpath = "//input[@name='licenseNumber']")
	WebElement txtLicenseNumber;

	@FindBy(xpath = "//input[@name='licenseExpiry']")
	WebElement txtLicenseExpiry;

	@FindBy(xpath = "//input[@name='experience']")
	WebElement txtExperience;

	@FindBy(xpath = "//input[@name='badgeNumber']")
	WebElement txtBadgeNumber;

	@FindBy(xpath = "//input[@name='badgeExpiry']")
	WebElement txtBadgeExpiry;

	@FindBy(xpath = "//input[@name='phoneNumber']")
	WebElement txtPhoneNumber;
	@FindBy(xpath = "//*[@name='email']")
	WebElement txtEmail;
	
	@FindBy(xpath = "//*[contains(@class,'__s21Xm ')]")
	WebElement mngrDropdown;
	
	@FindBy(xpath = "//*[@id='emergencyPhone']")
	WebElement txtEmergencyPhone;
	
	@FindBy(xpath = "(//*[contains(@class,'__vZb4Z')])[8]")
	WebElement txtpincode;
	
	@FindBy(xpath = "//*[@name='state']")
	WebElement txtState;
	@FindBy(xpath = "(//*[contains(@class,'__vZb4Z')])[10]")
	WebElement district;
	
	@FindBy(xpath = "(//*[contains(@class,'__s21Xm ')])[6]")
	WebElement citydpdown;
	@FindBy(xpath = "//*[text()='HYDERABAD']")
	WebElement selectcity;
	
	@FindBy(xpath = "//*[@name='doorNo']")
	WebElement txtDoorNo;
	
	@FindBy(xpath = "(//*[contains(@class,'vZb4Z')])[12]")
	WebElement txtStreet;
	@FindBy(xpath = "(//*[contains(@class,'vZb4Z')])[13]")
	WebElement txtLandmark;
	
	@FindBy(xpath = "//*[@id='homePhoneNumber']")
	WebElement txtHomePhoneNumber;
	
	@FindBy(xpath = "(//*[contains(@class,'Button_button')])[3]")
	WebElement clkforwardtofleetincharge;
	
	
	
	public void clkAddDriver() {
	    clkAddDriver.click();
	}
	
	public void clkBranch() {
	    branch.click();
	    selectBranch.click();
	}

	public void enterName(String name) {
	    txtName.clear();
	    txtName.sendKeys(name);
	}

	public void enterDateOfBirth(String dob) {
	    txtDateOfBirth.clear();
	    txtDateOfBirth.sendKeys(dob);
	}

	public void clkBloodGroup() {
	    ddlBloodGroup.click();
	    selectBloodGroup.click();
	}

	public void enterJoiningDate(String date) {
	    txtJoiningDate.clear();
	    txtJoiningDate.sendKeys(date);
	}

	public void enterAadharNumber(String aadhar) {
	    txtAadharNumber.clear();
	    txtAadharNumber.sendKeys(aadhar);
	}

	public void enterPanNumber(String pan) {
	    txtPanNumber.clear();
	    txtPanNumber.sendKeys(pan);
	}

	public void clkLicenseType() {
	    ddlLicenseType.click();
	}

	public void enterLicenseNumber(String licenseNo) {
	    txtLicenseNumber.clear();
	    txtLicenseNumber.sendKeys(licenseNo);
	}

	public void enterLicenseExpiry(String expiryDate) {
	    txtLicenseExpiry.clear();
	    txtLicenseExpiry.sendKeys(expiryDate);
	}

	public void enterExperience(String exp) {
	    txtExperience.clear();
	    txtExperience.sendKeys(exp);
	}

	public void enterBadgeNumber(String badgeNo) {
	    txtBadgeNumber.clear();
	    txtBadgeNumber.sendKeys(badgeNo);
	}

	public void enterBadgeExpiry(String badgeExpiry) {
	    txtBadgeExpiry.clear();
	    txtBadgeExpiry.sendKeys(badgeExpiry);
	}

	public void enterPhoneNumber(String phone) {
	    txtPhoneNumber.clear();
	    txtPhoneNumber.sendKeys(phone);
	}
	public void enterEmail(String email) {
	    txtEmail.clear();
	    txtEmail.sendKeys(email);
	}
	
//	public void clkMngrDropdown() {
//	    mngrDropdown.click();
//	}
	
	public void enterEmergencyPhone(String emergencyPhone) {
	    txtEmergencyPhone.clear();
	    txtEmergencyPhone.sendKeys(emergencyPhone);
	}
	
	public void enterPincode(String pincode) {
	    txtpincode.clear();
	    txtpincode.sendKeys(pincode);
	}
	
	public String getState() {
	    return txtState.getAttribute("value");
	}
	public String getDistrict() {
	    return district.getAttribute("value");
	}
	public void clkCityDpdown() {
	    citydpdown.click();
	    selectcity.click();
	}
	public void enterDoorNo(String doorNo) {
	    txtDoorNo.clear();
	    txtDoorNo.sendKeys(doorNo);
	}
	public void enterStreet(String street) {
	    txtStreet.clear();
	    txtStreet.sendKeys(street);     
	}
	
	public void enterLandmark(String landmark) {
	    txtLandmark.clear();
	    txtLandmark.sendKeys(landmark);
	}
	public void enterHomePhoneNumber(String homePhone) {
	    txtHomePhoneNumber.clear();
	    txtHomePhoneNumber.sendKeys(homePhone);
	}
	
	public void clkforwardtofleetincharge() {
	    clkforwardtofleetincharge.click();
	}

}
