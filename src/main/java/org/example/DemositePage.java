package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DemositePage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//img[contains(@src,'Toolsqa')]")
    private WebElement pageTitle;

    @FindBy(id = "addNewRecordButton")
    private WebElement addButton;

    @FindBy(id = "firstName")
    private WebElement firstNameField;

    @FindBy(id = "lastName")
    private WebElement lastNameField;

    @FindBy(id = "userEmail")
    private WebElement userEmailField;

    @FindBy(id = "age")
    private WebElement ageField;

    @FindBy(id = "salary")
    private WebElement salaryField;

    @FindBy(id = "department")
    private WebElement departmentField;

    @FindBy(id = "submit")
    private WebElement submitButton;

    @FindBy(xpath = "//table[contains(@class, 'table')]")
    private WebElement table;

    public DemositePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    public boolean isPageTitleDisplayed() {
        return wait.until(ExpectedConditions.visibilityOf(pageTitle)).isDisplayed();
    }

    public void clickOnAddButton() {
        wait.until(ExpectedConditions.visibilityOf(addButton)).click();
    }

    public void fillFirstNameField(String firstName) {
        wait.until(ExpectedConditions.visibilityOf(firstNameField)).sendKeys(firstName);
    }

    public void fillLastNameField(String lastName) {
        wait.until(ExpectedConditions.visibilityOf(lastNameField)).sendKeys(lastName);
    }

    public void fillEmailField(String email) {
        wait.until(ExpectedConditions.visibilityOf(userEmailField)).sendKeys(email);
    }

    public void fillAgeField(String age) {
        wait.until(ExpectedConditions.visibilityOf(ageField)).sendKeys(age);
    }

    public void fillSalaryField(String salary) {
        wait.until(ExpectedConditions.visibilityOf(salaryField)).sendKeys(salary);
    }

    public void fillDepartmentField(String department) {
        wait.until(ExpectedConditions.visibilityOf(departmentField)).sendKeys(department);
    }

    public void clickOnSubmitButton() {
        submitButton.click();
    }

    public boolean isLastRowDisplayed(String firstName, String department) {
        wait.until(ExpectedConditions.invisibilityOf(departmentField));
        List<WebElement> rows = driver.findElements(By.xpath("//table[contains(@class, 'table')]/tbody/tr"));
        WebElement rowToBeValidated = rows.get(rows.size()-1);

        return rowToBeValidated.getText().contains(firstName)
                && rowToBeValidated.getText().contains(department);
    }

}
