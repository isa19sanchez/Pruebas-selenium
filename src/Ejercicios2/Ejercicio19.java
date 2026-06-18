package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ejercicio19 {
    static WebDriver driver;

    public static void capturar(String sitio, String subTarea, String nombre) throws Exception {
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String ruta = "evidencias/" + sitio + "/" + subTarea + "/" + nombre + "_" + fecha + ".png";

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File(ruta);
        FileHandler.copy(origen, destino);

        System.out.println("LOG: Evidencia creada: " + destino.getAbsolutePath());
    }

    public static void capturarElemento(WebElement elemento, String sitio, String subTarea, String nombre) throws Exception {
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String ruta = "evidencias/" + sitio + "/" + subTarea + "/" + nombre + "_" + fecha + ".png";

        File origen = elemento.getScreenshotAs(OutputType.FILE);
        File destino = new File(ruta);
        FileHandler.copy(origen, destino);

        System.out.println("LOG: Evidencia creada: " + destino.getAbsolutePath());
    }

    public static void main(String[] args) throws Exception {
        String sitioWeb = "demo";
        String tarea = "ejercicio 19";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://www.demoblaze.com");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
        capturar(sitioWeb, tarea, "01_home");
        System.out.println("LOG 1: Inicio: Navegando a Demoblaze y capturando pantalla principal.");

        WebElement producto = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Samsung galaxy s6")));
        capturarElemento(producto, sitioWeb, tarea, "05_producto");
        System.out.println("LOG 2: Elemento del producto seleccionado capturado individualmente.");

        producto.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Add to cart")));
        capturar(sitioWeb, tarea, "02_producto_abierto");
        System.out.println("LOG 3: Página de detalle del producto cargada.");

        WebElement boton = driver.findElement(By.linkText("Add to cart"));
        capturarElemento(boton, sitioWeb, tarea, "06_boton_add_to_cart");
        System.out.println("LOG 4: Elemento del botón de agregar al carrito capturado individualmente.");

        capturar(sitioWeb, tarea, "03_antes_del_click");
        System.out.println("LOG 5: Captura previa a la activación de la alerta guardada.");

        boton.click();

        Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
        String textoAlerta = alerta.getText();

        System.out.println("LOG 6: Producto seleccionado: Samsung galaxy s6");
        System.out.println("LOG 7: Texto alerta: " + textoAlerta);

        alerta.accept();
        Thread.sleep(2000);

        capturar(sitioWeb, tarea, "04_despues_alerta");
        System.out.println("LOG 8: Captura posterior al cierre de la alerta completada.");

        System.out.println("LOG 9: Flujo de agregado de producto con alerta finalizado con éxito.");

        driver.quit();
        System.out.println("LOG 10: Navegador cerrado de forma segura.");
    }
}