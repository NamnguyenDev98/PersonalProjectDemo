package DemoQAPage.widgets;

import base.BasePage;
import org.openqa.selenium.By;
import java.util.List;
import org.openqa.selenium.WebElement;

public class AutoCompletePage extends BasePage {

    private By multipleInput = By.id("autoCompleteMultipleInput");
    private By singleInput = By.id("autoCompleteSingleInput");
    private By suggestions = By.cssSelector(".auto-complete__menu div");

    public void enterMultipleValue(String value) {
        set(multipleInput, value);
    }

    public void enterSingleValue(String value) {
        set(singleInput, value);
    }

    public boolean hasNoSuggestion() {
        List<WebElement> list = driver.findElements(suggestions);
        return list.isEmpty();
    }
}
