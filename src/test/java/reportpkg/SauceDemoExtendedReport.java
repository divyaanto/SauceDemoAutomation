package reportpkg;

import java.io.IOException;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.Addtocart;
import pagepkg.Checkout;
import pagepkg.HomePage;
import pagepkg.Login;
import testpkg.LoginTestDP;

public class SauceDemoExtendedReport {
	WebDriver driver;
	 
    ExtentSparkReporter reporter;
    ExtentTest test;
    ExtentReports extent;

    String baseUrl = "https://www.saucedemo.com/";

    @BeforeTest
    public void extentReport() {
        reporter = new ExtentSparkReporter("./Reports/SauceDemoreport1.html");
        reporter.config().setDocumentTitle("SauceDemo Automation report");
        reporter.config().setReportName("E2E test");
        reporter.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("host name", "local host");
        extent.setSystemInfo("os", "windows11");
        extent.setSystemInfo("tester name", "Divya Tressa Anto");
        extent.setSystemInfo("browser name", "chrome");

        driver = new ChromeDriver();
    }

    @BeforeMethod
    public void befmtd() {
        driver.get(baseUrl);
    }
    
    @Test(dataProvider = "loginData",dataProviderClass = LoginTestDP.class)
	 public void chechoutcomplete(String username,String password) throws InterruptedException {
    	test=extent.createTest("SauceDemo Checkout Complete Test");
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
      Checkout sd2 =new Checkout(driver);
      sd2.TextVerification();
       sd2.checkoutValues("Divya", "Anto", "686575");
       sd2.contin();
       sd2.finalpr();
    }

    @AfterTest
    public void tearDown() {
        extent.flush();
    }

@AfterMethod
public void browserClose(ITestResult result) throws IOException {
if (result.getStatus() == ITestResult.FAILURE) {
    test.log(Status.FAIL, "test case failed is " + result.getName());
    test.log(Status.FAIL, "test case failed is " + result.getThrowable());
} else if (result.getStatus() == ITestResult.SKIP) {
    test.log(Status.SKIP, "test case skipped is " + result.getName());
} else if (result.getStatus() == ITestResult.SUCCESS) {
    test.log(Status.PASS, "test case passed is " + result.getName());
}
}
}

