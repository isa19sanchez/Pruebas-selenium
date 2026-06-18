package Ejercicios1;

import org.openqa.selenium.By;
import  org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class num1{
    public static void main(String[] arg) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
            driver.manage().window().maximize();
            //interaccion
            WebElement usuario = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("username"))
            );
            usuario.sendKeys("student");
            WebElement contrasena = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("password"))
            );
            contrasena.sendKeys("Password_invalid");
            driver.findElement(By.cssSelector("button[type='submit']") ).click();



            wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("P")));
            WebElement mensajeError = driver.findElement(By.tagName("p"));

            String errorMensaje= mensajeError.getText();

            System.out.println("El mensaje del error es  " + errorMensaje);

            //validacion
            if (errorMensaje.contains("Invalid credentials")){
                System.out.println("La prueba fue exitosa no dejo ingresar  a un usuario con contraseña invalida");
            } else {
                System.out.println("La prueba fallo");
            }
        }
        finally{
            driver.quit();
        }


    }
}