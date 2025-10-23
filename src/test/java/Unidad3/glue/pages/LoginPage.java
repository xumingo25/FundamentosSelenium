package Unidad3.glue.pages;

import Unidad3.glue.utils.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BaseClass {
    By locatorModalLogin = By.xpath("//div[@class='returning-wrapper']/div[@class='title']");
    By locatorEmail = By.xpath("//input[@id='Email']");
    By locatorPass = By.id("Password");
    By locatorBotonLogin = By.xpath("//input[@value='Log in']");
    By locatorErrorLogin = By.xpath("//div[@class='validation-summary-errors']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public String obtenerTituloModalLogin(){
        return obtenerTexto(locatorModalLogin);
    }

    //Devuelve true si se visualiza el txt para ingresar el mail en el page de login
    public boolean obtenerTxtMail(){
        return validarElementoWeb(locatorEmail);
    }

    //Devuelve true si se visualiza el txt para ingresar el txtx de password en el page de login
    public boolean obtenerTxtPass(){
        return validarElementoWeb(locatorPass);
    }

    //Devuelve true si se visualiza el txt para ingresar el boton login en el page de login
    public boolean obtenerBtnLogin(){
        return validarElementoWeb(locatorBotonLogin);
    }

    public void ingresarEmail(String email) {
       //esperarWebElement(locatorEmail).sendKeys(email);
        agregarTexto(locatorEmail,email);
    }

    public void ingresarPassword(String password) {
        agregarTexto(locatorPass,password);

    }

    public void login() {
        click((locatorBotonLogin));
    }

    public void login(String user,String pass){
        agregarTexto(locatorEmail,user);
        agregarTexto(locatorPass,pass);
        click((locatorBotonLogin));
    }

    public String obtenerErrorLogin() {
        return obtenerTexto(locatorErrorLogin);
    }
}
