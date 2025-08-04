package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {
    public SelenideElement
            loginButton = $x("//button[contains(text(), 'Войти в аккаунт')]"),
            personalAccountLink = $x("//p[text()='Личный Кабинет']"),
            logo = $x("//div[contains(@class, 'AppHeader_header__logo')]"),
            bunsSection = $x("//span[text()='Булки']/parent::div"),
            saucesSection = $x("//span[text()='Соусы']/parent::div"),
            fillingsSection = $x("//span[text()='Начинки']/parent::div"),
            checkoutButton = $x("//button[contains(text(), 'Оформить заказ')]");
}
