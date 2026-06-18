package Ejercicios1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class num4 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            // Abrir página
            driver.get("https://the-internet.herokuapp.com/javascript_alerts");
            driver.manage().window().maximize();

            // Hacer clic en el botón de alerta
            WebElement botonAlerta = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[text()='Click for JS Alert']")
                    )
            );

            botonAlerta.click();

            // Esperar alerta
            wait.until(ExpectedConditions.alertIsPresent());

            // Cambiar control a la alerta
            Alert alerta = driver.switchTo().alert();

            // Aceptar alerta
            alerta.accept();

            // Obtener mensaje final
            WebElement resultado = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("result")
                    )
            );

            String mensaje = resultado.getText();

            System.out.println("Mensaje mostrado: " + mensaje);

            // Validación
            if (mensaje.contains("You successfully clicked an alert")) {
                System.out.println("Prueba exitosa");
            } else {
                System.out.println("Prueba fallida");
            }

        } finally {

            // Cerrar navegador
            driver.quit();
        }
    }
}