package praktikum.sprint6;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

// Общее начало и конец для всех тестов
public abstract class BaseTest {

    protected WebDriver webDriver;

    @BeforeEach
    public void setUp(){
        webDriver = WebDriverFactory.createDriver(System.getProperty("browser", "chrome"));
    }

    @AfterEach
    public void tearDown(){
        webDriver.quit();
    }
}
