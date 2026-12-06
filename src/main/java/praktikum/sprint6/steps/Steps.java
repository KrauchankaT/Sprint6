package praktikum.sprint6.steps;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Steps {

    private final WebDriver webDriver;

    public Steps(WebDriver webDriver) {
        this.webDriver = webDriver;
    }

    public Steps open(String url){
        webDriver.get(url);
        return  this;
    }

    public Steps click(By element){
        webDriver.findElement(element).click();
        return this;
    }

    public Steps enterText(By element, String text){
        webDriver.findElement(element).sendKeys(text);
        return this;
    }

    public Steps enterPhone(By element, String phoneNumber) {
        // В поле телефона допустимы только цифры — отбрасываем всё остальное
        webDriver.findElement(element).sendKeys(phoneNumber.replaceAll("\\D", ""));
        return this;
    }

    public Steps acceptCookies(By cookieButton) {
        webDriver.findElement(cookieButton).click();
        return this;
    }

    public Steps clickWhenClickable(By element) {
        new WebDriverWait(webDriver, Duration.ofSeconds(5))
                .until(ExpectedConditions.elementToBeClickable(element))
                .click();
        return this;
    }

    public Steps selectOption(By dropdown, By option) {
        clickWhenClickable(dropdown);
        clickWhenClickable(option);
        return this;
    }

    public Steps waitForVisibility(By element) {
    new WebDriverWait(webDriver, Duration.ofSeconds(5))
        .until(ExpectedConditions.visibilityOfElementLocated(element));
        return this;
    }

    public Steps waitForVisibilityOrFail(By element, String errorMessage) {
     try {
            waitForVisibility(element);
            } catch (TimeoutException e) {
            throw new AssertionError(errorMessage, e);
          }
         return this;

     }
    public String getAnswer(By element) {
        return getText(element);
    }

    public String getText(By element) {
        new WebDriverWait(webDriver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(element));
        return webDriver.findElement(element).getText();
    }
}
