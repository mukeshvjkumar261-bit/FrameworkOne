package test;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import page.CartPage;
import page.HomePage;
import page.ProductDetailsPage;
import utility.Screenshot;

public class HomePageTest extends BaseClass {
	
	
  @Test
  public void validatelogin() throws InterruptedException, IOException {
	  //browser, openurl, login, enter username, enter password, click login button
	 HomePage homepage= new HomePage(driver);
	 homepage.clickloginlink();
	 homepage.dologin();
	 Assert.assertTrue(homepage.isloginsuccess());
	 homepage.clickNexus6();
	 
	 //product Detail page & add item to the cart
	 ProductDetailsPage productdetailpage =new ProductDetailsPage(driver);
	 productdetailpage.ClickAddtoCartButton();
	 Thread.sleep(3000);
	 productdetailpage.acceptalert();
	 
	 
	 //go to cart
	 Thread.sleep(3000);
	 productdetailpage.gotocart();
	 
	 CartPage cartpage = new CartPage(driver);
	 cartpage.clickPlaceOrderButton();
	 cartpage.entername();
	 cartpage.entercountry();
	 cartpage.entercity();
	 cartpage.entercarddetails();
	 cartpage.entermonth();
	 cartpage.enteryear();
	 cartpage.clickPurchaseButton();
	 Thread.sleep(3000);
	 cartpage.clickokbutton();
	 
	 Screenshot.takescreenshot(driver);
	 
	 
  }
}
