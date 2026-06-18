package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ejercicio18 {
    static WebDriver driver;

    public static void capturar(String sitio, String subTarea, String nombre) throws Exception {
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String ruta = "evidencias/" + sitio + "/" + subTarea + "/" + nombre + "_" + fecha + ".png";

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File(ruta);
        FileHandler.copy(origen, destino);

        System.out.println("LOG: Evidencia creada: " + destino.getAbsolutePath());
    }

    public static void capturarElemento(WebElement elemento, String sitio, String subTarea, String nombre) throws Exception {
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String ruta = "evidencias/" + sitio + "/" + subTarea + "/" + nombre + "_" + fecha + ".png";

        File origen = elemento.getScreenshotAs(OutputType.FILE);
        File destino = new File(ruta);
        FileHandler.copy(origen, destino);

        System.out.println("LOG: Evidencia creada: " + destino.getAbsolutePath());
    }

    public static void registrar(String seccion) {
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        System.out.println("\n[" + hora + "] " + seccion);
        System.out.println("URL: " + driver.getCurrentUrl());
    }

    public static void main(String[] args) throws Exception {
        String sitioWeb = "wikipedia";
        String tarea = "ejercicio 18";

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // ====== 1 INICIO ======
        driver.get("https://es.wikipedia.org");
        Thread.sleep(2000);

        registrar("Inicio Wikipedia");
        capturar(sitioWeb, tarea, "01_inicio");

        WebElement logo = driver.findElement(By.className("mw-logo"));
        capturarElemento(logo, sitioWeb, tarea, "06_logo");

        // ====== 2 JAVA ======
        driver.get("https://es.wikipedia.org/wiki/Java_(lenguaje_de_programación)");
        Thread.sleep(2000);

        registrar("Java");
        capturar(sitioWeb, tarea, "02_java");

        WebElement tituloJava = driver.findElement(By.id("firstHeading"));
        capturarElemento(tituloJava, sitioWeb, tarea, "07_titulo_java");

        // ====== 3 SELENIUM ======
        driver.get("https://es.wikipedia.org/wiki/Selenium");
        Thread.sleep(2000);

        registrar("Selenium");
        capturar(sitioWeb, tarea, "03_selenium");

        WebElement tituloSelenium = driver.findElement(By.id("firstHeading"));
        capturarElemento(tituloSelenium, sitioWeb, tarea, "08_titulo_selenium");

        // ====== 4 AUTOMATIZACION ======
        driver.get("https://es.wikipedia.org/wiki/Automatización");
        Thread.sleep(2000);

        registrar("Automatización");
        capturar(sitioWeb, tarea, "04_automatizacion");

        WebElement parrafo = driver.findElement(By.xpath("//p"));
        capturarElemento(parrafo, sitioWeb, tarea, "09_primer_parrafo");

        // ====== 5 POO ======
        driver.get("https://es.wikipedia.org/wiki/Programación_orientada_a_objetos");
        Thread.sleep(2000);

        registrar("Programación Orientada a Objetos");
        capturar(sitioWeb, tarea, "05_poo");

        WebElement contenido = driver.findElement(By.id("firstHeading"));
        capturarElemento(contenido, sitioWeb, tarea, "10_titulo_poo");

        System.out.println("\nRecorrido finalizado correctamente.");

        Thread.sleep(3000);
        driver.quit();
        System.out.println("LOG 12: Navegador cerrado de forma segura.");
    }
}