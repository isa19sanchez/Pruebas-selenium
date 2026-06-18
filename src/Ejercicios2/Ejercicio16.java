package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.time.Duration;

public class Ejercicio16 {
    static WebDriver driver;

    public static void capturar(String sitio, String subTarea, String nombre) throws Exception {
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
        String sitioWeb = "wikipedia";
        String tarea = "ejercicio 16";

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://es.wikipedia.org");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("search")));
        capturar(sitioWeb, tarea, "01_wikipedia_inicio");
        System.out.println("LOG 1: Inicio: Navegando a Wikipedia y capturando inicio.");

        String tema = "Java";
        driver.findElement(By.name("search")).sendKeys(tema);
        capturar(sitioWeb, tarea, "02_busqueda");
        System.out.println("LOG 2: Término de búsqueda '" + tema + "' ingresado.");

        driver.findElement(By.name("search")).sendKeys(Keys.ENTER);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
        capturar(sitioWeb, tarea, "03_articulo");
        System.out.println("LOG 3: Artículo de Wikipedia cargado y capturado.");

        WebElement titulo = driver.findElement(By.id("firstHeading"));
        capturarElemento(titulo, sitioWeb, tarea, "04_titulo");
        System.out.println("LOG 4: Elemento del título capturado individualmente.");

        WebElement primerParrafo = driver.findElement(By.xpath("(//div[@id='mw-content-text']//p[normalize-space()])[1]"));
        capturarElemento(primerParrafo, sitioWeb, tarea, "05_primer_parrafo");
        System.out.println("LOG 5: Primer párrafo del artículo capturado individualmente.");

        try {
            WebElement tabla = driver.findElement(By.className("infobox"));
            capturarElemento(tabla, sitioWeb, tarea, "06_tabla_lateral");
            System.out.println("LOG 6: Tabla lateral (infobox) capturada de forma individual.");
        } catch (Exception e) {
            System.out.println("LOG 6: El artículo no tiene tabla lateral.");
        }

        System.out.println("LOG 7: Tema consultado: " + tema);
        System.out.println("LOG 8: Título obtenido: " + titulo.getText());
        System.out.println("LOG 9: Flujo de consulta en Wikipedia finalizado con éxito.");

        Thread.sleep(3000);
        driver.quit();
        System.out.println("LOG 10: Navegador cerrado de forma segura.");
    }
}