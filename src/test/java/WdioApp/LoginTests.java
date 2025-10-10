package WdioApp;

import com.github.javafaker.Faker;
import data.CustomDataProvider;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.BaseTest;

public class LoginTests extends BaseTest {
    private Faker faker = new Faker();
    private final LoginPage loginPage = new LoginPage();

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        commonFlows.goToLoginPage();
    }

    @Test(groups = {regression})
    public void verifyLoginTest() {
        loginPage.verifyPage();
    }

    @Test(groups = {regression})
    public void verifySingUpTest() {
        loginPage.verifySingUpPage();
    }

    @Test(groups = {regression})
    public void datosAleatoriosTest() {

        String email = faker.internet().emailAddress();
        String password = faker.internet().password(8, 12, true, true, true);

        loginPage.clickLogin();
        loginPage.fillData(email, password);
    }

    @Test(
            groups = {regression, smoke},
            dataProviderClass = CustomDataProvider.class,
            dataProvider = CustomDataProvider.DP_CREDENTIALS

    )
    public void jsonTest(String email, String password, String message) {
        loginPage.credentialsTest(email, password);
        loginPage.verifyErrorMessage(message);
    }
}
