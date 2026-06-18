package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio15 {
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
        String sitioWeb = "orange";
        String tarea = "ejercicio 15";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        capturar(sitioWeb, tarea, "01_login");
        System.out.println("LOG 1: Inicio: Navegando a OrangeHRM y capturando pantalla de login.");

        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        capturar(sitioWeb, tarea, "02_datos_ingresados");
        System.out.println("LOG 2: Credenciales de acceso ingresadas en el formulario.");

        WebElement botonLogin = driver.findElement(By.xpath("//button[@type='submit']"));
        capturarElemento(botonLogin, sitioWeb, tarea, "04_boton_login");
        System.out.println("LOG 3: Elemento del botón de inicio de sesión capturado individualmente.");

        botonLogin.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
        capturar(sitioWeb, tarea, "03_dashboard");
        System.out.println("LOG 4: Panel principal (Dashboard) cargado tras la autenticación.");

        WebElement tituloDashboard = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
        capturarElemento(tituloDashboard, sitioWeb, tarea, "05_titulo_dashboard");
        System.out.println("LOG 5: Elemento del título del Dashboard capturado individualmente.");

        WebElement menuLateral = driver.findElement(By.className("oxd-sidepanel"));
        capturarElemento(menuLateral, sitioWeb, tarea, "06_menu_lateral");
        System.out.println("LOG 6: Elemento del menú de navegación lateral capturado individualmente.");

        System.out.println("LOG 7: Autenticación exitosa y panel cargado correctamente.");
        System.out.println("LOG 8: Flujo de inicio de sesión y validación de elementos completado con éxito.");

        Thread.sleep(3000);
        driver.quit();
        System.out.println("LOG 9: Navegador cerrado de forma segura.");
    }
}