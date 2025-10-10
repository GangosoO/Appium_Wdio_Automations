package pages;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import utilities.BasePage;
import utilities.Logs;

public class BurgerMenu extends BasePage {
    private final By logoutButtom = AppiumBy.accessibilityId("test-LOGOUT");
    private final By closeButton = AppiumBy.accessibilityId("test-Close");

    @Override
    @Step("Esperando que el burger menu cargue")
    public void waitPageToLoad() {
        waitPage(logoutButtom, this.getClass().getSimpleName());
    }

    @Override
    @Step("Verificando el Burger menu")
    public void verifyPage() {
        Logs.info("Verificando el Burger menu");
        softAssert.assertTrue(find(logoutButtom).isDisplayed());
        softAssert.assertAll();
    }


    @Step("Haciendo click en X del bueger menu")
    public void clickCloseX() {
        Logs.info("Haciendo click en X del bueger menu");
        find(closeButton).click();
    }

    @Step("Haciendo click en X del bueger menu")
    public void clicklLogout() {
        Logs.info("Haciendo click en X del bueger menu");
        find(logoutButtom).click();
    }
}
