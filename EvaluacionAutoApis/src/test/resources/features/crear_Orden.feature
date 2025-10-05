Feature: Crear Orden PetStore

  @crearOrden
  Scenario: Crear orden con status placed y completado

    When creo la orden con los datos idOrden 3, petId 1018, quantity 1
    Then el código de la respuesta es 200
