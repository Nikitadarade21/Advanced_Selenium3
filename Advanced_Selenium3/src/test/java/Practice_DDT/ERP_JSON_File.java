package Practice_DDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ERP_JSON_File {

	public static void main(String[] args) throws Throwable, IOException, ParseException {
		
		//Create JSONParser object
		JSONParser parser= new JSONParser();
		
		Object parse_obj=parser.parse(new FileReader("./src/test/resources/ReadDataFromUser/JSONfileERP.json"));
		
		
		JSONObject json_obj=(JSONObject) parse_obj;
		
		System.out.println(json_obj.get("url"));
		System.out.println(json_obj.get("browser"));
		System.out.println(json_obj.get("username"));
		System.out.println(json_obj.get("password"));
		
	}

}
