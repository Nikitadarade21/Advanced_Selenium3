package Practice_DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
//import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Sample {

	public static void main(String[] args) throws IOException {
		//String path="./";
		FileInputStream fis = new FileInputStream("C:\\Users\\admin\\Desktop\\common_data.properties");
		Properties prop = new Properties();
		prop.load(fis);
		 
		String Browser=prop.getProperty("browser");
		
		/*
		 * Scanner sc= new Scanner(System.in); System.out.println("plz enter brouser:");
		 * String browser = sc.next();
		 */
	
		 WebDriver driver=null;
		if(Browser.equals("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if (Browser.equals("edge")) {
			driver=new EdgeDriver();
		}
		// driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(prop.getProperty("url"));
		driver.findElement(By.id("username")).sendKeys(prop.getProperty("username"));;
		driver.findElement(By.id("password")).sendKeys(prop.getProperty("password"));;
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
	}

}
