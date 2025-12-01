package practiceorgTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class createorgTest2withindustries {
	public static void main(String[] args) throws IOException {

FileInputStream fis=new FileInputStream("C:\\Users\\giris\\OneDrive\\Desktop\\data\\common.properties");
Properties p=new Properties();
p.load(fis);
String b=p.getProperty("browser");
String u=p.getProperty("url");
String us=p.getProperty("username");
String p1=p.getProperty("password");


		Random r=new Random();
		int rndom=	r.nextInt(1000);
	

	FileInputStream fs=new FileInputStream("C:\\Users\\giris\\OneDrive\\Desktop\\data\\DWS_data.xlsx");

    Workbook wb = WorkbookFactory.create(fs);
    Sheet sheet = wb.getSheet("Sheet1");
    Row row=sheet.getRow(4);
String orgname=row.getCell(2).toString()+rndom;
String industries=row.getCell(4).toString();
String type=row.getCell(5).toString();
wb.close();
System.out.println(type);

System.out.println("exicuted");
WebDriver d=new FirefoxDriver(); 
d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		
		d.get(u);
	d.findElement(By.name("user_name")).sendKeys(us);
	d.findElement(By.name("user_password")).sendKeys(p1);
	d.findElement(By.id("submitButton")).click();
	Actions a=new Actions(d);
d.findElement(By.linkText("Organizations")).click();
d.findElement(By.cssSelector("img[alt='Create Organization...']")).click();
d.findElement(By.name("accountname")).sendKeys(orgname);
WebElement e=d.findElement(By.name("industry"));
Select se=new Select(e);
se.selectByVisibleText(industries);
WebElement e1=d.findElement(By.name("accounttype"));
Select se2=new Select(e1);
se2.selectByVisibleText(type);

d.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
//verfify
//verfiy industrues

String act=d.findElement(By.id("dtlview_Industry")).getText();
if(act.equals(industries)) {
	System.out.println("pass");
}else
{
	System.out.println("fail");
}
String ac=d.findElement(By.id("dtlview_Industry")).getText();
if(act.equals(industries)) {
	System.out.println("pass");
}else
{
	System.out.println("fail");
}

	}
	

}
