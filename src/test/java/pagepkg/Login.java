package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Login {
	 WebDriver driver;

	 @FindBy(xpath="//*[@id=\"user-name\"]")
	 WebElement UserName;
	 	  @FindBy(xpath="//*[@id=\"password\"]") 
	 	    WebElement Pswd;
	 	 @FindBy(xpath="//*[@id=\"login-button\"]") 
	 	    WebElement LoginBtn;	    
	 	    public Login(WebDriver driver) {
	 	        this.driver = driver;
	 	        PageFactory.initElements(driver, this);
	 	    }
	 	   
	 	    public void TlVerification() throws InterruptedException {
	 	        String expTtl = "Swag Labs";
	 	        String actTtl = driver.getTitle();
	 	        System.out.println("exp:"+expTtl);
	 	        System.out.println("act:"+actTtl);
	 	        Assert.assertEquals(expTtl, actTtl);
	 	        System.out.println("Title Verified");
	 	    }
	 	   public void setValues(String name, String password) {
		        UserName.sendKeys(name);
		        Pswd.sendKeys(password);
		    }
		   public void SignIn() {
		        
		       LoginBtn.click();
		       System.out.println(driver.getCurrentUrl());
		    }
}
