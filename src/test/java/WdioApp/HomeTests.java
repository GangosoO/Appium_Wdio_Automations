package WdioApp;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.HomePage;
import utilities.BaseTest;

public class HomeTests extends BaseTest {
    private final HomePage homePage = new HomePage();

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        commonFlows.goToHomePage();
    }

    @Test(groups = {regression})
    public void verifyUIBottomBarTest() {
        homePage.verifyPage();
    }

    @Test(groups = {regression})
    public void verifyUIHomeTest() {
        homePage.verifyhomePage();
    }
}
