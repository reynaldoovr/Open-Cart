package steps;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class SearchAndValidateProductsSteps {
	
	WebDriverWait wait;
	WebDriver driver;
	
	@Given("I am in the home page")
	public void iAmInTheHomePage() {
		System.setProperty("webdriver.gecko.driver", "Drivers/geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("http://opencart.abstracta.us/");
	}
	
	@When("I search for {string}")
	public void iSearchFor(String product) {
		WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("search")));
		searchBox.clear();
		searchBox.sendKeys(product);
		
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.btn.btn-default.btn-lg")));
		searchButton.click();
	}
	
	@Then("I should see the product {string} in the results")
	public void iShouldSeeTheProductInTheResults(String product) {
		WebElement productElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText(product)));
		Assert.assertTrue(productElement.isDisplayed(), "Product not found in the search results");
	}
	
	@And("the product price should be {string}")
	public void theProductPriceShouldBe(String expectedPrice) {
		WebElement priceElement = wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".price")));
		String actualPrice = priceElement.getText().split("\n")[0].trim();
		actualPrice = actualPrice.replace("$", "").replace(",", "");
		Assert.assertEquals(actualPrice, expectedPrice, "The price of product is not the same");
		driver.quit();
	}

}
