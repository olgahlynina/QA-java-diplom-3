package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$x;

public class RegistrationPage {
    public SelenideElement
            nameField = $x("//fieldset[1]//input"),
            emailField = $x("//fieldset[2]//input"),
            passwordField = $x("//fieldset[3]//input"),
            registerButton = $x("//button[text()='Зарегистрироваться']"),
            passwordError = $x("//fieldset[3]//p[contains(@class,'input__error')]"),
            loginLink = $x("//a[text()='Войти']");
}
