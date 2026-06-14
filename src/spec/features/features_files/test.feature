

Feature: je verifie le module register
  en tant que utilisateur je souhaite remplir le formulaire a fin menregister au site mercury 


  @tc
  Scenario Outline: Title of your scenario outline
    Given je me connecte sur lapplication Mercury
    When  je saisie une donnee dans le champs username "<username>"
    When  je saisie une donnee dans le champs lastname "<lastname>"
    When  je clique sur le bouton submit
    Examples: 
      | username  | lastname   |
      | test1     |    test-1  |
      | test2     |    test-2  |
