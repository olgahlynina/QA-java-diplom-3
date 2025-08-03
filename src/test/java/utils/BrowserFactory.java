package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserFactory {
    public static WebDriver createBrowser(String browserType) {
        switch (browserType.toLowerCase()) {
            case "yandex":
                return setupYandexDriver();
            case "chrome":
            default:
                return setupChromeDriver();
        }
    }

    private static WebDriver setupChromeDriver() {
        WebDriverManager.chromedriver().setup();
        return new ChromeDriver();
    }

    private static WebDriver setupYandexDriver() {
        WebDriverManager yandexManager = WebDriverManager.getInstance("yandexdriver");
        yandexManager.setup();

        ChromeOptions options = new ChromeOptions();
        options.setBinary("/Applications/Yandex.app/Contents/MacOS/Yandex");

        return new ChromeDriver(options);
    }
}
