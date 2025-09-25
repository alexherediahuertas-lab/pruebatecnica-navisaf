package org.example.userInterface.Navisaf;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductsPageSauceDemo {

    public static Target BUTTON_ADD_TO_CART(String buttonDataTest) {
        return Target.the("Botón Add to Cart para " + productName)
                .located(By.xpath("//button[contains(text(),'" + productName + "')]"));
    }
}
