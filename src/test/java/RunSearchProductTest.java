import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/searchproduct.feature", glue = {"steps"})

public class RunSearchProductTest extends AbstractTestNGCucumberTests {

}
