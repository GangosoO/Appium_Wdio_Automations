package utilities;

import listeners.SuiteListeners;
import listeners.TestListeners;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

@Listeners({TestListeners.class, SuiteListeners.class})
public class BaseTest {
    protected static final String regression = "regression";
    protected static final String smoke = "smoke";

    protected final CommonFlows commonFlows = new CommonFlows();
    private final DriverManager driverManager = new DriverManager();

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        Logs.debug("=== INICIANDO setUp() en BaseTest ===");
        driverManager.buildDriver();
        Logs.debug("=== FINALIZANDO setUp() en BaseTest ===");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driverManager.killDriver();
    }

}
