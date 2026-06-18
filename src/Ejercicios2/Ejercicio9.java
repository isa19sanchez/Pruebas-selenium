package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.util.List;

public class Ejercicio9 {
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
        String sitioWeb = "automation";
        String tarea = "ejercicio 9";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://automationexercise.com/products");

        WebElement contenedorProductos = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));
        capturarPantalla(sitioWeb, tarea, "01_pantalla_completa_productos");
        System.out.println("LOG 1: Inicio: Navegando a la sección de productos y capturando pantalla completa.");

        List<WebElement> tarjetasProductos = driver.findElements(By.xpath("//div[@class='single-products']"));
        System.out.println("LOG 2: Cantidad de productos detectados: " + tarjetasProductos.size());

        if (tarjetasProductos.size() >= 3) {
            capturarElemento(tarjetasProductos.get(0), sitioWeb, tarea, "02_tarjeta_individual_1");
            capturarElemento(tarjetasProductos.get(1), sitioWeb, tarea, "03_tarjeta_individual_2");
            capturarElemento(tarjetasProductos.get(2), sitioWeb, tarea, "04_tarjeta_individual_3");
            System.out.println("LOG 3: Tres tarjetas de productos individuales capturadas con éxito.");

            WebElement primeraTarjeta = tarjetasProductos.get(0);

            WebElement precioProducto = primeraTarjeta.findElement(By.xpath(".//h2"));
            capturarElemento(precioProducto, sitioWeb, tarea, "05_precio_producto_individual");
            System.out.println("LOG 4: Elemento del precio capturado individualmente.");

            WebElement nombreProducto = primeraTarjeta.findElement(By.xpath(".//p"));
            capturarElemento(nombreProducto, sitioWeb, tarea, "06_nombre_producto_individual");
            System.out.println("LOG 5: Elemento del nombre capturado individualmente.");

            WebElement imagenProducto = primeraTarjeta.findElement(By.xpath(".//img"));
            capturarElemento(imagenProducto, sitioWeb, tarea, "07_imagen_producto_individual");
            System.out.println("LOG 6: Elemento de la imagen capturado individualmente.");
        } else {
            System.out.println("LOG 3: Alerta: No se encontraron suficientes productos para realizar las capturas individuales.");
        }

        System.out.println("LOG 7: Validación de productos visibles finalizada con éxito.");

        driver.quit();
        System.out.println("LOG 8: Navegador cerrado de forma segura.");
    }
}
