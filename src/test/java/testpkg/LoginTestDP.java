package testpkg;

import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import utilpkg.SauceDemoUtils;


public class LoginTestDP extends BaseClass{
	 @DataProvider(name = "loginData")
	    public Object[][] getData() throws IOException {
	        String path = "C:\\Users\\Hp\\OneDrive\\Desktop\\TESTING\\DataDrivenPgm\\DS.xlsx";
	        return SauceDemoUtils.getTestData(path, "Sheet1");
	    }

	    @Test(dataProvider = "loginData")
	    public void loginTest(String username, String password) throws IOException, InterruptedException {
	       
	        driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys(username);
	        driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys(password);
	        driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
	        Thread.sleep(5000);
	    }	        
}
