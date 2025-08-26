package glue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StepDefinitions {
    WebDriver driver;

    @Given("Estoy en el home de spotify")
    public void estoy_en_el_home_de_spotify() throws InterruptedException {
        WebDriverManager.chromedriver().setup(); //Configura el driver de google chrome

        driver = new ChromeDriver();

        driver.get("https://www.spotify.com");

        Thread.sleep(5000); //interrumpir la ejecuciòn 5 segundos

        driver.manage().window().maximize(); //maximizamos el browser

        String titulo = driver.getTitle(); //obtenciòn del titulo de una pàgina

        Assertions.assertEquals("Reproductor web de Spotify: música para todo el mundo",titulo);
    }

    @Given("Presiono el boton registrarse en home de spotify")
    public void presiono_el_boton_registrarse_en_home_de_spotify() {

        //Localizador del boton Registrarse
        By locatorBtnRegistrarte = By.xpath("//button[@data-testid='signup-button']");

        //Creaciòn del elemento WEB
        WebElement btnRegistrarte = driver.findElement(locatorBtnRegistrarte);

        btnRegistrarte.click();

    }
    @When("Ingreso en el campo direccion de correo el valor {string} en formulario de registro")
    public void ingreso_en_el_campo_direccion_de_correo_el_valor_en_formulario_de_registro(String correo) throws InterruptedException {
        Thread.sleep(5000);
        driver.findElement(By.id("username")).sendKeys(correo);

        driver.findElement(By.id("username")).sendKeys(Keys.TAB);
    }

    @Then("Se visualiza mensaje de error {string}")
    public void se_visualiza_mensaje_de_error(String resultadoEsperado) throws InterruptedException {
        Thread.sleep(5000);
        By locatorMensajeError = By.xpath("//span/span");

        String resultadoObtenido = driver.findElement(locatorMensajeError).getText();

        Assertions.assertEquals(resultadoEsperado,resultadoObtenido);
    }


}
