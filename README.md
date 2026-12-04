# Selenium Swag Labs Portfolio

Proyecto de automatización de pruebas web end-to-end sobre **Swag Labs** (`https://www.saucedemo.com/`) utilizando **Java 11**, **Selenium WebDriver**, **TestNG**, **Page Object Model (POM)**, **DataFaker** y **ExtentReports**.

## Arquitectura y características

* **Page Object Model (POM):** clases `LoginPage`, `InventoryPage`, `CartPage` y `CheckoutPage` con esperas explícitas (`WebDriverWait`).
* **Gestión de WebDriver en paralelo:** `DriverManager` con `ThreadLocal<WebDriver>` para aislar instancias de navegador entre hilos.
* **Datos dinámicos:** generación de datos de checkout con **DataFaker**.
* **Reportes y capturas:** `ExtentManager` y `TestListener` (`ITestListener`) con generación de `ExtentReport.html` y capturas automáticas ante fallos.
* **Ejecución paralela:** suite configurada en `testng.xml`.

## Requisitos

* JDK 11
* Maven 3+
* Google Chrome instalado

## Cómo ejecutar las pruebas

Con Maven desde terminal o desde IntelliJ IDEA ejecutando `testng.xml`:

```bash
mvn test -Dsurefire.suiteXmlFiles=testng.xml