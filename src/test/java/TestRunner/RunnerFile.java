package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/Features/SignUp.feature",
        glue = {"ARYZAP_StepDefs", "Utilities"},

        plugin = {
        "pretty",                      // Prints results nicely to console
        "html:target/cucumber-reports/cucumber-html-report.html", // HTML report
        "json:target/cucumber-reports/cucumber.json",              // JSON report for tools
        "junit:target/cucumber-reports/cucumber.xml"               // JUnit XML report for CI
},
        monochrome = true
)


public class RunnerFile extends AbstractTestNGCucumberTests {



}
