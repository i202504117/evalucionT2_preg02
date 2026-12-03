import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Paths;
import java.time.Duration;
public class LoginAcmeBankTest {
    private WebDriver driver;

    @BeforeEach
    void configurarWebDriver() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().deleteAllCookies();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        String rutaHtml = Paths.get("src", "test", "resources", "login_acmebank.html")
                .toAbsolutePath()
                .toUri()
                .toString();
        driver.get(rutaHtml);
    }

    @Test
    void verificarCargaPaginaLogin() {
    }

    @Test
    void escenario1_loginExitoso() {
        driver.findElement(By.id("username")).sendKeys("admin");
        driver.findElement(By.id("password")).sendKeys("12345");
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensajeElemento = driver.findElement(By.id("mensaje"));
        assertEquals("Bienvenido, admin", mensajeElemento.getText().trim());
    }
    @Test
    void escenario2_credencialesInvalidas() {
        driver.findElement(By.id("username")).sendKeys("usuario_falso");
        driver.findElement(By.id("password")).sendKeys("clave_mala");
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensajeElemento = driver.findElement(By.id("mensaje"));
        assertEquals("Credenciales inválidas", mensajeElemento.getText().trim());
    }
    @Test
    void escenario3_camposVacios() {
        driver.findElement(By.id("username")).sendKeys("");
        driver.findElement(By.id("password")).sendKeys("");
        driver.findElement(By.id("loginBtn")).click();

        WebElement mensajeElemento = driver.findElement(By.id("mensaje"));
        assertEquals("Todos los campos son obligatorios", mensajeElemento.getText().trim());
    }
    @AfterEach
    void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
