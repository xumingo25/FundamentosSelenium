import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumPrueba {

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup(); //Configura el driver de google chrome

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");

    }
}
