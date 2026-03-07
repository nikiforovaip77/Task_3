package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.config.Config;
import praktikum.config.Timeouts;

public class ForgotPasswordPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    //Локаторы на странице "Восстановление пароля"
    private final By loginLink = By.xpath("//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Timeouts.DEFAULT_WAIT);
    }

    @Step("Открыть страницу 'Восстановление пароля'")
    public void open() {
        driver.get(Config.BASE_URL + Config.FORGOT_PASSWORD_URL);
    }

    @Step ("Нажать ссылку 'Войти' на странице 'Восстановление пароля' (редирект на страницу 'Вход')")
    public void clickLoginLink() {
        wait.until(driver -> driver.findElement(loginLink).isDisplayed());
        driver.findElement(loginLink).click();
        wait.until(ExpectedConditions.urlContains(Config.LOGIN_URL));
    }
}
