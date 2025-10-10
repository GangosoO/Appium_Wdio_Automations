package saucedemo;

import data.CustomDataProvider;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ShoppingPage;
import utilities.BaseTest;

public class LoginTests extends BaseTest {
    private final LoginPage loginPage = new LoginPage();
    private final ShoppingPage shoppingPage = new ShoppingPage();

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        commonFlows.goToLoginPage();
    }

    @Test(
            groups = {regression, smoke},
            dataProviderClass = CustomDataProvider.class,
            dataProvider = CustomDataProvider.DP_CREDENTIALS

    )
    public void credentialsTest(String username, String password, String message) {
        loginPage.fillData(username, password);
        loginPage.verifyErrorMessage(message);
    }

    @Test(groups = {regression, smoke})
    public void verifyUITest() {
        loginPage.verifyPage();
    }

    @Test(groups = {regression, smoke})
    public void testName() {
        loginPage.fillData("standard_user", "secret_sauce");
    }

    @Test(groups = {regression, smoke})
    public void tapStandarUserTest() {
        loginPage.fillDataTap();
        shoppingPage.waitPageToLoad();
        shoppingPage.verifyPage();
    }

    @Test(groups = {regression})
    public void VerifyLoginForElementTest() {
        loginPage.verifyForElement();
    }
}
