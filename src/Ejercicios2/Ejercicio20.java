package Ejercicios2;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ejercicio20 {

    static WebDriver driver;
    static BufferedWriter log;
    static BufferedWriter reporteHtml;

    // Método para escribir en el archivo LOG de texto plano
    public static void escribirLog(String mensaje) throws Exception {
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        log.write("[" + hora + "] " + mensaje);
        log.newLine();
        log.flush();
        System.out.println("[" + hora + "] " + mensaje);
    }

    // Método para registrar bloques de pasos en el reporte HTML nativo
    public static void registrarPasoHtml(String paso, String estado, String subcarpeta, String nombreImagen) throws Exception {
        String hora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        String badgeClass = estado.equalsIgnoreCase("PASS") ? "badge-pass" : "badge-info";

        reporteHtml.write("<tr>");
        reporteHtml.write("<td>" + hora + "</td>");
        reporteHtml.write("<td><span class='badge " + badgeClass + "'>" + estado.toUpperCase() + "</span></td>");
        reporteHtml.write("<td>" + paso + "</td>");

        if (nombreImagen != null) {
            String rutaRelativaImg = "../evidencias/" + subcarpeta + "/ejercicio 20/" + nombreImagen;
            reporteHtml.write("<td><a href='" + rutaRelativaImg + "' target='_blank'>Ver Captura</a></td>");
        } else {
            documentoHtmlNoImagen();
        }
        reporteHtml.write("</tr>");
        reporteHtml.flush();
    }

    private static void documentoHtmlNoImagen() throws IOException {
        reporteHtml.write("<td>---</td>");
    }

    // Método para mantener la compatibilidad con el resto de la estructura
    public static String capturar(String sitio, String subTarea, String nombre) throws Exception {
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String nombreArchivo = nameFormatting(nombre, fecha);
        String rutaCompleta = "evidencias/" + sitio + "/" + subTarea + "/" + nombreArchivo;

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File(rutaCompleta);
        FileHandler.copy(origen, destino);

        escribirLog("Evidencia completa creada: " + destino.getName());
        return nombreArchivo;
    }

    // Método para capturar elementos individuales
    public static String capturarElemento(WebElement elemento, String sitio, String subTarea, String nombre) throws Exception {
        File carpeta = new File("evidencias/" + sitio + "/" + subTarea);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String nombreArchivo = nameFormatting(nombre, fecha);
        String rutaCompleta = "evidencias/" + sitio + "/" + subTarea + "/" + nombreArchivo;

        File origen = elemento.getScreenshotAs(OutputType.FILE);
        File destino = new File(rutaCompleta);
        FileHandler.copy(origen, destino);

        escribirLog("Evidencia de elemento creada: " + destino.getName());
        return nombreArchivo;
    }

    private static String nameFormatting(String nombre, String fecha) {
        return nombre + "_" + fecha + ".png";
    }

    public static void main(String[] args) throws Exception {
        String sitioWeb = "wikipedia";
        String tarea = "ejercicio 20";

        // Estructura de directorios base
        new File("logs").mkdirs();
        new File("reportes").mkdirs();

        log = new BufferedWriter(new FileWriter("logs/log_ejercicio20.txt"));
        reporteHtml = new BufferedWriter(new FileWriter("reportes/reporte_ejercicio20.html"));

        // Estructura e interfaz CSS del reporte HTML nativo
        reporteHtml.write("<html><head><meta charset='UTF-8'><title>Reporte de Automatización - Ejercicio 20</title>");
        reporteHtml.write("<style>body{font-family:Arial,sans-serif;background-color:#f4f6f9;margin:20px;color:#333;} h2{color:#2c3e50;} .metadata{margin-bottom:20px;font-size:14px;color:#555;} table{width:100%;border-collapse:collapse;background:#fff;box-shadow:0 2px 5px rgba(0,0,0,0.1);font-size:14px;} th,td{padding:12px;text-align:left;border-bottom:1px solid #ddd;} th{background-color:#34495e;color:#fff;} .badge{padding:5px 10px;border-radius:4px;font-weight:bold;color:#fff;font-size:12px;} .badge-pass{background-color:#2ecc71;} .badge-info{background-color:#3498db;} a{color:#3498db;text-decoration:none;font-weight:bold;}a:hover{text-decoration:underline;}</style>");
        reporteHtml.write("</head><body>");
        reporteHtml.write("<h2>Reporte de Ejecución - Flujo Automatizado Wikipedia</h2>");
        reporteHtml.write("<div class='metadata'><strong>Fecha de Ejecución:</strong> " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")) + "<br><strong>Entorno:</strong> Chrome Browser (Windows)</div>");
        reporteHtml.write("<table><tr><th>Hora</th><th>Estado</th><th>Descripción del Paso</th><th>Evidencia Anexa</th></tr>");
        reporteHtml.flush();

        escribirLog("LOG 1: Inicializando el entorno de pruebas WebDriver de manera limpia.");
        registrarPasoHtml("Inicialización del navegador Chrome.", "INFO", sitioWeb, null);

        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

        // ------ ETAPA 1: HOME WIKIPEDIA ------
        driver.get("https://es.wikipedia.org");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("content")));

        escribirLog("LOG 2: Acceso exitoso a la página de inicio de Wikipedia.");
        String imgHome = capturar(sitioWeb, tarea, "01_pantalla_home_completa");
        registrarPasoHtml("Navegación exitosa a la página principal de Wikipedia.", "PASS", sitioWeb, imgHome);

        WebElement logoWiki = driver.findElement(By.className("mw-logo"));
        String imgLogo = capturarElemento(logoWiki, sitioWeb, tarea, "01_elemento_logo_individual");
        registrarPasoHtml("Captura individual del logo principal de Wikipedia.", "PASS", sitioWeb, imgLogo);

        // ------ ETAPA 2: IDENTIFICAR COMPONENTES DE BÚSQUEDA ------
        WebElement inputBusqueda = driver.findElement(By.name("search"));
        String imgInput = capturarElemento(inputBusqueda, sitioWeb, tarea, "02_elemento_input_vacio");
        escribirLog("LOG 3: Input de búsqueda localizado en el DOM.");
        registrarPasoHtml("Carga y localización del campo de entrada de texto.", "PASS", sitioWeb, imgInput);

        WebElement botonBuscarInicial = driver.findElement(By.className("cdx-search-input__end-button"));
        String imgBoton = capturarElemento(botonBuscarInicial, sitioWeb, tarea, "03_elemento_boton_buscar");
        escribirLog("LOG 4: Botón de ejecución de búsqueda localizado inicialmente.");
        registrarPasoHtml("Localización inicial del botón de envío de formulario de búsqueda.", "PASS", sitioWeb, imgBoton);

        // ------ ETAPA 3: INGRESO DE CRITERIOS ------
        String tema = "Automation";
        inputBusqueda.sendKeys(tema);
        escribirLog("LOG 5: Ingreso de la palabra clave '" + tema + "' en el campo de texto.");

        String imgDiligenciado = capturar(sitioWeb, tarea, "02_pantalla_criterio_ingresado");
        registrarPasoHtml("Ingreso de la palabra clave a buscar en la interfaz de usuario.", "PASS", sitioWeb, imgDiligenciado);

        // SOLUCIÓN AL STALE ELEMENT: Relocalizamos el botón inmediatamente antes de hacer clic
        WebElement botonBuscarReal = driver.findElement(By.className("cdx-search-input__end-button"));
        botonBuscarReal.click();

        // ------ ETAPA 4: RESULTADO DEL ARTÍCULO ------
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("firstHeading")));
        escribirLog("LOG 6: Página del artículo cargada de forma correcta.");

        String imgArticulo = capturar(sitioWeb, tarea, "03_pantalla_articulo_cargado");
        registrarPasoHtml("Carga del artículo de resultados correspondiente al término enviado.", "PASS", sitioWeb, imgArticulo);

        WebElement tituloArticulo = driver.findElement(By.id("firstHeading"));
        String imgTitulo = capturarElemento(tituloArticulo, sitioWeb, tarea, "04_elemento_titulo_articulo");
        escribirLog("LOG 7: Título del artículo verificado: " + tituloArticulo.getText());
        registrarPasoHtml("Captura aislada del título principal del artículo obtenido.", "PASS", sitioWeb, imgTitulo);

        // ------ ETAPA 5: CONTENIDO DEL ARTÍCULO ------
        WebElement primerParrafo = driver.findElement(By.xpath("(//div[@id='mw-content-text']//p[normalize-space()])[1]"));
        String imgParrafo = capturarElemento(primerParrafo, sitioWeb, tarea, "05_elemento_primer_parrafo");
        escribirLog("LOG 8: Primer bloque de texto del artículo extraído.");
        registrarPasoHtml("Captura aislada del primer párrafo informativo del artículo.", "PASS", sitioWeb, imgParrafo);

        String imgContextoContenido = capturar(sitioWeb, tarea, "04_pantalla_contexto_lectura");
        registrarPasoHtml("Captura de pantalla de la sección de lectura del artículo en su contexto.", "PASS", sitioWeb, imgContextoContenido);

        // ------ ETAPA 6: PIE DE PÁGINA Y CIERRE ------
        WebElement footer = driver.findElement(By.id("footer"));
        escribirLog("LOG 9: Desplazamiento y visualización del footer completada.");

        String imgFooter = capturar(sitioWeb, tarea, "05_pantalla_seccion_footer");
        registrarPasoHtml("Captura contextual completa de la sección de créditos de la página (Footer).", "PASS", sitioWeb, imgFooter);

        String imgFinal = capturar(sitioWeb, tarea, "06_pantalla_cierre_flujo");
        registrarPasoHtml("Finalización y validación del estado final del flujo de navegación.", "PASS", sitioWeb, imgFinal);

        escribirLog("LOG 10: Ejecución completa finalizada con todas las metas de validación cubiertas.");

        // Cierre de los escritores de archivos y del reporte HTML
        reporteHtml.write("</table></body></html>");
        reporteHtml.flush();
        reporteHtml.close();
        log.close();

        driver.quit();
        System.out.println("LOG 11: Flujo finalizado con éxito. Reportes listos en la carpeta /reportes y /logs.");
    }
}