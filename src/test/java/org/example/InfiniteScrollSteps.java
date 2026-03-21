package org.example;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import java.util.List;

public class InfiniteScrollSteps {
    private InfiniteScrollPage scrollPage;

    @Given("I am on the infinite scroll page")
    public void i_am_on_the_infinite_scroll_page() {
        WebDriver driver = SetUp.getDriver();
        driver.get("https://the-internet.herokuapp.com/infinite_scroll");
        scrollPage = new InfiniteScrollPage(driver);
    }

    @When("I scroll down {int} times using Actions and JavaScript")
    public void i_scroll_down_times(int times) throws InterruptedException {
        for (int i = 0; i < times; i++) {
            if (i % 2 == 0) {
                scrollPage.scrollWithActions();
            } else {
                scrollPage.scrollWithJS();
            }
            Thread.sleep(1000);
        }
    }

    @Then("I should see at least {int} paragraphs loaded")
    public void i_should_see_at_least_n_paragraphs_loaded(int n) {
        int count = scrollPage.getAllParagraphs().size();
        System.out.println("Paragraphs loaded: " + count);
        assert count >= n : "Expected at least " + n + " paragraphs, but got " + count;
    }

    @And("I print the text of the {int} most recent paragraphs")
    public void i_print_the_text_of_the_most_recent_paragraphs(int n) {
        List<String> recent = scrollPage.getMostRecentParagraphsText(n);
        System.out.println("Most recent " + n + " paragraphs:");
        for (String text : recent) {
            System.out.println(text);
        }
    }
}