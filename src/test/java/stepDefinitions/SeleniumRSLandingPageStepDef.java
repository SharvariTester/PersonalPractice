package stepDefinitions;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import utils.TestContextSetup;
import io.cucumber.java.en.Then;


public class SeleniumRSLandingPageStepDef {
	TestContextSetup testContextSetup;
	//comment out below
	public WebDriver driver;
	String searchDisplayedText = "";
	
	
	  public SeleniumRSLandingPageStepDef (TestContextSetup testContextSetup) {
	  this.testContextSetup = testContextSetup; 
	  }
	 
	
	@Given("User land on Greenkart landing page")
	public void user_land_on_greenkart_landing_page() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","D:/Sharvari/Study/Drivers/chromedriver-win64/chromedriver.exe");
		System.out.println("before driver initialization");
		
		testContextSetup.driver = new ChromeDriver();
	//	driver = new ChromeDriver();
		Thread.sleep(7000);
		System.out.println("before get url");
		testContextSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	//	driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		System.out.println("after get url");
	}
	@When("User search with {string} and extracts actual name of product")
	public void user_search_with_and_extracts_actual_name_of_product(String searchText) throws InterruptedException {
		LandingPage landingPage = new LandingPage(testContextSetup.driver);
		Thread.sleep(5000);
	//	testContextSetup.driver.findElement(By.xpath("//input[@class='search-keyword']")).sendKeys(searchText);
		landingPage.searchItem(searchText);
		Thread.sleep(2000);
		testContextSetup.searchDisplayedText = landingPage.getSearchResultText();
	//	driver.findElement(By.xpath("//input[@class='search-keyword']")).sendKeys(searchText);
	//	testContextSetup.searchDisplayedText = testContextSetup.driver.findElement(By.xpath("//h4[@class='product-name']")).getText();
		System.out.println("Displayed procuct name post Search is: "+testContextSetup.searchDisplayedText);
	    
	}
	
}
