Feature: Practice Form Automation

  Scenario: Registro exitoso con campos obligatorios
    Given que abro el formulario de práctica
    When ingreso el nombre "Juan" y apellido "Perez"
    And ingreso el email "juan@test.com"
    And selecciono el género masculino
    And ingreso el número "9876543210"
    And selecciono el hobby lectura
    And ingreso la dirección "Av Siempre Viva 123"
    And hago clic en submit
    Then deberia aparecer el modal de confirmacion con el nombre "Juan Perez"

  Scenario: Registro con campos adicionales
    Given que abro el formulario de práctica
    When ingreso el nombre "Maria" y apellido "Lopez"
    And ingreso el email "maria@test.com"
    And selecciono el género femenino
    And ingreso el número "9123456789"
    And selecciono el hobby deportes
    And ingreso la dirección "Calle Falsa 456"
    And hago clic en submit
    Then deberia aparecer el modal de confirmacion con el nombre "Maria Lopez"

  Scenario: Validación de formulario incompleto
    Given que abro el formulario de práctica
    When hago clic en submit
    Then deberia mostrar errores en los campos obligatorios
