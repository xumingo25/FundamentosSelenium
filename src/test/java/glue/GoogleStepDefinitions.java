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

public class GoogleStepDefinitions {
    WebDriver driver; //Se crea un objeto para manipular el driver

    @Given("Estoy en el home de google")
    public void estoy_en_el_home_de_google() {
        WebDriverManager.chromedriver().setup(); //Configura el driver de google chrome

        driver = new ChromeDriver(); //se le asigna el driver de chrome

        driver.get("https://www.google.com");

        driver.manage().window().maximize(); //maximizamos el browser

        String titulo = driver.getTitle(); //obtenciòn del titulo de una pàgina

        Assertions.assertEquals("Google",titulo);

    }
    @When("Ingreso en el campo de busqueda {string}")
    public void ingreso_en_el_campo_de_busqueda(String busqueda) {
        By locatorTxtSearch = By.name("q"); //localizador para la caja de texto de busqueda de google

        WebElement txtSearch = driver.findElement(locatorTxtSearch); //Se crea elemento web buscandolo en el driver en base al by

        txtSearch.sendKeys(busqueda);

    }

    @When("Presiono el boton buscar en google")
    public void presiono_el_boton_buscar_en_google() {

        By locatorBtnBuscar = By.xpath("//input[@value='Buscar con Google']");

        WebElement btnBuscar = driver.findElement(locatorBtnBuscar);

        btnBuscar.click();
    }


    @Then("Se visualizan resultados de busqueda")
    public void se_visualizan_resultados_de_busqueda() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

}
