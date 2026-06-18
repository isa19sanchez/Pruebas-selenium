package Ejercicios2;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio11 {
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
        String sitioWeb = "demo";
        String tarea = "ejercicio 11";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://www.demoblaze.com");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
        capturar(sitioWeb, tarea, "01_home");
        System.out.println("LOG 1: Inicio: Navegando a Demoblaze y capturando pantalla de inicio.");

        driver.findElement(By.id("cartur")).click();
        Thread.sleep(3000);
        System.out.println("LOG 2: Clic realizado en el menú del carrito.");
        System.out.println("LOG 3: URL actual: " + driver.getCurrentUrl());

        capturar(sitioWeb, tarea, "02_carrito_vacio");

        int cantidadProductos = driver.findElements(By.xpath("//tr[@class='success']")).size();
        if (cantidadProductos == 0) {
            System.out.println("LOG 4: No se encontraron productos agregados al carrito.");
        } else {
            System.out.println("LOG 4: Se encontraron " + cantidadProductos + " productos.");
        }

        System.out.println("LOG 5: Flujo de validación de carrito vacío completado con éxito.");

        driver.quit();
        System.out.println("LOG 6: Navegador cerrado de forma segura.");
    }
}