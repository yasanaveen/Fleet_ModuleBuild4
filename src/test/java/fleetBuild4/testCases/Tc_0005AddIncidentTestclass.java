package fleetBuild4.testCases;

import org.testng.annotations.Test;

import fleetBuild4.pageObjects.AddIncidentsObjects;
import fleetBuild4.pageObjects.AddNewPageObjects;

public class Tc_0005AddIncidentTestclass extends BaseClass {
	
	
	@Test
	public void addIncident() throws InterruptedException {
		
		log.info("========== Add Incident Test Case Started ==========");
		AddNewPageObjects addnew = new AddNewPageObjects(driver);
		addnew.clkFleet();
		log.info("Clicked on 'Fleet' module.");
		addnew.clkAddnew();
		log.info("Clicked on 'Add New' button.");
		AddIncidentsObjects addIncident = new AddIncidentsObjects(driver);
		addIncident.clickAddIncident();
		log.info("Clicked on 'Add Incident' button.");
		addIncident.clkBranch("VASUDHA BHAVAN MADINAGUDA DAYS");
		log.info("Selected Branch: VASUDHA BHAVAN MADINAGUDA DAYS");
		addIncident.clkVehicle("TS 09 AB 5555");
		log.info("Selected Vehicle: TS 09 AB 5555");
		addIncident.incident_type();
		log.info("Selected Incident Type: PARTY ACCIDENT");
		addIncident.incidentseverity();
		log.info("Selected Incident Severity: High");
		addIncident.enterIncidentLocation("Madinaguda");
		log.info("Entered Incident Location: Madinaguda");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
