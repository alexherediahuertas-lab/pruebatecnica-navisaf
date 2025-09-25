package org.example.userInterface.Navisaf;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class LoginSauceDemoPage extends PageObject {

    public static final Target INPUT_USUARIO = Target.the("Campo Username").located(By.cssSelector("input[data-test='username']"));
    public static final Target INPUT_PASSWORD = Target.the("Campo Password").located(By.cssSelector("input[data-test='password']"));
    public static final Target BUTTON_LOGIN = Target.the("Botón Login").located(By.cssSelector("input[data-test='login-button']"));
    public static final Target TITLE_PRODUCTS = Target.the("TITLE PRODUCTS AFTER LOGIN").located(By.cssSelector("span[data-test='title']"));

}