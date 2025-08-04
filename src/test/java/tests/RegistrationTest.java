package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.*;
import utils.UserApi;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

@Epic("Регистрация пользователя")
@Feature("Функционал регистрации")
public class RegistrationTest extends BaseTest {
    private String email;
    private String password = "ValidPass123";
    private String name = "TestUser";
    private String accessToken;

    @BeforeEach
    void generateTestData() {
        email = "test" + System.currentTimeMillis() + "@example.com";
    }

    @Test
    @DisplayName("Успешная регистрация")
    @Description("Проверка успешной регистрации нового пользователя")
    @Severity(SeverityLevel.BLOCKER)
    void successfulRegistrationTest() {
        open("/register");

        RegistrationPage registrationPage = new RegistrationPage();
        registrationPage.nameField.setValue(name);
        registrationPage.emailField.setValue(email);
        registrationPage.passwordField.setValue(password);
        registrationPage.registerButton.click();

        new LoginPage().emailField.shouldBe(visible);

        accessToken = UserApi.getAccessToken(email, password);
    }

    @Test
    @DisplayName("Ошибка при некорректном пароле")
    @Description("Проверка отображения ошибки при вводе пароля менее 6 символов")
    @Severity(SeverityLevel.CRITICAL)
    void invalidPasswordRegistrationTest() {
        open("/register");

        RegistrationPage registrationPage = new RegistrationPage();
        registrationPage.nameField.setValue(name);
        registrationPage.emailField.setValue(email);
        registrationPage.passwordField.setValue("123");
        registrationPage.registerButton.click();

        registrationPage.passwordError.shouldHave(text("Некорректный пароль"));
    }

    @AfterEach
    void cleanUp() {
        if (accessToken != null) {
            sleep(500);
            UserApi.deleteUser(accessToken);
        }
    }
}