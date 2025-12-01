package seleniumCRMGUIfrmaework;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class readdatafromtestngTest {
@Test
public void simpletest(XmlTest test)
{
	System.out.println(test.getParameter("browser"));
	
}
}
