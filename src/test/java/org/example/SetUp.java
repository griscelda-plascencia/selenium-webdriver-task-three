package org.example;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SetUp {
    // Thread-safe WebDriver for parallel execution
    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driver.get();
    }

    @Before
    public void setUp() {
        // You can pass the browser type via system property or environment variable
        String browser = System.getProperty("browser", "chrome");
        WebDriver drv;
        switch (browser.toLowerCase()) {
            case "firefox":
                drv = new FirefoxDriver();
                break;
            case "edge":
                drv = new EdgeDriver();
                break;
            case "chrome":
            default:
                drv = new ChromeDriver();
                break;
        }
        drv.manage().window().maximize();
        driver.set(drv);
    }

    @After
    public void tearDown() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}