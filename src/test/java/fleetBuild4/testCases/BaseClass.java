package fleetBuild4.testCases;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class BaseClass {

	public WebDriver driver;
	public static Logger log;
	public Actions actions;
	

	@BeforeTest
	public void setUp() {
		
		log = LogManager.getLogger(this.getClass());
		
		
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		actions = new Actions(driver);
		driver.get("http://192.168.20.19:8081/scopes");
		log.info("open application URL...");

		driver.findElement(By.id("emailId")).sendKeys("mohanr@test.com");
		driver.findElement(By.id("password")).sendKeys("123123");
		driver.findElement(By.xpath("//*[text()='Login']")).click();
		log.info("entered username and password and clicked on login button..");
		
	}
	
	public void pageDownn() {
	    JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,600);");
	}
	
	public void pageDown() {
        actions.sendKeys(Keys.PAGE_DOWN).perform();
    }

	
	

	@AfterTest
	public void tearDown() {
		//driver.quit();
	}

}
