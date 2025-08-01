package Practice_DDT;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Parameter;
import java.time.Duration;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ERPfromXML {

		@Test
	//	@Parameters({"browser","url","username","password"})
		public void sample_Xml(XmlTest test ) throws FileNotFoundException, IOException, ParseException {
//			JSONParser parser= new JSONParser();
//			
//			Object obj=parser.parse(new FileReader("./src/test/resources/ReadDataFromUser/JSONfileERP.json"));
//						
//			JSONObject jobj=(JSONObject) obj;
			WebDriverManager.chromedriver().setup();
		WebDriver driver=null;
			String Browser=test.getParameter("browser").toString();
						
						//WebDriver driver=null;
						if(Browser.equals("chrome"))
						{
							driver=new ChromeDriver();
						}
						else if (Browser.equals("edge")) {
							driver=new EdgeDriver();
						}
						else if (Browser.equals("firefox")) {
							driver=new FirefoxDriver();
						}
						// driver = new ChromeDriver();
						driver.manage().window().maximize();
						driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
						driver.get(test.getParameter("url").toString());
						driver.findElement(By.id("username")).sendKeys(test.getParameter("username").toString());
						driver.findElement(By.id("password")).sendKeys(test.getParameter("password").toString());;
						driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
						
						driver.findElement(By.cssSelector("[title=\"Setup\"]")).click();
						driver.findElement(By.partialLinkText("Setup - Company/Organization")).click();
						
						driver.findElement(By.xpath("//input[@name='nom']")).clear();
						//driver.findElement(By.xpath("//input[@name='nom']")).sendKeys(jobj.get("name").toString());
					}

			


	}


