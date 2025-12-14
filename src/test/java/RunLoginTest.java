import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/loginuser.feature", glue = {"steps"})

public class RunLoginTest extends AbstractTestNGCucumberTests{

	
}

