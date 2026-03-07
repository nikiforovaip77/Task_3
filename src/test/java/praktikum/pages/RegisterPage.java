package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.config.Config;
import praktikum.config.Timeouts;

public class RegisterPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы на странице "Зарегистрироваться"
    private final By nameInput = By.xpath("//label[text()='Имя']/following::input[1]");
    private final By emailInput = By.xpath("//label[text()='Email']/following::input[1]");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following::input[1]");
    private final By registerButton = By.xpath("//button[contains(text(), 'Зарегистрироваться')]");
    private final By loginLink = By.linkText("Войти");
    private final By passwordError = By.cssSelector(".input__error");

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Timeouts.DEFAULT_WAIT);
    }

    @Step("Открыть страницу 'Регистрация'")
    public void open() {
        driver.get(Config.BASE_URL + Config.REGISTER_URL);
    }

    @Step("Ввод данных пользователя в форму регистрации")
    public void register(String name, String email, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        driver.findElement(nameInput).sendKeys(name);

        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        driver.findElement(emailInput).sendKeys(email);

        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        driver.findElement(passwordInput).sendKeys(password);

        wait.until(ExpectedConditions.elementToBeClickable(registerButton));
        driver.findElement(registerButton).click();
    }

    @Step("Нажать ссылку 'Войти' на странице 'Регистрация' (редирект на страницу 'Вход')")
    public void clickLoginLink() {
        wait.until(driver -> driver.findElement(loginLink).isDisplayed());
        driver.findElement(loginLink).click();
        wait.until(ExpectedConditions.urlContains(Config.LOGIN_URL));
    }

    @Step("Проверка вывода сообщения 'Некорректный пароль'")
    public boolean isPasswordErrorDisplayed() {
        try {
            wait.until(driver -> !driver.findElements(passwordError).isEmpty());
            return true;
                } catch (Exception e) {
            return false;
        }
    }

    @Step("Проверка текста сообщения 'Некорректный пароль'")
    public String getPasswordErrorText() {
        try {
            return wait.until(driver -> !driver.findElement(passwordError).getText().isEmpty())
                    ? driver.findElement(passwordError).getText() : "";
            } catch (Exception e) {
            return "";
        }
    }
}
