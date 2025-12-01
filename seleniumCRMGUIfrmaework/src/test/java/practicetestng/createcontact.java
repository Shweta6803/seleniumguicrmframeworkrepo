package practicetestng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class createcontact {
	@Test(dataProvider="getdata")
public void createcontact(String fname,String lname,long num)
{
		System.out.println(fname);
		System.out.println(lname);
		System.out.println(num);
}
@DataProvider
public Object[][] getdata()
{
	
	Object[][]	 o=new Object[3][3];
	o[0][0]="deepak";
	o[0][1]="hr";
	o[0][2]=6787899086653l;
	o[1][0]="deeepak";
	o[1][1]="hd";
	o[1][2]=6787899086653l;
	
	
	return o;
}

}
