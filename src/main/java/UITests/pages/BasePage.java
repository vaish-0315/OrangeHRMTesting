package UITests.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    protected WebDriver driver;


    public BasePage(WebDriver driver){
        this.driver = driver;

    }

    public void enterText(WebElement locator, String text){
        locator.sendKeys(text);
    }

    public void clickButton(WebElement locator){
        locator.click();
    }
}
