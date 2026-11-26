package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.WaitUtils;

public abstract class BasePage {
    protected final WebDriver driver;

    protected BasePage(WebDriver driver) { this.driver = driver; }

    protected WebElement waitForVisible(By locator) {
        return WaitUtils.wait(driver).until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        WaitUtils.wait(driver).until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String value) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(value);
    }

    protected String getText(By locator) { return waitForVisible(locator).getText().trim(); }

    protected void submit(By locator) { waitForVisible(locator).sendKeys(Keys.ENTER); }
}
