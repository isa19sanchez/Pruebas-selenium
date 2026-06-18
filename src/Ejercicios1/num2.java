package Ejercicios1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class num2 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {

            // Abrir página
            driver.get("https://the-internet.herokuapp.com/add_remove_elements/");
            driver.manage().window().maximize();

            // Esperar botón Add Element
            WebElement botonAgregar = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//button[text()='Add Element']")
                    )
            );

            // Hacer clic 3 veces
            botonAgregar.click();
            botonAgregar.click();
            botonAgregar.click();

            // Contar botones Delete
            List<WebElement> botonesDelete = driver.findElements(
                    By.cssSelector(".added-manually")
            );

            System.out.println("Botones Delete encontrados: " + botonesDelete.size());

            // Eliminar uno de los botones
            botonesDelete.get(0).click();

            // Volver a contar botones restantes
            List<WebElement> botonesRestantes = driver.findElements(
                    By.cssSelector(".added-manually")
            );

            System.out.println("Botones restantes: " + botonesRestantes.size());

            // Validación
            if (botonesRestantes.size() == 2) {
                System.out.println("Prueba exitosa: quedaron exactamente 2 botones Delete.");
            } else {
                System.out.println("Prueba fallida.");
            }

        } finally {

            // Cerrar navegador
            //driver.quit();
        }
    }
}