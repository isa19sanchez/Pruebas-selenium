package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio3 {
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
        String sitioWeb = "orange";
        String tarea = "ejercicio 3";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("orangehrm-login-slot")));
        capturarPantalla(sitioWeb, tarea, "01_pantalla_inicial_login");
        System.out.println("LOG 1: Inicio: Navegando a la página de login de OrangeHRM y capturando inicio.");

        WebElement campoUsuario = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        capturarElemento(campoUsuario, sitioWeb, tarea, "02_campo_usuario_vacio");

        WebElement campoContrasena = driver.findElement(By.name("password"));
        capturarElemento(campoContrasena, sitioWeb, tarea, "03_campo_contrasena_vacio");

        WebElement botonLogin = driver.findElement(By.xpath("//button[@type='submit']"));
        capturarElemento(botonLogin, sitioWeb, tarea, "04_boton_login");
        System.out.println("LOG 2: Elementos de interfaz (inputs y botón) identificados y capturados individualmente.");

        campoUsuario.sendKeys("UsuarioInvalido");
        campoContrasena.sendKeys("ClaveErronea123");
        capturarPantalla(sitioWeb, tarea, "05_formulario_diligenciado");
        System.out.println("LOG 3: Credenciales inválidas ingresadas en el formulario.");

        botonLogin.click();

        WebElement mensajeError = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("oxd-alert")));
        capturarElemento(mensajeError, sitioWeb, tarea, "06_mensaje_error_individual");

        capturarPantalla(sitioWeb, tarea, "07_pantalla_error_completa");

        String textoError = mensajeError.getText().replace("\n", " - ");
        System.out.println("LOG 4: Error mostrado en la interfaz: " + textoError);
        System.out.println("LOG 5: Flujo de validación de error completado con éxito.");

        driver.quit();
        System.out.println("LOG 6: Navegador cerrado de forma segura.");
    }
}