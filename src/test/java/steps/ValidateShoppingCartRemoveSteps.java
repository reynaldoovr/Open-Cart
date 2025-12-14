package steps;

import java.time.Duration;
import java.util.List;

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
import org.openqa.selenium.JavascriptExecutor;


public class ValidateShoppingCartRemoveSteps {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@Given("I am on the homepage and logged in")
	public void iAmOnTheHomepageAndLoggedIn() {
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
	
	@When("I add the product {string} with a quantity of {int}")
	public void iAddTheProductWithAQuantityOf(String product, int quantity) throws InterruptedException {
		WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("search")));
		searchBox.clear();
		searchBox.sendKeys(product);
		
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.btn.btn-default.btn-lg")));
		searchButton.click();
		
		WebElement productLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText(product)));
		productLink.click();
		
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait2.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-quantity")));
		
		WebElement quantityInput = driver.findElement(By.id("input-quantity"));
		quantityInput.clear();
		quantityInput.sendKeys(String.valueOf(quantity));
		
		WebElement addToCartButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("button-cart")));
		Thread.sleep(1000);
		addToCartButton.click();
		
		//driver.findElement(By.id("button-cart")).click();
				
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert.alert-success.alert-dismissible")));
		
		String messageText = driver.findElement(By.cssSelector(".alert.alert-success")).getText();
		Assert.assertTrue(messageText.contains("Success: You have added"), "No se encontro el mensaje en la alerta");
		Assert.assertTrue(messageText.contains(product), "El mensaje de éxito no contien el producto esperado: " + product);
		
		/*
		WebElement successAlert = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success")));
		String successMessage = successAlert.getText();
		Assert.assertTrue(successMessage.contains(product), "The success message does not contain the expected product: " + product);
		Assert.assertTrue(successMessage.contains("Success: You have added"), "The success message does not contain the expected action");
		
		WebElement productLinkInAlert = successAlert.findElement(By.cssSelector("a[href*='product_id']"));
		Assert.assertTrue(productLinkInAlert.getAttribute("href").contains("product_id"));
		
		WebElement cartLinkInAlert = successAlert.findElement(By.cssSelector("a[href*='checkout/cart']"));
		Assert.assertNotNull(cartLinkInAlert,"The link to cart is not valid");
		*/
		
		//wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".alert-success")));
	}
	
	
	@When("I also add the product {string} with a quantity of {int}")
	public void iAlsoAddTheProductWithAQuantityOf(String product, int quantity) {
		WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("search")));
		searchBox.clear();
		searchBox.sendKeys(product);
		
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.btn.btn-default.btn-lg")));
		searchButton.click();
		
		WebElement productLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText(product)));
		productLink.click();
		
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait2.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-quantity")));
		
		WebElement quantityInput = driver.findElement(By.id("input-quantity"));
		quantityInput.clear();
		quantityInput.sendKeys(String.valueOf(quantity));
		
		WebElement addToCartButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("button-cart")));
		addToCartButton.click();
		
		//driver.findElement(By.id("button-cart")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert.alert-success.alert-dismissible")));
		
		String messageText = driver.findElement(By.cssSelector(".alert.alert-success")).getText();
		Assert.assertTrue(messageText.contains("Success: You have added"), "No se encontro el mensaje en la alerta");
		Assert.assertTrue(messageText.contains(product), "El mensaje de éxito no contien el producto esperado: " + product);
		
		driver.findElement(By.linkText("Shopping Cart")).click();
		
	}
	
	
	@And("I remove the item {string} from the cart")
	public void iRemoveTheItemFromTheCart(String productToRemove) {
		/*
		driver.findElement(By.linkText("Shopping Cart")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content")));
		
		WebElement productRow = driver.findElement(By.xpath("//a[text()='" + productToRemove + "']/../../td[@class='text-right']/a[@data-original-title='Remove'"));
		productRow.click();
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//a[text()='" + productToRemove + "']")));
		*/
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".table-responsive")));
		
		List<WebElement> rows = driver.findElements(By.cssSelector(".table-responsive tbody tr"));
		boolean productFound = false;
		
		for(WebElement row : rows) {
			WebElement productName = row.findElement(By.cssSelector("td.text-left a"));
			if (productName.getText().equals(productToRemove)) {
				WebElement deleteButton = row.findElement(By.cssSelector("button.btn.btn-danger"));
				deleteButton.click();
				productFound = true;
				break;
			}
		}
		
		Assert.assertTrue(productFound, "This product '" + "' is not in the cart");
	}
	
	@Then("the updated total in my cart should display as {double}")
	public void theUpdatedTotalInMyCartShouldDisplaysAs(double expectedPrice) {
		driver.findElement(By.linkText("Shopping Cart")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content")));
		
		WebElement totalElement = driver.findElement(By.xpath("//strong[contains(text(), 'Total:')]/../../td[last()]"));
		double actualTotal = Double.parseDouble(totalElement.getText().replace("$", "").replace(",", ""));
		
		Assert.assertEquals(actualTotal, expectedPrice, "The total price in the cart is not expected value");
		driver.quit();
	}
}
