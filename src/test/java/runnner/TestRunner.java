package runnner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features = {"src/test/resources/features/Login.feature"},
                glue = {"stepdefinitions"},tags ="@InvalidUser", dryRun = false,
        plugin = {"pretty",
                "json:target/reports/report.json",
                "json:target/reports/report.xml",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}, publish = false)
public class TestRunner {
}
