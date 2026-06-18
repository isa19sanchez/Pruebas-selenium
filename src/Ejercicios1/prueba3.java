package Ejercicios1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class prueba3 {
    public static void main(String[] arg) {


        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            driver.get("https://practicetestautomation.com/practice-test-login");
            driver.manage().window().maximize();
            //interaccion
            WebElement usuario = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("username"))
            );
            usuario.sendKeys("usuario_invalido");
            WebElement contrasena = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password"))
            );
            contrasena.sendKeys("Password123");
            WebElement boton = driver.findElement(By.id("submit"));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error")));

            WebElement mensajeError = driver.findElement(By.id("error"));
            String errorMensaje = mensajeError.getText();

            //validacion
            if (errorMensaje.contains("Your username is invalid!")) {
                System.out.println("La prueba fue exitosa no dejo ingresar a un usario invalido");
            } else {
                System.out.println("Prueba falla");
            }
        }
        finally{
            driver.quit();
        }


    }
}