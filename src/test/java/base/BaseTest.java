package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import utils.ConfigReader;

public abstract class BaseTest {
    @BeforeSuite(alwaysRun = true)
    public void startSuiteBrowser() {
        if (!"chrome".equalsIgnoreCase(ConfigReader.get("browser"))) {
            throw new IllegalArgumentException("This framework currently supports Chrome only");
        }
        ChromeOptions options = new ChromeOptions();
        if (ConfigReader.getBoolean("headless", false)) options.addArguments("--headless=new");
        options.addArguments("--disable-notifications", "--start-maximized");
        WebDriver driver = new ChromeDriver(options); // Selenium Manager resolves the driver.
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ZERO);
        DriverManager.setDriver(driver);
    }

    @AfterSuite(alwaysRun = true)
    public void stopSuiteBrowser() { DriverManager.quitDriver(); }
}
