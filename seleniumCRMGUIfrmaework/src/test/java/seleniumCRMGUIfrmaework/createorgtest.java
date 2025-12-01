package seleniumCRMGUIfrmaework;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class createorgtest {
	@Test
	public  void main(XmlTest test) throws IOException, ParseException {

	String browser=test.getParameter("browser");




WebDriver d=new FirefoxDriver();
d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		
		d.get(browser);
	d.findElement(By.name("user_name")).sendKeys("admin");
	d.findElement(By.name("user_password")).sendKeys("admin");
	d.findElement(By.id("submitButton")).click();
	Actions a=new Actions(d);
d.findElement(By.linkText("Organizations")).click();
d.findElement(By.cssSelector("img[alt='Create Organization...']")).click();
d.findElement(By.name("accountname")).sendKeys("facebook");
d.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
Actions b=new Actions(d);
WebElement e=d.findElement(By.linkText("Sign Out"));
b.moveToElement(e).click().perform();


	
	
	
	}

}
