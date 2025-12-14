import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/searchandvalidateproducts.feature", glue = {"steps"})
public class RunSearchAndValidateTest extends AbstractTestNGCucumberTests{

}
