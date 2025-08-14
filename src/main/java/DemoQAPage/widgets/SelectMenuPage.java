package com.demoqa.pages.widgets;

import DemoQAPage.widgets.WidgetsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import static utilities.DropDownUtility.*;
import static utilities.JavaScriptUtility.*;

public class SelectMenuPage extends WidgetsPage {

    private By standardMultiSelect = By.id("cars");
    private By selectOneDropDown = By.id("selectOne");


    public void selectOneOption(String optionText) {
        scrollToElementJS(selectOneDropDown);
        click(selectOneDropDown);
        By optionLocator = By.xpath("//div[contains(@id,'react-select-3-option') and text()='" + optionText + "']");
        click(optionLocator);
    }

    public String getSelectedOneOption() {
        return find(By.xpath("//div[@id='selectOne']//div[contains(@class,'singleValue')]")).getText();
    }

    public void selectStandardMulti(String text) {
        scrollToElementJS(standardMultiSelect);
//    Select select = new Select(find(standardMultiSelect));
//    select.selectByVisibleText(text);
        selectByVisibleText(standardMultiSelect, text);
    }

    public void selectStandardMulti(int index) {
        scrollToElementJS(standardMultiSelect);
        selectByIndex(standardMultiSelect, index);
    }

    public void deselectStandardMulti(String value) {
        scrollToElementJS(standardMultiSelect);
        deselectByValue(standardMultiSelect, value);
    }

    public List<String> getAllSelectedStandardMultiOptions() {
        return getAllSelectedOptions(standardMultiSelect);
    }
}