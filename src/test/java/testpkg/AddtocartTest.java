package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.Addtocart;
import pagepkg.HomePage;
import pagepkg.Login;



	public class AddtocartTest extends BaseClass {
		@Test(dataProvider = "loginData",dataProviderClass = LoginTestDP.class)
		 public void chechoutcomplete(String username,String password) throws InterruptedException {
			  Login sd = new Login(driver);
			sd.setValues(username,password);
		       //sd.setValues("standard_user", "secret_sauce");
		        sd.SignIn();

		       
		        HomePage sdd =new HomePage(driver);
		        sdd.homepage();
		        sdd.TextVerification();
		        sdd.ProductSelection();
		        sdd.addProductToCart();
	        Addtocart sd1 = new Addtocart(driver);
	     
	        sd1.opencart();
	        sd1.cartTextVerification();
	        sd1.clickCheckout();
	         
		}      
	    
}