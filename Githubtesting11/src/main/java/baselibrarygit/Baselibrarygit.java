package baselibrarygit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Baselibrarygit {
	public static WebDriver driver = null ;
	public void launchUrl() throws InterruptedException
	{
		 driver = new ChromeDriver();
		driver.get("https://testingbaba.com/old/");		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
	}

}
