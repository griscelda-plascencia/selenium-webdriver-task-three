package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class WebTablesDependencyTest {
    WebDriver driver;
    DemositePage demositePage;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        demositePage = new DemositePage(driver);
    }

    @Test
    public void shouldPageTitleBeDisplayed() {

        driver.get("https://demoqa.com/webtables");

        Assert.assertTrue(demositePage.isPageTitleDisplayed());
    }

    @Test(dependsOnMethods = "shouldPageTitleBeDisplayed")
    public void shouldAddAndItemInTable() {
        demositePage.clickOnAddButton();
        demositePage.fillFirstNameField("Dummy Name");
        demositePage.fillLastNameField("Dummy LastName");
        demositePage.fillEmailField("dummy@email.com");
        demositePage.fillAgeField("29");
        demositePage.fillSalaryField("95000");
        demositePage.fillDepartmentField("Electronics");
        demositePage.clickOnSubmitButton();
    }

    @Test(dependsOnMethods = {"shouldPageTitleBeDisplayed", "shouldAddAndItemInTable"})
    public void shouldTableContainsLatestItem() {
        Assert.assertTrue(demositePage.isLastRowDisplayed("Dummy Name", "Electronics"));
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
