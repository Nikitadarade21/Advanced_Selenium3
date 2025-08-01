package GenericUtilityPrograms;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class SetDates {

	public static void main(String[] args) {
	Date dateobj= new Date();
	SimpleDateFormat sdf= new SimpleDateFormat("yyyy-MM-dd");
	String act_date=sdf.format(dateobj);
	System.out.println("Todays date: "+act_date);//it will gives todays date
	
	Calendar cal=sdf.getCalendar();
	cal.add(cal.DAY_OF_MONTH,30);
	 String DataReq=sdf.format(cal.getTime());
	System.out.println("Date after 30 days: "+DataReq);

	}

}
