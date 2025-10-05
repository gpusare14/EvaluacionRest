Feature: Consulta de una Orden

  @consultaOrden
  Scenario Outline: Consulta de una Orden por id
    Given estoy en la pagina de la Store
    When hago la consulta de la orden con el id <idOrden>
    Then el código de la respuesta de la orden es <statusCode>

    Examples:
      | idOrden | statusCode |
      | 1 | 200        |
      | 2 | 200        |
      | 3 | 200        |

