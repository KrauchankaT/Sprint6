package praktikum.sprint6.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderForm {

    //Страница "Для кого самокат"

    //Поле "Имя"
    private By inputName = By.xpath("//input[@placeholder='* Имя']");

    //Поле "Фамилия"
    private By inputSurname = By.xpath("//input[@placeholder='* Фамилия']");

    //Поле "Адрес"
    private By inputAddress = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");

    //Поле "Станция метро" + Список выбора станции метро
    private By inputMetroStation = By.xpath("//input[@placeholder='* Станция метро']");
    private final String metroStationOptionTemplate = "//*[normalize-space(text())='%s']";

    //Поле "Телефон"
    private By inputPhone = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");

    //Кнопка "Далее"
    private By buttonNext = By.xpath("//button[normalize-space()='Далее']");

    public By getInputName() {
        return inputName;
    }

    public By getInputSurname() {
        return inputSurname;
    }

    public By getInputAddress() {
        return inputAddress;
    }

    public By getInputMetroStation() {
        return inputMetroStation;
    }

    public By getMetroStationOption(String station) {
        return By.xpath(String.format(metroStationOptionTemplate, station));
    }

    public By getInputPhone() {
        return inputPhone;
    }

    public By getButtonNext() {
        return buttonNext;
    }
}
