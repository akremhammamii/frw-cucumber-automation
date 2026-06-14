Feature: je verifie la page d'inscription

  En tant que utilisateur je souhaite créer un compte sur le site Mercury Tours

  @inscription
  Scenario Outline: inscription avec des données valides
    Given je me connecte sur lapplication Mercury
    When je clique sur le bouton Register
    And je saisie le First Name "<firstName>"
    And je saisie le Last Name "<lastName>"
    And je saisie le Phone "<phone>"
    And je saisie le Email "<email>"
    And je saisie lAddress "<address>"
    And je saisie la City "<city>"
    And je saisie le State "<state>"
    And je saisie le Postal Code "<postalCode>"
    And je selectionne le Country "<country>"
    And je saisie le Usernames "<username>"
    And je saisie le Password "<password>"
    And je saisie le Confirm Password "<confirmPassword>"
    And je clique sur le bouton Envoyer
    Then je suis redirige vers la page de confirmation

    Examples:
      | firstName | lastName | phone     | email              | address         | city  | state      | postalCode | country | username      | password | confirmPassword |    
      | Akrem     | Hammami  | 987654321 | akrem@test.com     | 456 Rue Habib   | Tunis | Tunis      | 1000       | TUNISIA | akremhammami  | pass456  | pass456         |
      