package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.config.Config;
import praktikum.config.Timeouts;

public class AccountPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы на странице "Профиль"
    private final By logoutButton = By.xpath("//button[text()='Выход']");
    private final By profileHeader = By.cssSelector("a[href='/account/profile']");

    public AccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Timeouts.DEFAULT_WAIT);
    }

    @Step("Нажать кнопку 'Выход' в личном кабинете (редирект на страницу 'Вход')")
    public void clickLogout() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        driver.findElement(logoutButton).click();
        wait.until(driver -> driver.getCurrentUrl().contains(Config.LOGIN_URL));
    }

    public boolean isProfileOpened() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(profileHeader));
            return true;
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }
}
