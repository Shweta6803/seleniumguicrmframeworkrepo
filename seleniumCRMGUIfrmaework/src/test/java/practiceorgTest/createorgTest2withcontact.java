package practiceorgTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class createorgTest2withcontact {
	public static void main(String[] args) throws IOException {
		
		Date d1 = new Date();

		SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");
		String date = s.format(d1);

		SimpleDateFormat s1 = new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal = Calendar.getInstance();
		cal.setTime(d1);
		cal.add(Calendar.DAY_OF_MONTH, -30);
		String requiredate = s1.format(cal.getTime());

	
		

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
    Row row=sheet.getRow(1);
String o=row.getCell(2).toString()+rndom;
System.out.println(o);

wb.close();

System.out.println("exicuted");
WebDriver d=new FirefoxDriver(); 
d.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		
		d.get(u);
	d.findElement(By.name("user_name")).sendKeys(us);
	d.findElement(By.name("user_password")).sendKeys(p1);
	d.findElement(By.id("submitButton")).click();
	Actions a=new Actions(d);
d.findElement(By.linkText("Contacts")).click();
d.findElement(By.cssSelector("img[alt='Create Contact...']")).click();
d.findElement(By.name("lastname")).sendKeys(o);
d.findElement(By.name("support_start_date")).clear();
d.findElement(By.name("support_start_date")).sendKeys(date);;
d.findElement(By.name("support_end_date")).clear();
d.findElement(By.name("support_end_date")).sendKeys(requiredate);;


//editarea_Support End Date
d.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
//verfify
//String s3=d.findElement(By.id("dtlview_Last Name")).getText();
//System.out.println(s3);
//if(s.equals(o))
//{
//	System.out.println("pass");
//}
//else
//{
//	System.out.println("fail");
//}
//String act=d.findElement(By.id("dtlview_Organization Name")).getText();
//if(act.equals(orgname)) {
//	System.out.println("pass");
//}else
//{
//	System.out.println("fail");
//}
//
	}
//	
//
}
