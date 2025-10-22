package Unidad3.glue.pages;

import Unidad3.glue.utils.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BaseClass {
    By locatorModalLogin = By.xpath("//div[@class='returning-wrapper']/div[@class='title']");
    By locatorEmail = By.xpath("//input[@id='Email']");
    By locatorPass = By.id("Password");
    By locatorBotonLogin = By.xpath("//input[@type='submit']");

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
}
