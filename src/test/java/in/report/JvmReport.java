package in.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;


public class JvmReport {
	public static void generateJvmReport(String jsonpath) {
		File f= new File(System.getProperty("user.dir")+"\\cucumber-reports\\Jvm");
		Configuration c = new Configuration(f,"Adactin application");
		c.addClassifications("platform", "window");
		c.addClassifications("sprint", "2 weeks");
		c.addClassifications("ENV", "QA");
		c.addClassifications("Framework", "cucumber");
		List<String>li= new ArrayList<>();
		li.add(jsonpath);
		ReportBuilder r = new ReportBuilder(li,c);
		r.generateReports();
		
	}

}
