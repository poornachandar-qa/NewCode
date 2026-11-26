package tests;

import base.BaseTest;
import base.DriverManager;
import dataproviders.SearchDataProvider;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.SearchPage;

public class SearchTest extends BaseTest {
    private final SearchPage searchPage = new SearchPage(DriverManager.getDriver());

    @Test(dataProvider = "searchTerms", dataProviderClass = SearchDataProvider.class,
            retryAnalyzer = listeners.RetryAnalyzer.class,
            description = "Search Shopsy for one product category")
    public void searchReturnsResults(String searchValue) {
        searchPage.openHome();
        searchPage.searchFor(searchValue);
        Assert.assertTrue(searchPage.hasResultsContainer(), "No results container appeared for: " + searchValue);
    }

    @AfterMethod(alwaysRun = true)
    public void resetSearchState() {
        if (DriverManager.getDriver() != null) searchPage.returnToHome();
    }
}
