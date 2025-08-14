package DemoQAPage.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class WebTablesPage extends ElementsPage {
     //Edit button
    private By registrationAgeField = By.id("age");
    private By submitButton = By.id("submit");

    public void clickEdit(String email) {
        By edit = By.xpath("//div[text()='"+ email +"']//following::span[@title='Edit']");
        click(edit);
    }

    public void setAge(String age) {
        set(registrationAgeField, age);
    }

    public void clickSubmitButton() {
        click(submitButton);
    }

    public String getTableAge(String email) {
        By tableAge = By.xpath("//div[text()='"+ email +"']//preceding::div[1]");
        return find(tableAge).getText();
    }
    //Add button
    public void clickAddButton() {
        driver.findElement(By.id("addNewRecordButton")).click();
    }

    public void setFirstName(String firstName) {
        driver.findElement(By.id("firstName")).clear();
        driver.findElement(By.id("firstName")).sendKeys(firstName);
    }

    public void setLastName(String lastName) {
        driver.findElement(By.id("lastName")).clear();
        driver.findElement(By.id("lastName")).sendKeys(lastName);
    }

    public void setEmail(String email) {
        driver.findElement(By.id("userEmail")).clear();
        driver.findElement(By.id("userEmail")).sendKeys(email);
    }

    public void setSalary(String salary) {
        driver.findElement(By.id("salary")).clear();
        driver.findElement(By.id("salary")).sendKeys(salary);
    }

    public void setDepartment(String department) {
        driver.findElement(By.id("department")).clear();
        driver.findElement(By.id("department")).sendKeys(department);
    }

    public void clickSubmit() {
        driver.findElement(By.id("submit")).click();
    }

    public boolean isEmailErrorDisplayed() {
        WebElement emailField = driver.findElement(By.id("userEmail"));
        String classAttr = emailField.getAttribute("class");
        return classAttr.contains("field-error") || !emailField.getCssValue("border-color").isEmpty();
    }
    //Delete record
    public boolean isRecordPresent(String email) {
        return driver.findElements(By.xpath("//div[@class='rt-td' and text()='" + email + "']")).size() > 0;
    }

    public void deleteRecordByEmail(String email) {
        WebElement deleteBtn = driver.findElement(
                By.xpath("//div[@class='rt-td' and text()='" + email + "']/following-sibling::div//span[@title='Delete']")
        );
        deleteBtn.click();
    }
}