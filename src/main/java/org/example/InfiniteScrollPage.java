package org.example;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import java.util.List;
import java.util.stream.Collectors;

public class InfiniteScrollPage {
    private WebDriver driver;
    private Actions actions;
    private JavascriptExecutor js;

    public InfiniteScrollPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
    }

    public void scrollWithActions() {
        actions.sendKeys(Keys.PAGE_DOWN).perform();
    }

    public void scrollWithJS() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public List<WebElement> getAllParagraphs() {
        return driver.findElements(By.cssSelector(".jscroll-added p"));
    }

    public List<String> getMostRecentParagraphsText(int n) {
        List<WebElement> paragraphs = getAllParagraphs();
        int size = paragraphs.size();
        return paragraphs.stream()
                .skip(Math.max(0, size - n))
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }
}