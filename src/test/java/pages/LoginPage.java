package pages;


import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utilities.BasePage;
import utilities.Logs;

public class LoginPage extends BasePage {
    private final By windowsLogin = AppiumBy.accessibilityId("Login");
    private final By titleLogin = AppiumBy.androidUIAutomator("description(\"Login-screen\").childSelector(text(\"Login / Sign up Form\"))");
    private final By mailInput = AppiumBy.accessibilityId("input-email");
    private final By passwordInput = AppiumBy.accessibilityId("input-password");
    private final By loginButton = AppiumBy.accessibilityId("button-LOGIN");
    private final By errorMessage = AppiumBy.androidUIAutomator("textMatches(\"Please enter.*\")");
    //Sing Up
    private final By windowsSingUp = AppiumBy.accessibilityId("button-sign-up-container");
    private final By repeatPasswordInput = AppiumBy.accessibilityId("input-repeat-password");
    private final By singBotton = AppiumBy.accessibilityId("button-SIGN UP");
    // POP UP
    private final By textSuccess = AppiumBy.androidUIAutomator("resourceId(\"android:id/topPanel\").childSelector(text(\"Success\"))");
    private final By textYouAreLogged = AppiumBy.androidUIAutomator("text(\"You are logged in!\")");


    @Override
    @Step("Eperar Cargue la pagina de login")
    public void waitPageToLoad() {
        waitPage(titleLogin, this.getClass().getSimpleName());
    }

    @Override
    @Step("Verificando Input en el login")
    public void verifyPage() {
        softAssert.assertTrue(find(mailInput).isDisplayed());
        softAssert.assertTrue(find(passwordInput).isDisplayed());
        softAssert.assertTrue(find(loginButton).isDisplayed());
        softAssert.assertAll();
    }

    @Step("Verificando Input en el SingUp")
    public void verifySingUpPage() {
        find(windowsSingUp).click();

        softAssert.assertTrue(find(mailInput).isDisplayed());
        softAssert.assertTrue(find(passwordInput).isDisplayed());
        softAssert.assertTrue(find(repeatPasswordInput).isDisplayed());
        softAssert.assertTrue(find(singBotton).isDisplayed());
        softAssert.assertAll();
    }

    @Step("Haciendo click en login")
    public void clickLogin() {
        find(windowsLogin).click();
    }

    @Step("Haciendo click en SingUp")
    public void clickSingUp() {
        find(windowsSingUp).click();
    }

    @Step("Datos al Login")
    public void fillData(String email, String password) {
        find(mailInput).sendKeys(email);
        find(passwordInput).sendKeys(password);
        find(loginButton).click();

        // Esperar a que aparezca el popup de Success
        Logs.info("Esperando a que aparezca el popup de Success");
        try {
            WebElement successElement = waitForDisplayed(textSuccess, 10);
            softAssert.assertEquals(successElement.getText(), "Success");
            Logs.info("Popup de Success encontrado correctamente");
        } catch (Exception e) {
            Logs.error("No se encontró el elemento Success: " + e.getMessage());
            softAssert.fail("El popup de Success no apareció después del login: " + e.getMessage());
        }
        softAssert.assertEquals(find(textYouAreLogged).getText(), "You are logged in!");
        softAssert.assertAll();
    }

    public void credentialsTest(String email, String password) {
        find(mailInput).sendKeys(email);
        find(passwordInput).sendKeys(password);
        find(loginButton).click();
    }

    @Step("Verificando el mensaje de error")
    public boolean verifyErrorMessage(String expectedErrorText) {
        Logs.info("Esperando que el mensaje de error aparezca");
        try {
            WebElement errorElement = waitForDisplayed(errorMessage, 3);
            String actualErrorText = errorElement.getText();

            Logs.info("Mensaje de error encontrado: " + actualErrorText);
            Logs.info("Mensaje de error esperado: " + expectedErrorText);

            // Verificar si el texto coincide con el mensaje esperado
            return actualErrorText.equals(expectedErrorText);
        } catch (Exception e) {
            Logs.error("No se encontró el mensaje de error: " + e.getMessage());
            return false;
        }
    }

}