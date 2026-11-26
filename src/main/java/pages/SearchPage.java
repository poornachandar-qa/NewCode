package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.ConfigReader;
import utils.WaitUtils;

public class SearchPage extends BasePage {
    private final By searchBox = By.cssSelector("input[placeholder*='Search'], input[title*='Search']");
    private final By searchSubmit = By.cssSelector("button[type='submit']");
    private final By resultsContainer = By.cssSelector("div[data-id], div._1AtVbE, main");
    private final By resultTitles = By.cssSelector("a[ aria-label], a[title], div[data-id] a");
    private final By closeOverlay = By.cssSelector("button[aria-label='Close'], ._2KpZ6l._2doB4z");

    public SearchPage(WebDriver driver) { super(driver); }

    public void openHome() {
        driver.get(ConfigReader.get("baseUrl"));
        dismissLoginOverlayIfPresent();
        waitForVisible(searchBox);
    }

    public void searchFor(String value) {
        dismissLoginOverlayIfPresent();
        type(searchBox, value);
        try {
            click(searchSubmit);
        } catch (RuntimeException submitButtonUnavailable) {
            submit(searchBox);
        }
        WaitUtils.wait(driver).until(d -> d.getCurrentUrl().toLowerCase().contains("search")
                || !d.findElements(resultsContainer).isEmpty());
        dismissLoginOverlayIfPresent();
    }

    public boolean hasResultsContainer() {
        return WaitUtils.wait(driver).until(d -> d.findElements(resultsContainer).stream()
                .anyMatch(WebElement::isDisplayed));
    }

    public int getResultCount() {
        List<WebElement> results = driver.findElements(resultTitles).stream()
                .filter(WebElement::isDisplayed).toList();
        return results.size();
    }

    public String getFirstResultTitle() {
        List<WebElement> results = driver.findElements(resultTitles).stream()
                .filter(WebElement::isDisplayed).toList();
        return results.isEmpty() ? "" : results.getFirst().getText().trim();
    }

    public void returnToHome() { openHome(); }

    private void dismissLoginOverlayIfPresent() {
        // Shopsy/Flipkart's sign-in modal is transient; close it only when its close control appears.
        try {
            WaitUtils.wait(driver).until(ExpectedConditions.elementToBeClickable(closeOverlay)).click();
        } catch (org.openqa.selenium.TimeoutException ignored) {
            // No overlay is present.
        }
    }
}
