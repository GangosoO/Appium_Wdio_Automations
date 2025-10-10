package WdioApp;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.FormsPage;
import utilities.BaseTest;

public class FormsTests extends BaseTest {
    private final FormsPage formsPage = new FormsPage();

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        commonFlows.goToFormsPage();
    }

    @Test(groups = {regression})
    public void VerifyInputTest() {
        formsPage.verifyPage();
    }
}
