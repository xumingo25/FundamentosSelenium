package Unidad2.pages;

import Unidad2.utils.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BaseClass {
    //Centralizar las estrategias de busqueda (By)
    By locatorRegister = By.linkText("Register");



    public HomePage(WebDriver driver) {
        super(driver);
    }

    //Acciones
    public void irARegister(){
        click(locatorRegister);
    }
}
