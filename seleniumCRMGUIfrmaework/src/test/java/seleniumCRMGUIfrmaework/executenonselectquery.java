 package seleniumCRMGUIfrmaework;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class executenonselectquery {
	public static void main(String[] args) throws SQLException {
		Driver d = new Driver();
        DriverManager.registerDriver(d);

        Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sys", "root", "root");

        Statement s = c.createStatement();
  int res=       s.executeUpdate("insert into Student values(9,\"shweta\",34,\"88.98\");");
  System.out.println(res);

	}

}
