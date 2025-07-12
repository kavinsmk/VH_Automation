package Runner;

import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import cucumber.api.testng.AbstractTestNGCucumberTests;
import gherkin.ast.Feature;

@CucumberOptions(
features = "src/test/java/Features/Vings/OmanDev",
        dryRun = false,
        snippets = SnippetType.CAMELCASE,
        monochrome = true,
        glue = {"Steps","Hooks"},
//        tags = "@Sanity",
        plugin =  "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"

)
public class runnerFile extends AbstractTestNGCucumberTests {

}
