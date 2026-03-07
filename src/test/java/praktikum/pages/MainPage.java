package praktikum.pages;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import praktikum.config.Config;
import praktikum.config.Timeouts;

public class MainPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final HeaderComponent header;

    // Локаторы главной страницы
    private final By loginLink = By.xpath("//button[text()='Войти в аккаунт']");
    private final By placeOnOrderButton = By.xpath("//button[text()='Оформить заказ']");
    private final By assembleTheBurger = By.xpath("//h1[text()='Соберите бургер']");
    private final By bunsTab = By.xpath("//div[contains(@class, 'tab_tab__') and .//span[text()='Булки']]");
    private final By saucesTab = By.xpath("//div[contains(@class, 'tab_tab__') and .//span[text()='Соусы']]");
    private final By fillingsTab = By.xpath("//div[contains(@class, 'tab_tab__') and .//span[text()='Начинки']]");
    private final By activeTab = By.cssSelector(".tab_tab_type_current__2BEPc"); // локатор активного таба

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Timeouts.DEFAULT_WAIT);
        this.header = new HeaderComponent(driver);
    }

    public HeaderComponent getHeader() {
        return header;
    }

    @Step("Открыть главную страницу")
    public void open() {
        driver.get(Config.BASE_URL);
    }

    @Step("Нажать кнопку 'Войти в аккаунт' на главной странице (редирект на страницу 'Вход')")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Проверить, что пользователь авторизован: отображается кнопка 'Оформить заказ' на главной странице")
    public boolean isUserAuthorized() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(placeOnOrderButton));
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            Allure.step("Кнопка 'Оформить заказ' не появилась в течение " + Timeouts.DEFAULT_WAIT + " секунд");
            return false;
        }
    }

    @Step("Проверить, что отображается раздел 'Соберите бургер'")
    public boolean isAssembleTheBurgerActive() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(assembleTheBurger));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Проверить видимость заголовка раздела {sectionName}")
    public boolean isSectionTitleVisible(String sectionName) {
        try {
            By sectionTitleLocator = By.xpath(String.format("//h2[text()='%s']", sectionName));
            wait.until(ExpectedConditions.visibilityOfElementLocated(sectionTitleLocator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Step("Проверить активную вкладку")
    public boolean isTabActive(String tabName) {
        try {
            WebElement activeTabElement = driver.findElement(activeTab);
            WebElement tabSpan = activeTabElement.findElement(By.tagName("span"));
            String actualText = tabSpan.getText();
            Allure.step("Ожидаемый текст: " + tabName + ", Фактический текст: " + actualText);
            return actualText.equals(tabName);
        } catch (NoSuchElementException e) {
            Allure.step("Не удалось найти активную вкладку или span внутри неё");
            return false;
        }
    }

    private void clickTabWithRetry(By tabLocator, String tabName) {
        try {
            WebElement tab = driver.findElement(tabLocator);

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", tab);

            wait.until(ExpectedConditions.visibilityOf(tab));
            wait.until(ExpectedConditions.elementToBeClickable(tab));

            // Пробуем кликнуть обычным способом
            try {
                tab.click();
                Allure.step("Клик по вкладке '" + tabName + "' выполнен обычным способом");
            } catch (ElementClickInterceptedException e) {
                // Если не получилось, кликаем через JavaScript
                js.executeScript("arguments[0].click();", tab);
                Allure.step("Клик по вкладке '" + tabName + "' выполнен через JavaScript");
            }

            wait.until(driver -> {
                try {
                    WebElement activeTabElement = driver.findElement(activeTab);
                    WebElement tabSpan = activeTabElement.findElement(By.tagName("span"));
                    return tabSpan.getText().equals(tabName);
                } catch (NoSuchElementException e) {
                    return false;
                }
            });

            Allure.step("Вкладка '" + tabName + "' успешно активирована");

        } catch (Exception e) {
            Allure.step("Ошибка при клике на вкладку '" + tabName + "': " + e.getMessage());
            throw e;
        }
    }

    public void clickBunsTab() {
        clickTabWithRetry(bunsTab, "Булки");
    }

    public void clickSaucesTab() {
        clickTabWithRetry(saucesTab, "Соусы");
    }

    public void clickFillingsTab() {
        clickTabWithRetry(fillingsTab, "Начинки");
    }

}