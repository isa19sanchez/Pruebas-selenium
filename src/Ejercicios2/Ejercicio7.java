package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio7 {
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
        String tarea = "ejercicio 7";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://www.demoblaze.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("navbarExample")));
        capturarPantalla(sitioWeb, tarea, "01_pagina_inicial");
        System.out.println("LOG 1: Inicio: Navegando a Demoblaze y capturando pantalla de inicio.");

        WebElement menuHome = driver.findElement(By.xpath("//a[contains(text(),'Home')]"));
        WebElement menuContact = driver.findElement(By.xpath("//a[contains(text(),'Contact')]"));
        WebElement menuAboutUs = driver.findElement(By.xpath("//a[contains(text(),'About us')]"));
        WebElement menuCart = driver.findElement(By.id("cartur"));
        WebElement menuLogin = driver.findElement(By.id("login2"));

        capturarElemento(menuHome, sitioWeb, tarea, "02_boton_menu_home");
        capturarElemento(menuContact, sitioWeb, tarea, "03_boton_menu_contact");
        capturarElemento(menuAboutUs, sitioWeb, tarea, "04_boton_menu_about_us");
        capturarElemento(menuCart, sitioWeb, tarea, "05_boton_menu_cart");
        capturarElemento(menuLogin, sitioWeb, tarea, "06_boton_menu_login");
        System.out.println("LOG 2: Las 5 opciones del menú superior fueron capturadas individualmente.");

        menuHome = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Home')]")));
        menuHome.click();
        System.out.println("LOG 3: Clic realizado en la opción: HOME.");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));

        menuContact = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Contact')]")));
        menuContact.click();
        System.out.println("LOG 4: Clic realizado en la opción: CONTACT.");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("exampleModalLabel")));
        capturarPantalla(sitioWeb, tarea, "07_menu_contact_modal");
        driver.findElement(By.xpath("//div[@id='exampleModal']//button[@class='close']")).click();
        Thread.sleep(500);

        menuAboutUs = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'About us')]")));
        menuAboutUs.click();
        System.out.println("LOG 5: Clic realizado en la opción: ABOUT US.");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("videoModalLabel")));
        capturarPantalla(sitioWeb, tarea, "08_menu_about_us_modal");
        driver.findElement(By.xpath("//div[@id='videoModal']//button[@class='close']")).click();
        Thread.sleep(500);

        menuCart = wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur")));
        menuCart.click();
        System.out.println("LOG 6: Clic realizado en la opción: CART.");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Place Order')]")));
        capturarPantalla(sitioWeb, tarea, "09_menu_cart_pantalla");

        driver.get("https://www.demoblaze.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));

        menuLogin = wait.until(ExpectedConditions.elementToBeClickable(By.id("login2")));
        menuLogin.click();
        System.out.println("LOG 7: Clic realizado en la opción: LOG IN.");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logInModalLabel")));
        capturarPantalla(sitioWeb, tarea, "10_menu_login_modal");
        driver.findElement(By.xpath("//div[@id='logInModal']//button[@class='close']")).click();
        System.out.println("LOG 8: Modal de Log in cerrado.");

        System.out.println("LOG 9: Flujo completo de validación del menú superior finalizado con éxito.");

        driver.quit();
        System.out.println("LOG 10: Navegador cerrado de forma segura.");
    }
}