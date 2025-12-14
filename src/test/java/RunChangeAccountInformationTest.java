import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/changeaccountinformation.feature", glue = {"steps"})
public class RunChangeAccountInformationTest extends AbstractTestNGCucumberTests{

}
