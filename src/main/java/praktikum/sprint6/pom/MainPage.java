package praktikum.sprint6.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver webDriver;
    private String url = "https://qa-scooter.education-services.ru/";

    private final By cookieButton = By.id("rcc-confirm-button");

    private By firstQuestion = By.id("accordion__heading-0");
    private By firstAnswer = By.id("accordion__panel-0");

    public MainPage(WebDriver webDriver){
        this.webDriver = webDriver;
    }
    public void open() {
        webDriver.get(url);
    }

    public void clickFirstQuestion(){
        webDriver.findElement(firstQuestion).click();
    }

    public String getAnswer(){
        new WebDriverWait(webDriver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(firstAnswer));
        String actualFirstAnswer = webDriver.findElement(firstAnswer).getText();
        return actualFirstAnswer;
    }

        public void acceptCookies() {
        webDriver.findElement(cookieButton).click();
    }

}
