package utility;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Screenshot {
	
	public static void takescreenshot(WebDriver driver) throws IOException
	{
		TakesScreenshot shot = (TakesScreenshot)driver;
		File file1=shot.getScreenshotAs(OutputType.FILE);
		
		File file2=new File ("C:\\Users\\Dell\\eclipse-workspace\\MukeshFramework\\ScreenShot\\pic1.png");
		FileUtils.copyFile(file1, file2);
	}

}
