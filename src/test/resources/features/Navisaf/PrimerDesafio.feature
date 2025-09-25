Feature: Prueba de Automatización
  Como postulante
  Quiero iniciar sesion en la web de Evarlar App
  Para completar los desafíos de automatización

#  Background:
#    Given el postulante ingreso al login de Evarlart App
#    When inicie sesion con credenciales validas en Evarlart App
#      | user    | pass                                             |
#      | 1142457 | 10df2f32286b7120Mi00LTc1NDI0MTE=30e0c83e6c29f1c3 |
#    Then se loguea ubicándose en el apartado de la Prueba de Automatización
#
  @ProbandoLoginEvarlarApp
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
      | 1142457 | 10df2f32286b7120Mi00LTc1NDI0MTE=30e0c83e6c29f1c3 |
    Then se loguea ubicándose en el apartado de la Prueba de Automatización

    Given Dado que te encuentras en el Ciclo "<Ciclo>"
    When completas el Text Area con la Cantidad de Letra, se resuelven las operaciones matemáticas seleccionando todos los multiplos del Número
      | Ciclo | Cantidad | Letra | Número |
      | 1     | 57       | A     | 3      |
      | 2     | 423      | E     | 2      |
      | 3     | 111      | V     | 9      |
      | 4     | 79       | o     | 9      |
      | 5     | 484      | s     | 5      |
      | 6     | 422      | f     | 4      |
      | 7     | 169      | v     | 7      |
      | 8     | 95       | r     | 3      |
      | 9     | 455      | c     | 7      |
      | 10    | 59       | D     | 9      |
    Then se loguea ubicándose en el apartado de la Prueba de Automatización

