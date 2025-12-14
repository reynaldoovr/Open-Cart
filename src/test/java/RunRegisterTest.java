import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/registeruser.feature", glue = {"steps"})

public class RunRegisterTest extends AbstractTestNGCucumberTests{

}

