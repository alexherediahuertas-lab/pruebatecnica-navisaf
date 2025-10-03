#=============================================================================
# SUPUESTOS
#=============================================================================
# 1. El usuario puede ser un 'Invitado' o un 'Cliente Registrado'.
# 2. Se asume un producto con stock y precio estándar.
# 3. El proceso de pago incluye tarjetas de crédito/débito y un método alternativo (ej. PayPal).
# 4. Los datos de prueba de tarjetas son ficticios (ej. tarjeta de prueba para ambientes no productivos).
# 5. Se aplican impuestos y costos de envío fijos o calculables.
# 6. Se asume que el envío es a una única dirección válida.

#=============================================================================
# PRIORIZACIÓN DE PRUEBAS
#=============================================================================
# Alta: Flujo principal (Happy Path), Pago exitoso.
# Media: Validación de datos, mensajes de error, cupones/descuentos, gestión de inventario.
# Baja: Elementos de UI menores, enlaces a términos y condiciones.

#=============================================================================
# TÉCNICAS DE PRUEBA UTILIZADAS
#=============================================================================
# 1. Partición de Equivalencia (PE): Para probar diferentes tipos de productos (con/sin stock), métodos de pago (tarjeta válida/inválida), y tipos de usuario (Registrado/Invitado).
# 2. Análisis de Valor Límite (AVL): Para probar cantidades mínimas/máximas de producto (ej. 1, 999), campos obligatorios/opcionales en el checkout.
# 3. Guessing de Errores (Error Guessing): Para escenarios negativos como carrito vacío, tarjeta inválida, dirección incompleta.
# 4. Tabla de Decisión: Para el cálculo de totales (Producto + Envío + Impuesto - Descuento).
# 5. Diagrama de Estados: Para ver el flujo completo por ejemplo de una Compra Exitosa, de un Registro y Login exitoso.

#=============================================================================
# FEATURE
#=============================================================================

Feature: Proceso de Compra Completo en Retail Online
  Como cliente en línea del Retail,
  Quiero poder seleccionar productos y completar el pago exitosamente,
  Para recibir mis productos.

  Background: Contexto de Navegación y Sesión
    Given que el usuario está en la página principal del Retail
    And que el producto "Laptop XYZ" (ID: 123) está disponible con un precio de S/. 1000.00 y stock > 1
    And el costo de envío estándar es S/.10.00

#-----------------------------------------------------------------------------
# Escenario 1: Compra Exitosa como Cliente Registrado (HAPPY PATH -  ALTA)
# TÉCNICA: Partición de Equivalencia, Flujo Principal
# Nivel de Automatización: AUTOMATIZABLE (End-to-End, E2E)
#-----------------------------------------------------------------------------
  Scenario: 1.1 Cliente Registrado Completa Compra con Tarjeta de Crédito
    Given que soy un "Cliente Registrado"
    And he iniciado sesión con credenciales válidas
    When agrego "Laptop XYZ" al carrito
    And navego a la página de "Carrito de Compras"
    And confirmo la cantidad como "1"
    And procedo al "Checkout"
    And selecciono la dirección de envío predeterminada
    And selecciono el "Método de Pago con Tarjeta de Crédito"
    And completo los detalles de la tarjeta con "Datos de Tarjeta de Prueba Válida"
    And confirmo la orden de compra
    Then se muestra la página de "Confirmación de Pedido" con un número de orden
    And el total pagado es igual a S/.1010.00 (Precio + Envío)
    And recibo un correo electrónico de confirmación de pedido

