package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.*;
import utils.UserApi;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

@Epic("Авторизация пользователя")
@Feature("Функционал входа в систему")
public class LoginTest extends BaseTest {
    private String email;
    private String password = "ValidPass123";
    private String name = "TestUser";
    private String accessToken;

    @BeforeEach
    void createUser() {
        email = "test" + System.currentTimeMillis() + "@example.com";
        UserApi.createUser(email, password, name);
    }

    @Test
    @DisplayName("Вход через кнопку 'Войти в аккаунт'")
    @Description("Проверка входа через кнопку на главной странице")
    @Severity(SeverityLevel.CRITICAL)
    void loginViaMainPageButtonTest() {
        open("/");
        new MainPage().loginButton.click();
        performLogin();
    }

    @Test
    @DisplayName("Вход через 'Личный кабинет'")
    @Description("Проверка входа через кнопку личного кабинета")
    @Severity(SeverityLevel.CRITICAL)
    void loginViaPersonalAccountLinkTest() {
        open("/");
        new MainPage().personalAccountLink.click();
        performLogin();
    }

    @Test
    @DisplayName("Вход через форму регистрации")
    @Description("Проверка входа через ссылку в форме регистрации")
    @Severity(SeverityLevel.NORMAL)
    void loginViaRegistrationFormTest() {
        open("/register");
        new RegistrationPage().loginLink.click();
        performLogin();
    }

    @Test
    @DisplayName("Вход через форму восстановления пароля")
    @Description("Проверка входа через ссылку в форме восстановления пароля")
    @Severity(SeverityLevel.NORMAL)
    void loginViaPasswordRecoveryFormTest() {
        open("/forgot-password");
        new ForgotPasswordPage().loginLink.click();
        performLogin();
    }

    @Step("Выполнить вход с email: {email} и паролем: {password}")
    private void performLogin() {
        LoginPage loginPage = new LoginPage();
        loginPage.emailField.shouldBe(visible).setValue(email);
        loginPage.passwordField.shouldBe(visible).setValue(password);
        loginPage.loginButton.shouldBe(enabled).click();

        new MainPage().checkoutButton.shouldBe(visible);
    }

    @AfterEach
    void cleanUp() {
        if (accessToken == null) {
            accessToken = UserApi.getAccessToken(email, password);
        }

        if (accessToken != null) {
            sleep(500);
            UserApi.deleteUser(accessToken);
        }
    }
}
