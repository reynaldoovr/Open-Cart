package steps;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.JavascriptExecutor;

public class MakeAnOrderAndValidateTheCheckoutProcessSteps {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@Given("I am authenticated into the homepage")
	public void iAmAuthenticatedIntoTheHomepage() {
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
	
	@When("I search for {string} and add {int} units to the cart")
	public void iSearchForAndAddUnitsToTheCart(String product, int quantity) throws InterruptedException {
		WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(By.name("search")));
		searchBox.clear();
		searchBox.sendKeys(product);
		
		WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.btn.btn-default.btn-lg")));
		searchButton.click();
		
		WebElement productLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.partialLinkText(product)));
		productLink.click();
		
		WebElement quantityInput = driver.findElement(By.id("input-quantity"));
		quantityInput.clear();
		quantityInput.sendKeys(String.valueOf(quantity));
		
		WebElement addToCartButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("button-cart")));
		Thread.sleep(1000);
		addToCartButton.click();
		
		WebElement successAlert = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert.alert-success")));
		String messageText = successAlert.getText();
		Assert.assertTrue(messageText.contains("Success: You have added"), "No se encontro el mensaje en la alerta");
		Assert.assertTrue(messageText.contains(product), "El mensaje de éxito no contien el producto esperado: " + product);
		
		WebElement shoppingCartLink = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[contains(@class, 'alert-success')]//a[contains(translate(text(), 'ABCDEFGHIJKLMNOPQRSTUWXYZ' , 'abcdefghijklmnopqrstuwxyz'), 'shopping cart')]")));
		shoppingCartLink.click();
	}
	
	@And("I proceed to checkout")
	public void iProceedToCheckout() throws InterruptedException {
		//wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Checkout"))).click();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#collapse-checkout-option")));
		
		// By checkoutLink = By.linkText("Checkout");
		// By billingDetailsPanel = By.cssSelector("a[href='#collapase-payment-address']");
		
		//By collapseCheckoutOption = By.cssSelector("#collapse-checkout-option");
		
		/*
		WebElement checkoutElement = wait.until(ExpectedConditions.elementToBeClickable(checkoutLink));
		checkoutElement.click();
		
		WebDriverWait longWait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		WebElement billingDetailsElement = longWait.until(ExpectedConditions.elementToBeClickable(billingDetailsPanel));
		billingDetailsElement.click();
		
		longWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-payment-firstname")));
		*/
		
		WebElement checkoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Checkout")));
		checkoutButton.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-payment-firstname")));
	}
	
	@And("I fill in the payment details: {string}, {string}, {string}, {string}, {string}, {string}, {string}")
	public void iFillInThePaymentDetails(String firstName, String lastName, String address, String city, String postalCode, String country, String region) throws InterruptedException{
		
		WebDriverWait longWait2 = new WebDriverWait(driver, Duration.ofSeconds(30));
		// WebElement billingForm = longWait2.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-payment-firstname")));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions actions = new Actions(driver);
		
		WebElement newAddressRadio = longWait2.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name='payment_address'][value='new']")));

	    // Forzar el estado del botón de radio y desencadenar el evento 'change'
	    js.executeScript("arguments[0].checked = true;", newAddressRadio);
	    js.executeScript("arguments[0].dispatchEvent(new Event('change'));", newAddressRadio);
		
		WebElement paymentNewForm = longWait2.until(ExpectedConditions.visibilityOfElementLocated(By.id("payment-new")));
		
		WebElement firstNameField = driver.findElement(By.id("input-payment-firstname"));
		firstNameField.click();
		firstNameField.clear();
		firstNameField.sendKeys(firstName);
		
		WebElement lastNameField = driver.findElement(By.id("input-payment-lastname"));
		lastNameField.click();
		lastNameField.clear();
		lastNameField.sendKeys(lastName);
		
		WebElement addressField = driver.findElement(By.id("input-payment-address-1"));
		addressField.click();
		addressField.clear();
		addressField.sendKeys(address);
		
		WebElement cityField = driver.findElement(By.id("input-payment-city"));
		cityField.click();
		cityField.clear();
		cityField.sendKeys(city);
		
		WebElement postalCodeField = driver.findElement(By.id("input-payment-postcode"));
		postalCodeField.click();
		postalCodeField.clear();
		postalCodeField.sendKeys(postalCode);
		
		WebElement countryDropdown = driver.findElement(By.id("input-payment-country"));
		longWait2.until(ExpectedConditions.elementToBeClickable(countryDropdown)).click();
		longWait2.until(ExpectedConditions.elementToBeClickable(By.xpath("//option[text()='" + country + "']"))).click();
		
		longWait2.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//select[@id='input-payment-zone']/option[text()='" + region + "']")));
		
		WebElement regionDropdown = driver.findElement(By.id("input-payment-zone"));
		longWait2.until(ExpectedConditions.elementToBeClickable(regionDropdown)).click();
		longWait2.until(ExpectedConditions.elementToBeClickable(By.xpath("//option[text()='" + region + "']"))).click();
		
		Thread.sleep(1500);
		
		WebElement continueButton = driver.findElement(By.id("button-payment-address"));
		wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
		
		Thread.sleep(1500);
		longWait2.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='shipping_method']")));
		
		
		WebElement shippingMethodRadio = longWait2.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input[name='shipping_method'][value='flat.flat']")));
		shippingMethodRadio.click();
		
		Thread.sleep(1500);
		
		WebElement shippingContinueButton = driver.findElement(By.id("button-shipping-method"));
		longWait2.until(ExpectedConditions.elementToBeClickable(shippingContinueButton)).click();
		
		Thread.sleep(1500);
		
		WebElement agreeTermsCheckbox = longWait2.until(ExpectedConditions.elementToBeClickable(By.name("agree")));
		if (!agreeTermsCheckbox.isSelected()) {
			agreeTermsCheckbox.click();
		}
		
		Thread.sleep(1500);
		
		WebElement paymentContinueButton = driver.findElement(By.id("button-payment-method"));
		longWait2.until(ExpectedConditions.elementToBeClickable(paymentContinueButton)).click();
		
		/*
		WebElement confirmOrderButton = longWait2.until(ExpectedConditions.elementToBeClickable(By.id("button-confirm")));
		confirmOrderButton.click();
		*/
		
	}
	
	@And("I confirm the payment method")
	public void iConfirmThePaymentMethod() throws InterruptedException {
		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("button-payment-method"))).click();
		
		Thread.sleep(1500);
		
		WebElement confirmOrderButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("button-confirm")));
		confirmOrderButton.click();
	}
	
	@Then("I should see the success message {string}")
	public void iShouldSeeTheSuccessMessage(String expectedMessage) throws InterruptedException {
		
		Thread.sleep(2000);
		
		try {
			String currentUrl = driver.getCurrentUrl();
			System.out.print("Current URL: " + currentUrl);
			
			WebElement confirmationMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content h1")));
			String actualMessage = confirmationMessage.getText().trim();
			Assert.assertTrue(actualMessage.equalsIgnoreCase(expectedMessage), "The expected message does not match with actual message. Expected: " + expectedMessage + "but got: " + actualMessage);
		} catch (Exception e) {
			Assert.fail("The confirmation message element was not found: " +e.getMessage());
		} finally {
			driver.quit();
		}
	}
	
		
		

}