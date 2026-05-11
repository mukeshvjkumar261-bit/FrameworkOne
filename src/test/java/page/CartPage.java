package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	//Make constructor of the class
	public CartPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//Elements of the page
	@FindBy(xpath="//button[text()='Place Order']")
	private WebElement placeOrderButton;
	
	@FindBy(id="name")
	private WebElement namefield;
	
	@FindBy(id="country")
	private WebElement countryfield;
	
	@FindBy(id="city")
	private WebElement cityfield;
	
	@FindBy(id="card")
	private WebElement cardfield;
	
	@FindBy(id="month")
	private WebElement monthfield;
	
	@FindBy(id="year")
	private WebElement yearfield;
	
	@FindBy(xpath="//button[text()='Purchase']")
	private WebElement purchasebutton;
	
	@FindBy(xpath="//button[text()='OK']")
	private WebElement okbutton;
	
	
	//Actions/Methods of the page
	public void clickPlaceOrderButton()
	{
		placeOrderButton.click();
	}
	public void entername()
	{
	    namefield.sendKeys("Mukesh Chandel");
	}
	public void entercountry()
	{
		countryfield.sendKeys("India");
	}
	public void entercity()
	{
		cityfield.sendKeys("Mohali");
	}
	public void entercarddetails()
	{
		cardfield.sendKeys("424242424242");
	}
	public void entermonth()
	{
		monthfield.sendKeys("July");
	}
	public void enteryear()
	{
		yearfield.sendKeys("2028");
	}
	public void clickPurchaseButton()
	{
		purchasebutton.click();
	}
	public void clickokbutton()
	{
		okbutton.click();
	}

}
