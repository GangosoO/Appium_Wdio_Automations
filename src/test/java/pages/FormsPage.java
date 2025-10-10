package pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import utilities.BasePage;

public class FormsPage extends BasePage {
    private final By textTitle = AppiumBy.androidUIAutomator("text(\"Form components\")");
    private final By fielInput = AppiumBy.accessibilityId("text-input");
    private final By youHaveTypeInput = AppiumBy.accessibilityId("input-text-result");
    private final By SwitchInput = AppiumBy.accessibilityId("switch");
    private final By dropdownInput = AppiumBy.accessibilityId("Dropdown");
    private final By activeButton = AppiumBy.accessibilityId("button-Active");
    private final By inactiveButton = AppiumBy.accessibilityId("button-Inactive");
    private final By windowsForms = AppiumBy.accessibilityId("Forms");


    @Override
    public void waitPageToLoad() {
        waitPage(textTitle, this.getClass().getSimpleName());
    }

    @Override
    public void verifyPage() {
        softAssert.assertTrue(find(fielInput).isDisplayed());
        softAssert.assertTrue(find(youHaveTypeInput).isDisplayed());
        softAssert.assertTrue(find(SwitchInput).isDisplayed());
        softAssert.assertTrue(find(dropdownInput).isDisplayed());
        softAssert.assertTrue(find(activeButton).isDisplayed());
        softAssert.assertTrue(find(inactiveButton).isDisplayed());
        softAssert.assertAll();
    }

    public void clickForms() {
        find(windowsForms).click();
    }
}
