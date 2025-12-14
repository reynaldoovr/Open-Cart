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

public class SearchProductsSteps {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@Given("I access to the homepage as a registered user")
	public void iAccessToTheHomepageAsARegisteredUser() {
		System.setProperty("webdriver.gecko.driver", "Drivers/geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("http://opencart.abstracta.us/");
		
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Login")).click();
		
		driver.findElement(By.id("input-email")).sendKeys("reynaldo.uab@uab.cat");
		driver.findElement(By.id("input-password")).sendKeys("contrasenya");
		driver.findElement(By.cssSelector("input[value='Login']")).click();
		
		String heading = driver.findElement(By.cssSelector("#content h2")).getText();
		Assert.assertTrue(heading.contains("My Account"), "No se encontro My Account despues de iniciar sesion.");
	}
	
	// wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	@When("I search for the product {string}")
	public void iSearchForTheProduct(String productName) {
		WebElement searchBox = driver.findElement(By.name("search"));
		searchBox.clear();
		searchBox.sendKeys(productName);
		
		WebElement searchButton = driver.findElement(By.cssSelector("button.btn.btn-default.btn-lg"));
		searchButton.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content")));
	}
	
	@Then("I should see search results related to {string}")
	public void iShouldSeeSearchResultsRelatedTo(String productName) {
		WebElement results = driver.findElement(By.cssSelector(".product-thumb"));
		Assert.assertTrue(results.isDisplayed(), "No se mostraron los resultado de la busqueda");
		
		WebElement productTitle = results.findElement(By.cssSelector("h4 a"));
		Assert.assertTrue(productTitle.getText().toLowerCase().contains(productName.toLowerCase()), "El resultado de la buqueda no coincide con lo introducido");
	}
	
	@And("I should be able to navigate to the product details page for {string}")
	public void iShouldBeAbleToNavigateToTheProductDatilsPageFor(String productName) {
		WebElement productLink = driver.findElement(By.linkText(productName));
		productLink.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content")));
		
		String productHeading = driver.findElement(By.cssSelector("#content h1")).getText();
		Assert.assertTrue(productHeading.equals(productName), "No estamos en la pagina del producto");
		
	}

}
