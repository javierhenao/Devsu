package prueba.com.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import groovy.time.Duration;


public class PruebaPage {
	
	protected static final Logger logger = LoggerFactory.getLogger(PruebaPage.class);	
	
	public void Pruebamain(String[] args) {
        System.setProperty("webdriver.chrome.driver", "\\src\\test\\resources\\Drivers\\chromedriver.exe"); // Ajusta el path a tu ChromeDriver

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Esperas explícitas

        try {
            // 1️⃣ Acceder a la página de login
            driver.get("https://tasks.evalartapp.com/automatization/");
            driver.findElement(By.name("username")).sendKeys("993226");
            driver.findElement(By.name("password")).sendKeys("10df2f32286b7120My0zLTYyMjM5OQ==30e0c83e6c29f1c3");
            driver.findElement(By.xpath("//button[@type='submit']")).click();

            // 2️⃣ Obtener el número total de ciclos
            WebElement cicloTexto = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[contains(text(),'Se encuentra en el ciclo')]")));
            String cicloInfo = cicloTexto.getText(); // Ejemplo: "Se encuentra en el ciclo 1 de 14"
            int totalCiclos = Integer.parseInt(cicloInfo.split("de")[1].trim()); // Extraer el total de ciclos

            // 3️⃣ Iterar hasta completar todos los ciclos
            for (int i = 0; i < totalCiclos; i++) {
                try {
                    // 4️⃣ Extraer coordenadas desde el elemento <p>
                    WebElement coordenadasTexto = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("p.text-center.text-xl.font-bold")));
                    String texto = coordenadasTexto.getText(); // Ejemplo: "(8,3);(1,5);(-5,-4);(-1,1);(6,0)"

                    // 5️⃣ Convertir coordenadas en una lista de pares (X, Y)
                    String[] pares = texto.split(";");
                    for (String par : pares) {
                        par = par.replace("(", "").replace(")", ""); // Eliminar paréntesis
                        String[] valores = par.split(",");
                        int x = Integer.parseInt(valores[0].trim());
                        int y = Integer.parseInt(valores[1].trim());

                        // 6️⃣ Buscar en la matriz el botón con las coordenadas correctas
                        List<WebElement> botones = driver.findElements(By.cssSelector("button.grid_button"));
                        WebElement botonCorrecto = null;

                        for (WebElement boton : botones) {
                            String dataX = boton.getAttribute("data-x");
                            String dataY = boton.getAttribute("data-y");

                            if (dataX != null && dataY != null) {
                                int botonX = Integer.parseInt(dataX);
                                int botonY = Integer.parseInt(dataY);

                                if (botonX == x && botonY == y) {
                                    botonCorrecto = boton;
                                    break;
                                }
                            }
                        }

                        if (botonCorrecto != null) {
                            botonCorrecto.click();
                        } else {
                            System.out.println("No se encontró el botón con coordenadas: (" + x + "," + y + ")");
                            driver.navigate().refresh();
                            i = -1; // Reiniciar el ciclo
                            break;
                        }

                        // 7️⃣ Esperar a que el modal aparezca
                        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("modal")));

                        // 8️⃣ Capturar la pregunta y calcular la suma de los números
                        WebElement modal = driver.findElement(By.className("modal"));
                        List<WebElement> numeros = modal.findElements(By.className("numero"));

                        int suma = 0;
                        for (WebElement numero : numeros) {
                            suma += Integer.parseInt(numero.getText());
                        }

                        // 9️⃣ Ingresar la respuesta y enviar
                        WebElement inputRespuesta = modal.findElement(By.tagName("input"));
                        inputRespuesta.sendKeys(String.valueOf(suma));
                        modal.findElement(By.tagName("button")).click();

                        // 🔟 Esperar a que avance al siguiente ciclo
                        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//p[contains(text(),'Se encuentra en el ciclo')]"), "Se encuentra en el ciclo " + (i + 2)));

                        System.out.println("Ciclo " + (i + 1) + " completado correctamente.");
                    }
                } catch (Exception e) {
                    System.out.println("Error en ciclo " + (i + 1) + ", reiniciando...");
                    driver.navigate().refresh();
                    i = -1; // Reiniciar ciclo desde el inicio
                }
            }

            // 🔹 Al completar los ciclos, obtener el hash de éxito
            WebElement hashElemento = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("hash")));
            String hashExito = hashElemento.getText();
            System.out.println("Hash de éxito: " + hashExito);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
	

}
