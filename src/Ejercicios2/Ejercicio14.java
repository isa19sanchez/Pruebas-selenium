package Ejercicios2;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio14 {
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
        String sitioWeb = "orange";
        String tarea = "ejercicio 14";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        capturar(sitioWeb, tarea, "01_login");
        System.out.println("LOG 1: Inicio: Navegando a OrangeHRM y capturando pantalla de login.");

        boolean usuario = driver.findElement(By.name("username")).isDisplayed();
        boolean password = driver.findElement(By.name("password")).isDisplayed();
        boolean botonLogin = driver.findElement(By.xpath("//button[@type='submit']")).isDisplayed();
        boolean forgotPassword = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("orangehrm-login-forgot-header"))).isDisplayed();

        System.out.println("LOG 2: Campo usuario: " + usuario);
        System.out.println("LOG 3: Campo contraseña: " + password);
        System.out.println("LOG 4: Botón login: " + botonLogin);
        System.out.println("LOG 5: Forgot Password: " + forgotPassword);

        capturar(sitioWeb, tarea, "02_elementos_validados");
        System.out.println("LOG 6: Captura de pantalla de los elementos validados guardada.");

        System.out.println("LOG 7: Flujo de validación de la interfaz de login finalizado con éxito.");

        Thread.sleep(3000);
        driver.quit();
        System.out.println("LOG 8: Navegador cerrado de forma segura.");
    }
}