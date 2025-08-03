package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.*;
import utils.UserApi;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

@Epic("Навигация по приложению")
@Feature("Переходы между разделами")
public class NavigationTest extends BaseTest {
    private String email;
    private String password = "ValidPass123";
    private String name = "TestUser";
    private String accessToken;

    @BeforeEach
    void createUserAndLogin() {
        email = "test" + System.currentTimeMillis() + "@example.com";
        UserApi.createUser(email, password, name);
        accessToken = UserApi.getAccessToken(email, password);

        open("/login");
        new LoginPage().emailField.setValue(email);
        new LoginPage().passwordField.setValue(password);
        new LoginPage().loginButton.click();
        new MainPage().checkoutButton.shouldBe(visible);
    }

    @Test
    @DisplayName("Переход в личный кабинет")
    @Description("Проверка перехода в личный кабинет после авторизации")
    @Severity(SeverityLevel.CRITICAL)
    void goToPersonalAccountTest() {
        new MainPage().personalAccountLink.click();
        new PersonalAccountPage().profileLink.shouldBe(visible);
    }

    @Test
    @DisplayName("Переход в конструктор из личного кабинета")
    @Description("Проверка перехода в конструктор по клику на ссылку")
    @Severity(SeverityLevel.NORMAL)
    void goToConstructorFromAccountTest() {
        new MainPage().personalAccountLink.click();
        new PersonalAccountPage().constructorLink.click();
        new MainPage().checkoutButton.shouldBe(visible);
    }

    @Test
    @DisplayName("Переход по логотипу из личного кабинета")
    @Description("Проверка перехода на главную страницу по клику на логотип")
    @Severity(SeverityLevel.NORMAL)
    void goToMainPageViaLogoTest() {
        new MainPage().personalAccountLink.click();
        new MainPage().logo.click();
        new MainPage().checkoutButton.shouldBe(visible);
    }

    @Test
    @DisplayName("Выход из аккаунта")
    @Description("Проверка выхода из аккаунта через личный кабинет")
    @Severity(SeverityLevel.CRITICAL)
    void logoutTest() {
        MainPage mainPage = new MainPage();
        PersonalAccountPage accountPage = new PersonalAccountPage();

        mainPage.personalAccountLink.click();
        accountPage.logoutButton.shouldBe(visible, Duration.ofSeconds(20)).click();

        new LoginPage().emailField.shouldBe(visible);
    }

    @AfterEach
    void cleanUp() {
        if (accessToken != null) {
            sleep(500);
            UserApi.deleteUser(accessToken);
        }
    }
}