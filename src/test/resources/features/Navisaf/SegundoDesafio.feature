Feature: Prueba de Automatización
  Como postulante
  Quiero iniciar sesion en la web de Evarlar App
  Para completar los desafíos de automatización

  @SegundoDesafioEvarlarApp
  Scenario: Primer desafío: Complete el siguiente formulario
#
#    Given Dado que te encuentras en el Ciclo "<Ciclo>"
#    When completas el Text Area con la "<Cantidad>" de "<Letra>"
#    And se resuelve la primera operación matemática
#    And Selecciona todos los multiplos del "<Número>"
#    And se resuelve la segunda operación matemática
#    Examples:
#      | Ciclo | Cantidad | Letra | Número |
#      | 1     | 57       | A     | 3      |
#      | 2     | 423      | E     | 2      |
    Given el postulante ingreso al login de Evarlart App
    When inicie sesion con credenciales validas en Evarlart App
      | user    | pass                                             |
      | 1142457 | 10df2f32286b7120My0zLTc1NDI0MTE=30e0c83e6c29f1c3 |
    Then se loguea ubicándose en el apartado de la Prueba de Automatización

    Given Dado que te encuentras en el Ciclo "<Ciclo>"
    When Presionas el botón correcto

    Then se loguea ubicándose en el apartado de la Prueba de Automatización

