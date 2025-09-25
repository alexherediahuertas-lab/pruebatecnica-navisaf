@CompraUnProductoYVariosProductos
Feature: Flujo de compra en SauceDemo
  Como usuario de SauceDemo
  Quiero poder iniciar sesión, seleccionar productos y completar la compra
  Para validar que los datos del producto (nombre y precio) se mantengan consistentes durante todo el flujo

  Background:
    Given que el usuario accede a la página SauceDemo
    When inicia sesión con credenciales válidas
    Then se loguea ubicándose en el apartado de Swag Labs - Products


  @compra_un_producto
  Scenario: Comprar un producto y verificar consistencia de datos
    Given que el usuario selecciona un producto cualquiera
    Then el producto debe mostrarse en el carrito con el mismo nombre y precio
    When procede al checkout e ingresa sus datos de cliente
    Then el resumen de compra debe mostrar los productos con sus nombre y precio y el total correcto
    And la compra debe completarse exitosamente

  @compra_varios_productos
  Scenario: Comprar varios productos y verificar consistencia de datos
    Given que el usuario selecciona varios productos cualquiera
    Then los productos deben mostrarse en el carrito con el mismo nombre y precio
    When procede al checkout e ingresa sus datos de cliente
    Then el resumen de compra debe mostrar los productos con sus nombre y precio y el total correcto
    And la compra debe completarse exitosamente
