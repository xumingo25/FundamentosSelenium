package Unidad1.ejemploSeleniumJunit;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class TestCasesDemoWeb {
    private static int numberOfCase = 0;
    private WebDriver driver; //no maneja esperas


    //ANTES DE TODO
    @BeforeAll
    public static void beforeSuite(){
        //PRECONDICIONES A NIVEL DE SUITE
        System.out.println("EJECUCIÓN SUITE DE PRUEBAS CURSO SECURITY");
        System.out.println("-----------------------------------------");
        System.out.println("PREPARANDO DATA DE PRUEBAS, CONEXIONES, ACCESOS y BLA BLA BLA.....");
        WebDriverManager.chromedriver().setup();


    }

    //ANTES DEL TEST
    @BeforeEach
    public void beforeTests(){
        numberOfCase++;
        System.out.println("EJECUTANDO TEST: "+ numberOfCase);
        //PRECONDICIONES A NIVEL DE PASOS PREVIOS EN CADA TEST

        driver = new ChromeDriver(); //CREACIÔN DE OBJETOS BASE A NIVEL GLOBAL

        //Manejar con hasta 30 segundos el tiempo de espera para manipular un elemento web
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

        //Tiempo de carga de las paginas
        driver.manage().timeouts().pageLoadTimeout(60,TimeUnit.SECONDS);

        //Tiempo de carga de los elementos asincronos (javaScript)
        driver.manage().timeouts().setScriptTimeout(30,TimeUnit.SECONDS);


        driver.get("https://demowebshop.tricentis.com/"); //CONFIGURACIONES
        System.out.println("Titulo Pagina web: "+driver.getTitle()); //VERIFICACIÔN PRECONDICIÔN

        //Maximizar el sitio manage()
        driver.manage().window().maximize(); //CONFIGURACIONES
        //Thread.sleep(5000); //espera si o si 5 segundos - FIJO
    }

    @AfterAll
    public static void afterSuite(){
        System.out.println("SE FINALIZA SUITE DE PRUEBAS.....IMPRIMIENDO REPORTE......");
    }

    @AfterEach
    public void postTests(){
        System.out.println("Pos condiciones test nro: "+numberOfCase);
        driver.close();
    }

    //TEST
    @Order(1)
    @Test
    public void CP001_CREATE_ACCOUNT() throws InterruptedException {

        By locatorLinkRegister = By.linkText("Register");

        //WebElement (instancia del boton en el codigo)
        WebElement btnRegister = driver.findElement(locatorLinkRegister);

        btnRegister.click();

        By locatorGeneroslocatorGeneros = By.xpath("//input[@type='radio']");

        List<WebElement> generos = driver.findElements(locatorGeneroslocatorGeneros);

        generos.get(0).click();
        Thread.sleep(2000);


        driver.findElement(By.id("FirstName")).sendKeys("Pobre domingo");

        //lastname
        driver.findElement(By.name("LastName")).sendKeys("Saavedra");

        //email
        driver.findElement(By.xpath("//input[@data-val-required='Email is required.']")).sendKeys("domingo.saavedra.111@algo.com");

        //password
        driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("123456");

        //Confirm password
        driver.findElement(By.name("ConfirmPassword")).sendKeys("123456");

        //click en register
        driver.findElement(By.id("register-button")).click();

        Assertions.assertEquals("Your registration completed",driver.findElement(By.xpath("//div[@class='result' and normalize-space(text())='Your registration completed']")).getText());

    }

    //TEST
    @Order(2)
    @Test
    public void CP002_ERROR_CREATE_ACCOUNT_MAIL_EXISTS() throws InterruptedException {
        By locatorLinkRegister = By.linkText("Register");

        //WebElement (instancia del boton en el codigo)
        WebElement btnRegister = driver.findElement(locatorLinkRegister);

        btnRegister.click();

        By locatorGeneroslocatorGeneros = By.xpath("//input[@type='radio']");

        List<WebElement> generos = driver.findElements(locatorGeneroslocatorGeneros);

        generos.get(0).click();
        Thread.sleep(2000);

        driver.findElement(By.id("FirstName")).sendKeys("Pobre domingo");

        //lastname
        driver.findElement(By.name("LastName")).sendKeys("Saavedra");

        //email
        driver.findElement(By.xpath("//input[@data-val-required='Email is required.']")).sendKeys("domingo.saavedra.6@algo.com");

        //password
        driver.findElement(By.xpath("//input[@id='Password']")).sendKeys("123456");

        //Confirm password
        driver.findElement(By.name("ConfirmPassword")).sendKeys("123456");

        //click en register
        driver.findElement(By.id("register-button")).click();

        Assertions.assertEquals("The specified email already exists",driver.findElement(By.xpath("//li[text()='The specified email already exists']")).getText());
    }


}
