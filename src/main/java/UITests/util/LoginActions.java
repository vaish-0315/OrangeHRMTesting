package UITests.util;

import UITests.pages.LoginPage;
import org.openqa.selenium.WebDriver;

public class LoginActions extends LoginPage {
    private WebDriver driver;
    LoginPage loginPage;

    public LoginActions(WebDriver driver){
        super(driver);
        this.driver = driver;
        loginPage = new LoginPage(driver);
    }
}
