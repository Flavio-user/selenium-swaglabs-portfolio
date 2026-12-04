package tests;

import driver.DriverManager;
import net.datafaker.Faker;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import reports.ExtentManager;

import java.util.Locale;

@Listeners(listeners.TestListener.class)
public class CheckoutTest {

    private WebDriver driver;
    private Faker faker;

    @BeforeSuite
    public void beforeSuiteSetup() {
        faker = new Faker(new Locale("es", "AR"));
    }

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void testCompleteCheckoutWithFakerData() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginAs("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.addBackpackToCart();
        inventoryPage.goToCart();

        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.getFirstItemName().contains("Backpack"),
                "El producto en el carrito deberia ser Sauce Labs Backpack");
        cartPage.clickCheckout();

        String firstName = faker.name().firstName();
        String lastName = faker.name().lastName();
        String postalCode = faker.address().zipCode();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillInformation(firstName, lastName, postalCode);
        checkoutPage.finishOrder();

        Assert.assertEquals(checkoutPage.getCompleteHeaderText(), "Thank you for your order!");
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @AfterSuite
    public void afterSuiteTeardown() {
        ExtentManager.getExtentReport().flush();
    }
}