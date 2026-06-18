package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio5 {
    static WebDriver driver;

    // Método para capturar pantalla completa con soporte para carpetas anidadas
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
        String sitioWeb = "demo";
        String tarea = "ejercicio 5";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        System.out.println("LOG 1: Inicio: Navegando a Demoblaze.");
        driver.get("https://www.demoblaze.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));

        // --- PRODUCTO 1 ---
        driver.findElement(By.linkText("Samsung galaxy s6")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-content")));
        capturarPantalla(sitioWeb, tarea, "01_detalle_producto1");
        System.out.println("LOG 2: Detalle del Producto 1 cargado y capturado.");

        // CORRECCIÓN: Localizar y capturar individualmente el NOMBRE del Producto 1
        WebElement nombreProducto1 = driver.findElement(By.className("name"));
        capturarElemento(nombreProducto1, sitioWeb, tarea, "02_nombre_producto1_individual");
        System.out.println("LOG 3: Producto agregado: " + nombreProducto1.getText());

        // Agregar al carrito
        WebElement botonAdd1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]")));
        botonAdd1.click();

        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        // --- PRODUCTO 2 ---
        System.out.println("LOG 4: Regresando al inicio para seleccionar el segundo producto.");
        driver.get("https://www.demoblaze.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));

        driver.findElement(By.linkText("Nokia lumia 1520")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-content")));
        capturarPantalla(sitioWeb, tarea, "03_detalle_producto2");
        System.out.println("LOG 5: Detalle del Producto 2 cargado y capturado.");

        // CORRECCIÓN: Localizar y capturar individualmente el NOMBRE del Producto 2
        WebElement nombreProducto2 = driver.findElement(By.className("name"));
        capturarElemento(nombreProducto2, sitioWeb, tarea, "04_nombre_producto2_individual");
        System.out.println("LOG 6: Producto agregado: " + nombreProducto2.getText());

        // Agregar al carrito
        WebElement botonAdd2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]")));
        botonAdd2.click();

        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();

        // --- CARRITO Y TOTAL ---
        System.out.println("LOG 7: Navegando al carrito para verificar los productos.");
        driver.findElement(By.id("cartur")).click();

        // Esperamos a que cargue la tabla del carrito (un localizador más preciso que id tbodyid general)
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Place Order')]")));

        // Mantenemos tu pausa de seguridad para que cargue el total de la suma de ambos productos
        Thread.sleep(2000);

        capturarPantalla(sitioWeb, tarea, "05_carrito_con_ambos_productos");
        System.out.println("LOG 8: Pantalla del carrito con ambos productos capturada.");

        // Capturar individualmente el total del carrito
        WebElement elementoTotal = driver.findElement(By.id("totalp"));
        capturarElemento(elementoTotal, sitioWeb, tarea, "06_total_precio_individual");

        String precioTotal = elementoTotal.getText();
        System.out.println("LOG 9: El valor total de la compra es: $" + precioTotal);
        System.out.println("LOG 10: Flujo de dos productos completado con éxito.");

        driver.quit();
        System.out.println("LOG 11: Navegador cerrado.");
    }
}