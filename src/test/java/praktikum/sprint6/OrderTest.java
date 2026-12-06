package praktikum.sprint6;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import praktikum.sprint6.pom.AboutRentingForm;
import praktikum.sprint6.pom.MainPage;
import praktikum.sprint6.pom.OrderForm;
import praktikum.sprint6.steps.Steps;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest {

    private WebDriver webDriver;

    @BeforeEach
    public void setUp(){
        webDriver = WebDriverFactory.createDriver(System.getProperty("browser", "chrome"));
    }

    @Test
    public void makeOrderWithButtonAtTheTop(){
        MainPage mainPage = new MainPage();
        makeOrder(mainPage.getButtonOrderAtTheTop());
    }

    @Test
    public void makeOrderWithButtonAtTheBottom(){
        MainPage mainPage = new MainPage();
        makeOrder(mainPage.getButtonOrderAtTheBottom());
    }

    // Общий сценарий: отличается только кнопкой входа на форму заказа
    private void makeOrder(By entryButton) {
        MainPage mainPage = new MainPage();
        OrderForm orderForm = new OrderForm();
        AboutRentingForm aboutRentingForm = new AboutRentingForm();

        Steps steps = new Steps(webDriver);

        // Дата доставки — сегодня + 2 дня, чтобы день всегда был доступен для выбора
        LocalDate today = LocalDate.now();
        LocalDate targetDate = today.plusDays(2);

        steps.open(mainPage.getUrl())
                .acceptCookies(mainPage.getCookieButton())
                .click(entryButton)
                .enterText(orderForm.getInputName(), "Вася")
                .enterText(orderForm.getInputSurname(),"Тестов")
                .enterText(orderForm.getInputAddress(), "Москва")
                .selectOption(orderForm.getInputMetroStation(), orderForm.getMetroStationOption("Лубянка"))
                .enterPhone(orderForm.getInputPhone(), "+375 (29) 451-96-62")
                .click(orderForm.getButtonNext())
                .clickWhenClickable(aboutRentingForm.getDateByWhichToBringTheScooter());

        // Если целевая дата попадает на следующий месяц — переключаем календарь вперёд
        if (targetDate.getMonth() != today.getMonth()) {
            steps.clickWhenClickable(aboutRentingForm.getNextMonthButton());
        }

        steps.clickWhenClickable(aboutRentingForm.getCalendarDay(String.valueOf(targetDate.getDayOfMonth())))
                .selectOption(
                        aboutRentingForm.getRentalPeriodDropdown(),
                        aboutRentingForm.getRentalPeriodOption("трое суток"))
                .click(aboutRentingForm.getCheckboxBlack())
                .enterText(aboutRentingForm.getCommentForTheCourier(), "Привет. Это тест")
                .click(aboutRentingForm.getButtonOrder())
                .waitForVisibility(aboutRentingForm.getOrderModalHeader());

        // Проверка: открылась модалка подтверждения с нужным текстом
        String confirmModalText = steps.getText(aboutRentingForm.getOrderModalHeader());
        assertTrue(confirmModalText.contains("Хотите оформить заказ?"),
                "Неверный текст модального окна подтверждения: " + confirmModalText);

        steps.clickWhenClickable(aboutRentingForm.getConfirmButtonYes())
                .waitForVisibilityOrFail(aboutRentingForm.getOrderCompletedModalHeader(),
                        "Модальное окно «Заказ оформлен» не открылось");

        // Проверка: в финальной модалке текст "Заказ оформлен"
        String completedModalText = steps.getText(aboutRentingForm.getOrderCompletedModalHeader());
        assertTrue(completedModalText.contains("Заказ оформлен"),
                "Неверный текст финального модального окна: " + completedModalText);
    }

    @AfterEach
    public void tearDown(){
        webDriver.quit();
    }
}
