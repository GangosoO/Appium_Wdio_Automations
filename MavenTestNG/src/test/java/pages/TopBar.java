package pages;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;
import utilities.BasePage;
import utilities.Logs;

public class TopBar extends BasePage {
    private final By burguerButton = AppiumBy.accessibilityId("test-Menu");
    private final By itemCartCountLabel = AppiumBy
            .androidUIAutomator("description(\"test-Cart\").childSelector(className(\"android.widget.TextView\"))");
    private final By checkoutButton = AppiumBy.accessibilityId("test-Cart");

    @Override
    public void waitPageToLoad() {

    }

    @Override
    @Step("Verificando la barra superiot")
    public void verifyPage() {
        Logs.info("Verificando la barra superior");
        softAssert.assertTrue(find(burguerButton).isDisplayed());
        softAssert.assertTrue(find(checkoutButton).isDisplayed());
        softAssert.assertAll();
    }

    @Step("Abrieldo el Burger menu")
    public void openBurgerMenu() {
        Logs.info("Abrieldo el Burger menu");
        find(burguerButton).click();
    }

    @Step("Verificando la cantidad de items en el carrito")
    public void verifyItemCount(int expected) {
        Logs.info("Verificando la cantidad de items en el carrito: %d", expected);
        Assert.assertEquals(Integer.parseInt(find(itemCartCountLabel).getText()), expected);
    }

    @Step("Haciendo Click en checkout")
    public void clickCheckout() {
        find(checkoutButton).click();
    }
}
