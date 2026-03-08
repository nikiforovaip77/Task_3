package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import praktikum.config.Timeouts;

public class HeaderComponent {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Локаторы для элементов в хедере
    private final By personalAccountButton = By.xpath("//a[@href='/account']"); // кнопка "Личный Кабинет"
    private final By constructorHeaderButton = By.xpath("//p[text()='Конструктор']");
    private final By headerLogoButton = By.cssSelector("div[class*='AppHeader_header__logo'] a[href='/']"); // логотип

    public HeaderComponent(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Timeouts.DEFAULT_WAIT);
    }

    @Step("Нажать кнопку 'Конструктор'")
    public void clickConstructorHeaderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorHeaderButton));
        driver.findElement(constructorHeaderButton).click();
    }

    @Step("Нажать на логотип")
    public void clickHeaderLogoButton() {
        wait.until(ExpectedConditions.elementToBeClickable(headerLogoButton));
        driver.findElement(headerLogoButton).click();
    }

    @Step("Нажать кнопку 'Личный кабинет'")
    public void clickPersonalAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(headerLogoButton));
        driver.findElement(personalAccountButton).click();
    }

}
