package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class Ejercicio2 {
    static WebDriver driver;

    // Método para capturar pantalla completa con soporte para carpetas anidadas
    public static void capturarPantalla(String sitio, String subTarea, String nombre) throws Exception {
        // Construye la ruta: evidencias/automation/ejercicio 2
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File(carpeta + "/" + nombre + ".png");
        FileHandler.copy(origen, destino);
    }

    // Método para capturar un elemento web individual con soporte para carpetas anidadas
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
        // Definimos los nombres de las carpetas para este ejercicio específico
        String sitioWeb = "automation";
        String tarea = "ejercicio 2";

        String productoABuscar = "dress";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        // 1. Navegación inicial
        System.out.println("[LOG 1] Iniciando prueba: Navegando a Automation Exercise.");
        driver.get("https://automationexercise.com");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));

        // 2. Ir a productos de forma directa (Solución al bloqueo por anuncio publicitario)
        System.out.println("[LOG 2] Navegando de forma directa a la sección de productos.");
        driver.get("https://automationexercise.com/products");

        // Esperar la carga de la tienda y capturar pantalla completa
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));
        capturarPantalla(sitioWeb, tarea, "01_seccion_productos");
        System.out.println("[LOG 3] Sección 'Products' cargada y capturada con éxito.");

        // 3. Capturar campos de forma individual
        WebElement campoBusqueda = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
        capturarElemento(campoBusqueda, sitioWeb, tarea, "02_campo_busqueda");
        System.out.println("[LOG 4] Campo de búsqueda identificado y capturado individualmente.");

        // Identificar y capturar botón de búsqueda de forma individual
        WebElement botonBuscar = driver.findElement(By.id("submit_search"));
        capturarElemento(botonBuscar, sitioWeb, tarea, "03_boton_buscar");
        System.out.println("[LOG 5] Botón de búsqueda identificado y capturado individualmente.");

        // 4. Ejecutar la búsqueda
        campoBusqueda.sendKeys(productoABuscar);
        System.out.println("[LOG 6] Búsqueda realizada: Texto ingresado '" + productoABuscar + "'.");
        botonBuscar.click();

        // 5. Esperar resultados y capturar pantalla completa
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title")));
        capturarPantalla(sitioWeb, tarea, "04_resultado_busqueda");

        // 6. Validación de resultados en el bloque lógico
        List<WebElement> productosEncontrados = driver.findElements(By.xpath("//div[@class='single-products']"));

        if (productosEncontrados.size() > 0) {
            System.out.println("[LOG 7] Resultados encontrados. Se detectaron " + productosEncontrados.size() + " productos.");

            // Capturar la primera tarjeta del producto de manera individual
            // Pasando correctamente las variables de ubicación
            WebElement tarjetaIndividual = productosEncontrados.get(0);
            capturarElemento(tarjetaIndividual, sitioWeb, tarea, "05_tarjeta_producto_individual");
            System.out.println("[LOG 8] Primera tarjeta de producto capturada individualmente.");

            // Capturar la pantalla general de éxito
            capturarPantalla(sitioWeb, tarea, "06_producto_encontrado_contexto");
            System.out.println("[LOG 9] Pantalla del producto encontrado en los resultados guardada.");

        } else {
            System.out.println("[LOG 7] Alerta: No se encontraron productos para la búsqueda: " + productoABuscar);
            System.out.println("[LOG 8] Omitiendo capturas individuales.");
        }

        // Cierre de sesión del driver
        driver.quit();
        System.out.println("[LOG 10] Navegador cerrado correctamente. Fin del ejercicio.");
    }
}