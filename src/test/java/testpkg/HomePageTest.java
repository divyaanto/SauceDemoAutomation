package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.HomePage;
import pagepkg.Login;


public class HomePageTest extends BaseClass{
	@Test
    public void homepage() throws InterruptedException {
		 Login sd = new Login(driver);
	       sd.setValues("standard_user", "secret_sauce");
	        sd.SignIn();
        HomePage sd1 = new HomePage(driver);
       
       sd1.homepage();
       sd1.TextVerification();
       sd1.ProductSelection();
       sd1.addProductToCart();
       
    }
}
