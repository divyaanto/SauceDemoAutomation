package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseClass;
import pagepkg.Login;


public class LoginTest extends BaseClass {
	@Test
    public void testLogin() throws InterruptedException {
        Login sd = new Login(driver);
       sd.TlVerification();
        sd.setValues("standard_user", "secret_sauce");
        sd.SignIn();
        
        
    }
}
