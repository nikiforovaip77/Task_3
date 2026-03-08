package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.config.Config;
import praktikum.config.Timeouts;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы на странице "Вход"
    private final By emailInput = By.xpath("//label[text()='Email']/following::input[1]");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following::input[1]");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By registerLink = By.xpath("//a[text()='Зарегистрироваться']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Timeouts.DEFAULT_WAIT);
    }

    @Step("Открыть страницу 'Вход'")
    public void open() {
        driver.get(Config.BASE_URL + Config.LOGIN_URL);
    }

    @Step("Авторизация на странице 'Вход' (редирект на главную страницу)")
    public void login(String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        driver.findElement(emailInput).sendKeys(email);

        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        driver.findElement(passwordInput).sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        driver.findElement(loginButton).click();
    }

    @Step("Нажать ссылку 'Зарегистрироваться' на странице 'Вход' (редирект на страницу 'Регистрация')")
    public void clickRegisterLink() {
        wait.until(driver -> driver.findElement(registerLink).isDisplayed());
        driver.findElement(registerLink).click();
    }

}
