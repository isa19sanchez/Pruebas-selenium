package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio1 {
    static WebDriver driver;

    // Método para capturar pantalla completa con soporte para subcarpetas anidadas
    public static void capturarPantalla(String sitio, String subTarea, String nombre) throws Exception {
        // Construye la ruta: evidencias/demo/ejercicio 1
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs(); // Crea 'demo' y luego 'ejercicio 1' automáticamente
        }
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File(carpeta + "/" + nombre + ".png");
        FileHandler.copy(origen, destino);
    }

    // Método para capturar un elemento individual con soporte para subcarpetas anidadas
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
        // Definimos las variables para organizar las carpetas del ejercicio
        String sitioWeb = "demo";
        String tarea = "ejercicio 1";

        // Inicializacion
        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        // 1. Navegar
        System.out.println("LOG 1= Se inicia la prueba.");
        driver.get("https://www.demoblaze.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
        capturarPantalla(sitioWeb, tarea, "01_pagina_inicial");
        System.out.println("LOG 2= Página inicial cargada y captura de pantalla.");

        // 2. Capturar la tarjeta del producto
        WebElement tarjetaProducto = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='card h-100']")
        ));
        capturarElemento(tarjetaProducto, sitioWeb, tarea, "02_tarjeta_producto");
        System.out.println("LOG 3= Tarjeta del producto capturada individualmente.");

        // 3. Entrar al detalle del producto
        driver.findElement(By.linkText("Samsung galaxy s6")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("product-content")));
        capturarPantalla(sitioWeb, tarea, "03_detalle_producto");
        System.out.println("LOG 4= Detalle del producto cargado y capturado.");

        // 4. Capturar botón Add to Cart y clicar
        WebElement botonAddToCart = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(),'Add to cart')]")
        ));
        capturarElemento(botonAddToCart, sitioWeb, tarea, "04_boton_add_to_cart");
        botonAddToCart.click();
        System.out.println("LOG 5= Botón 'Add to cart' capturado y presionado.");

        // 5. Manejar la alerta (Pop-up de confirmación)
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        System.out.println("LOG 6= Alerta de confirmación aceptada.");

        // 6. Ir al Carrito
        driver.findElement(By.id("cartur")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Place Order')]")));
        capturarPantalla(sitioWeb, tarea, "05_carrito");
        System.out.println("LOG 7= Carrito de compras cargado y capturado.");

        // 7. Abrir formulario y completar datos de compra
        driver.findElement(By.xpath("//button[contains(text(),'Place Order')]")).click();

        // Esperar a que el campo del nombre sea completamente visible y editable
        wait.until(ExpectedConditions.elementToBeClickable(By.id("name")));

        // Rellenar los campos con los IDs correctos de la página
        driver.findElement(By.id("name")).sendKeys("Test Name");
        driver.findElement(By.id("card")).sendKeys("1234567890");
        System.out.println("LOG 8= Formulario rellenado con éxito.");

        // Hacer clic en el botón Purchase
        driver.findElement(By.xpath("//button[contains(text(),'Purchase')]")).click();
        System.out.println("LOG 9= Formulario enviado.");

        // 8. Confirmación final de la compra
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("sweet-alert")));
        capturarPantalla(sitioWeb, tarea, "06_confirmacion_compra");
        driver.findElement(By.xpath("//button[contains(text(),'OK')]")).click();
        System.out.println("LOG 10= Compra finalizada con éxito y capturada.");

        // Cierre seguro del navegador
        driver.quit();
        System.out.println("LOG 11= Navegador cerrado. Prueba finalizada.");
    }
}