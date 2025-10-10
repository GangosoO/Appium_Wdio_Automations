package pages;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.testng.Assert;
import utilities.BasePage;
import utilities.Gentures;

public class SwipePage extends BasePage {
    private final By WindowsSwipe = AppiumBy.accessibilityId("Swipe");
    private final By textTile = AppiumBy.androidUIAutomator("description(\"Swipe-screen\").childSelector(text(\"Swipe horizontal\"))");
    private final By subTextTile = AppiumBy.androidUIAutomator("description(\"Swipe-screen\").childSelector(text(\"Or swipe vertical to find what I'm hiding.\"))");
    private final By canvas = AppiumBy.androidUIAutomator("className(\"android.widget.ScrollView\").description(\"Swipe-screen\")");
    private final By cart5 = AppiumBy.androidUIAutomator("description(\"card\").childSelector(text(\"COMPATIBLE\"))");

    @Override
    @Step("Esperar Cargue la pagina")
    public void waitPageToLoad() {
        waitPage(textTile, this.getClass().getSimpleName());
    }

    @Override
    @Step("Verificamos la pagina")
    public void verifyPage() {
        softAssert.assertEquals(find(textTile).getText(), "Swipe horizontal");
        softAssert.assertEquals(find(subTextTile).getText(), "Or swipe vertical to find what I'm hiding");
        softAssert.assertAll();
    }

    @Step("Hacemos click en Swipe")
    public void clickSwipe() {
        find(WindowsSwipe).click();
    }

    @Step("Hacemos canvas vertical en Swipe")
    public void canvaVeticalSwipe() {
        Gentures.swipeVertical(50, 70, 30, find(canvas));
    }

    @Step("Hacemos canvas Horizontal en Swipe")
    public void canvaHorizontalSwipe() {
        Gentures.swipeHorizontal(50, 70, 30, find(canvas));
        Gentures.swipeHorizontal(50, 70, 30, find(canvas));
        Gentures.swipeHorizontal(50, 70, 30, find(canvas));
        Gentures.swipeHorizontal(50, 70, 30, find(canvas));
        Gentures.swipeHorizontal(50, 70, 30, find(canvas));

        Assert.assertTrue(find(cart5).isDisplayed());
    }


}
