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
    @DisplayName("Проверка разделов конструктора")
    @Description("Переключение между разделами: Булки, Соусы, Начинки")
    @Severity(SeverityLevel.NORMAL)
    void checkConstructorSectionsTest() {
        open("/");
        MainPage mainPage = new MainPage();
        ConstructorPage constructor = new ConstructorPage();

        mainPage.saucesSection.click();
        constructor.activeSection.shouldHave(text("Соусы"));

        mainPage.fillingsSection.click();
        constructor.activeSection.shouldHave(text("Начинки"));

        mainPage.bunsSection.click();
        constructor.activeSection.shouldHave(text("Булки"));
    }
}
