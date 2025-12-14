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


public class AddToCartSteps {
	
	WebDriver driver;
	@Given("I am on the homepage to login")
	public void iAmOnTheHomepageToLogin() {
	System.setProperty("webdriver.gecko.driver", "Drivers/geckodriver.exe");
	driver = new FirefoxDriver();
	driver.manage().window().maximize();
	
	driver.get("http://opencart.abstracta.us/");
	}
	
	@And("I am logged in with my valid credentials")
	public void iAmLoggedInWithMyValidCredentials() {
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Login")).click();
		
		driver.findElement(By.id("input-email")).sendKeys("reynaldo.uab@uab.cat");
		driver.findElement(By.id("input-password")).sendKeys("contrasenya");
		driver.findElement(By.cssSelector("input[value='Login']")).click();
		
		String heading = driver.findElement(By.cssSelector("#content h2")).getText();
		Assert.assertTrue(heading.contains("My Account"), "No se encontro My Account despues de iniciar sesion.");
	}
	
	@When("I search for a product named {string}")
	public void iSearchForAProductNamed(String productName) {
		driver.findElement(By.name("search")).sendKeys(productName);
		driver.findElement(By.cssSelector("div#search button")).click();
	}
	
	@And("I go to the product detail page {string}")
	public void iGoToTheProductDetailPage(String productName) {
		driver.findElement(By.linkText(productName)).click();
	}
	
	@And("I set the product quantity to {int}")
	public void iSetTheProductQuantityTo(int quantity) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-quantity")));
		
		WebElement quantityInput = driver.findElement(By.id("input-quantity"));
		quantityInput.clear();
		quantityInput.sendKeys(String.valueOf(quantity));
		
		String actualQuantity = quantityInput.getAttribute("value");
		Assert.assertEquals(Integer.parseInt(actualQuantity), quantity, "La cantidad del producto no esta establecido correctamente.");
	}
	
	@And("I click the Add to Cart button on the product page")
	public void iClickTheAddToCartButtonOnTheProductPage() {
		driver.findElement(By.id("button-cart")).click();

	}
	
	@Then("I should see a confirmation that the product was added")
	public void iShouldSeeAConfirmationThatTheProductWasAdded() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert.alert-success.alert-dismissible")));
																		
		
		String messageText = driver.findElement(By.cssSelector(".alert.alert-success")).getText();
		Assert.assertTrue(messageText.contains("Success: You have added"), "No se encontro el mensaje en la alerta");
		Assert.assertTrue(messageText.contains("HP LP3065"), "No se encontro 'HP LP3065' en el mensaje de exito");
		
	}
	
	@And("I should see that product in my cart")
	public void iShouldSeeThatProductInMyCart() {
		driver.findElement(By.linkText("Shopping Cart")).click();
		String heading = driver.findElement(By.cssSelector("#content h1")).getText();
		Assert.assertTrue(heading.contains("Use Gift Certificate  (1.00kg)"), "No se encuentra la pagina de Shopping Cart");
		
		String productTable = driver.findElement(By.cssSelector(".table-responsive")).getText();
		Assert.assertTrue(productTable.contains("HP LP3065"), "No se encontro 'HP LP3065' en la tabla de carrito");
		
		driver.quit();
	}
	
}
