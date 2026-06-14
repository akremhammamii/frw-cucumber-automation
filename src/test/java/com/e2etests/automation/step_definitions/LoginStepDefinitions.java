package com.e2etests.automation.step_definitions;


import static org.junit.jupiter.api.Assertions.assertEquals; 
import com.e2etests.automation.page_objects.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinitions {

	private LoginPage loginpage ;
	
	public LoginStepDefinitions() {
		this.loginpage = new LoginPage();
	}
	
	@Given("je me connecte sur lapplication Mercury")
	public void jeMeConnecteSurLapplicationMercury() {
	    loginpage.goToUrl();
	}
	@When("je saisie le Username {string}")
	public void jeSaisieLeUsername(String name) {
	    loginpage.fillUserName(name);
	}
	@When("je saisie le mot de passe {string}")
	public void jeSaisieLeMotDePasse(String passwords) {
		loginpage.fillPassWord(passwords);
	}
	@When("je clique sur le bouton submit")
	public void jeCliqueSurLeBoutonSubmit() {
		loginpage.clicOnkBtn();
	}
	@Then("je me redirige vers la page home {string}")
	public void jeMeRedirigeVersLaPageHome(String text) {
	    String message = LoginPage.welcomeMsg.getText();
	    assertEquals(message,text);
	}

	
	
	
}
