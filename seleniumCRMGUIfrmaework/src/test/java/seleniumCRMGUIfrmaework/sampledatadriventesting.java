package seleniumCRMGUIfrmaework;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class sampledatadriventesting {
	public static void main(String[] args) throws IOException {
		FileInputStream fs=new FileInputStream("C:\\Users\\giris\\OneDrive\\Desktop\\browser firefox.properties");
		Properties p=new Properties();
		p.load(fs);
		
		System.out.println(p.getProperty("browser"));
		System.out.println(p.getProperty("url"));
		
		
	}

}

