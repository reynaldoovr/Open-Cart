import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features ="src/test/resources/features/updateproductquantityincart.feature", glue = {"steps"})


public class RunUpdateProductQuantityInCart extends AbstractTestNGCucumberTests{

}
