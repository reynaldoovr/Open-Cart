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


public class ChangePasswordSteps {
	
	WebDriver driver;
	WebDriverWait wait;
	
	@Given("I am logged into my account and on the password page")
	public void iAmLoggedInToMyAccountAndOnThePage() {
		System.setProperty("webdriver.gecko.driver", "Drivers/geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("http://opencart.abstracta.us/");
		
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Login")).click();
		
		driver.findElement(By.id("input-email")).sendKeys("reynaldo.uab@uab.cat");
		driver.findElement(By.id("input-password")).sendKeys("autonoma");
		driver.findElement(By.cssSelector("input[value='Login']")).click();
		
		String heading = driver.findElement(By.cssSelector("#content h2")).getText();
		Assert.assertTrue(heading.contains("My Account"), "No se encontro My Account despues de iniciar sesion.");
		
		driver.findElement(By.linkText("Password")).click();
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("legend")));
	}
	
	
	@When("I set a new password as {string}")
	public void iSetANewPasswordAs(String newPassword) {
		WebElement newPasswordField = driver.findElement(By.id("input-password"));
		newPasswordField.clear();
		newPasswordField.sendKeys(newPassword);
	} 
	
	@And("I confirm the new password as {string}")
	public void iConfirmTheNewPasswordAS(String confirmPassword) {
		
			WebElement confirmPasswordField = driver.findElement(By.id("input-confirm"));
			confirmPasswordField.clear();
			confirmPasswordField.sendKeys(confirmPassword);
	}
	
	@And("I click on the {string} button")
	public void iClickOnTheButton(String buttonText) {
		WebElement saveButton = driver.findElement(By.cssSelector("input[value='Continue']"));
		saveButton.click();
	}
	
	@Then("I should see a message {string}")
	public void iShouldSeeAMessage(String expectedMessage) {
		WebElement successMessage = driver.findElement(By.cssSelector(".alert.alert-success.alert-dismissible"));
		Assert.assertTrue(successMessage.getText().contains(expectedMessage), "Expected message not displayed");
		driver.quit();
	}

}
