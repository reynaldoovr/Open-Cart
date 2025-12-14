import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/removefromcart.feature", glue = {"steps"})
public class RunRemoveFromCartTest extends AbstractTestNGCucumberTests{

}
