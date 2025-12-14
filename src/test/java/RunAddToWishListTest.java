import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/addtowishlist.feature", glue = {"steps"})
public class RunAddToWishListTest extends AbstractTestNGCucumberTests{

}
