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

public class Ejercicio17 {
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
        String sitioWeb = "orange";
        String tarea = "ejercicio 17";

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
        capturarElemento(botonLogin, sitioWeb, tarea, "06_boton_login");
        System.out.println("LOG 3: Elemento del botón de inicio de sesión capturado individualmente.");

        botonLogin.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));
        capturar(sitioWeb, tarea, "03_dashboard");
        System.out.println("LOG 4: Panel principal (Dashboard) cargado tras la autenticación.");

        WebElement tituloDashboard = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
        capturarElemento(tituloDashboard, sitioWeb, tarea, "07_titulo_dashboard");
        System.out.println("LOG 5: Elemento del título del Dashboard capturado individualmente.");

        WebElement menuLateral = driver.findElement(By.className("oxd-sidepanel"));
        capturarElemento(menuLateral, sitioWeb, tarea, "08_menu_lateral");
        System.out.println("LOG 6: Elemento del menú de navegación lateral capturado individualmente.");

        capturar(sitioWeb, tarea, "04_menu_lateral_visible");
        System.out.println("LOG 7: Captura del estado del panel de navegación guardada.");

        WebElement usuario = driver.findElement(By.className("oxd-userdropdown-name"));
        capturarElemento(usuario, sitioWeb, tarea, "09_usuario");
        System.out.println("LOG 8: Elemento del perfil de usuario capturado de forma individual.");

        capturar(sitioWeb, tarea, "05_usuario_visible");
        System.out.println("LOG 9: Vista de la sección superior del perfil del usuario registrada.");

        try {
            WebElement logo = driver.findElement(By.xpath("//img[contains(@alt,'client brand banner')]"));
            capturarElemento(logo, sitioWeb, tarea, "10_logo");
            System.out.println("LOG 10: Elemento del logo corporativo capturado individualmente.");
        } catch (Exception e) {
            System.out.println("LOG 10: No se encontró el logo corporativo en la interfaz.");
        }

        System.out.println("LOG 11: Flujo ejecutado correctamente con evidencias fechadas.");

        Thread.sleep(2000);
        driver.quit();
        System.out.println("LOG 12: Navegador cerrado de forma segura.");
    }
}