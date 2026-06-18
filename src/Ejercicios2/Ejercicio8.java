package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class Ejercicio8 {
    static WebDriver driver;

    public static void capturarPantalla(String sitio, String subTarea, String nombre) throws Exception {
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File(carpeta + "/" + nombre + ".png");
        FileHandler.copy(origen, destino);
    }

    public static void capturarElemento(WebElement elemento, String sitio, String subTarea, String nombre) throws Exception {
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        File origen = elemento.getScreenshotAs(OutputType.FILE);
        File destino = new File(carpeta + "/" + nombre + ".png");
        FileHandler.copy(origen, destino);
    }

    public static void main(String[] args) throws Exception {
        String sitioWeb = "demo";
        String tarea = "ejercicio 8";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://www.demoblaze.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
        capturarPantalla(sitioWeb, tarea, "01_pagina_inicial");
        System.out.println("LOG 1: Inicio: Navegando a Demoblaze y capturando pantalla de inicio.");

        WebElement categoriaLaptops = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Laptops')]")));
        capturarElemento(categoriaLaptops, sitioWeb, tarea, "02_enlace_categoria_individual");
        System.out.println("LOG 2: Enlace de la categoría 'Laptops' identificado y capturado.");

        categoriaLaptops.click();
        System.out.println("LOG 3: Categoría seleccionada: Laptops.");

        Thread.sleep(2000);

        capturarPantalla(sitioWeb, tarea, "03_categoria_seleccionada_completa");
        System.out.println("LOG 4: Pantalla de la categoría seleccionada guardada.");

        List<WebElement> productosVisibles = driver.findElements(By.xpath("//div[@id='tbodyid']/div"));
        System.out.println("LOG 5: Cantidad de productos visibles: " + productosVisibles.size());

        if (productosVisibles.size() > 0) {
            WebElement primeraTarjeta = productosVisibles.get(0);
            capturarElemento(primeraTarjeta, sitioWeb, tarea, "04_tarjeta_producto_individual");
            System.out.println("LOG 6: Primera tarjeta de producto de la categoría filtrada capturada individualmente.");
        }

        capturarPantalla(sitioWeb, tarea, "05_productos_mostrados_contexto");
        System.out.println("LOG 7: Pantalla final de productos mostrados capturada en su contexto.");

        System.out.println("LOG 8: Flujo de filtrado por categoría finalizado con éxito.");

        driver.quit();
        System.out.println("LOG 9: Navegador cerrado de forma segura.");
    }
}