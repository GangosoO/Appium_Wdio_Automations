package utilities;

import pages.FormsPage;
import pages.HomePage;
import pages.LoginPage;
import pages.SwipePage;

public class CommonFlows {
    public void goToHomePage() {
        new HomePage().waitPageToLoad();
    }

    public void goToLoginPage() {
        goToHomePage();
        new LoginPage().clickLogin();
        new LoginPage().waitPageToLoad();
    }

    public void goToFormsPage() {
        goToHomePage();
        new FormsPage().clickForms();
        new FormsPage().waitPageToLoad();
    }

    public void gotoSwipePage() {
        goToHomePage();
        new SwipePage().clickSwipe();
        new SwipePage().waitPageToLoad();
    }

}
