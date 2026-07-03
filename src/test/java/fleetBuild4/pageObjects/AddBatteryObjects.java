package fleetBuild4.pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class AddBatteryObjects {
	
	public WebDriver driver;
	public WaitUtill waitutill;
	
	public AddBatteryObjects(WebDriver driver) {
		this.driver = driver;
		this.waitutill = new WaitUtill(driver);	
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(xpath = "//*[text()='Add Battery']")
	WebElement clkAddBattery;
	
	@FindBy(xpath = "//input[@name='model']")
	WebElement input_batteryModel;

	@FindBy(xpath = "//input[@name='batteryNo']")
	WebElement input_batteryNo;

	@FindBy(xpath = "//input[@name='batteryCapacity']")
	WebElement input_batteryCapacity;

	@FindBy(xpath = "//input[@name='warrantyInMonths']")
	WebElement input_warrantyPeriod;

	@FindBy(xpath = "//input[@id='purchasedDate']")
	WebElement input_purchasedDate;

	@FindBy(xpath = "//input[@name='poNo']")
	WebElement input_purchaseOrderNo;

	@FindBy(xpath = "//input[@name='purchasedCost']")
	WebElement input_purchasedCost;

	@FindBy(xpath = "//textarea[@name='specifications']")
	WebElement input_remarks;

	@FindBy(xpath = "//button[@name='vendorName']")
	WebElement vendorNameDpdown;
	@FindBy(xpath = "(//*[contains(@class,'__qAX+S ')])[1]")
	WebElement selectvendorNameOption;
//	@FindBy(xpath = "//*[contains(@class,'__F2HMk')]")
//	WebElement vedormobileInput;

	@FindBy(id = "vendorMobile")
	WebElement input_vendorMobile;
	@FindBy(xpath = "//*[contains(text(),'Fleet Manager')]")
	WebElement forwardTo_approvalbrn;
	
	
	
	
	
	public void clkAddBattery() {
		//waitutill.waitForClickable(clkAddBattery).click();
		clkAddBattery.click();
	}
	
	public void enterBatteryModel(String batteryModel) {
	    input_batteryModel.clear();
	    input_batteryModel.sendKeys(batteryModel);
	}
	
	public void enterBatteryNo(String batteryNo) {
	    input_batteryNo.clear();
	    input_batteryNo.sendKeys(batteryNo);
	}
	
	public void enterBatteryCapacity(String capacity) {
	    input_batteryCapacity.clear();
	    input_batteryCapacity.sendKeys(capacity);
	}
	
	public void enterWarrantyPeriod(String warrantyPeriod) {
	    input_warrantyPeriod.clear();
	    input_warrantyPeriod.sendKeys(warrantyPeriod);
	}

	
	public void enterPurchasedDate(String purchasedDate) {
	    input_purchasedDate.clear();
	    input_purchasedDate.sendKeys(purchasedDate);
	}

	
	public void enterPurchaseOrderNo(String poNo) {
	    input_purchaseOrderNo.clear();
	    input_purchaseOrderNo.sendKeys(poNo);
	}

	
	public void enterPurchasedCost(String cost) {
	    input_purchasedCost.clear();
	    input_purchasedCost.sendKeys(cost);
	}

	
	public void enterRemarks(String remarks) {
	    input_remarks.clear();
	    input_remarks.sendKeys(remarks);
	}

	
	public void clk_vendorNameDpdown() throws InterruptedException {
		Thread.sleep(2000); 
		vendorNameDpdown.click();
		Thread.sleep(2000); 
		selectvendorNameOption.click();
	}

	public String getvendorMobile() {
		return input_vendorMobile.getAttribute("value");
	}
	
	public void clk_forwardTo_approvalbrn() {
		forwardTo_approvalbrn.click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
