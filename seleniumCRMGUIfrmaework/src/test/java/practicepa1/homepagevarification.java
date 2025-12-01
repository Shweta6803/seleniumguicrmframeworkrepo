package practicepa1;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class homepagevarification {
@Test
public void homepagetest(Method mtd)
{
	System.out.println(mtd.getName()+"test start");
	String s1="Home";
	WebDriver d=new ChromeDriver();
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	d.get("http://localhost:8888");
	d.findElement(By.name("user_name")).sendKeys("admin");
	d.findElement(By.name("user_password")).sendKeys("admin");
	d.findElement(By.id("submitButton")).click();
	String s=d.findElement(By.xpath("//a[contains(text(),'Home')]")).getText();
	Assert.assertEquals(s, s1);
	d.close();
	System.out.println(mtd.getName()+"test end");
	
}
@Test
public void varifylogohomepagetest(Method mtd)
{
	System.out.println(mtd.getName()+"test start");
	
	WebDriver d=new ChromeDriver();
	d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	d.get("http://localhost:8888");
	d.findElement(By.name("user_name")).sendKeys("admin");
	d.findElement(By.name("user_password")).sendKeys("admin");
	d.findElement(By.id("submitButton")).click();
	boolean a=d.findElement(By.cssSelector("img[alt='vtiger-crm-logo.gif']")).isDisplayed();
	Assert.assertTrue(a);
	System.out.println(mtd.getName()+"test end");
	d.close();
	
	
	
}

}
