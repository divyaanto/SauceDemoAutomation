package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Checkout {
	WebDriver driver;
	
	 
	 	 @FindBy(xpath="//*[@id=\"first-name\"]")
	 	 WebElement firstname;
	 	 @FindBy(xpath="//*[@id=\"last-name\"]")
	 	 WebElement lastname;
	 	 @FindBy(xpath="//*[@id=\"postal-code\"]")
	 	 WebElement pin;
	 	@FindBy(xpath="//*[@id=\"continue\"]")
	 	 WebElement ContinueBtn;
	 	@FindBy(xpath="//*[@id=\"finish\"]")
	 	 WebElement FinishBtn;
	 	    public Checkout(WebDriver driver) {
	 	        this.driver = driver;
	 	        PageFactory.initElements(driver, this);
	 	    }
	
	 		  
	 	   
	 	    public void TextVerification() throws InterruptedException {
	 	        String expTxt = "Checkout: Your Information";
	 	        String actTxt = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
	 	        System.out.println("exp:"+expTxt);
	 	        System.out.println("act:"+actTxt);
	 	        Assert.assertEquals(expTxt, actTxt);
	 	        System.out.println("Text Verified");
	 	    }
	 	   
	 	  
		   public void checkoutValues(String fname, String lname,String pincode) {
		 firstname.sendKeys(fname);
		        lastname.sendKeys(lname);
		        pin.sendKeys(pincode);
		        
		    }
		   public void contin() {
	 	    	ContinueBtn.click();
	 	    }
		   public void finalpr() {
	 	    	FinishBtn.click();
	 	    }
}

