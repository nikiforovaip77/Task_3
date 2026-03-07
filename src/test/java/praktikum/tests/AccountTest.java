package praktikum.tests;

import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import praktikum.base.BaseTest;
import praktikum.config.Config;
import praktikum.pages.AccountPage;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;


import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
@DisplayName("Проверка Личного Кабинета")
public class AccountTest extends BaseTest {

    private MainPage mainPage;
    private LoginPage loginPage;
    private AccountPage accountPage;

    @BeforeEach
    void setUp() {
        setUpDriver();
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        accountPage = new AccountPage(driver);
        createUser();
    }

    @Test
    @DisplayName("Переход в личный кабинет по клику с главной страницы")
    void testOpenAccount() {
        loginAsUser(mainPage, loginPage, user);
        mainPage.getHeader().clickPersonalAccountButton();
        assertTrue(accountPage.isProfileOpened());
    }

    @Test
    @DisplayName("Выход из аккаунта")
    void testLogout() {
        loginAsUser(mainPage, loginPage, user);
        mainPage.getHeader().clickPersonalAccountButton();
        accountPage.clickLogout();
        assertTrue(driver.getCurrentUrl().contains(Config.LOGIN_URL));
    }

}