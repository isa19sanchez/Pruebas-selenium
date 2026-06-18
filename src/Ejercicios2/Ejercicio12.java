package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio12 {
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
        String tarea = "ejercicio 12";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://www.demoblaze.com");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body")));
        capturar(sitioWeb, tarea, "01_home");
        System.out.println("LOG 1: Inicio: Navegando a Demoblaze y capturando pantalla de inicio.");

        WebElement producto = wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Samsung")));
        producto.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Add to cart")));
        capturar(sitioWeb, tarea, "02_producto");
        System.out.println("LOG 2: Detalle del producto cargado y capturado.");

        driver.findElement(By.linkText("Add to cart")).click();

        Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("LOG 3: Alerta: " + alerta.getText());
        alerta.accept();

        capturar(sitioWeb, tarea, "03_producto_agregado");
        System.out.println("LOG 4: Producto agregado al carrito de forma exitosa.");

        driver.findElement(By.id("cartur")).click();
        wait.until(ExpectedConditions.urlContains("cart"));
        capturar(sitioWeb, tarea, "04_carrito");
        System.out.println("LOG 5: Sección del carrito cargada.");

        driver.findElement(By.xpath("//button[text()='Place Order']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("orderModal")));
        capturar(sitioWeb, tarea, "05_formulario");
        System.out.println("LOG 6: Modal del formulario de compra abierto.");

        driver.findElement(By.id("name")).sendKeys("Isabella");
        capturar(sitioWeb, tarea, "06_datos_incompletos");
        System.out.println("LOG 7: Datos parciales ingresados en el formulario.");

        driver.findElement(By.xpath("//button[text()='Purchase']")).click();

        Alert alertaError = wait.until(ExpectedConditions.alertIsPresent());
        String mensaje = alertaError.getText();
        System.out.println("LOG 8: Validación mostrada por el sistema: " + mensaje);
        alertaError.accept();

        capturar(sitioWeb, tarea, "07_alerta_validacion");
        System.out.println("LOG 9: Alerta de validación de campos obligatorios capturada.");

        System.out.println("LOG 10: Flujo de validación de datos incompletos finalizado con éxito.");

        driver.quit();
        System.out.println("LOG 11: Navegador cerrado de forma segura.");
    }
}