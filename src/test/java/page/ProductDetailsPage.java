package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductDetailsPage {
	
WebDriver driver;
	
    //Make constructor of the class
	public ProductDetailsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	//Elements of the page
	@FindBy(linkText ="Add to cart")
	private WebElement AddtoCartButton;
	
	@FindBy(linkText ="Cart")
	private WebElement ClickonCartMenu;
	
	
	//Actions/Methods of the page
	public void ClickAddtoCartButton()
	{
		AddtoCartButton.click();
	}
	
	public void acceptalert()
	{
		driver.switchTo().alert().accept();
	}
	
	public void gotocart()
	{
		ClickonCartMenu.click();
	}

}
