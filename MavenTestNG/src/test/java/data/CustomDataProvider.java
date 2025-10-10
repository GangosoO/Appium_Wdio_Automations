package data;

import models.User;
import org.testng.annotations.DataProvider;
import reader.ExcelReader;

public class CustomDataProvider {
    public static final String DP_NAME = "Data Monstruo";
    public static final String DP_CREDENTIALS = "dpCredentials";
    public static final String DP_ERROR_MESSAGE = "dpErrorMessage";

    @DataProvider(name = DP_NAME)
    public Object[][] monstruoDataProvider() {
        final var listaMonstruo = ExcelReader.obtenerListaMonstruo();

        final var n = listaMonstruo.size();
        final var object = new Object[n][];

        for (var i = 0; i < n; i++) {
            object[i] = new Object[]{listaMonstruo.get(i)};//le paso el monstruo al test
        }

        return object;
    }

    @DataProvider(name = DP_CREDENTIALS)
    public Object[][] credentialsDataProvider() {
        final var invalid = DataGiver.getInvalidCredentials();
        final var locked = DataGiver.getLockedCredentials();

        return new Object[][]{
                {invalid.getUsername(), invalid.getPassword(), invalid.getMessage()},
                {locked.getUsername(), locked.getPassword(), locked.getMessage()}
        };
    }

    @DataProvider(name = DP_ERROR_MESSAGE)
    public static Object[][] errorMessageDataProvider() {
        final var user = new User(); // creado con data aleatoria usando Faker
        final var errorMessageMap = Parser.getErrorMessageMap();//leido en excel y convertido a map

        return new Object[][]{
                {"", user.getLastname(), user.getZipcode(), errorMessageMap.get("error_name").getMessage()},
                {user.getName(), "", user.getZipcode(), errorMessageMap.get("error_lastname").getMessage()},
                {user.getName(), user.getLastname(), "", errorMessageMap.get("error_zipcode").getMessage()}

        };
    }
}
