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

public class UpdateProductQuantityInCartSteps {

	WebDriver driver;
	WebDriverWait wait;
	
	@Given("I am logged into the homepage")
	public void iAmLoggedIntoTheHomepage() {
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
	
	@When("I search {string} and add {int} units to the cart")
	public void iSearchAndAddUnitsToTheCart(String product, int initialQuantity) throws InterruptedException {
		WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("search")));
		searchBox.clear();
		searchBox.sendKeys(product);
		
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.btn.btn-default.btn-lg")));
		searchButton.click();
		
		WebElement productLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText(product)));
		productLink.click();
		
		WebElement quantityInput = driver.findElement(By.id("input-quantity"));
		quantityInput.clear();
		quantityInput.sendKeys(String.valueOf(initialQuantity));
		
		WebElement addToCartButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("button-cart")));
		Thread.sleep(1000);
		addToCartButton.click();
		
		WebElement successAlert = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert.alert-success")));
		String messageText = successAlert.getText();
		Assert.assertTrue(messageText.contains("Success: You have added"), "No se encontro el mensaje en la alerta");
		Assert.assertTrue(messageText.contains(product), "El mensaje de éxito no contien el producto esperado: " + product);
		
		// driver.findElement(By.linkText("Shopping Cart")).click();
		//driver.findElement(By.linkText("shopping cart")).click();
		//driver.findElement(By.xpath("//*[translate(text(), 'ABCDEFGHIJKLMNOPQRSTUWXYZ' , 'abcdefghijklmnopqrstuwxyz') = 'shopping cart']")).click();
		//driver.findElement(By.tagName("a")).stream().filter(link -> link.getText().equalsIgnoreCase("Shopping Cart")).findFirst().ifPresent(WebElement::click);
		
		//WebElement shoppingCartLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class,'alert-success')//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUWXYZ' , 'abcdefghijklmnopqrstuwxyz'), 'shopping cart')]")));
		WebElement shoppingCartLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class, 'alert-success')]//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUWXYZ' , 'abcdefghijklmnopqrstuwxyz'), 'shopping cart')]")));
		shoppingCartLink.click();

	}
	
	@And("I update the quantity of {string} in the cart to {int}")
	public void iUpdateTheQuantityOfInTheCartTo(String product, int newQuantity) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content")));
		WebElement productRow = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[text()='" + product + "']/../../td[@class='text-left']/div/input")));
		productRow.clear();
		productRow.sendKeys(String.valueOf(newQuantity));
		
		WebElement updateButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-original-title='Update']")));
		updateButton.click();
		
		WebElement successAlert = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert.alert-success")));
		Assert.assertTrue(successAlert.getText().contains("Success: You have modified your shopping cart"), "not found the update message");
		
	}
	
	@Then("the total price should be {double}")
	public void theTotalPriceShouldBe(double expectedTotal) {
		WebElement totalElement = driver.findElement(By.xpath("//strong[contains(text(), 'Total:')]/../../td[last()]"));
		double actualTotal = Double.parseDouble(totalElement.getText().replace("$", "").replace(",", ""));
		
		Assert.assertEquals(actualTotal, expectedTotal, "The total price is not the same with the expected price ");
		driver.quit();
	}

}

