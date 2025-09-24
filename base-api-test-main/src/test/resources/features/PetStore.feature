@PetStoreAll
Feature: APIS from Pet Store

  Como usuario de Pet Store
  Quiero gestionar mascotas
  Para poder crear, obtener y actualizar información de las mascotas

  @CP01_PetStore @Post_PetStore @PetStore
  Scenario Outline: Crear una mascota exitosamente
    Given el actor establece el endpoint de pet store
    When el actor crea una mascota con el "<id>" "<name>" "<status>" "<category>" "<photoUrl>"
    Then el codigo de respuesta debe ser 200

    Examples:
      | id   | name    | status    | category | photoUrl                    |
      | 1001 | Buddy   | available | Dogs     | https://example.com/dog.jpg |
      #| 1002 | Whiskers| available | Cats     | https://example.com/cat.jpg |



  @CP02_PetStore @PetStore
  Scenario: Obtener mascota por ID exitosamente
    Given el actor establece el endpoint de pet store
    When el actor realiza una solicitud GET con un ID válido de mascota
    Then el codigo de respuesta para pet store debe ser 200



  @CP03_PetStore @Put_PetStore @PetStore
  Scenario Outline: Actualizar datos de una mascota exitosamente
    Given el actor establece el endpoint de pet store
    And el actor crea una mascota con el "2001" "OriginalDog" "available" "Dogs" "https://example.com/original.jpg"
    When el actor actualiza una mascota con los datos "<name>" "<status>" "<category>"
    Then el codigo de respuesta debe ser 200

    Examples:
      | name       | status | category |
      | UpdatedDog | sold   | Dogs     |

