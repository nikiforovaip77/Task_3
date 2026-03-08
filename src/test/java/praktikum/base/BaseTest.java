package praktikum.base;

import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import praktikum.api.UserAuthApi;
import praktikum.data.Login;
import praktikum.data.User;
import praktikum.data.UserTestData;
import praktikum.driver.DriverFactory;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;

public abstract class BaseTest {

    protected User user;
    protected String accessToken;
    protected WebDriver driver;
    private final UserAuthApi userAuthApi = new UserAuthApi();

    protected void setUpDriver() {
        try {
            driver = DriverFactory.createDriver();
            driver.manage().window().maximize();
        } catch (WebDriverException e) {
            System.err.println("Ошибка создания драйвера: " + e.getMessage());
            throw e;
        }
    }

    protected void createUser() {
        user = UserTestData.getRandomUser();
        Response response = userAuthApi.registerUser(user);
        accessToken = response.jsonPath().getString("accessToken");
    }

    protected void loginAsUser(MainPage mainPage, LoginPage loginPage, User user) {
        mainPage.open();
        mainPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());
    }

    protected void loginAndGetToken(User user) {
        Login login = new Login(user.getEmail(), user.getPassword());
        Response response = userAuthApi.loginUser(login);
        accessToken = response.jsonPath().getString("accessToken");
    }

    protected void deleteUserIfExists() {
        if (accessToken != null) {
            userAuthApi.deleteUser(accessToken);
        }
    }

    protected void tearDownDriver() {
        if (driver != null) {
            driver.quit();
        }
    }

    @AfterEach
    void tearDown() {
        deleteUserIfExists();
        tearDownDriver();
    }

}
