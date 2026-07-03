package fleetBuild4.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utills.WaitUtill;

public class AddIncidentsObjects {
	
	public WebDriver driver;
	public WaitUtill waitutill;
	
	public AddIncidentsObjects(WebDriver driver) {
		this.driver = driver;
		this.waitutill = new WaitUtill(driver);	
		PageFactory.initElements(driver, this);   
	}
	
	@FindBy(xpath = "//*[text()='Add Incident']")
	WebElement clkAddIncident;
	
	@FindBy(xpath = "//button[@name='branch']")
	WebElement dropdown_branch;
	@FindBy(xpath = "//*[contains(text(),'MADINAGUDA')]")
	WebElement select_branch;

	@FindBy(xpath = "//button[@name='vehicle']")
	WebElement dropdown_vehicle;
	@FindBy(xpath = "(//*[contains(@class,'__qAX+S ')])[1]")
	WebElement select_vehicle;

	@FindBy(xpath = "//button[@name='driver']")
	WebElement dropdown_driver;

	@FindBy(xpath = "//button[@name='routeStatus']")
	WebElement dropdown_routeAssignment;

	@FindBy(xpath = "//button[@name='incidentType']")
	WebElement dropdown_incidentType;
	@FindBy(xpath = "//*[contains(text(),'PARTY ACCIDENT')]")
	WebElement select_incidentType;

	@FindBy(xpath = "//button[@name='incidentSeverity']")
	WebElement dropdown_incidentSeverity;
	@FindBy(xpath = "//*[text()='High']")
	WebElement select_incidentSeverity;
	
	@FindBy(xpath = "(//*[contains(@class,'__vZb4Z')])[2]")
	WebElement input_inciedentlocation;
	
	
	
	
	public void clickAddIncident() {
		clkAddIncident.click();
	}
	
	public void clkBranch(String branchName) throws InterruptedException {
		Thread.sleep(2000); 
	    dropdown_branch.click();
	    select_branch.click();
	}
	public void clkVehicle(String vehicleName) {
	    dropdown_vehicle.click();
	    select_vehicle.click();
	}
	
	public void incident_type() {
		dropdown_incidentType.click();
		select_incidentType.click();
	}
	
//	public void clkRouteAssignment(String routeAssignment) {
//		dropdown_routeAssignment.click();
//	}
	
	public void incidentseverity() {
		dropdown_incidentSeverity.click();
		select_incidentSeverity.click();	
	}
	public void enterIncidentLocation(String incidentLocation) {
		input_inciedentlocation.sendKeys(incidentLocation);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
