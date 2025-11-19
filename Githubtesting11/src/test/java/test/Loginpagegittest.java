package test;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baselibrarygit.Baselibrarygit;
import pagesgit.Loginpagegit;

public class Loginpagegittest extends Baselibrarygit {
	
	@BeforeTest
	public void launchurl() throws InterruptedException
	{
		launchUrl();
	}
	@Test
	public void clickonclose()
	{
		Loginpagegit ob = new Loginpagegit();
		ob.clickonclose();
	}
}
