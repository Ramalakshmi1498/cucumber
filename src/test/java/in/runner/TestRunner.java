package in.runner;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

import in.report.JvmReport;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(features = "src/test/resources/Login.feature",glue = "in.stepdefinition", monochrome = true,dryRun=false,strict=true,plugin = {"pretty", "html:target/cucumber-reports",
  "json:cucumber-reports/cucumber.json","junit:target/cucumber-reports/cucumber.xml" })

public class TestRunner {
	@AfterClass
	public static void generateReport() {

	    String jsonpath = System.getProperty("user.dir")
	            + "\\cucumber-reports\\cucumber.json";

	    JvmReport.generateJvmReport(jsonpath);
	}

}
