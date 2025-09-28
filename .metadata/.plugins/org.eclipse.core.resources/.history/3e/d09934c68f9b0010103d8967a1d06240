package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
			features = "src/test/resources/feature/login.feature",
			glue = {"stepDefinitions"},
			plugin = {
					"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
			}
		)
public class TestRunner extends AbstractTestNGCucumberTests{

}
