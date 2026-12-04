package tests;

import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import org.testng.annotations.Listeners;
@Listeners(listeners.TestListener.class)

public class LoginTest {

    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void testValidLoginAndAddProduct() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage();
        Assert.assertEquals(inventoryPage.getTitle(), "Products");

        inventoryPage.sortProductsByVisibleText("Price (low to high)");
        inventoryPage.addBackpackToCart();
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");
    }

    @Test
    public void testLockedOutUser() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginAs("locked_out_user", "secret_sauce");

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("locked out"), "Mensaje inesperado: " + error);
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }

}