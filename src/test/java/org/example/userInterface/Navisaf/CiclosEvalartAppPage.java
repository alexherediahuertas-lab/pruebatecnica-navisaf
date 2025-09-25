package org.example.userInterface.EvalartApp;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class CiclosEvalartAppPage extends PageObject {
    public static final Target TEXT_CANTIDAD_LETRA = Target.the("Texto Cantidad Letra").located(By.xpath("/html/body/div[2]/form/div[1]/div[1]/p"));

    public static final Target TEXT_AREA = Target.the("Campo Text Area").located(By.xpath("//textarea[@placeholder='Texto']"));
    public static final Target SELECT = Target.the("Select").located(By.xpath("//select[@name='select']"));
//
//    public static Target SELECT(String resultado2ComoString) {
//        return Target.the("SELECT").located(By.xpath(String.format("//input[@type='radio' and @value='%s']", resultado2ComoString)));
//    }
    public static final Target TEXT_OPERACION = Target.the("Texto Operación").located(By.xpath("/html/body/div[2]/form/div[1]/div[2]/p[2]"));
    public static final Target TEXT_OPERACION2 = Target.the("Texto Operación 2").located(By.xpath("/html/body/div[2]/form/div[1]/div[4]/p[2]"));
    public static final Target BUTTON_ENVIAR = Target.the("Botón Enviar").located(By.xpath("//button[normalize-space()='Enviar']"));


}
