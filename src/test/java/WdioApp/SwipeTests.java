package WdioApp;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.SwipePage;
import utilities.BaseTest;

public class SwipeTests extends BaseTest {
    private final SwipePage swipePage = new SwipePage();

    @BeforeMethod(alwaysRun = true)
    @Override
    public void setUp() {
        super.setUp();
        commonFlows.gotoSwipePage();
    }

    @Test(groups = {regression})
    public void carruselVerticalTest() {
        swipePage.canvaVeticalSwipe();
    }

    @Test(groups = {regression})
    public void carruselHorizontalTest() {
        swipePage.canvaHorizontalSwipe();
    }
}
