package praktikum.sprint6;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.By;
import praktikum.sprint6.pom.AboutRentingForm;
import praktikum.sprint6.pom.MainPage;
import praktikum.sprint6.pom.OrderForm;
import praktikum.sprint6.steps.Steps;

import java.time.LocalDate;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderTest extends BaseTest {

    @ParameterizedTest(name = "Заказ: {0}")
    @MethodSource("orderData")
    public void makeOrder(String caseName, OrderData data) {
        MainPage mainPage = new MainPage();
        OrderForm orderForm = new OrderForm();
        AboutRentingForm aboutRentingForm = new AboutRentingForm();

        Steps steps = new Steps(webDriver);

        // Дата доставки — сегодня + 2 дня, чтобы день всегда был доступен для выбора
        LocalDate today = LocalDate.now();
        LocalDate targetDate = today.plusDays(2);

        steps.open(mainPage.getUrl())
                .acceptCookies(mainPage.getCookieButton())
                .click(data.getEntryButton())
                .enterText(orderForm.getInputName(), data.getName())
                .enterText(orderForm.getInputSurname(), data.getSurname())
                .enterText(orderForm.getInputAddress(), data.getAddress())
                .selectOption(orderForm.getInputMetroStation(), orderForm.getMetroStationOption(data.getMetroStation()))
                .enterPhone(orderForm.getInputPhone(), data.getPhone())
                .click(orderForm.getButtonNext())
                .clickWhenClickable(aboutRentingForm.getDateByWhichToBringTheScooter());

        // Если целевая дата попадает на следующий месяц — переключаем календарь вперёд
        if (targetDate.getMonth() != today.getMonth()) {
            steps.clickWhenClickable(aboutRentingForm.getNextMonthButton());
        }

        steps.clickWhenClickable(aboutRentingForm.getCalendarDay(String.valueOf(targetDate.getDayOfMonth())))
                .selectOption(
                        aboutRentingForm.getRentalPeriodDropdown(),
                        aboutRentingForm.getRentalPeriodOption(data.getRentalPeriod()))
                .click(colorCheckbox(aboutRentingForm, data.getColor()))
                .enterText(aboutRentingForm.getCommentForTheCourier(), data.getComment())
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

    private static Stream<Arguments> orderData() {
        MainPage mainPage = new MainPage();

        // У каждой кнопки «Заказать» — свой набор данных
        return Stream.of(
                Arguments.of("кнопка в шапке", new OrderData(
                        "Вася", "Тестов", "Москва", "Лубянка",
                        "+375 (29) 451-96-62", "трое суток", "чёрный", "Привет. Это тест")
                        .withButton(mainPage.getButtonOrderAtTheTop())),
                Arguments.of("кнопка внизу", new OrderData(
                        "Петя", "Петров", "Москва", "Черкизовская",
                        "+79998887766", "сутки", "серый", "Позвонить за час до доставки")
                        .withButton(mainPage.getButtonOrderAtTheBottom()))
        );
    }

    // Чекбокс цвета самоката по значению из набора данных
    private By colorCheckbox(AboutRentingForm aboutRentingForm, String color) {
        return "серый".equals(color)
                ? aboutRentingForm.getCheckboxGrey()
                : aboutRentingForm.getCheckboxBlack();
    }

}
