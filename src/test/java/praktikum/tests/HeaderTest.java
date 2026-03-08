package praktikum.tests;

import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.base.BaseTest;
import praktikum.config.Config;
import praktikum.config.Timeouts;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;


import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
@DisplayName("Переход по клику на кнопки хедера")
public class HeaderTest extends BaseTest {

    private WebDriverWait wait;
    private MainPage mainPage;
    private LoginPage loginPage;

    @BeforeEach
    void setUp() {
        setUpDriver();
        wait = new WebDriverWait(driver, Timeouts.DEFAULT_WAIT);
        mainPage = new MainPage(driver);
        loginPage = new LoginPage(driver);
        createUser();
        loginPage.open();
        loginPage.login(user.getEmail(), user.getPassword());
        mainPage.getHeader().clickPersonalAccountButton();
        wait.until(ExpectedConditions.urlContains(Config.ACCOUNT_PROFILE_URL));
    }

    @Test
    @DisplayName("Переход из личного кабинета по клику на Конструктор в хедере")
    void testNavigateToConstructorViaHeaderButton() {
        mainPage.getHeader().clickConstructorHeaderButton();
        assertTrue(mainPage.isAssembleTheBurgerActive(),
                "Не произошёл переход в раздел 'Соберите бургер' после клика на 'Конструктор'");
    }

    @Test
    @DisplayName("Переход из личного кабинета по клику на лого")
    void testNavigateToConstructorViaLogo() {
        mainPage.getHeader().clickHeaderLogoButton();
        assertTrue(mainPage.isAssembleTheBurgerActive(),
                "Не произошёл переход в раздел 'Соберите бургер' после клика на 'Конструктор'");
    }

}
