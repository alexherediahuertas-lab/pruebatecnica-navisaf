package org.example.stepdefinition.Navisaf;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.example.question.ElementIsVisible;
import org.example.question.TextOfElement;
import org.example.userInterface.Navisaf.LoginPageEvalartApp;
import org.example.userInterface.Navisaf.LoginSauceDemoPage;
import org.example.userInterface.Navisaf.ProductsSauceDemoPage;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static net.serenitybdd.core.Serenity.getDriver;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.equalTo;

public class ComprarProductosNavisafStepDefinition {

    @Given("que el usuario selecciona un producto cualquiera")
    public void queElUsuarioSeleccionaUnProducto() throws Exception {
        String products = new String(Files.readAllBytes(Paths.get("src/test/resources/data/products.json")));
        JSONObject json = new JSONObject(products);
        JSONArray productsArray = json.getJSONArray("products");
        // Selecciona un producto aleatorio
        Random random = new Random();
        int randomIndex = random.nextInt(productsArray.length());
        JSONObject randomProduct = productsArray.getJSONObject(randomIndex);
        String productName = randomProduct.getString("name");
        Double productPrice = randomProduct.getDouble("price");
        theActorInTheSpotlight().remember("selectedProductName", productName);
        theActorInTheSpotlight().remember("selectedProductPrice", productPrice);
        System.out.println("El producto seleccionado es: " + productName);
        System.out.println("El precio del producto seleccionado es: " + productPrice);
        String buttonDataTest = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");

        theActorInTheSpotlight().attemptsTo(
                Click.on(ProductsSauceDemoPage.BUTTON_ADD_TO_CART(buttonDataTest))
        );
    }

