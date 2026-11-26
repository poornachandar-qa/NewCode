package base;

import org.openqa.selenium.WebDriver;

public final class DriverManager {
    private static WebDriver driver;

    private DriverManager() { }

    public static synchronized void setDriver(WebDriver webDriver) {
        if (driver != null) throw new IllegalStateException("The suite WebDriver is already initialized");
        driver = webDriver;
    }

    public static synchronized WebDriver getDriver() {
        if (driver == null) throw new IllegalStateException("The suite WebDriver has not been initialized");
        return driver;
    }

    public static synchronized void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
