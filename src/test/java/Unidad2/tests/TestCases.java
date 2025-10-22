package Unidad2.tests;

import Unidad2.pages.HomePage;
import Unidad2.pages.RegisterPage;
import Unidad2.utils.DataDriven;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class TestCases {
    //Atributos
    WebDriver driver;
    HomePage home;
    RegisterPage register;
    ArrayList<String> dataPruebas; //null



    //ANTES DE TODO
    @BeforeAll
    public static void beforeSuite(){
        WebDriverManager.chromedriver().setup(); //Setup driver para usar Chrome
    }

    //ANTES DEL TEST
    @BeforeEach
    public void beforeTests(){
        dataPruebas = new ArrayList<>(); //[]
        driver = new ChromeDriver(); //Se instancia el driver de chrome
        home = new HomePage(driver); //Se instancian las Page's
        register = new RegisterPage(home.getDriver());

        home.cargarUrl("https://demowebshop.tricentis.com/");
        home.maximizarBrowser();
    }

    @AfterAll
    public static void afterSuite(){
    }

    @AfterEach
    public void postTests(){
       }

    //TEST
    @Order(1)
    @Test
    public void CP001_CREATE_ACCOUNT() throws InterruptedException {
        dataPruebas = DataDriven.getData("CP001_CREATE_ACCOUNT");
        home.irARegister();
        register.crearCuenta(Integer.parseInt(dataPruebas.get(1)),dataPruebas.get(2),dataPruebas.get(3),dataPruebas.get(4),dataPruebas.get(5),dataPruebas.get(6));
        Assertions.assertEquals(dataPruebas.get(7),register.getMensajeCtaOK());
    }

    //TEST
    @Order(2)
    @Test
    public void CP002_ERROR_CREATE_ACCOUNT_MAIL_EXISTS() throws InterruptedException {
        home.irARegister();
        register.crearCuenta(0,"Domingo","Saavedra","mailprueba1110001@gmail.com","Tsoft1234","Tsoft1234");
        Assertions.assertEquals("The specified email already exists",register.getErrorMensajeCta_MailUsed());
    }

    @Order(3)
    @Test
    public void CP003_ERROR_CREATE_ACCOUNT_USER_EMPTY() throws InterruptedException {
        home.irARegister();
        register.crearCuenta(0,"","Saavedra","mailprueba1110001@gmail.com","Tsoft1234","Tsoft1234");
        Assertions.assertEquals("First name is required.",register.getErrorUserEmpty());
    }


}
