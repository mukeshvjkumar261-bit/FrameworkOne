package base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

import utility.ConfigReader;
import utility.DriverFactory;

public class BaseClass {
	
	protected WebDriver driver;
	@BeforeClass
	public void setup() throws InterruptedException, IOException
	{
		    driver= DriverFactory.initDriver(ConfigReader.readconfig("browser"));
		    driver.get(ConfigReader.readconfig("url"));
		    driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			Thread.sleep(3000);
	}
	

}
