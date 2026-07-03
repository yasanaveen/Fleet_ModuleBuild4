package fleetBuild4.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class AddNewPageObjects {

	private WebDriver driver;
	private WaitUtill waitutill;

	public AddNewPageObjects(WebDriver driver) {
		this.driver = driver;
		this.waitutill = new WaitUtill(driver);
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//*[contains(@class,'__KjTBQ')])[5]")
	private WebElement btnFleet;

	@FindBy(xpath = "//*[contains(@class,'__HyJ3V ')]")
	private WebElement btnAddnew;

	@FindBy(xpath = "//*[text()='Add Tyre']")
	private WebElement clkAddTyre;

	@FindBy(xpath = "(//*[contains(@class,'__s21Xm ')])[1] ")
	private WebElement branchDpdown;
	@FindBy(xpath = "//*[contains(@class,'__Uj8qt ')]")
	private WebElement branchInput;
	@FindBy(xpath = "//*[contains(text(),'VASUDHA ')]")
	WebElement branchselect;

	@FindBy(xpath = "(//*[contains(@class,'__s21Xm ')])[2]")
	private WebElement manfactureName;
	@FindBy(xpath = "//*[contains(@class,'__Uj8qt ')]")
	private WebElement input_manfacturer;
	@FindBy(xpath = "//*[text()='MRF TYRES']")
	WebElement selectmanfacturer;

	@FindBy(xpath = "(//*[contains(@class,'__vZb4Z')])[1]")
	WebElement input_tyreModule;

	@FindBy(xpath = "(//*[contains(@class,'__s21Xm ')])[3]")
	WebElement modelYearDpdown;
	@FindBy(xpath = "//*[contains(@class,'e__Uj8qt ')]")
	WebElement input_modelYear;
	@FindBy(xpath = "//*[@id='option-0']")
	WebElement selectmodelYear;

	@FindBy(xpath = "(//*[contains(@class,'_vZb4Z')])[2]")
	WebElement input_tyreNo;

	@FindBy(xpath = "(//*[contains(@class,'__s21Xm ')])[4]")
	WebElement tyresizeDpdown;
	@FindBy(xpath = "//*[contains(@class,'option__qAX+S ')]")
	WebElement selecttyresizeOption;

	@FindBy(xpath = "(//*[contains(@class,'__s21Xm ')])[5]")
	WebElement tyretypeDpdown;
	@FindBy(xpath = "(//*[contains(@class,'option__qAX+S ')])[1]")
	WebElement selecttyretypeOption;

	@FindBy(xpath = "(//*[contains(@class,'__vZb4Z')])[3]")
	WebElement input_warrantyperiodmonths;

	@FindBy(xpath = "(//*[contains(@class,'vZb4Z')])[4]")
	WebElement input_warrantyperiodkms;

	@FindBy(xpath = "//button[@name='purchasedBy']")
	WebElement purchasedByDpdown;
	@FindBy(xpath = "//*[contains(text(),'Educational Trust')]")
	WebElement selectpurchasedByOption;

	@FindBy(xpath = "//input[@name='poNo']")
	WebElement input_poNo;

	@FindBy(xpath = "//input[@name='purchasedCost']")
	WebElement input_purchasedCost;

	@FindBy(xpath = "//button[@name='maintainedBy']")
	WebElement maintainedByDpdown;
	@FindBy(xpath = "//*[contains(text(),'Educational Trust')]")
	WebElement selectmaintainedByOption;

	@FindBy(xpath = "//textarea[@name='specifications']")
	WebElement input_specifications;

	@FindBy(xpath = "//button[@name='vendorName']")
	WebElement vendorNameDpdown;
	@FindBy(xpath = "(//*[contains(@class,'__qAX+S ')])[1]")
	WebElement selectvendorNameOption;
	@FindBy(xpath = "//*[contains(@class,'__F2HMk')]")
	WebElement vedormobileInput;

	@FindBy(id = "vendorMobile")
	WebElement input_vendorMobile;
	@FindBy(xpath = "//*[contains(text(),'Fleet Manager')]")
	WebElement forwardTo_approvalbrn;

	public void clkFleet() {
		waitutill.waitForClickable(btnFleet).click();
	}

	public void clkAddnew() {
		btnAddnew.click();
	}

	public void clkTyre() {
		waitutill.waitForClickable(clkAddTyre).click();
		// clkAddTyre.click();
	}

	public void clk_branchdpdown(String branch) {
		branchDpdown.click();
		branchInput.sendKeys(branch);
		branchselect.click();
	}

	public void clk_manfacturerDpdown(String manf) {
		manfactureName.click();
		input_manfacturer.sendKeys(manf);
		selectmanfacturer.click();
	}

	public String enterTyreModuleAndGetValue(String tyreModule) {
		input_tyreModule.clear();
		input_tyreModule.sendKeys(tyreModule);
		return input_tyreModule.getAttribute("value");
	}

	public void clk_modelYearDpdown(String year) {
		modelYearDpdown.click();
		input_modelYear.sendKeys(year);
		selectmodelYear.click();
	}

	public String enterTyreNoAndGetValue(String tyreNo) {
		input_tyreNo.clear();
		input_tyreNo.sendKeys(tyreNo);
		return input_tyreNo.getAttribute("value");
	}

	public void clk_tyresizeDpdown() {
		tyresizeDpdown.click();
		selecttyresizeOption.click();
	}

	public void clk_tyretypeDpdown() {
		tyretypeDpdown.click();
		selecttyretypeOption.click();
	}

	public void enter_warrantyperiodmonths(String months) {
		input_warrantyperiodmonths.sendKeys(months);
	}

	public void enter_warrantyperiodkms(String kms) {
		input_warrantyperiodkms.sendKeys(kms);
	}

	public void clk_purchasedByDpdown() {
		purchasedByDpdown.click();
		selectpurchasedByOption.click();
	}

	public void enter_poNo(String poNo) {
		input_poNo.sendKeys(poNo);
	}

	public void enter_purchasedCost(String cost) {
		input_purchasedCost.sendKeys(cost);
	}

	public void clk_maintainedByDpdown() {
		maintainedByDpdown.click();
		selectmaintainedByOption.click();
	}

	public void enter_specifications(String specs) {
		input_specifications.sendKeys(specs);
	}

	public void clk_vendorNameDpdown() {
		vendorNameDpdown.click();
		selectvendorNameOption.click();
	}

	public String getvendorMobile() {

		return input_vendorMobile.getAttribute("value");
	}
	
	public void clk_forwardTo_approvalbrn() {
		forwardTo_approvalbrn.click();
	}
	
	
	
	
	
	
	
	

}
