package Practice_DDT;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;
public class ERP_from_CMD {

	@Test
	public void ERP_from_CMD() throws IOException {
//				FileInputStream fis = new FileInputStream("./src/test/resources/ReadDataFromUSer/ERP_Doliberr_Data.properties");
//				Properties prop = new Properties();
//				prop.load(fis);
				WebDriver driver=null;
				String Browser=System.getProperty("browser");
				
				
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
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
				driver.get(System.getProperty("url"));
				driver.findElement(By.id("username")).sendKeys(System.getProperty("username"));
				driver.findElement(By.id("password")).sendKeys(System.getProperty("password"));
				driver.findElement(By.xpath("//input[@type=\"submit\"]")).click();
				
				driver.findElement(By.cssSelector("[title=\"Setup\"]")).click();
				driver.findElement(By.partialLinkText("Setup - Company/Organization")).click();
				
				driver.findElement(By.xpath("//input[@name='nom']")).clear();
				driver.findElement(By.xpath("//input[@name='nom']")).sendKeys(System.getProperty("name"));
			}

	}





