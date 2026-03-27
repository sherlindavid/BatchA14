package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;


public class ReadProperties {
	@Test
	public void properties() throws IOException {
//		step1 : create object for properties
		Properties prop = new Properties();
		
//		step 2 :create stream
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\Configuration.properties");
		
//		step 3: load inside properties
		prop.load(fis);
		
//		step 4 : read data
		String browser = prop.getProperty("browser");
		System.out.println(browser);
		
		String url = prop.getProperty("url");
		System.out.println(url);
		
		String username = prop.getProperty("username");
		System.out.println(username);
		
		String password = prop.getProperty("password");
		System.out.println(password);
	}
	

}
