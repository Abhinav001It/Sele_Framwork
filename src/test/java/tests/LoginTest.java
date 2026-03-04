package tests;

import java.io.IOException;

import org.testng.annotations.*;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import pageObjects.LandingPage;
import pageObjects.LoginPage;
import pageObjects.MyAccount;
import resources.Base;
import utilities.ExtentReporter;

public class LoginTest extends Base {

    ExtentReports extent;
    ExtentTest test;

    
    @BeforeSuite
    public void setupReport() {
        extent = ExtentReporter.getExtentReport();
    }

    
    @BeforeMethod
    public void open() throws IOException {
        driver = intializeDriver();
        driver.get(prop.getProperty("url"));
    }


    @Test
    public void login() {

        test = extent.createTest("Login Test");

        LandingPage landingpage = new LandingPage(driver);
        landingpage.myAccountDropdown();
        landingpage.loginlink();

        LoginPage loginPage = new LoginPage(driver);

        String gmail = prop.getProperty("gmail");
        String password = prop.getProperty("Password");

        loginPage.EnterGmail(gmail);
        loginPage.EnterPassword(password);
        loginPage.ClickloginButton();

        MyAccount myAccount = new MyAccount(driver);
        myAccount.ClickForEditAccount();

        test.pass("Login test executed successfully");
    }

   
    @AfterMethod
    public void close() {
        driver.quit();
    }

    
    @AfterSuite
    public void tearDownReport() {
        extent.flush();
    }
}
	
		

