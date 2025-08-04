
package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class LoginPage {
    public SelenideElement
            emailField = $("input[name='name']"),
            passwordField = $("input[name='Пароль']"),
            loginButton = $x("//button[contains(text(),'Войти')]");
}