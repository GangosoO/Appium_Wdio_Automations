package pages;

import io.appium.java_client.AppiumBy;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utilities.BasePage;
import utilities.Gentures;
import utilities.Logs;

import java.util.List;

public class ItemDetailPage extends BasePage {
    private final By backProductsButton = AppiumBy.accessibilityId("test-BACK TO PRODUCTS");
    private final By itemTitle = AppiumBy.xpath("//android.widget.ScrollView[@content-desc=\"test-PRODUCTS\"]/android.view.ViewGroup");
    private final By itemDescription = AppiumBy.xpath("//android.widget.TextView[contains(@text, 'carry.allTheThings()') or contains(@text, 'description') or contains(@text, 'backpack')]");
    private final By imageItem = AppiumBy.accessibilityId("test-Image Container");
    private final By precioItem = AppiumBy.accessibilityId("test-Price");
    private final By addCartButton = AppiumBy.accessibilityId("test-ADD TO CART");
    private final By canvas = AppiumBy
            .androidUIAutomator("className(\"android.widget.ScrollView\").description(\"test-Inventory item page\")");

    private WebElement getTitleElement() {
        return find(itemTitle);
    }

    private WebElement getDescriptionElement() {
        List<WebElement> elements = findAll(itemDescription);
        if (elements.isEmpty()) {
            Logs.warning("No se encontró ningún elemento de descripción");
            return null;
        }
        return elements.get(0);
    }

    @Override
    @Step("Esperando que la pagina del detalle del item cargue")
    public void waitPageToLoad() {
        waitPage(backProductsButton, this.getClass().getSimpleName());
    }

    @Override
    @Step("Verificando la pagina del detalle del Item")
    public void verifyPage() {
        Logs.info("Verificando la pagina del detalle del Item");

        softAssert.assertTrue(find(backProductsButton).isDisplayed());
        softAssert.assertTrue(find(imageItem).isDisplayed());
        softAssert.assertTrue(find(precioItem).isDisplayed());
        softAssert.assertTrue(getTitleElement().isDisplayed());

        WebElement descriptionElement = getDescriptionElement();
        if (descriptionElement != null) {
            softAssert.assertTrue(descriptionElement.isDisplayed());
        } else {
            Logs.warning("El elemento de descripción no está disponible");
        }

        softAssert.assertAll();

        Gentures.swipeVertical(50, 70, 30, find(canvas));
        Assert.assertTrue(find(addCartButton).isDisplayed());
    }

    @Step("Haciendo Click en BackToProducts")
    public void clickBackToProducts() {
        Logs.info("Haciendo Click en BackToProducts");
        find(backProductsButton).click();
    }

    @Step("Verificar la informacion del Item")
    public void verifyItemInfo(String itemName, double expectedPrice) {
        Logs.info("Verificar la informacion del Item");

        final var priceDollar = find(precioItem).getText();
        final var priceNoDollar = Double.parseDouble(priceDollar.replace("$", ""));

        softAssert.assertEquals(getTitleElement().getText(), itemName);
        softAssert.assertEquals(priceNoDollar, expectedPrice);
        softAssert.assertAll();
    }
}
