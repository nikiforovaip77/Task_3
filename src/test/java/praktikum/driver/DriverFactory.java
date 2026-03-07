package praktikum.driver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    public static WebDriver createDriver() {
        String browser = System.getProperty("browser", "chrome");
        System.out.println("Запуск браузера: " + browser);

        switch (browser.toLowerCase()) {
            case "yandex":
                return createYandexDriver();
            case "chrome":
            default:
                return createChromeDriver();
        }
    }

    private static WebDriver createChromeDriver() {

        System.out.println("Запуск Chrome через WebDriverManager");

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");

        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver() {

        System.out.println("Запуск Yandex Browser");

        WebDriverManager.chromedriver().driverVersion("144").setup();

        ChromeOptions options = new ChromeOptions();

        String yandexBinaryPath =
                System.getenv("LOCALAPPDATA") +
                        "\\Yandex\\YandexBrowser\\Application\\browser.exe";

        options.setBinary(yandexBinaryPath);

        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--user-data-dir=" + System.getProperty("java.io.tmpdir") + "yandex-profile");
        options.addArguments("--start-maximized");

        return new ChromeDriver(options);
    }
}