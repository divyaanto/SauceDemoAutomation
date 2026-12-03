package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class HomePage {
	WebDriver driver;
	 
	 @FindBy(xpath="//*[@id=\"item_4_img_link\"]/img")
	 WebElement Product;
	 	  @FindBy(xpath="//*[@id=\"add-to-cart\"]") 
	 	    WebElement addtocart;
	 	 @FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a") 
	 	    WebElement cart;
	 	 
	 	    public HomePage(WebDriver driver) {
	 	        this.driver = driver;
	 	        PageFactory.initElements(driver, this);
	 	    }
	 	  
		    
	 	   public void homepage() {
	 		   driver.get("https://www.saucedemo.com/inventory.html");
	 	   }
	 		  
	 	   
	 	    public void TextVerification() throws InterruptedException {
	 	        String expTxt = "Products";
	 	        String actTxt = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
	 	        System.out.println("exp:"+expTxt);
	 	        System.out.println("act:"+actTxt);
	 	        Assert.assertEquals(expTxt, actTxt);
	 	        System.out.println("Text Verified");
	 	    }
	 	    public void ProductSelection() {
	 	    	Product.click();
	 	    }
	 	   
		   public void addProductToCart() {
		        addtocart.click();
}
		  
		  
	 	    }
	 	   
