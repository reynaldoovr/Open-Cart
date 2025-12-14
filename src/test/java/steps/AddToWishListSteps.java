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

public class AddToWishListSteps {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@Given("I have opened the homepage after logging in")
	public void iHaveOpenedTheHomepageAfterLoggingIn () {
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
	
	@When("I look for the product {string}")
	public void iLookForTheProduct(String productName) {
		WebElement searchBox = driver.findElement(By.name("search"));
		searchBox.clear();
		searchBox.sendKeys(productName);
		
		WebElement searchButton = driver.findElement(By.cssSelector("button.btn.btn-default.btn-lg"));
		searchButton.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content")));
	}
	
	@And("I add the product {string} to my wish list")
	public void iAddTheProductToMyWishList(String productName) {
		WebElement results = driver.findElement(By.cssSelector(".product-thumb"));
		Assert.assertTrue(results.isDisplayed(), "No se mostraron los resultado de la busqueda");
		
		WebElement productTitle = results.findElement(By.cssSelector("h4 a"));
		Assert.assertTrue(productTitle.getText().toLowerCase().contains(productName.toLowerCase()), "El resultado de la buqueda no coincide con lo introducido");
		
		WebElement wishlistButton = results.findElement(By.cssSelector("button[onclick^='wishlist.add']"));
		wishlistButton.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success")));
	}
	
	@And("I should see a confirmation message indicating the product was added")
	public void iShouldSeeAConfirmationMessageIndicatingTheProductWasAdded() {
		WebElement successAlert = driver.findElement(By.cssSelector(".alert-success"));
		String alertText = successAlert.getText();
		
		Assert.assertTrue(alertText.contains("Success: You have added"), "No se mostro el mensaje de confirmacion");
	
	}
	
	@Then("The product {string} should be in my wish list")
	public void theProductShouldBeInMyWishList(String productName) {
		driver.findElement(By.linkText("Wish List")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".table-responsive")));
		
		boolean isProductInWishList;
		try {
			driver.findElement(By.linkText(productName));
			isProductInWishList = true;
		} catch(Exception e) {
			isProductInWishList = false;
		}
		
		Assert.assertTrue(isProductInWishList, "El product '" + productName + "' no esta en la lista de deseos");
		driver.quit();
		
	}
	
	

}
