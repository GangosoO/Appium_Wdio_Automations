package listeners;

import io.qameta.allure.listener.TestLifecycleListener;
import io.qameta.allure.model.TestResult;
import utilities.DriverProvaider;
import utilities.FileManager;
import utilities.Logs;

public class AllureListeners implements TestLifecycleListener {
    @Override
    public void beforeTestStop(TestResult result) {
        Logs.debug("Tomando evidencias para allure");

        final var status = result.getStatus();

        switch (status) {
            case BROKEN, FAILED -> {
                //si no es null tomamos evidencias
                if (DriverProvaider.getInstance().get() != null) {
                    FileManager.getScreenshot();
                    FileManager.getPageSource();
                }
            }
            case PASSED, SKIPPED -> {
                // No se toman evidencias para tests exitosos o saltados
            }
        }
    }
}
