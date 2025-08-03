package pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$x;

public class ConstructorPage {
    public SelenideElement activeSection = $x("//div[contains(@class, 'tab_tab_type_current')]");
}
