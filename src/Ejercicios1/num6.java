package Ejercicios1;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class num6 {

    public static void main(String[] args) throws IOException {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            // Abrir página
            driver.get("https://practicetestautomation.com/practice-test-login/");
            driver.manage().window().maximize();

            // Usuario
            WebElement usuario = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("username")
                    )
            );
            usuario.sendKeys("student");

            // Contraseña
            WebElement contrasena = driver.findElement(By.id("password"));
            contrasena.sendKeys("Password123");

            // Botón login
            driver.findElement(By.id("submit")).click();

            // Esperar página después del login
            WebElement mensaje = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.tagName("h1")
                    )
            );

            String texto = mensaje.getText();

            // Validar login exitoso
            if (texto.equals("Logged In Successfully")) {

                System.out.println("Login exitoso");

                // Tomar captura
                File captura = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.FILE);

                // Ruta destino
                File destino = new File("evidencia_login_exitoso.png");

                // Guardar captura
                FileHandler.copy(captura, destino);

                System.out.println("Captura guardada en: "
                        + destino.getAbsolutePath());

            } else {
                System.out.println("La prueba falló");
            }

        } finally {

            // Cerrar navegador
            driver.quit();
        }
    }
}