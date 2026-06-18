package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Main {
    static WebDriver driver;

    public static void capturar(String nombre) throws Exception {
        File carpeta = new File("evidencias");

        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        TakesScreenshot screenshot = (TakesScreenshot) driver;

        File origen = screenshot.getScreenshotAs(OutputType.FILE);

        File destino = new File("evidencias/" + nombre + ".png");

        FileHandler.copy(origen, destino);
    }

    public static void main(String[] args) throws Exception {

        driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.manage().window().maximize();

        driver.get("https://automationexercise.com");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

        capturar("01_home");
        //driver.quit();
        driver.get("https://automationexercise.com/products");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));
        capturar("02_products");
        driver.get("https://automationexercise.com/product_details/1");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product_information")));
        capturar("03_product_detail");
        driver.quit();
    }
}