package ui.tests;

import UITests.base.base;
import UITests.pages.LoginPage;
import UITests.util.LoginActions;
import org.testng.annotations.Test;

public class LoginTests extends base {

    @Test
    public void verifyLogin(){
        LoginActions loginActions = new LoginActions(driver);
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterPassword().enterPassword().submitButton();
    }
}
