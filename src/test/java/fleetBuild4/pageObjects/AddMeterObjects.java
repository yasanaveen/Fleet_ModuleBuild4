package fleetBuild4.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class AddMeterObjects {
	
	public WebDriver driver;
	public WaitUtill waitutill;
	
	public AddMeterObjects(WebDriver driver) {
		this.driver = driver;
		this.waitutill = new WaitUtill(driver);	
		PageFactory.initElements(driver, this);   
	}
	
	@FindBy(xpath = "//*[text()='Add Meter']")
	WebElement clkAddMeter;
	
	@FindBy(xpath = "//input[@name='meter']")
	WebElement input_meterName;

	@FindBy(xpath = "//input[@name='meterNo']")
	WebElement input_meterNo;

	@FindBy(xpath = "//input[@id='date']")
	WebElement input_date;

	@FindBy(xpath = "//input[@name='meterPurchaseCost']")
	WebElement input_meterPurchasedCost;

	@FindBy(xpath = "//input[@name='initialReading']")
	WebElement input_initialReading;

	@FindBy(xpath = "//input[@name='purchaseOrderNo']")
	WebElement input_purchaseOrderNo;

	@FindBy(xpath = "//textarea[@name='remarks']")
	WebElement input_remarks;
	
	@FindBy(xpath = "//*[contains(text(),'Approval')]")
	WebElement clk_forwardTo_approvalbrn;
	
	@FindBy(xpath = "//*[text()='Upload']")
	WebElement clk_uploadbrn;
	
	
	public void clickAddMeter() {
	   // waitutill.waitForVisibility(clkAddMeter).click();
		clkAddMeter.click();
	}
	
	// Meter Name
	public void enterMeterName(String meterName) {
	    input_meterName.clear();
	    input_meterName.sendKeys(meterName);
	}

	// Meter Number
	public void enterMeterNo(String meterNo) {
	    input_meterNo.clear();
	    input_meterNo.sendKeys(meterNo);
	}

	// Date
	public void enterDate(String date) {
	    input_date.clear();
	    input_date.sendKeys(date);
	}

	// Meter Purchased Cost
	public void enterMeterPurchasedCost(String cost) {
	    input_meterPurchasedCost.clear();
	    input_meterPurchasedCost.sendKeys(cost);
	}

	// Initial Reading
	public void enterInitialReading(String reading) {
	    input_initialReading.clear();
	    input_initialReading.sendKeys(reading);
	}

	// Purchase Order Number
	public void enterPurchaseOrderNo(String purchaseOrderNo) {
	    input_purchaseOrderNo.clear();
	    input_purchaseOrderNo.sendKeys(purchaseOrderNo);
	}

	// Remarks
	public void enterRemarks(String remarks) {
	    input_remarks.clear();
	    input_remarks.sendKeys(remarks);
	}
	
	public void clk_forwardTo_approvalbrn() {
		clk_forwardTo_approvalbrn.click();
	}
	
	public void clk_uploadbtn(String filePath) throws InterruptedException {
		clk_uploadbrn.click();
		Thread.sleep(2000);
		clk_uploadbrn.sendKeys(filePath);
		
	}
	
	
	
	
	
	
	
	
	

}
