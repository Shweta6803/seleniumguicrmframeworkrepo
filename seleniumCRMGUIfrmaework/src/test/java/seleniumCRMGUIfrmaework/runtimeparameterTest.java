package seleniumCRMGUIfrmaework;

import org.testng.annotations.Test;

public class runtimeparameterTest {
	@Test
	public void tc1()
	{
		
		System.out.println("test ng test");
	String url= System.getProperty("url");
	System.out.println(url);
	}

}
