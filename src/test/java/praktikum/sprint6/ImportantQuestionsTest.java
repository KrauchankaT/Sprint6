package praktikum.sprint6;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import praktikum.sprint6.pom.MainPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ImportantQuestionsTest {

    private WebDriver  webDriver;

    @BeforeEach
    public void setUp(){
        webDriver = new ChromeDriver();
    }

    @Test
    public void checkFirstQuestionOpensCorrectAnswer(){
        MainPage mainPage = new MainPage(webDriver);

        mainPage.open();
        mainPage.acceptCookies();
        mainPage.clickFirstQuestion();
        String actualAnswer = mainPage.getAnswer();

        String expectedAnswer = "Сутки — 400 рублей. Оплата курьеру — наличными или картой.";

        assertEquals(expectedAnswer, actualAnswer);

        webDriver.quit();

    }

    @AfterEach
    public void tearDown(){
        webDriver.quit();
    }

}
