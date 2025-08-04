package tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import utils.BrowserFactory;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;

public class BaseTest {
    protected String browserType = System.getProperty("browser", "chrome");
    protected String baseUrl = "https://stellarburgers.nomoreparties.site";

    @BeforeEach
    @Step("Настройка браузера: {browserType}")
    public void setUp() {
        Configuration.baseUrl = baseUrl;
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        Configuration.pageLoadTimeout = 30000;
        Configuration.holdBrowserOpen = false;
        WebDriverRunner.setWebDriver(BrowserFactory.createBrowser(browserType));
        System.setProperty("allure.results.directory", "target/allure-results");
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true)
                .includeSelenideSteps(true));
    }

    @AfterEach
    @Step("Закрытие браузера")
    public void tearDown() {
        WebDriverRunner.closeWebDriver();
    }
}