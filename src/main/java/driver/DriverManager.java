package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driverThreadLocal.get() == null) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");

            WebDriver webDriver = new ChromeDriver(options);
            driverThreadLocal.set(webDriver);
        }
        return driverThreadLocal.get();
    }

    public static void quitDriver() {
        WebDriver webDriver = driverThreadLocal.get();
        if (webDriver != null) {
            webDriver.quit();
            driverThreadLocal.remove();
        }
    }
}