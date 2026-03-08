package praktikum.tests;

import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.base.BaseTest;
import praktikum.config.Config;
import praktikum.config.Timeouts;
import praktikum.data.*;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;
import praktikum.pages.RegisterPage;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(AllureJunit5.class)
@DisplayName("Регистрация пользователя")
public class RegistrationTest extends BaseTest {

    private MainPage mainPage;
    private LoginPage loginPage;
    private RegisterPage registerPage;

    @BeforeEach
    void setUp() {
        setUpDriver();
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        mainPage.open();
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    void testSuccessfulUserRegistration() {
        User user = UserTestData.getRandomUser();

        mainPage.getHeader().clickPersonalAccountButton();
        loginPage.clickRegisterLink();
        registerPage.register(user.getName(), user.getEmail(), user.getPassword());

        WebDriverWait wait = new WebDriverWait(driver, Timeouts.DEFAULT_WAIT);
        wait.until(driver -> driver.getCurrentUrl().contains(Config.LOGIN_URL));
        //получение токена после регистрации
        loginAndGetToken(user);

        loginPage.login(user.getEmail(), user.getPassword());
        wait.until(driver -> mainPage.isUserAuthorized());
        assertTrue(mainPage.isUserAuthorized(),
                "Пользователь не авторизован после регистрации");
    }

    @Test
    @DisplayName("Неуспешная регистрация: некорректный пароль (менее 6 символов)")
    void testRegistrationWithInvalidPassword() {
        User invalidUser = UserTestData.getRandomUser();
        invalidUser.setPassword("12345");

        mainPage.getHeader().clickPersonalAccountButton();
        loginPage.clickRegisterLink();
        registerPage.register(invalidUser.getName(), invalidUser.getEmail(), invalidUser.getPassword());
        assertTrue(registerPage.isPasswordErrorDisplayed(),
                "При некорректном пароле (менее 6 символов) должна выводиться ошибка");

        String errorText = registerPage.getPasswordErrorText();
        assertEquals("Некорректный пароль", errorText,
                "Текст ошибки должен быть 'Некорректный пароль'");
    }

}
