import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/compareproducts.feature", glue = {"steps"})
public class RunCompareProductsTest extends AbstractTestNGCucumberTests{

}
