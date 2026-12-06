package praktikum.sprint6;

import org.openqa.selenium.By;

// Набор данных для заполнения формы заказа
public class OrderData {

    private final String name;
    private final String surname;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final String rentalPeriod;
    private final String color;
    private final String comment;
    private final By entryButton;

    OrderData(String name, String surname, String address, String metroStation,
              String phone, String rentalPeriod, String color, String comment) {
        this(name, surname, address, metroStation, phone, rentalPeriod, color, comment, null);
    }

    private OrderData(String name, String surname, String address, String metroStation,
                      String phone, String rentalPeriod, String color, String comment, By entryButton) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.rentalPeriod = rentalPeriod;
        this.color = color;
        this.comment = comment;
        this.entryButton = entryButton;
    }

    // Копия набора данных с другой кнопкой входа в форму заказа
    OrderData withButton(By entryButton) {
        return new OrderData(name, surname, address, metroStation, phone,
                rentalPeriod, color, comment, entryButton);
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getAddress() {
        return address;
    }

    public String getMetroStation() {
        return metroStation;
    }

    public String getPhone() {
        return phone;
    }

    public String getRentalPeriod() {
        return rentalPeriod;
    }

    public String getColor() {
        return color;
    }

    public String getComment() {
        return comment;
    }

    public By getEntryButton() {
        return entryButton;
    }
}
