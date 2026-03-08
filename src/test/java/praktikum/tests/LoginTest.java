package praktikum.tests;

import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.base.BaseTest;
import praktikum.config.Config;
import praktikum.config.Timeouts;
import praktikum.pages.*;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
@DisplayName("Вход в систему")
public class LoginTest extends BaseTest {

    private WebDriverWait wait;
    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;
    private ForgotPasswordPage forgotPasswordPage;

    @BeforeEach
    void setUp() {
        setUpDriver();
        wait = new WebDriverWait(driver, Timeouts.DEFAULT_WAIT);
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        createUser();
    }

    private void assertSuccessfulLogin() {
        wait.until(ExpectedConditions.urlToBe(Config.BASE_URL + "/"));
        assertTrue(mainPage.isUserAuthorized());
    }

    @Test
    @DisplayName("Вход через кнопку 'Войти в аккаунт' на главной странице")
    void testLoginViaMainPageButton() {
        mainPage.open();
        mainPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());
        assertSuccessfulLogin();
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    void testLoginViaPersonalAccountButton() {
        mainPage.open();
        mainPage.getHeader().clickPersonalAccountButton();
        loginPage.login(user.getEmail(), user.getPassword());
        assertSuccessfulLogin();
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    void testLoginViaRegisterPage() {
        registerPage = new RegisterPage(driver);
        registerPage.open();
        registerPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());
        assertSuccessfulLogin();
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    void testLoginViaForgotPasswordPage() {
        forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.open();
        forgotPasswordPage.clickLoginLink();
        loginPage.login(user.getEmail(), user.getPassword());
        assertSuccessfulLogin();
    }

}
