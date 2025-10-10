package data;

import org.testng.annotations.DataProvider;

public class CustomDataProvider {
    public static final String DP_CREDENTIALS = "dpCredentials";

    @DataProvider(name = DP_CREDENTIALS)
    public Object[][] credentialsDataProvider() {
        final var emailFail = DataGiver.getInvalidCredentials();
        final var passwordFail = DataGiver.getLockedCredentials();

        return new Object[][]{
                {"", emailFail.getPassword(), emailFail.getErrorMessage()},
                {passwordFail.getEmail(), "", passwordFail.getErrorMessage()}
        };
    }
}
