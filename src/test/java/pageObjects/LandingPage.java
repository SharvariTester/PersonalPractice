package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
	public WebDriver driver;
	public LandingPage (WebDriver driver) {
		this.driver = driver;
	}
	
	By search = By.xpath("//input[@class='search-keyword']");
	By productName = By.xpath("//h4[@class='product-name']");
	By topDealsLink = By.xpath("//a[@class='cart-header-navlink' and text()='Top Deals']");
	
	public void searchItem (String name) {
		driver.findElement(search).sendKeys(name);
	}

	public String getSearchResultText () {
		return driver.findElement(productName).getText();
	}
	
	public void topDealsLinkClick () {
		 driver.findElement(topDealsLink).click();;
	}
}
