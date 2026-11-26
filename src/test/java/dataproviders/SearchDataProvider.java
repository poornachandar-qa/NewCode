package dataproviders;

import org.testng.annotations.DataProvider;

public final class SearchDataProvider {
    private SearchDataProvider() { }

    @DataProvider(name = "searchTerms")
    public static Object[][] searchTerms() {
        return new Object[][] {
                {"shoes"}, {"t-shirt"}, {"saree"}, {"watch"}, {"mobile cover"},
                {"kurti"}, {"jeans"}, {"bedsheet"}, {"backpack"}, {"earphones"},
                {"sunglasses"}, {"wallet"}, {"toys"}, {"kitchen set"}, {"handbag"}
        };
    }
}
