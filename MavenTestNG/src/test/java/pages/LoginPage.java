package pages;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Gentures;
import utilities.Logs;

public class LoginPage extends BasePage {
    private final By usernameInput = AppiumBy.accessibilityId("test-Username");
    private final By passwordInput = AppiumBy.accessibilityId("test-Password");
    private final By ButtonInput = AppiumBy.accessibilityId("test-LOGIN");
    private final By errorMessage = AppiumBy.androidUIAutomator("description(\"test-Error message\")" +
            ".childSelector(className(\"android.widget.TextView\"))\n");
    private final By standardUserLabel = AppiumBy.accessibilityId("test-standard_user");
    private final By lockedOutUserLabel = AppiumBy.accessibilityId("test-locked_out_user");
    private final By problemUserLabel = AppiumBy.accessibilityId("test-problem_user");
    private final By secretSauceLabel = AppiumBy.androidUIAutomator("text(\"secret_sauce\")");
    private final By canvas = AppiumBy.accessibilityId("test-LOGIN");


    @Override
    @Step("Esperando que cargue la pagina de Login")
    public void waitPageToLoad() {
        waitPage(usernameInput, this.getClass().getSimpleName());
    }

    @Override
    @Step("Verificando la pagina de login")
    public void verifyPage() {
        Logs.info("Verificando la pagina de login");
        softAssert.assertTrue(find(usernameInput).isDisplayed());
        softAssert.assertTrue(find(passwordInput).isDisplayed());
        softAssert.assertTrue(find(ButtonInput).isDisplayed());
        softAssert.assertAll();
    }

    @Step("Rellenando el formulario de login")
    public void fillData(String username, String password) {
        Logs.info("Escribiendo el username");
        find(usernameInput).sendKeys(username);

        Logs.info("Escribiendo el password");
        find(passwordInput).sendKeys(password);

        Logs.info("Escribiendo Click en el Boton");
        find(ButtonInput).click();
    }

    @Step("Rellenando formulario login con tap")
    public void fillDataTap() {
        Logs.info("Haciendo tap en el label de standard_user");
        Gentures.tap(find(standardUserLabel));

        Logs.info("Haciendo Click en el Login");
        Gentures.tap(find(ButtonInput));
    }

    @Step("Verificando el mensaje de error")
    public void verifyErrorMessage(String errorText) {
        Logs.info("Esperando que el menasje de error aparezca");
        final var errorMenssageElement = waitForDisplayed(errorMessage, 3);

        Logs.info("Verificando el Mensaje de Error");
        softAssert.assertTrue(errorMenssageElement.isDisplayed());
        softAssert.assertEquals(errorMenssageElement.getText(), errorText);
        softAssert.assertAll();
    }

    @Step("Verificando los 4 elementos visibles")
    public void verifyForElement() {
        Logs.info("Verificando los 4 elementos visibles");
        Gentures.swipeVertical(50, 250, 20, find(canvas));

        softAssert.assertTrue(find(standardUserLabel).isDisplayed());
        softAssert.assertTrue(find(lockedOutUserLabel).isDisplayed());
        softAssert.assertTrue(find(problemUserLabel).isDisplayed());
        softAssert.assertTrue(find(secretSauceLabel).isDisplayed());
        softAssert.assertAll();
    }
}
