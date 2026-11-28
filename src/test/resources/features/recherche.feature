Feature: Recherche sur Wikipedia

  Scenario: Rechercher un terme technique
    Given Je suis sur la page d'accueil de Wikipedia
    When Je recherche le mot "Selenium"
    Then Le titre de la page contient "Sélénium"