Feature: Creacion cuenta Spotify
    Como persona que ingresa a la pagina de spotify
    Quiero crear una nueva cuenta para identificarme en la aplicacion
    Para escuchar los ultimos hits de rock

    Scenario: Creacion cuenta Spotify - correo utilizado
      Given Estoy en el home de spotify
      And Presiono el boton registrarse en home de spotify
      When Ingreso en el campo direccion de correo el valor "domingo.saavedra.saavedra@gmail.com" en formulario de registro
      Then Se visualiza mensaje de error "Esta dirección ya está vinculada a una cuenta. Para continuar, inicia sesión."