package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class Backup {

	/*
	 * public WebDriver driver; String searchDisplayedText = "", topMenuProduct =
	 * "";
	 * 
	 * @Given("User land on Greenkart laning page") public void
	 * user_land_on_greenkart_laning_page() throws InterruptedException {
	 * System.setProperty("webdriver.chrome.driver",
	 * "D:/Sharvari/Study/Drivers/chromedriver-win64/chromedriver.exe"); driver =
	 * new ChromeDriver(); Thread.sleep(7000);
	 * driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	 * 
	 * }
	 * 
	 * @When("User search with {string} and extracts actual name of product") public
	 * void user_search_with_and_extracts_actual_name_of_product(String searchText)
	 * throws InterruptedException { Thread.sleep(5000);
	 * driver.findElement(By.xpath("//input[@class='search-keyword']")).sendKeys(
	 * searchText); searchDisplayedText =
	 * driver.findElement(By.xpath("//h4[@class='product-name']")).getText();
	 * System.out.println("Displayed procuct name post Search is: "
	 * +searchDisplayedText);
	 * 
	 * }
	 * 
	 * @Then("User searched for same {string} in offers page to check if product exists"
	 * ) public void
	 * user_searched_for_same_in_offers_page_to_check_if_product_exists(String
	 * searchText) throws InterruptedException { driver.findElement(By.
	 * xpath("//a[@class='cart-header-navlink' and text()='Top Deals']")).click();
	 * 
	 * String originalWindow = driver.getWindowHandle(); Thread.sleep(5000);
	 * Set<String> allWindows = driver.getWindowHandles(); for (String handle :
	 * allWindows) { if (!handle.equals(originalWindow)) {
	 * driver.switchTo().window(handle); break; } }
	 * 
	 * 
	 * Set<String> allWindows = driver.getWindowHandles(); Thread.sleep(5000);
	 * Iterator<String> i1 = allWindows.iterator(); String parentWindow = i1.next();
	 * String childWindow = i1.next();
	 * 
	 * driver.switchTo().window(childWindow);
	 * 
	 * 
	 * driver.findElement(By.xpath("//input[@id='search-field']")).sendKeys(
	 * searchText); topMenuProduct = driver.findElement(By.
	 * xpath("(//table[@class='table table-bordered']//tr)[2]/td[1]")).getText();
	 * System.out.println("Displayed procuct name on top menu search is: "
	 * +searchDisplayedText); }
	 * 
	 * @Then("User compares displayed names on both pages") public void
	 * user_compares_displayed_names_on_both_pages() {
	 * Assert.assertEquals(searchDisplayedText, searchDisplayedText); }
	 */
}
