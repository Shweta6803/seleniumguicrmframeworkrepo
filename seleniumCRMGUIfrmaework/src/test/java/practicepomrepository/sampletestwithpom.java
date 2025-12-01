package practicepomrepository;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class sampletestwithpom {
	@FindBy(name="user_name")
	WebElement e1;
	@FindBy(name="user_password")
	WebElement e2;
	//@FindAll{@FindBy(id="submitButton"),@FindBy(xpath="//input[@value='Login']")}
	@FindAll({@FindBy(id="submitButton"),@FindBy(xpath="//input[@value='Login']")})
	private WebElement e3;
	@Test
	public void sampletest()
	{
		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.get("http://localhost:8888");
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));  
		sampletestwithpom s=	PageFactory.initElements(d,sampletestwithpom.class);
		s.e1.sendKeys("admin");
		s.e2.sendKeys("admin");
		s.e3.click();
		d.navigate().refresh();
		s.e1.sendKeys("admin");
		s.e2.sendKeys("admin");
		
		s.e3.click();
	}

}
