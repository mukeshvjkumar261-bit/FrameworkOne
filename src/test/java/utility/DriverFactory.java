package utility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
	
	static WebDriver driver;
	
	public static WebDriver initDriver(String browser) throws InterruptedException
	{
		if(browser.equalsIgnoreCase("chrome"))
		{
		    WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
			
	} 
		if(browser.equalsIgnoreCase("edge"))
		{
		    WebDriverManager.edgedriver().setup();
			driver=new EdgeDriver();
	} 
		return driver;
		
	}
	


	

}
