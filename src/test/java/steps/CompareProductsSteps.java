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

public class CompareProductsSteps {

	WebDriver driver;
	WebDriverWait wait;
	
	@Given("I open homepage after logging in")
	public void iOpenHomepageAfterLoggingIn () {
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
	
	@When("I type {string} into the search field and initiate the search")
	public void iTypeIntoTheSearchFieldAndInitiateTheSearch(String productName) {
		WebElement searchBox = driver.findElement(By.name("search"));
		searchBox.clear();
		searchBox.sendKeys(productName);
		
		WebElement searchButton = driver.findElement(By.cssSelector("button.btn.btn-default.btn-lg"));
		searchButton.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content")));
	}
	
	@And("I add the product {string} to my product comparison")
	public void iAddTheProductToMyProductComparison(String productName) {
		WebElement product = driver.findElement(By.xpath("//div[@class='product-thumb']//a[text()='" + productName + "']/../../.."));
		
		Assert.assertNotNull(product, "El producto '" + productName + "' no se encontro en los resultados de la busqueda");
		
		WebElement compareButton = product.findElement(By.cssSelector("button[onclick^='compare.add']"));
		compareButton.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert-success")));
			
		}

	@And("I should see confirmation messages indicating the products were added")
	public void iShouldSeeConfirmationMessagesIndicatingTheProductsWereAdded() {
		for(int i = 1; i<=2 ; i++) {
			WebElement successAlert = driver.findElement(By.cssSelector(".alert-success"));
			String alertText = successAlert.getText();
			Assert.assertTrue(alertText.contains("Success: You have added"), "No se mostro el mensaje de confirmacio esperado");
			
			
		}
	}
	
	@And("I navigate to the product comparison page")
	public void iNavigateToTheProductComparisonPage() {
		WebElement compareLink = driver.findElement(By.partialLinkText("product comparison"));
		compareLink.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#content")));
		
	}
	
	@Then("I should see the {string} page with selected products")
	public void iShouldSeeThePageWithSelectedProducts(String pageTitle) {
		String heading = driver.findElement(By.cssSelector("#content h1")).getText();
		Assert.assertEquals(heading, pageTitle, "El titulo de la pagina no coincide con el esperado");
		
		WebElement comparisonTable = driver.findElement(By.cssSelector("#content table"));
		Assert.assertTrue(comparisonTable.isDisplayed(), "No se encontro la tabla de comparacio");
		
		driver.quit();
	}
	
	}

