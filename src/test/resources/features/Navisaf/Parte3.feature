Feature: CRUD de usuarios en Reqres
  Como postulante de Navisaf
  Quiero realizar operaciones CRUD sobre usuarios
  Para validar que la API funciona correctamente

  Background:


  @CRUD
  Scenario Outline: Crear un CRUD, crear, leer, actualizar y eliminar un usuario
    Given Postulante generará peticiones en la API de Reqres
    #CREATE-POST
    When creo un usuario con los datos "<name>", "<job>" al usuario
    Then la respuesta debe tener el código 201 Created
    And la respuesta debe contener el campo "id", el campo "createdAt"
    #READ-GET
    When consulto el usuario con "id" recién creado
    Then el response debe tener el código no exitoso: 404 Not Found
    #UPDATE-PATCH
    When actualizo al usuario con los datos "<nameUpdated>", "<jobUpdated>"
    Then la respuesta debe tener el código 200 Ok
    #DELETE-DELETE
    When elimino el usuario con id recién creado
    Then la respuesta debe tener el código 204 No Content
    Examples:
      | name | job         | nameUpdated  | jobUpdated    |
      | Alex | QA Engineer | Alex Heredia | QA Automation |
