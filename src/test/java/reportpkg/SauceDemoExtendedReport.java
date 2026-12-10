package reportpkg;

import java.io.IOException;
import java.time.Duration;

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
        driver.get(baseUrl);
    }

    @BeforeMethod
    public void befmtd() {
        
        test=extent.createTest("saucedemo Complete Test");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        driver.manage().window().maximize();
    }
    @Test(priority = 1, dataProvider = "loginData", dataProviderClass = LoginTestDP.class)
    public void login(String username, String password) throws InterruptedException {
        Login sd = new Login(driver);
        sd.setValues(username, password);
        sd.SignIn();
    }

    @Test(priority = 2)
    public void openHomePage() {
        HomePage sdd = new HomePage(driver);
        sdd.homepage();
    }

    @Test(priority = 3)
    public void verifyHomePageText() throws InterruptedException {
        HomePage sdd = new HomePage(driver);
        sdd.TextVerification();;
    }

    @Test(priority = 4)
    public void selectProduct() {
        HomePage sdd = new HomePage(driver);
        sdd.ProductSelection();
    }

    @Test(priority = 5)
    public void addProductToCart() {
        HomePage sdd = new HomePage(driver);
        sdd.addProductToCart();
    }

    @Test(priority = 6)
    public void openCart() {
        Addtocart sd1 = new Addtocart(driver);
        sd1.opencart();
    }

    @Test(priority = 7)
    public void verifyCartText() throws InterruptedException {
        Addtocart sd1 = new Addtocart(driver);
        sd1.cartTextVerification();
    }

    @Test(priority = 8)
    public void clickCheckout() {
        Addtocart sd1 = new Addtocart(driver);
        sd1.clickCheckout();
    }

    @Test(priority = 9)
    public void verifyCheckoutText() throws InterruptedException {
        Checkout sd2 = new Checkout(driver);
        sd2.TextVerification();
    }

    @Test(priority = 10)
    public void enterCheckoutValues() {
        Checkout sd2 = new Checkout(driver);
        sd2.checkoutValues("Divya", "Anto", "686575");
    }

    @Test(priority = 11)
    public void continueCheckout() {
        Checkout sd2 = new Checkout(driver);
        sd2.contin();
    }

    @Test(priority = 12)
    public void finishCheckout() {
        Checkout sd2 = new Checkout(driver);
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