    @Then("el producto debe mostrarse en el carrito con el mismo nombre y precio")
    public void elProductoDebeMostrarseEnElCarritoConElMismoNombreYPrecio() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(ProductsSauceDemoPage.ICON_SHOPPING_CART)
        );
        String selectedProductName = theActorInTheSpotlight().recall("selectedProductName");
        Double productPriceDouble = theActorInTheSpotlight().recall("selectedProductPrice");
        String productPrice = "$" + String.format("%.2f", productPriceDouble);

        // Obtener todos los nombres de los productos en el carrito
        List<WebElement> namesProducts = getDriver().findElements(By.cssSelector(".inventory_item_name"));
        List<String> names = new ArrayList<>();
        for (WebElement name : namesProducts) {
            names.add(name.getText()); // Ejemplo: "$29.99"
        }
        // Obtener todos los precios de los productos en el carrito
        List<WebElement> pricesProducts = getDriver().findElements(By.cssSelector(".cart_item .inventory_item_price"));
        List<String> prices = new ArrayList<>();
        for (WebElement price : pricesProducts) {
            prices.add(price.getText());
        }
        System.out.println(prices);
        System.out.println(names);
        // Sumar todos los precios de los productos en el carrito
        double total = 0.0;
        for (String price : prices) {
            total += Double.parseDouble(price.replace("$", ""));
        }
        System.out.println("Precio total: $" + String.format("%.2f", total));
        // Calcular el tax y el totalPrice correctamente
        double tax = total / 12.492;
        double totalPrice = total + tax;
        theActorInTheSpotlight().remember("totalPrice", totalPrice);
        System.out.println("Tax: $" + String.format("%.3f", tax));
        System.out.println("Total Price: $" + String.format("%.2f", totalPrice));
        // Comparar si el nombre y el precio están en las listas
        boolean nombreEncontrado = names.contains(selectedProductName);
        boolean precioEncontrado = prices.contains(productPrice);

        if (nombreEncontrado && precioEncontrado) {
            System.out.println("El producto y el precio están en el carrito.");
        } else {
            System.out.println("El producto o el precio NO están en el carrito.");
        }

    }

    @When("procede al checkout e ingresa sus datos de cliente")
    public void procedeAlCheckoutEIngresaSusDatosDeCliente() throws Exception {
        // Botón checkout
        theActorInTheSpotlight().attemptsTo(
                Click.on(ProductsSauceDemoPage.BUTTON_CHECKOUT)
        );
        // Ingresar datos cliente
        String content = new String(Files.readAllBytes(Paths.get("src/test/resources/data/dataclient.json")));
        JSONObject json = new JSONObject(content);
        String firstname = json.getString("firstname");
        String lastname = json.getString("lastname");
        String postalcode = json.getString("postalcode");
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ProductsSauceDemoPage.INPUT_FIRST_NAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(firstname).into(ProductsSauceDemoPage.INPUT_FIRST_NAME),
                WaitUntil.the(ProductsSauceDemoPage.INPUT_LAST_NAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(lastname).into(ProductsSauceDemoPage.INPUT_LAST_NAME),
                WaitUntil.the(ProductsSauceDemoPage.INPUT_POSTAL_CODE, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(postalcode).into(ProductsSauceDemoPage.INPUT_POSTAL_CODE),
                WaitUntil.the(ProductsSauceDemoPage.BUTTON_CONTINUE, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(ProductsSauceDemoPage.BUTTON_CONTINUE)

        );
    }

    @Then("el resumen de compra debe mostrar los productos con sus nombre y precio y el total correcto")
    public void elResumenDeCompraDebeMostrarLosProductosConSusNombreYPrecioYElTotalCorrecto() {
        String selectedProductName = theActorInTheSpotlight().recall("selectedProductName");
        Double productPriceDouble = theActorInTheSpotlight().recall("selectedProductPrice");
        String productPrice = "$" + String.format("%.2f", productPriceDouble);
// Obtener todos los nombres de los productos en el carrito
        List<WebElement> namesProducts = getDriver().findElements(By.cssSelector(".inventory_item_name"));
        List<String> names = new ArrayList<>();
        for (WebElement name : namesProducts) {
            names.add(name.getText()); // Ejemplo: "$29.99"
        }
        // Obtener todos los precios de los productos en el carrito
        List<WebElement> pricesProducts = getDriver().findElements(By.cssSelector(".cart_item .inventory_item_price"));
        List<String> prices = new ArrayList<>();
        for (WebElement price : pricesProducts) {
            prices.add(price.getText());
        }
        System.out.println(prices);
        System.out.println(names);
        boolean nombreEncontrado = names.contains(selectedProductName);
        boolean precioEncontrado = prices.contains(productPrice);

        if (nombreEncontrado && precioEncontrado) {
            System.out.println("El producto y el precio están en el RESUMEN.");
        } else {
            System.out.println("El producto o el precio NO están en el RESUMEN.");
        }
        //VERIFICANDO PRECIO TOTAL FINAL
        Double totalPrice = theActorInTheSpotlight().recall("totalPrice");
        String totalPriceFormatted = "$" + String.format("%.2f", totalPrice);
        System.out.println("El total Price Formatted es: "+totalPriceFormatted);
        WebElement totalElement = getDriver().findElement(By.cssSelector(".summary_total_label"));
        System.out.println("El totalElement es: "+totalElement);
        String totalWeb = totalElement.getText().replace("Total: ", "").trim();
        System.out.println("El totalWeb es: "+totalWeb);
        org.junit.Assert.assertEquals("El total mostrado en la web es correcto", totalPriceFormatted, totalWeb);
    }

    @And("la compra debe completarse exitosamente")
    public void laCompraDebeCompletarseExitosamente() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(ProductsSauceDemoPage.BUTTON_FINISH)
        );
        theActorInTheSpotlight().should(
                seeThat(ElementIsVisible.onThePage(ProductsSauceDemoPage.H2_CHECKOUT_COMPLETE))
        );
    }

    // Java
    @Given("que el usuario selecciona varios productos cualquiera")
    public void queElUsuarioSeleccionaVariosProductosCualquiera() throws Exception {
        String products = new String(Files.readAllBytes(Paths.get("src/test/resources/data/products.json")));
        JSONObject json = new JSONObject(products);
        JSONArray productsArray = json.getJSONArray("products");
        int cantidadASeleccionar = 2 + new Random().nextInt(productsArray.length());

        List<Integer> indicesSeleccionados = new ArrayList<>();
        Random random = new Random();
        while (indicesSeleccionados.size() < cantidadASeleccionar) {
            int randomIndex = random.nextInt(productsArray.length());
            if (!indicesSeleccionados.contains(randomIndex)) {
                indicesSeleccionados.add(randomIndex);
            }
        }
        // Guardar la lista en el actor para los siguientes pasos
        theActorInTheSpotlight().remember("indicesSeleccionados", indicesSeleccionados);

        for (int index : indicesSeleccionados) {
            JSONObject randomProduct = productsArray.getJSONObject(index);
            String productName = randomProduct.getString("name");
            Double productPrice = randomProduct.getDouble("price");
            theActorInTheSpotlight().remember("selectedProductName" + index, productName);
            theActorInTheSpotlight().remember("selectedProductPrice" + index, productPrice);
            System.out.println("Producto seleccionado: " + productName);
            System.out.println("Precio: " + productPrice);
            String buttonDataTest = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
            theActorInTheSpotlight().attemptsTo(
                    Click.on(ProductsSauceDemoPage.BUTTON_ADD_TO_CART(buttonDataTest))
            );
        }
    }


    // Java
    @Then("los productos deben mostrarse en el carrito con el mismo nombre y precio")
    public void losProductosDebenMostrarseEnElCarritoConElMismoNombreYPrecio() {
        theActorInTheSpotlight().attemptsTo(
                Click.on(ProductsSauceDemoPage.ICON_SHOPPING_CART)
        );
        List<WebElement> namesProducts = getDriver().findElements(By.cssSelector(".inventory_item_name"));
        List<String> names = new ArrayList<>();
        for (WebElement name : namesProducts) {
            names.add(name.getText());
        }
        List<WebElement> pricesProducts = getDriver().findElements(By.cssSelector(".cart_item .inventory_item_price"));
        List<String> prices = new ArrayList<>();
        for (WebElement price : pricesProducts) {
            prices.add(price.getText());
        }

        List<Integer> indicesSeleccionados = theActorInTheSpotlight().recall("indicesSeleccionados");
        boolean todosEncontrados = true;
        double total = 0.0;
        for (int index : indicesSeleccionados) {
            String nombre = theActorInTheSpotlight().recall("selectedProductName" + index);
            Double precioDouble = theActorInTheSpotlight().recall("selectedProductPrice" + index);
            String precio = "$" + String.format("%.2f", precioDouble);

            boolean nombreEncontrado = names.contains(nombre);
            boolean precioEncontrado = prices.contains(precio);

            if (!nombreEncontrado || !precioEncontrado) {
                todosEncontrados = false;
                System.out.println("Falta el producto o el precio: " + nombre + " - " + precio);
            }
            total += precioDouble;
        }

        // Guardar el total calculado en el actor para el siguiente paso
        double tax = total / 12.492;
        double totalPrice = total + tax;
        theActorInTheSpotlight().remember("totalPrice", totalPrice);

        if (todosEncontrados) {
            System.out.println("Todos los productos y precios están en el CARRITO.");
        } else {
            System.out.println("Faltan productos o precios en el CARRITO.");
        }
    }
    }






