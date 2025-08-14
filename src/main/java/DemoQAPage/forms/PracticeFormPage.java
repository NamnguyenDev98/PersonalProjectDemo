package DemoQAPage.forms;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import static utilities.JavaScriptUtility.*;

public class PracticeFormPage extends FormsPage {

    private By maleRadioButton = By.id("gender-radio-1");
    private By sportsHobbyCheckbox = By.id("hobbies-checkbox-1");
    private By readingHobbyCheckbox = By.id("hobbies-checkbox-2");
    private By musicHobbyCheckbox = By.id("hobbies-checkbox-3");

    public void clickMaleRadioButton() {
        scrollToElementJS(maleRadioButton);
        clickJS(maleRadioButton);
    }

    public boolean isMaleSelected() {
        return find(maleRadioButton).isSelected();
    }
    public void clickSportsCheckbox() {
        if (!find(sportsHobbyCheckbox).isSelected()) {
            scrollToElementJS(sportsHobbyCheckbox);
            clickJS(sportsHobbyCheckbox);
        }
    }

    public void clickReadingCheckbox() {
        if (!find(readingHobbyCheckbox).isSelected()) {
            scrollToElementJS(readingHobbyCheckbox);
            clickJS(readingHobbyCheckbox);
        }
    }

    public void clickMusicCheckbox() {
        if (!find(musicHobbyCheckbox).isSelected()) {
            scrollToElementJS(musicHobbyCheckbox);
            clickJS(musicHobbyCheckbox);
        }
    }

    public void unclickReadingCheckbox() {
        if (find(readingHobbyCheckbox).isSelected()) {
            scrollToElementJS(readingHobbyCheckbox);
            clickJS(readingHobbyCheckbox);
        }
    }

    public boolean isReadingSelected() {
        return find(readingHobbyCheckbox).isSelected();
    }

    // Click Submit
    public void clickSubmit() {
        clickJS(By.id("submit"));
    }

    // Warning require, check whether field has been red highlighted
    public boolean isFieldInvalid(By locator) {
        return (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].matches(':invalid')", driver.findElement(locator));
    }

}