package Ejercicios1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Set;

public class num5 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {

            // Abrir página
            driver.get("https://the-internet.herokuapp.com/windows");
            driver.manage().window().maximize();

            // Guardar ventana principal
            String ventanaPrincipal = driver.getWindowHandle();

            // Clic en Click Here
            driver.findElement(By.linkText("Click Here")).click();

            // Obtener todas las ventanas
            Set<String> ventanas = driver.getWindowHandles();

            // Cambiar a la nueva ventana
            for (String ventana : ventanas) {

                if (!ventana.equals(ventanaPrincipal)) {
                    driver.switchTo().window(ventana);
                    break;
                }
            }

            // Validar texto
            WebElement texto = driver.findElement(By.tagName("h3"));
            String mensaje = texto.getText();

            System.out.println("Texto encontrado: " + mensaje);

            if (mensaje.equals("New Window")) {
                System.out.println("Prueba exitosa");
            } else {
                System.out.println("Prueba fallida");
            }

            // Cerrar nueva ventana
            driver.close();

            // Regresar a ventana principal
            driver.switchTo().window(ventanaPrincipal);

        } finally {

            // Cerrar navegador
            driver.quit();
        }
    }
}