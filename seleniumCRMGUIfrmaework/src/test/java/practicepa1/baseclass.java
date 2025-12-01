package practicepa1;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class baseclass {
	public  ExtentSparkReporter s;
	public ExtentReports s1;
	@BeforeSuite
	public void configbs()
	{
		   //spark report config
		 s =new   ExtentSparkReporter("./Advancereport/report.html");
		   s.config().setDocumentTitle("CRM Test Suite Results");
		   s.config().setReportName("CRM REport");
		   s.config().setTheme(Theme.WHITE);
		   // add environment information
		    s1=new ExtentReports();
		   s1.attachReporter(s);
		   s1.setSystemInfo("OS", "Windows-11");
		   s1.setSystemInfo("Browser", "Chrome-100");
	}
@AfterSuite
public void configAs()
{
	 s1.flush();
}
	
	

}
