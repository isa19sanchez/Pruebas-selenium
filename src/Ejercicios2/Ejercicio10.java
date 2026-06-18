package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio10 {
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
        String tarea = "ejercicio 10";

        String nombreUsuario = "Isabella Dev";
        String correoUsuario = "isabella.dev@test.com";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://automationexercise.com/login");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("signup-form")));
        capturarPantalla(sitioWeb, tarea, "01_pagina_inicio_registro");
        System.out.println("LOG 1: Inicio: Navegando a la sección de Login y Registro de Automation Exercise.");

        WebElement campoNombre = driver.findElement(By.xpath("//div[@class='signup-form']//input[@name='name']"));
        capturarElemento(campoNombre, sitioWeb, tarea, "02_campo_nombre_individual");
        System.out.println("LOG 2: Campo Nombre de registro identificado y capturado.");

        WebElement campoCorreo = driver.findElement(By.xpath("//div[@class='signup-form']//input[@name='email']"));
        capturarElemento(campoCorreo, sitioWeb, tarea, "03_campo_correo_individual");
        System.out.println("LOG 3: Campo Correo de registro identificado y capturado.");

        WebElement botonSignup = driver.findElement(By.xpath("//div[@class='signup-form']//button[@type='submit']"));
        capturarElemento(botonSignup, sitioWeb, tarea, "04_boton_signup_individual");
        System.out.println("LOG 4: Botón Signup identificado y capturado.");

        campoNombre.sendKeys(nombreUsuario);
        campoCorreo.sendKeys(correoUsuario);
        System.out.println("LOG 5: Datos principales usados para el inicio del registro - Nombre: " + nombreUsuario + ", Correo: " + correoUsuario);

        capturarPantalla(sitioWeb, tarea, "05_datos_ingresados_formulario_inicial");
        System.out.println("LOG 6: Captura del bloque de datos iniciales completada.");

        botonSignup.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("id_gender2")));
        capturarPantalla(sitioWeb, tarea, "06_formulario_registro_completo");
        System.out.println("LOG 7: Formulario detallado de registro cargado y capturado en pantalla completa.");

        System.out.println("LOG 8: Proceso inicial de registro de usuario validado con éxito.");

        driver.quit();
        System.out.println("LOG 9: Navegador cerrado de forma segura.");
    }
}