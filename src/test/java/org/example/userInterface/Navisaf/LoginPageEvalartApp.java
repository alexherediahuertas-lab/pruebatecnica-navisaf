package org.example.userInterface.EvalartApp;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class LoginPageEvalartApp extends PageObject {

    public static final Target INPUT_USUARIO = Target.the("Campo usuario").located(By.xpath("//input[@placeholder='Usuario ']"));
    public static final Target INPUT_PASSWORD = Target.the("Campo password").located(By.xpath("//input[@placeholder='Contraseña ']"));
    public static final Target BUTTON_LOGIN = Target.the("Botón iniciar sesion").located(By.xpath("//button[normalize-space()='Enviar']"));
    public static final Target H1_PRUEBA_DE_AUTOMATIZACION = Target.the("H1 PRUEBA DE AUTOMATIZACION iniciar sesion").located(By.xpath("//h1[normalize-space()='Prueba de automatización']"));


}
