package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage {

	public WebDriver driver;
	public OffersPage (WebDriver driver) {
		this.driver = driver;
	}
	

	By SearchText = By.xpath("//input[@id='search-field']");
	By searchProductName = By.xpath("(//table[@class='table table-bordered']//tr)[2]/td[1]");
	
	public void searchText (String name) {
		driver.findElement(SearchText).sendKeys(name);
	}

	
	public String getOfrSearchResultText () {
		return driver.findElement(searchProductName).getText();
	}
}
