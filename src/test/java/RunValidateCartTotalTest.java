import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/validatecarttotal.feature", glue = {"steps"})
public class RunValidateCartTotalTest extends AbstractTestNGCucumberTests{

}
