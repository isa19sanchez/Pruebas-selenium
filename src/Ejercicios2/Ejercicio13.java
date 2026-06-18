package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio13 {
    static WebDriver driver;

    public static void capturar(String sitio, String subTarea, String nombre) throws Exception {
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File(carpeta + "/" + nombre + ".png");
        FileHandler.copy(origen, destino);
    }

    public static void main(String[] args) throws Exception {
        String sitioWeb = "automation";
        String tarea = "ejercicio 13";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://automationexercise.com/products");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
        capturar(sitioWeb, tarea, "01_productos");
        System.out.println("LOG 1: Inicio: Navegando a la sección de productos y capturando pantalla de inicio.");

        driver.findElement(By.id("search_product")).sendKeys("ProductoQueNoExiste123");
        capturar(sitioWeb, tarea, "02_busqueda");
        System.out.println("LOG 2: Término de búsqueda ingresado en el campo de texto.");

        driver.findElement(By.id("submit_search")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));
        capturar(sitioWeb, tarea, "03_resultado_busqueda");
        System.out.println("LOG 3: Formulario de búsqueda enviado y pantalla de resultados capturada.");

        int resultados = driver.findElements(By.className("product-image-wrapper")).size();
        System.out.println("LOG 4: Cantidad de resultados encontrados: " + resultados);

        if (resultados == 0) {
            System.out.println("LOG 5: La búsqueda no encontró productos.");
        } else {
            System.out.println("LOG 5: El sistema mostró " + resultados + " resultados.");
        }

        System.out.println("LOG 6: Flujo de validación de búsqueda fallida completado con éxito.");

        driver.quit();
        System.out.println("LOG 7: Navegador cerrado de forma segura.");
    }
}