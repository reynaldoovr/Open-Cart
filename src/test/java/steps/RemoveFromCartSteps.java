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


public class RemoveFromCartSteps {
	
	WebDriver driver;
	@Given("I have navigated to the homepage as a registered user")
	public void iHaveNavigatedToTheHomepageAsARegisteredUser() {
		System.setProperty("webdriver.gecko.driver", "Drivers/geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
		driver.get("http://opencart.abstracta.us/");
		
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Login")).click();
		
		driver.findElement(By.id("input-email")).sendKeys("reynaldo.uab@uab.cat");
		driver.findElement(By.id("input-password")).sendKeys("contrasenya");
		driver.findElement(By.cssSelector("input[value='Login']")).click();
		
		String heading = driver.findElement(By.cssSelector("#content h2")).getText();
		Assert.assertTrue(heading.contains("My Account"), "No se encontro My Account despues de iniciar sesion.");
		
	}
	
	@And("the product {string} is already in my shopping cart")
	public void theProductIsAlreadyInMyShoppingCart(String productName) {
		
		driver.findElement(By.xpath("//a[contains(@href, 'route=checkout/cart')]")).click();
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content h1")));
		
		boolean isProductPresent;
		try {
			driver.findElement(By.linkText(productName));
			isProductPresent = true;
		} catch(Exception e) {
			isProductPresent = false;
		}
		
		Assert.assertTrue(isProductPresent, "El producto '" + productName + "'no está en el carrito.");
		
		}
	
	@When("I navigate to my shopping cart page")
	public void iNavigateToMyShoppingCartPage() {
		String currentURL = driver.getCurrentUrl();
		Assert.assertTrue(currentURL.contains("route=checkout/cart"), "No estamos en la pagina del carrito");
		
	}
	
	@And("I remove the product {string} from my cart")
	public void iDeleteTheProductFromMyCart(String productName) {
		
		WebElement productRow = driver.findElement(By.xpath("//table[@class='table table-bordered']/tbody/tr[td//a[text()='" + productName + "']]"));
		WebElement removeButton = productRow.findElement(By.cssSelector("button.btn.btn-danger"));
		removeButton.click();
				
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.stalenessOf(productRow));
	}
	
	@Then("The product {string} should no longer be in my cart")
	public void theProductShouldNoLongerBeInMyCart(String productName) {
		boolean isProductPresent;
		try {
			driver.findElement(By.linkText(productName));
			isProductPresent = true;
		} catch(Exception e) {
			isProductPresent = false;
		}
		
		Assert.assertFalse(isProductPresent, "El producto '" + productName + "'sigue estando en el carrito.");
	}
	
	@And("I should see a message indicating is empty my cart")
	public void iShouldSeeAMessageIndicatingIsEmptyMyCart() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement emptyCartMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content p")));
		String message = emptyCartMessage.getText();
		Assert.assertTrue(message.contains("Your shopping cart is empty"),"El carrito no esta vacio");
		
		driver.quit();
	}
	
	
}
