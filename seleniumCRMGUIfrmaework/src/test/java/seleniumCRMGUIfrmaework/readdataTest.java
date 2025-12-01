package seleniumCRMGUIfrmaework;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class readdataTest {

	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
	
		JSONParser p=new JSONParser();
	Object o=p.parse(new FileReader("C:\\Users\\giris\\OneDrive\\Desktop\\appcommon.json"));
	JSONObject map=(JSONObject) o;
	System.out.println(map.get("url"));
	System.out.println(map.get("browser"));
	System.out.println(map.get("timeout"));
	

	}

}
  