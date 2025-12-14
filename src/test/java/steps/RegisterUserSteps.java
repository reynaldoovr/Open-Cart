package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class RegisterUserSteps {
	
	WebDriver driver;
	@Given("I am on the OpenCart homepage")
	public void iAmOnTheOpenCartHomepage() {
		System.setProperty("webdriver.gecko.driver", "Drivers/geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
		driver.get("http://opencart.abstracta.us/");
	}
	
	@When("I navigate to the Register page")
	public void iNavigateToTheRegisterPage() {
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Register")).click();
	}
	
	@When("I fill in the registration form with valid details")
	public void iFillInTheRegistrationFormWithValidDetails() {
		driver.findElement(By.id("input-firstname")).sendKeys("reynaldo");
		driver.findElement(By.id("input-lastname")).sendKeys("Uab");
		driver.findElement(By.id("input-email")).sendKeys("reynaldo.uab@uab.cat");
		driver.findElement(By.id("input-telephone")).sendKeys("012345678");
		driver.findElement(By.id("input-password")).sendKeys("contrasenya");
		driver.findElement(By.id("input-confirm")).sendKeys("contrasenya");
		
		driver.findElement(By.name("agree")).click();
		driver.findElement(By.cssSelector("input.btn.btn-primary")).click();
	}
	
	@Then("I should see a success message indicating my account was created")
	public void iShouldSeeASuccessMessageIndicatingMyAccountWasCreated() {
		String heading = driver.findElement(By.cssSelector("#content h1")).getText();
		Assert.assertTrue(heading.contains("Account"), "El h1 de la pagina muestra otro texto diferente a Account.");
		
		driver.findElement(By.cssSelector("a.btn.btn-primary")).click();
		
		driver.quit();
	}

}
