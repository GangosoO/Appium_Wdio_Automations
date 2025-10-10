package pages;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Logs;

public class YourInformationPage extends BasePage {
    private final By firstNameInput = AppiumBy.accessibilityId("test-First Name");
    private final By lastNameInput = AppiumBy.accessibilityId("test-Last Name");
    private final By zipCodeInput = AppiumBy.accessibilityId("test-Zip/Postal Code");
    private final By continueButton = AppiumBy.accessibilityId("test-CONTINUE");
    private final By zipCodeErrorMessage = AppiumBy.androidUIAutomator(
            "description(\"test-Error message\").childSelector(className(\"android.widget.TextView\"))");


    @Override
    @Step("Esperando que la pagina de your information page carge")
    public void waitPageToLoad() {
        waitPage(firstNameInput, this.getClass().getSimpleName());
    }

    @Override
    @Step("Verificando la pagina de your information page")
    public void verifyPage() {
        Logs.info("Verificando la pagina de your information page");
        softAssert.assertTrue(find(firstNameInput).isDisplayed());
        softAssert.assertTrue(find(lastNameInput).isDisplayed());
        softAssert.assertTrue(find(zipCodeInput).isDisplayed());
        softAssert.assertTrue(find(continueButton).isDisplayed());
        softAssert.assertAll();
    }

    @Step("Rellenando el Formulario")
    public void fillData(String name, String lastname, String zipcode) {
        if (!name.isEmpty()) {
            find(firstNameInput).sendKeys(name);
        }

        if (!lastname.isEmpty()) {
            find(lastNameInput).sendKeys(lastname);
        }

        if (!zipcode.isEmpty()) {
            find(zipCodeInput).sendKeys(zipcode);
        }
        
        Logs.info("Haciendo click en el continue");
        find(continueButton).click();
    }

    @Step("mensaje de error")
    public void verifyErrorMessage(String errorMessage) {
        final var errorLabelElement = find(zipCodeErrorMessage);

        softAssert.assertTrue(errorLabelElement.isDisplayed());
        softAssert.assertEquals(errorLabelElement.getText(), errorMessage);
        softAssert.assertAll();
    }
}
