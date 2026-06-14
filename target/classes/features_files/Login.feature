
Feature: je verifie la page de connexion
  En tant que utilisateur je souhaite m'authentifier au site mercury 
  @connexion
  Scenario: je verifie la page de connexion 
    Given je me connecte sur lapplication Mercury
    When je saisie le Username "test"
    And je saisie le mot de passe "test"
    And je clique sur le bouton submit
    Then je me redirige vers la page home "Login Successfully"
   
