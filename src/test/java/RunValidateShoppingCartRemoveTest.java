import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/validateshoppingcartremove.feature", glue = {"steps"})

public class RunValidateShoppingCartRemoveTest extends AbstractTestNGCucumberTests {

}
