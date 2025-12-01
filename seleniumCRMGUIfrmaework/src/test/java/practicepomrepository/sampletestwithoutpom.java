package practicepomrepository;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sampletestwithoutpom {
	public static void main(String[] args) {

	

		WebDriver d = new ChromeDriver();
		d.manage().window().maximize();
		d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		d.get("http://localhost:8888");

		WebElement e = d.findElement(By.name("user_name"));
		WebElement e1 = d.findElement(By.name("user_password"));
		WebElement e2 = d.findElement(By.id("submitButton"));

		e.sendKeys("admin");
		e1.sendKeys("admin");
		d.navigate().refresh();
		e.sendKeys("admin");
		e1.sendKeys("admin");
		
		e2.click();
	}
}
