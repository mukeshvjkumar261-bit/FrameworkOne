package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	//Make constructor of the class
	public HomePage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//Elements of the page
	@FindBy(linkText="Log in")
	private WebElement loginlink;
	
	@FindBy(id="loginusername")
	private WebElement usernamefield;
	
	@FindBy(id="loginpassword")
	private WebElement userpassword;
	
	@FindBy(xpath="//button[text()='Log in']")
	private WebElement loginbutton;
	
	@FindBy(linkText="Log out")
	private WebElement logoutlink;
	
	@FindBy(linkText="Nexus 6")
	private WebElement Nexus6;
	
	
	
	//Actions/Methods of the page
	public void clickloginlink()
	{
		loginlink.click();
	}
	public void dologin()
	{
		usernamefield.sendKeys("mukesh555");
		userpassword.sendKeys("12345678");
		loginbutton.click();
	}
	public boolean isloginsuccess()
	{
		return logoutlink.isDisplayed();
	}
	
	public void clickNexus6()
	{
		Nexus6.click();
	}

}
