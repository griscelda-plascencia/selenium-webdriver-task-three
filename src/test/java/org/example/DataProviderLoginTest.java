package org.example;

import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DataProviderLoginTest {

    private LoginPage loginPage;

    @DataProvider(name = "loginData", parallel = true)
    public Object[][] loginData() {
        return new Object[][] {
                {"tomsmith", "SuperSecretPassword!", "success"},
                {"user2", "pass2", "failure"}
        };
    }

    @Test(dataProvider = "loginData")
    public void testLogin(String username, String password, String expectedResult) {
        WebDriver driver = SetUp.getDriver();
        driver.get("https://the-internet.herokuapp.com/login");
        loginPage = new LoginPage(driver);

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        if ("success".equals(expectedResult)) {
            assertTrue(loginPage.getSuccessMessage().contains("You logged into a secure area!"),
                    "Expected success message not found!");
        } else {
            assertTrue(loginPage.getErrorMessage().contains("Your username is invalid!") ||
                            loginPage.getErrorMessage().contains("Your password is invalid!"),
                    "Expected error message not found!");
        }


        driver.quit();
    }
}