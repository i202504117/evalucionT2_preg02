import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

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

    @AfterEach
    void cerrarNavegador() {
        if (driver != null) {
            driver.quit();
        }
    }
}
