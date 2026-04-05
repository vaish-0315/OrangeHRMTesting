package UITests.base;

import UITests.util.DriverFactory;
import org.apache.commons.lang3.builder.DiffResult;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public class base {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp(ITestResult result){

        System.out.println("Test Setup" + result.getTestClass().getName() + "."+ result);
        driver = DriverFactory.intializeWebDriver("Chrome");
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

    }

    @AfterMethod
    public void tearDown(ITestResult result){

        System.out.println("Test Teardown" + result.getTestClass().getName() + "."+ result);
        if(driver!=null){
            driver.quit();
        }
    }

}
