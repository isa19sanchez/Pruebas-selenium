package Ejercicios1;

import org.openqa.selenium.By;
import  org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class prueba2 {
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
            usuario.sendKeys("student");
            WebElement contrasena = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password"))
            );
            contrasena.sendKeys("Password123");
            WebElement boton = driver.findElement(By.id("submit"));

            boton.click();

            wait.until(ExpectedConditions.urlContains("logged-in-successfully"));
            WebElement mensaje = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.tagName("H1"))
            );
            String textoMensaje = mensaje.getText();

            //validacion
            if (textoMensaje.contains("Logged In Successfully")) {
                System.out.println("Paso la prueba Ingreso de manera correcta al login");
            } else {
                System.out.println("No paso la prueba");
            }
        }
        finally{
            driver.quit();
        }


    }
}