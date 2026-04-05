package UITests.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage {

    private WebDriver driver;

    @FindBy(name="username")
    private WebElement usernameTextbox;

    @FindBy(name="password")
    private WebElement passwordTextbox;

    @FindBy(xpath="//button")
    private WebElement submitButton;

    public LoginPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    public LoginPage enterUsername(){
        enterText(usernameTextbox, "Admin");
        return this;
    }

    public LoginPage enterPassword(){
        enterText(passwordTextbox, "admin123");
        return this;
    }

    public LoginPage submitButton(){
        clickButton(submitButton);
        return this;
        //testing
    }
}
