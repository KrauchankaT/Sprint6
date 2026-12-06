package praktikum.sprint6.pom;

import org.openqa.selenium.By;

public class MainPage {

    // Главная страница
    private String url = "https://qa-scooter.education-services.ru/";

    //Кнопка "да все привыкли" (для закрытия плашки о куках)
    private By cookieButton = By.id("rcc-confirm-button");

    //Отдел "Вопросы о важном": Вопрос + Ответ
    private By Question = By.id("accordion__heading-0");
    private By Answer = By.id("accordion__panel-0");

    // Кнопка "Заказать" вверху страницы
    private By buttonOrderAtTheTop = By.xpath("//div[contains(@class, 'Header_Header__')]//button[normalize-space()='Заказать']");
    // Кнопка "Заказать" внизу страницы
    private By buttonOrderAtTheBottom = By.xpath("(//button[normalize-space()='Заказать'])[last()]");

    public String getUrl() {
        return url;
    }

    public By getCookieButton() {
        return cookieButton;
    }

    public By getQuestion(int index) {
        return By.id("accordion__heading-" + index);
    }

    public By getAnswerPanel(int index) {
        return By.id("accordion__panel-" + index);
    }

    public By getButtonOrderAtTheTop() {
        return buttonOrderAtTheTop;
    }

    public By getButtonOrderAtTheBottom() {
        return buttonOrderAtTheBottom;
    }

}
