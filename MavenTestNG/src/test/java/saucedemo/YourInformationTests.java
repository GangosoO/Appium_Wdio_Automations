package saucedemo;

import data.CustomDataProvider;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.YourInformationPage;
import utilities.BaseTest;

import java.util.List;

public class YourInformationTests extends BaseTest {
    private final YourInformationPage yourInformationPage = new YourInformationPage();

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        commonFlows.goToYourInformationPage(List.of(1, 2));
    }

    @Test(
            groups = {regression},
            dataProviderClass = CustomDataProvider.class,
            dataProvider = CustomDataProvider.DP_ERROR_MESSAGE
    )
    public void errorMessagesTest(
            String name,
            String lastname,
            String zipcode,
            String errorMessage
    ) {
        yourInformationPage.fillData(name, lastname, zipcode);
        yourInformationPage.verifyErrorMessage(errorMessage);
    }
}
