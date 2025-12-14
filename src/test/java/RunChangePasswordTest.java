
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/changepassword.feature", glue = {"steps"})

public class RunChangePasswordTest extends AbstractTestNGCucumberTests {

}
