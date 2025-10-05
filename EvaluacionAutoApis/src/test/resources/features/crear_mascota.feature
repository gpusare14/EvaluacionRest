Feature: Crear mascota PetStore

  @crearMascota
  Scenario: Crear mascota

    When creo la mascota con los datos id 1018, category "Gatos", name "Kitty"
    Then el código de respuesta es 200
