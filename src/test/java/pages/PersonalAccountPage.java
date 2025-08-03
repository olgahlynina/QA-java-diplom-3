
package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$x;

public class PersonalAccountPage {
    public SelenideElement
            logoutButton = $x("//button[text()='Выход']"),
            constructorLink = $x("//p[text()='Конструктор']"),
            profileLink = $x("//a[contains(@href, '/account/profile')]");
}