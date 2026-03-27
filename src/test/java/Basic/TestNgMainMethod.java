package Basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNgMainMethod {
	WebDriver driver = new ChromeDriver();
	@Test
	public void main() {
		System.out.println("welcome to Testng");
		
		
	}

}