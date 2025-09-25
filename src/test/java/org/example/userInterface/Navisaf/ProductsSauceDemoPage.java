package org.example.userInterface.Navisaf;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductsSauceDemoPage {

    public static Target BUTTON_ADD_TO_CART(String buttonDataTest) {
        return Target.the("Botón Add to Cart para " + buttonDataTest).located(By.cssSelector("button[data-test='"+buttonDataTest+"']"));
    }
    public static final Target ICON_SHOPPING_CART = Target.the("íCONO PARA IR AL CARRITO DE COMPRAS").located(By.cssSelector("a[data-test='shopping-cart-link']"));
    public static Target INVENTORY_ITEM_NAME(String productName) {
        return Target.the("Nombre del producto").located(By.xpath("//div[contains(@class,'inventory_item_name') and contains(text(),'"+productName+"')]"));
    }
    // Java
//    public static Target INVENTORY_ITEM_PRICE(String productPrice) {
//        return Target.the("Precio del producto").located(By.xpath("//div[contains(@class,'item_pricebar')]//div[contains(@class,'inventory_item_price') and text(),'" + productPrice + "')]"));
//    }
    public static final Target BUTTON_CHECKOUT = Target.the("BOTÓN PARA IR AL CHECKOUT").located(By.cssSelector("button[data-test='checkout']"));
    public static final Target INPUT_FIRST_NAME = Target.the("CAMPO PARA NOMBRE").located(By.cssSelector("input[data-test='firstName']"));
    public static final Target INPUT_LAST_NAME = Target.the("CAMPO PARA APELLIDOS").located(By.cssSelector("input[data-test='lastName']"));
    public static final Target INPUT_POSTAL_CODE = Target.the("CAMPO PARA EL CÓDIGO POSTAL").located(By.cssSelector("input[data-test='postalCode']"));
    public static final Target BUTTON_CONTINUE = Target.the("BOTÓN PARA CONTINUAR AL PAGO").located(By.cssSelector("input[data-test='continue']"));
    public static final Target BUTTON_FINISH = Target.the("BOTÓN PARA FINALIZAR LA COMPRA").located(By.cssSelector("button[data-test='finish']"));
    public static final Target H2_CHECKOUT_COMPLETE = Target.the("H2 Thank you for your order!").located(By.cssSelector("h2[data-test='complete-header']"));








}