#-----------------------------------------------------------------------------
# Escenario 2: Agregar y Eliminar Producto del Carrito (ALTA)
# TÉCNICA: Flujo Principal, Partición de Equivalencia
# Nivel de Automatización: AUTOMATIZABLE (Funcional)
#-----------------------------------------------------------------------------
  Scenario: 2.1 Modificación de Cantidad y Eliminación de Producto
    Given que el usuario "Invitado" ha agregado "Laptop XYZ" al carrito
    When navego a la página de "Carrito de Compras"
    And aumento la cantidad de "Laptop XYZ" a "2"
    Then el subtotal del carrito se actualiza a $2000.00
    When remuevo "Laptop XYZ" completamente del carrito
    Then el carrito de compras está "Vacío"
    And se muestra el mensaje "Tu carrito está vacío"

#-----------------------------------------------------------------------------
# Escenario 3: Intento de Compra con Carrito Vacío (ALTA)
# TÉCNICA: Guessing de Errores
# Nivel de Automatización: AUTOMATIZABLE (Funcional)
#-----------------------------------------------------------------------------
  Scenario: 3.1 Intento de Acceder al Checkout con Carrito Vacío
    Given que el usuario "Invitado" está en la página de "Carrito de Compras"
    And el carrito de compras está "Vacío"
    When intento presionar el botón "Proceder a Pagar"
    Then el botón "Proceder a Pagar" está deshabilitado o no visible
    And se muestra un mensaje de advertencia "Debes agregar productos para continuar"

#-----------------------------------------------------------------------------
# Escenario 4: Aplicación de Cupón de Descuento (MEDIA)
# TÉCNICA: Partición de Equivalencia
# Nivel de Automatización: AUTOMATIZABLE (Funcional)
#-----------------------------------------------------------------------------
  Scenario: 4.1 Aplicación Exitosa de Cupón de 10%
    Given que el producto "Laptop XYZ" está en el carrito con un subtotal de S/.1000.00
    And existe un cupón válido "DESCUENTO10" que ofrece un 10% de descuento
    When navego a la página de "Checkout"
    And ingreso el cupón "DESCUENTO10"
    And aplico el cupón
    Then el descuento aplicado es de S/.100.00
    And el nuevo subtotal es S/.900.00
    And el total a pagar se actualiza a S/.910.00 (Subtotal - Descuento + Envío)

#-----------------------------------------------------------------------------
# Escenario 5: Pago Fallido por Tarjeta Inválida (ALTA)
# TÉCNICA: Guessing de Errores, Análisis de Valor Límite (Datos Inválidos)
# Nivel de Automatización: AUTOMATIZABLE (Integración/API para Pasarela de Pago)
#-----------------------------------------------------------------------------
  Scenario: 5.1 Fallo en el Pago con Datos de Tarjeta Expirada
    Given que el usuario "Invitado" ha llegado a la etapa de "Pago" con productos en el carrito
    And el total a pagar es S/.1010.00
    When selecciono el "Método de Pago con Tarjeta de Crédito"
    And completo los detalles de la tarjeta con "Datos de Tarjeta de Prueba Expirada"
    Then se muestra un "Mensaje de Error" indicando "Tarjeta de crédito expirada o inválida"
    And el estado del pedido en el sistema es "Pendiente de Pago"

#=============================================================================
# DATA NECESARIA (Ejemplos Ficticios)
#=============================================================================
# - Producto "Laptop XYZ":
#   - ID: 123
#   - Precio: 1000.00
#   - Stock: 5
# - Cupón "DESCUENTO10":
#   - Tipo: Porcentaje (10%)
#   - Válido: Sí
# - Credenciales Válidas (Cliente Registrado):
#   - Email: test.cliente@retail.com
#   - Contraseña: Password123
# - Datos de Tarjeta de Prueba Válida (Stripe, Mercado Pago, etc. - Solo para Test):
#   - Número: 4000 0000 0000 0001
#   - CVV: 123
#   - Fecha Expiración: 12/2030
# - Datos de Tarjeta de Prueba Expirada (Stripe, Mercado Pago, etc. - Solo para Test):
#   - Número: 4000 0000 0000 0001
#   - CVV: 123
#   - Fecha Expiración: 12/2020 (Expirada)