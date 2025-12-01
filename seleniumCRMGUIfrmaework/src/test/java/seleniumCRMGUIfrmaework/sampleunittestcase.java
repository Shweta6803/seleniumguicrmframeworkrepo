package seleniumCRMGUIfrmaework;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;

public class sampleunittestcase {
	@Test
	public void project() throws SQLException
	{
		String expected="shwet";
		boolean flag=false;
		Driver d = new Driver();
        DriverManager.registerDriver(d);

        Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sys", "root", "root");

        Statement s = c.createStatement();
  ResultSet set = s.executeQuery("select * from Student");

  while (set.next()) {
     String snmae=set.getString(2);
     if(expected.equals(snmae))
     {
    	 flag=true;
    	 System.out.println("available");
     }
  }
  if(flag==false)
  {
	  System.out.println(" not avilable");
	  Assert.fail(); 
  }
  
	}

}
