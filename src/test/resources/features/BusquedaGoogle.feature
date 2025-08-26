Feature: Busqueda en google
  Como civernauta que ingresa a la pagina de google
  Quiero realizar una busqueda sobre un tema en particular
  Para informarme mas al respecto de dicho tema

  Scenario: Busqueda de google - buscar sitio de spotify
    Given Estoy en el home de google
    When Ingreso en el campo de busqueda "Spotify"
    And Presiono el boton buscar en google
    Then Se visualizan resultados de busqueda