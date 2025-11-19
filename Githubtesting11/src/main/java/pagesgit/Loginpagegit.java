package pagesgit;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baselibrarygit.Baselibrarygit;

public class Loginpagegit extends Baselibrarygit {
	
	public Loginpagegit ()
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (xpath="//button[text()='×']")
	private WebElement close;
	
	public void clickonclose()
	{
		close.click();
	}

}
