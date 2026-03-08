package praktikum.tests;

import io.qameta.allure.junit5.AllureJunit5;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import praktikum.base.BaseTest;
import praktikum.pages.MainPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(AllureJunit5.class)
@DisplayName("Тесты раздела Конструктор")
public class ConstructorTest extends BaseTest {

    private MainPage mainPage;

    @BeforeEach
    void setUp() {
        setUpDriver();
        mainPage = new MainPage(driver);
        mainPage.open();
    }

    @Test
    @DisplayName("Переход к разделу Булки")
    void testBunsTab() {
        mainPage.clickFillingsTab();
        mainPage.clickBunsTab();
        assertTrue(mainPage.waitForTabActivation("Булки"),
                "Заголовок раздела 'Булки' не отобразился после клика на вкладку");
    }

    @Test
    @DisplayName("Переход к разделу Соусы")
    void testSaucesTab() {
        mainPage.clickSaucesTab();
        assertTrue(mainPage.waitForTabActivation("Соусы"),
                "Заголовок раздела 'Соусы' не отобразился после клика на вкладку");
    }

    @Test
    @DisplayName("Переход к разделу Начинки")
    void testFillingsTab() {
       mainPage.clickFillingsTab();
        assertTrue(mainPage.waitForTabActivation("Начинки"),
                "Заголовок раздела 'Начинки' не отобразился после клика на вкладку");
    }

}