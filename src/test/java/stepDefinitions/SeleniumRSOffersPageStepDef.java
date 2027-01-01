package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import utils.TestContextSetup;
import io.cucumber.java.en.Then;

public class SeleniumRSOffersPageStepDef {

	TestContextSetup testContextSetup;
	public WebDriver driver;

	public SeleniumRSOffersPageStepDef(TestContextSetup testContextSetup) {
		this.testContextSetup = testContextSetup;
	}

	/*
	 * @Then("User searched for same {string} in offers page to check if product exists"
	 * ) public void
	 * user_searched_for_same_in_offers_page_to_check_if_product_exists(String
	 * searchText) throws InterruptedException {
	 * testContextSetup.driver.findElement(By.
	 * xpath("//a[@class='cart-header-navlink' and text()='Top Deals']")).click();
	 * 
	 * String originalWindow = driver.getWindowHandle(); Thread.sleep(5000);
	 * Set<String> allWindows = driver.getWindowHandles(); for (String handle :
	 * allWindows) { if (!handle.equals(originalWindow)) {
	 * driver.switchTo().window(handle); break; } }
	 * 
	 * 
	 * Set<String> allWindows = testContextSetup.driver.getWindowHandles();
	 * Thread.sleep(5000); Iterator<String> i1 = allWindows.iterator(); String
	 * parentWindow = i1.next(); String childWindow = i1.next();
	 * 
	 * testContextSetup.driver.switchTo().window(childWindow);
	 * 
	 * 
	 * testContextSetup.driver.findElement(By.xpath("//input[@id='search-field']")).
	 * sendKeys(searchText); testContextSetup.topMenuProduct =
	 * testContextSetup.driver.findElement(By.
	 * xpath("(//table[@class='table table-bordered']//tr)[2]/td[1]")).getText();
	 * System.out.println("Displayed procuct name on top menu search is: "
	 * +testContextSetup.searchDisplayedText); }
	 */
	

	@When("User clicks on Offers page link")
	public void user_clicks_on_offers_page_link() {
	//	testContextSetup.driver.findElement(By.xpath("//a[@class='cart-header-navlink' and text()='Top Deals']")).click();
		LandingPage landingPage = new LandingPage(testContextSetup.driver);
		landingPage.topDealsLinkClick();
	}

	@When("User navigates to {string} window")
	public void user_navigates_to_window(String parentOrChild) throws InterruptedException {
		Set<String> allWindows = testContextSetup.driver.getWindowHandles();
		Thread.sleep(5000);
		Iterator<String> i1 = allWindows.iterator();
		String parentWindow = i1.next();
		String childWindow = i1.next();

		System.out.println("Window to select: " + parentOrChild);
		if (parentOrChild.equalsIgnoreCase("child")) {
			testContextSetup.driver.switchTo().window(childWindow);
		} else {
			testContextSetup.driver.switchTo().window(parentWindow);
		}
	}

	@When("User searches for the same {string}")
	public void user_searches_for_the_same(String searchText) {
		OffersPage offersPage = new OffersPage(testContextSetup.driver);
		
		offersPage.searchText(searchText);
	//	testContextSetup.driver.findElement(By.xpath("//input[@id='search-field']")).sendKeys(searchText);
		testContextSetup.topMenuProduct = offersPage.getOfrSearchResultText();
	/*
	 * testContextSetup.topMenuProduct = testContextSetup.driver
	 * .findElement(By.xpath("(//table[@class='table table-bordered']//tr)[2]/td[1]"
	 * )).getText();
	 */
		System.out.println("Displayed procuct name on top menu search is: " + testContextSetup.searchDisplayedText);

	}

	@Then("User compares displayed names on both pages")
	public void user_compares_displayed_names_on_both_pages() {
		Assert.assertEquals(testContextSetup.searchDisplayedText, testContextSetup.searchDisplayedText);
	}
}
