package utility;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	public static String readconfig(String key) throws IOException
	{
		Properties prop= new Properties();
		FileReader reader= new FileReader("C:\\Users\\Dell\\eclipse-workspace\\MukeshFramework\\src\\test\\resources\\Config.properties");
		prop.load(reader);
		return prop.getProperty(key);
	}

}
