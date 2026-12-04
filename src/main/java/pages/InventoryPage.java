package pages;

import driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InventoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Localizadores encapsulados
    private By pageTitle = By.className("title");
    private By sortDropdown = By.className("product_sort_container");
    private By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private By shoppingCartBadge = By.className("shopping_cart_badge");
    private By shoppingCartLink = By.className("shopping_cart_link");

    // Constructores
    public InventoryPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Acciones y consultas
    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle)).getText();
    }

    public void sortProductsByVisibleText(String optionText) {
        Select select = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(sortDropdown)));
        select.selectByVisibleText(optionText);
    }

    public void addBackpackToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(addBackpackButton)).click();
    }

    public String getCartBadgeCount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(shoppingCartBadge)).getText();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(shoppingCartLink)).click();
    }
}