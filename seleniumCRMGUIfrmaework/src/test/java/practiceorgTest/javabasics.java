package practiceorgTest;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class javabasics {
	public static void main(String[] args) {
		Date d=new Date();
	
		SimpleDateFormat s=new SimpleDateFormat("yyyy-MM-dd");
		String date=s.format(d);
		System.out.println(date);
		SimpleDateFormat s1=new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal=s.getCalendar();
		cal.add(cal.DAY_OF_MONTH,-30);
		String requiredate=s1.format(cal.getTime());
		System.out.println(requiredate);
	}

}
