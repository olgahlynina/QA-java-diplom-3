package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import pages.*;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

@Epic("Конструктор бургеров")
@Feature("Выбор ингредиентов")
public class ConstructorTest extends BaseTest {

    @Test
    @DisplayName("Проверка перехода в раздел 'Соусы'")
    @Description("Должен активироваться раздел 'Соусы' при клике")
    @Severity(SeverityLevel.NORMAL)
    void saucesSectionShouldBeActiveTest() {
        open("/");
        MainPage mainPage = new MainPage();
        ConstructorPage constructor = new ConstructorPage();

        mainPage.saucesSection.click();
        constructor.activeSection.shouldHave(text("Соусы"));
    }

    @Test
    @DisplayName("Проверка перехода в раздел 'Начинки'")
    @Description("Должен активироваться раздел 'Начинки' при клике")
    @Severity(SeverityLevel.NORMAL)
    void fillingsSectionShouldBeActiveTest() {
        open("/");
        MainPage mainPage = new MainPage();
        ConstructorPage constructor = new ConstructorPage();

        mainPage.fillingsSection.click();
        constructor.activeSection.shouldHave(text("Начинки"));
    }

    @Test
    @DisplayName("Проверка перехода в раздел 'Булки'")
    @Description("Должен активироваться раздел 'Булки' при клике")
    @Severity(SeverityLevel.NORMAL)
    void bunsSectionShouldBeActiveTest() {
        open("/");
        MainPage mainPage = new MainPage();
        ConstructorPage constructor = new ConstructorPage();
        mainPage.saucesSection.click();
        mainPage.bunsSection.click();
        constructor.activeSection.shouldHave(text("Булки"));
    }
}
