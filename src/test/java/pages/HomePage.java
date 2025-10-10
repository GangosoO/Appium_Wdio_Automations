package pages;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Logs;

public class HomePage extends BasePage {
    private final By titleLogin = AppiumBy.androidUIAutomator(".text(\"WEBDRIVER\")");
    private final By windowsHome = AppiumBy.accessibilityId("Home");
    private final By windowsWebView = AppiumBy.accessibilityId("Webview");
    private final By windowsLogin = AppiumBy.accessibilityId("Login");
    private final By WindowsForms = AppiumBy.accessibilityId("Forms");
    private final By WindowsSwipe = AppiumBy.accessibilityId("Swipe");
    private final By WindowsDrag = AppiumBy.accessibilityId("Drag");
    //Image Of HOME
    private final By roboImageHome = AppiumBy.xpath("//android.widget.ScrollView[@content-desc=\"Home-screen\"]/android.view.ViewGroup/android.widget.ImageView[1]");
    private final By textoWebDriver = AppiumBy.xpath("//android.widget.TextView[@text=\"WEBDRIVER\"]");
    private final By ioImageHome = AppiumBy.xpath("//android.widget.ScrollView[@content-desc=\"Home-screen\"]/android.view.ViewGroup/android.widget.ImageView[2]");
    private final By textoDemo = AppiumBy.androidUIAutomator("description(\"Home-screen\").childSelector(text(\"Demo app for the appium-boilerplate\"))");
    private final By textoSupport = AppiumBy.androidUIAutomator("description(\"Home-screen\").childSelector(text(\"Support\"))");

    @Override
    @Step("Verificando la pagina de login")
    public void waitPageToLoad() {
        waitPage(titleLogin, this.getClass().getSimpleName());
    }

    @Override
    @Step("Veriicando la Barra de Inferior")
    public void verifyPage() {
        Logs.info("Verificando las Pestañas Inferiores");

        softAssert.assertTrue(find(windowsHome).isDisplayed());
        softAssert.assertTrue(find(windowsWebView).isDisplayed());
        softAssert.assertTrue(find(windowsLogin).isDisplayed());
        softAssert.assertTrue(find(WindowsForms).isDisplayed());
        softAssert.assertTrue(find(WindowsSwipe).isDisplayed());
        softAssert.assertTrue(find(WindowsDrag).isDisplayed());
        softAssert.assertAll();
    }

    @Step("Verificando la pagina de Login")
    public void verifyhomePage() {

        softAssert.assertTrue(find(roboImageHome).isDisplayed());
        softAssert.assertEquals(find(textoWebDriver).getText(), "WEBDRIVER");
        softAssert.assertTrue(find(ioImageHome).isDisplayed());
        softAssert.assertEquals(find(textoDemo).getText(), "Demo app for the appium-boilerplate");
        softAssert.assertEquals(find(textoSupport).getText(), "Support");
        softAssert.assertAll();
    }

}
