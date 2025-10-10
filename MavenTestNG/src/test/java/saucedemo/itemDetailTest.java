package saucedemo;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.ItemDetailPage;
import pages.ShoppingPage;
import utilities.BaseTest;

public class itemDetailTest extends BaseTest {
    private final ShoppingPage shoppingPage = new ShoppingPage();
    private final ItemDetailPage itemDetailPage = new ItemDetailPage();

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        commonFlows.goToItemDetailPage(0);
    }

    @Test(groups = {regression, smoke})
    public void verifyUITest() {
        itemDetailPage.verifyPage();
    }

    @Test(groups = {regression})
    public void backProductsTest() {
        itemDetailPage.clickBackToProducts();
        shoppingPage.waitPageToLoad();
        shoppingPage.verifyPage();
    }

    @Test(groups = {regression, smoke})
    public void pressBackTest() {
        itemDetailPage.pressBack();
        shoppingPage.waitPageToLoad();
        shoppingPage.verifyPage();
    }
}
