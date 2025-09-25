Feature: CRUD de usuarios en Reqres
  Como postulante de Navisaf
  Quiero realizar operaciones CRUD sobre usuarios
  Para validar que la API funciona correctamente

  Background:
    Given la API de Reqres está disponible en "https://reqres.in/api"

  @create
  Scenario: Crear un nuevo usuario
    When creo un usuario con los datos:
      | name | job        |
      | Luis | Developer  |
    Then la respuesta debe tener el código 201
    And la respuesta debe contener el campo "id"
    And la respuesta debe contener el campo "createdAt"

  @read
  Scenario: Consultar un usuario existente
    When consulto el usuario con id 2
    Then la respuesta debe tener el código 200
    And la respuesta debe contener el campo "data.email"

  @update
  Scenario: Actualizar un usuario con PUT
    When actualizo el usuario con id 2 con los datos:
      | name | job        |
      | Luis | QA Engineer |
    Then la respuesta debe tener el código 200
    And la respuesta debe contener el campo "updatedAt"

  @patch
  Scenario: Actualizar parcialmente un usuario con PATCH
    When actualizo parcialmente el usuario con id 2 con los datos:
      | job | Senior QA |
    Then la respuesta debe tener el código 200
    And la respuesta debe contener el campo "updatedAt"

  @delete
  Scenario: Eliminar un usuario
    When elimino el usuario con id 2
    Then la respuesta debe tener el código 204
