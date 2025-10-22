package Unidad3.glue;
import Unidad3.glue.pages.HomePage;
import Unidad3.glue.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.hc.core5.util.Asserts;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StepDefinitions {
    WebDriver driver;
    HomePage homePage;
    LoginPage loginPage;


    @Given("el usuario se encuentra en el home")
    public void el_usuario_se_encuentra_en_el_home() {
        //settear driver
        WebDriverManager.chromedriver().setup();
        //instanciar driver
        driver = new ChromeDriver();
        homePage = new HomePage(driver);
        homePage.cargarUrl("https://demowebshop.tricentis.com/");
        homePage.maximizarBrowser();
    }

    @When("selecciona link log in")
    public void selecciona_link_log_in() {
        homePage.irALogin();
        loginPage = new LoginPage(homePage.getDriver()); //Se instancia Login Page
    }

    @Then("se visualiza modal de inicio de sesion")
    public void se_visualiza_modal_de_inicio_de_sesion() {
        Assertions.assertEquals("Returning Customer",loginPage.obtenerTituloModalLogin());
    }

    @Then("caja de texto para el ingreso del mail")
    public void caja_de_texto_para_el_ingreso_del_mail() {
       Assertions.assertTrue(loginPage.obtenerTxtMail());
    }

    @Then("caja de texto para el ingreso del password")
    public void caja_de_texto_para_el_ingreso_del_password() {
        Assertions.assertTrue(loginPage.obtenerTxtPass());

    }

    @Then("boton iniciar sesion")
    public void boton_iniciar_sesion() {
        Assertions.assertTrue(loginPage.obtenerBtnLogin());

    }


    @When("se ingresa mail")
    public void se_ingresa_mail() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("se ingresa password")
    public void se_ingresa_password() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @When("presiona boton Log in")
    public void presiona_boton_log_in() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("se visualiza mensaje de error")
    public void se_visualiza_mensaje_de_error(String docString) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("se visualiza el home del sitio")
    public void se_visualiza_el_home_del_sitio() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }

    @Then("el usuario logeado")
    public void el_usuario_logeado() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }


}
