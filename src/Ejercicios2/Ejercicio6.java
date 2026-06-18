package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio6 {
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
        // Estructura de carpetas requerida
        String sitioWeb = "automation";
        String tarea = "ejercicio 6";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        System.out.println("LOG 1: Iniciando prueba: Navegando a la sección Contact Us de Automation Exercise.");
        driver.get("https://automationexercise.com/contact_us");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("contact-us-form")));
        capturarPantalla(sitioWeb, tarea, "01_pagina_de_contacto_vacia");
        System.out.println("LOG 2: Página de contacto cargada y capturada con éxito.");

        WebElement campoNombre = driver.findElement(By.name("name"));
        capturarElemento(campoNombre, sitioWeb, tarea, "02_campo_nombre_individual");

        WebElement campoEmail = driver.findElement(By.name("email"));
        capturarElemento(campoEmail, sitioWeb, tarea, "03_campo_email_individual");

        WebElement campoAsunto = driver.findElement(By.name("subject"));
        capturarElemento(campoAsunto, sitioWeb, tarea, "04_campo_asunto_individual");

        WebElement campoMensaje = driver.findElement(By.id("message"));
        capturarElemento(campoMensaje, sitioWeb, tarea, "05_campo_mensaje_individual");

        WebElement botonEnviar = driver.findElement(By.name("submit"));
        capturarElemento(botonEnviar, sitioWeb, tarea, "06_boton_enviar_individual");
        System.out.println("LOG 3: Los 5 elementos de la interfaz fueron capturados de forma individual.");

        campoNombre.sendKeys("Isabella Test");
        System.out.println("LOG 4: Campo Nombre diligenciado.");

        campoEmail.sendKeys("isabella@test.com");
        System.out.println("LOG 5: Campo Email diligenciado.");

        campoAsunto.sendKeys("Soporte Técnico");
        System.out.println("LOG 6: Campo Asunto diligenciado.");

        campoMensaje.sendKeys("Esta es una prueba automatizada para el formulario de contacto.");
        System.out.println("LOG 7: Campo Mensaje diligenciado.");

        capturarPantalla(sitioWeb, tarea, "07_formulario_lleno_completo");
        System.out.println("LOG 8: Captura del formulario lleno guardada correctamente.");

        botonEnviar.click();


        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        System.out.println("LOG 9: Alerta de confirmación del navegador aceptada.");

        WebElement mensajeExito = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("status")
        ));

        capturarPantalla(sitioWeb, tarea, "08_mensaje_final_completo");
        System.out.println("LOG 10: Mensaje de éxito detectado en pantalla: " + mensajeExito.getText());
        System.out.println("LOG 11: Flujo del formulario de contacto finalizado con éxito.");


        driver.quit();
        System.out.println("LOG 12: Navegador cerrado de forma segura.");
    }
}