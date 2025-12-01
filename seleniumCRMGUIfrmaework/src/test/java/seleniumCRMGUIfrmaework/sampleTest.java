1  package seleniumCRMGUIfrmaework;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class sampleTest {
    public static void main(String[] args) throws SQLException {
        Connection c=null;
  try {      
        Driver d = new Driver();
        DriverManager.registerDriver(d);

      c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sys", "root", "root");

        Statement s = c.createStatement();

        ResultSet set = s.executeQuery("select * from Students ");

        while (set.next()) {
            System.out.println(set.getString(1)+"\t"+set.getString(2)+"\t"+set.getString(3));
        }
  }catch(Exception e)
  {
	  System.out.println("handle exception");
  }
finally {
        c.close();
        System.out.println("close");
    }
}
}
