package practicepa1;

import java.io.File;
import java.io.IOException;


import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;



public class sampletestscreenshot {
	@Test
	public void amzontest() throws IOException
	{
		WebDriver d=new ChromeDriver();
		d.get("http://amzon.com");
		TakesScreenshot ts = (TakesScreenshot) d;
		File src=ts.getScreenshotAs(OutputType.FILE);
		//store scren shot in local driver
		File dis=new File("C:\\Users\\giris\\OneDrive\\Desktop\\seleniumCRMGUIfrmaework\\screen\\test.png");
	     FileHandler.copy(src, dis);
	
	

		
	}
}
