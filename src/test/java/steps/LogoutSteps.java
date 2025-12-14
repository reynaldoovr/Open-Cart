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

public class LogoutSteps {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@Given("I am logged into my account")
	public void iAmLoggedIntoMyAccount() {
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
	
	@When("I navigate to the {string} option")
	public void iNavigateToTheOption(String option) {
		driver.findElement(By.linkText("Account")).click();
		driver.findElement(By.linkText(option)).click();
	}
	
	@Then("I should be logged out")
	public void iShouldBeLoggedOut() {
		String heading = driver.findElement(By.cssSelector("#content h1")).getText();
		Assert.assertTrue(heading.contains("Account"), "Logout confirmation message not displayed");
	}
	
	@And("I should see the {string} confirmation message")
	public void iShouldSeeTheConfirmationMessage(String message) {
		WebElement confirmationMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content p")));
		Assert.assertTrue(confirmationMessage.getText().equals(message), "Expected confirmation message not displayeed, we found: " + confirmationMessage.getText());
	}
	
	@And("I should be redirected to the homepage")
	public void iShouldBeRedirectedToTheHomepage() {
		WebElement continueButton = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".btn.btn-primary")));
		continueButton.click();
		Assert.assertTrue(driver.getCurrentUrl().equals("http://opencart.abstracta.us/index.php?route=common/home"), "Did not redirect to the homepage");
		driver.quit();
		
	}
}
