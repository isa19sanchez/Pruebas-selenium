package Ejercicios1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class num3 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        try {

            driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
            driver.manage().window().maximize();

            WebElement botonStart = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.cssSelector("#start button")
                    )
            );

            botonStart.click();
            WebElement textoFinal = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("#finish h4")
                    )
            );

            String mensaje = textoFinal.getText();

            System.out.println("Texto mostrado: " + mensaje);

            if (mensaje.equals("Hello World!")) {
                System.out.println("Prueba exitosa");
            } else {
                System.out.println("Prueba fallida");
            }

        } finally {
            //driver.quit();
        }
    }
}