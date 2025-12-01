package seleniumCRMGUIfrmaework;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class runtimedatareadselenium {
	@Test
	public void tc1() throws IOException
	{
		
//String browser=	
//String url=
//String username=
//String password=


		WebDriver d=new FirefoxDriver();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

				
				d.get("http://localhost:8888");
			d.findElement(By.name("user_name")).sendKeys("admin");
			d.findElement(By.name("user_password")).sendKeys("admin");
			d.findElement(By.id("submitButton")).click();
			Actions a=new Actions(d);
		d.findElement(By.linkText("Organizations")).click();
		d.quit();
	}

}
