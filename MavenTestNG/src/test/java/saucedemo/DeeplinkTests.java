package saucedemo;

import org.testng.annotations.Test;
import pages.ItemDetailPage;
import pages.ShoppingPage;
import pages.TopBar;
import utilities.BaseTest;
import utilities.Deeplinks;

public class DeeplinkTests extends BaseTest {
    private final ItemDetailPage itemDetailPage = new ItemDetailPage();
    private final ShoppingPage shoppingPage = new ShoppingPage();
    private final TopBar topBar = new TopBar();


    @Test(groups = {regression, smoke})
    public void itemDetailDeekLinkTest() {
        Deeplinks.goToItemDetail(4);
        itemDetailPage.waitPageToLoad();
        itemDetailPage.verifyItemInfo("Sauce Labs Onesie", 7.99);
    }

    @Test(groups = {regression, smoke})
    public void shoppingOverviewTest() {
        Deeplinks.goToShopping("0,2");
        shoppingPage.waitPageToLoad();
        shoppingPage.verifyPage();
    }

    @Test(groups = {regression, smoke})
    public void shoppingDeeplinkTest() {
        Deeplinks.goToShopping("0,2");
        shoppingPage.waitPageToLoad();
        shoppingPage.verifyPage();
        topBar.verifyItemCount(2);
    }

}
