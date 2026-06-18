package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio4 {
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
        String sitioWeb = "wikipedia";
        String tarea = "ejercicio 4";
        String palabraABuscar = "Selenium";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://es.wikipedia.org/wiki/Wikipedia:Portada");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("content")));
        capturarPantalla(sitioWeb, tarea, "01_pagina_principal");
        System.out.println("LOG 1: URL cargada correctamente: " + driver.getCurrentUrl());

        WebElement barraBusqueda = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search")));
        capturarElemento(barraBusqueda, sitioWeb, tarea, "02_barra_busqueda_individual");
        System.out.println("LOG 2: Barra de búsqueda identificada y capturada de forma individual.");

        WebElement botonBuscar = driver.findElement(By.className("cdx-search-input__end-button"));
        capturarElemento(botonBuscar, sitioWeb, tarea, "03_boton_busqueda_individual");
        System.out.println("LOG 3: Botón de búsqueda identificado y capturado de forma individual.");

        barraBusqueda.sendKeys(palabraABuscar);
        System.out.println("LOG 4: Palabra buscada en la interfaz: '" + palabraABuscar + "'");
        botonBuscar.click();

        WebElement tituloArticulo = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
        capturarPantalla(sitioWeb, tarea, "04_resultado_busqueda_completo");
        System.out.println("LOG 5: Página de resultados cargada por completo.");

        capturarElemento(tituloArticulo, sitioWeb, tarea, "05_titulo_articulo_individual");
        System.out.println("LOG 6: Título del artículo capturado de forma individual.");

        capturarPantalla(sitioWeb, tarea, "06_pantalla_titulo_contexto");

        String textoResultado = tituloArticulo.getText();
        System.out.println("LOG 7: Resultado encontrado de forma exitosa en Wikipedia: " + textoResultado);
        System.out.println("LOG 8: Flujo de consulta finalizado correctamente.");

        driver.quit();
        System.out.println("LOG 9: Navegador cerrado de forma segura.");
    }
}