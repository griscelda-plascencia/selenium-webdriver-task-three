package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.JavascriptExecutor;

public class BooksPage{
    WebDriver driver;
    WebDriverWait wait;
    JavascriptExecutor js;

    @FindBy(id = "input")
    private WebElement searchBoxInput;

    @FindBy(xpath = "//div[@class='icon']/svg")
    private WebElement searchButton;

    public BooksPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    private WebElement getSearchInput() {
        return (WebElement) js.executeScript(
                "return document.querySelector('book-app')" +
                        ".shadowRoot.querySelector('app-header app-toolbar book-input-decorator input')"
        );
    }

    private WebElement getSearchButton() {
        return (WebElement) js.executeScript(
                "return document.querySelector('book-app')" +
                        ".shadowRoot.querySelector('app-header app-toolbar book-input-decorator')" +
                        ".shadowRoot.querySelector('button#input-submit')"
        );
    }

    public void searchBook(String bookName) {
        WebElement input = getSearchInput();
        input.sendKeys(bookName);

        WebElement button = getSearchButton();
        button.click();
    }
}