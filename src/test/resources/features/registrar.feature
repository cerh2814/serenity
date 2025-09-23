Feature: Inicar sesion

  Scenario: Iniciar sesion credenciales validas
    Given El usuario esta en la pagina de inicio de sesion
    When el usuario send the requires information to sign up
    Then el usuario should be able to log in successfully

  Scenario: Missin required fields
    Given El usuario esta en la pagina de inicio de sesion
    When el usuario send the requires not all information to sign up
    Then el usuario should be able to log in unsuccessfully
