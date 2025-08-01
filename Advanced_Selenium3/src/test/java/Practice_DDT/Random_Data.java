package Practice_DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Random_Data {

	public static void main(String[] args) throws IOException {
		/*
		 * Random rand= new Random(); 
		 * int random_no=rand.nextInt(100);
		 * System.out.println(random_no);
		 */
		FileInputStream fis = new FileInputStream("./src/test/resources/ReadDataFromUSer/ERP_Doliberr_Data.properties");
		Properties prop = new Properties();
		prop.load(fis);
		
		Random rand= new Random(); 
		 int random_no=rand.nextInt(100);
		 
		String Browser=prop.getProperty("browser");
		
//		FileInputStream fis1 = new FileInputStream("./src/test/resources/ReadDataFromUSer/Data.xlsx");
//		Workbook wb = WorkbookFactory.create(fis1);
//		Sheet sh=wb.getSheet("login");
//		Row row1=sh.getRow(1);
//		String compnyname=row1.getCell(2).toString();
//		
		WebDriver driver=null;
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
		driver.get(prop.getProperty("url"));
		driver.findElement(By.id("username")).sendKeys(prop.getProperty("username"));;
		driver.findElement(By.id("password")).sendKeys(prop.getProperty("password"));;
		driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
		
		driver.findElement(By.cssSelector("[title=\"Setup\"]")).click();
		driver.findElement(By.partialLinkText("Setup - Company/Organization")).click();
		
		driver.findElement(By.xpath("//input[@name='nom']")).clear();
		driver.findElement(By.xpath("//input[@name='nom']")).sendKeys(prop.getProperty("name")+random_no);
	
		
	}

}
