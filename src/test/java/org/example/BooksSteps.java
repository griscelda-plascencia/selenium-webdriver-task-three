package org.example;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class BooksSteps {
    private WebDriver driver;
    private BooksPage booksPage;
    private List<WebElement> results;
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    @Given("I am on the books page")
    public void i_am_on_the_books_page() {
        driver = new ChromeDriver();
        driver.get("https://books-pwakit.appspot.com/");
        booksPage = new BooksPage(driver);
    }

    @When("I search for {string}")
    public void i_search_for(String bookName) {
        booksPage.searchBook(bookName);
    }

    @Then("I should see at least one result containing {string}")
    public void i_should_see_at_least_one_result_containing(String bookName) {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        results = wait.until(new ExpectedCondition<List<WebElement>>() {
            @Override
            public List<WebElement> apply(WebDriver driver) {
                List<WebElement> items = (List<WebElement>) js.executeScript(
                        "const bookApp = document.querySelector('book-app');" +
                                "const bookList = bookApp.shadowRoot.querySelector('book-list');" +
                                "if (!bookList) return null;" +
                                "const ul = bookList.shadowRoot.querySelector('ul');" +
                                "if (!ul) return null;" +
                                "const li = ul.querySelectorAll('li');" +
                                "return li.length > 0 ? Array.from(li) : null;"
                );
                return items;
            }
        });

        boolean found = false;
        for (WebElement result : results) {
            if (result.getText().toLowerCase().contains(bookName.toLowerCase())) {
                found = true;
                break;
            }
        }
        assertTrue(found, "No search result contains: " + bookName);
    }
}