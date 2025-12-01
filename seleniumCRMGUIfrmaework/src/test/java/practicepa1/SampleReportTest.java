package practicepa1;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReportTest  {
	 
	public ExtentReports s1;
	@BeforeSuite
	public void configbs()
	{
		   //spark report config
		 ExtentSparkReporter s =new   ExtentSparkReporter("./Advancereport/report.html");
		   s.config().setDocumentTitle("CRM Test Suite Results");
		   s.config().setReportName("CRM REport");
		   s.config().setTheme(Theme.DARK);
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
	
	

	
	
	
   @Test
   public void createcontact(){
	
	 ExtentTest test=  s1.createTest("createcontact");
	 WebDriver d=new ChromeDriver();
	 d.get("http://localhost:8888");
	 TakesScreenshot t=(TakesScreenshot)d;
       String pathsrc=t.getScreenshotAs(OutputType.BASE64);
       
	
	   
	   test.log(Status.INFO,"login to app");
	   test.log(Status.INFO,"navogate to contact page");
	   test.log(Status.INFO,"create contact");
	   if("HDFCdd".equals("HDFC"))
	   {
		   test.log(Status.PASS,"cpntact is created");
	   }
	   else
	   {
		   test.addScreenCaptureFromBase64String(pathsrc, "errorfile");
		   
		   
	   }
	  d.close();
	
   }
}
  
