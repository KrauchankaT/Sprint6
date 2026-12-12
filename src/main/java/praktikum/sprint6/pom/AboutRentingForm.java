package praktikum.sprint6.pom;

import org.openqa.selenium.By;

public class AboutRentingForm {

    // Страница 'Про аренду'

    // Поле "Когда привезти самокат" + Календарь
    private By dateByWhichToBringTheScooter = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private final String calendarDayTemplate = "//div[contains(@class, 'react-datepicker__day')"
            + " and not(contains(@class, 'react-datepicker__day--outside-month'))"
            + " and not(contains(@class, 'react-datepicker__day--disabled'))"
            + " and text()='%s']";
    // Кнопка перехода к следующему месяцу в календаре
    private By nextMonthButton = By.xpath("//button[contains(@class, 'react-datepicker__navigation--next')]");

    // Поле "Срок аренды" + Выбор опции
    private By rentalPeriodDropdown = By.className("Dropdown-control");
    private final String rentalPeriodOptionTemplate = "//div[@class='Dropdown-menu']//div[@class='Dropdown-option' and text()='%s']";

    // Чекбоксы "Цвет самоката"
    private By checkboxBlack = By.id("black");
    private By checkboxGrey = By.id("grey");

    // Поле "Комментарий для курьера"
    private By commentForTheCourier = By.xpath("//input[@placeholder='Комментарий для курьера']");

    // Кнопка "Заказать" на странице "Про аренду"
    private By buttonOrder = By.xpath("//button[contains(@class, 'Button_Middle__') and normalize-space()='Заказать']");

    // Модальное окно "Хотите оформить заказ?"
    private By orderModalHeader = By.xpath("//div[contains(@class, 'Order_Modal')]//div[contains(@class, 'Order_ModalHeader') and contains(., 'Хотите оформить заказ?')]");
    // Кнопка "Да" в модальном окне подтверждения
    private By confirmButtonYes = By.xpath("//div[contains(@class, 'Order_Modal')]//button[normalize-space()='Да']");

    // Модальное окно "Заказ оформлен"
    private By orderCompletedModalHeader  = By.xpath("//div[contains(@class, 'Order_Modal')]//div[contains(@class, 'Order_ModalHeader') and contains(., 'Заказ оформлен')]");

    public By getDateByWhichToBringTheScooter() {
        return dateByWhichToBringTheScooter;
    }

    public By getRentalPeriodDropdown() {
        return rentalPeriodDropdown;
    }

    public By getRentalPeriodOption(String period) {
        return By.xpath(String.format(rentalPeriodOptionTemplate, period));
    }

    public By getCalendarDay(String day) {
        return By.xpath(String.format(calendarDayTemplate, day));
    }

    public By getCheckboxBlack() {
        return checkboxBlack;
    }

    public By getCheckboxGrey() {
        return checkboxGrey;
    }

    public By getCommentForTheCourier() {
        return commentForTheCourier;
    }

    public By getOrderModalHeader() {
        return orderModalHeader;
    }

    public By getConfirmButtonYes() {
        return confirmButtonYes;
    }

    public By getButtonOrder() {
        return buttonOrder;
    }

    public By getNextMonthButton() {
        return nextMonthButton;
    }

    public By getOrderCompletedModalHeader() {
        return orderCompletedModalHeader;
    }

}
