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

public class ChangeAccountInformationSteps {
	
	WebDriver driver;
	WebDriverWait wait;

	@Given("I am logged into my account to edit personal details")
	public void iAmLoggedIntoMyAccountToEditPersonalDetails() {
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
	
	@When("I go to the {string} section")
	public void iGoToTheSection(String option) {
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText(option)).click();
	}
	
	@And("I modify {string} field to {string}")
	public void iUpdateTheFieldTo(String field, String newValue) {
		String fieldName = field.toLowerCase().replace(" ", "");
		WebElement inputField = driver.findElement(By.name(fieldName));
		inputField.clear();
		inputField.sendKeys(newValue);
	}
	
	@And("I press the {string} button to save changes")
	public void iPressTheButtonToSaveChanges (String buttonText) {
		driver.findElement(By.cssSelector("input[value='" + buttonText + "']")).click();
	}
	
	@Then("I should receive a success message {string}")
	public void iShouldReceiveASuccessMessage(String expectedMessage) {
		WebElement successMessage = driver.findElement(By.cssSelector(".alert-success"));
		Assert.assertTrue(successMessage.getText().contains(expectedMessage), "Expected confirmation message not displayed");
		driver.quit();
	}
	
}
