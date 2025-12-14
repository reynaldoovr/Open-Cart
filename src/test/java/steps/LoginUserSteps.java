package steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class LoginUserSteps {
	
	WebDriver driver;
	@Given("I am on the homepage to log in")
	public void iAmOnTheHomepageToLogIn() {
		System.setProperty("webdriver.gecko.driver", "Drivers/geckodriver.exe");
		driver = new FirefoxDriver();
		driver.manage().window().maximize();
		
		driver.get("http://opencart.abstracta.us/");

	}
	
	@When("I navigate to the Login page")
	public void iNavigateToTheLoginPage() {
		driver.findElement(By.linkText("My Account")).click();
		driver.findElement(By.linkText("Login")).click();
	}
	
	@When("I enter my valid credentials")
	public void iEnterMyValidCredentials() {
		driver.findElement(By.id("input-email")).sendKeys("reynaldo.uab@uab.cat");
		driver.findElement(By.id("input-password")).sendKeys("contrasenya");
		driver.findElement(By.cssSelector("input[value='Login']")).click();
	}
	
	@Then("I should see my account page")
	public void iShouldSeeMyAccountPage() {
		String heading = driver.findElement(By.cssSelector("#content h2")).getText();
		Assert.assertTrue(heading.contains("My Account"), "No se encontro My Account despues de iniciar sesion.");
		
		driver.quit();
	}
}
