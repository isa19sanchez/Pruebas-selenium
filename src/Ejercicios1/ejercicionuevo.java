package Ejercicios1;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicionuevo {
    public static void main(String[]arg){

        WebDriver driver = new ChromeDriver();
        WebDriverWait  wait = new WebDriverWait(driver,Duration.ofSeconds(10));

        try{
            driver.get("https://www.wikipedia.org/");
            driver.manage().window().maximize();
            WebElement cajaBusqueda= wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.name("search"))

            );
            cajaBusqueda.sendKeys("Selenium");
            cajaBusqueda.sendKeys(Keys.ENTER);

            WebElement encabezado = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading"))
            );
            String TextoEncabezado = encabezado.getText();
            System.out.println("el texto del encabezado es : "+ TextoEncabezado);

            //validacion
            if (TextoEncabezado.toLowerCase().contains("selenium")){
                System.out.println("Paso la prueba , busco la palabra selenium");

            }
            else {
                System.out.println("No paso la prueba , no hizo la busqueda ");
            }

        }finally {
            driver.quit();

        }

    }
}



