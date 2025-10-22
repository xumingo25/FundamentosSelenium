package Unidad3.glue.pages;
import Unidad3.glue.utils.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BaseClass {
    //Centralizar las estrategias de busqueda (By)
    By locatorRegister = By.linkText("Register");

    By locatorLogin = By.linkText("Log in");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    //Acciones
    public void irARegister(){
        click(locatorRegister);
    }

    public void irALogin(){
        click(locatorLogin);
    }
}
