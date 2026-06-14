package com.e2etests.automation.step_definitions;

import com.e2etests.automation.page_objects.RegisterPage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterStepDefinitions {

	private RegisterPage registerPage;

    public RegisterStepDefinitions() {
        this.registerPage = new RegisterPage();
    }
	
	
	@When("je clique sur le bouton Register")
	public void je_clique_sur_le_bouton_register() {
		registerPage.clickBtnRegister();
	    
	}

	@When("je saisie le First Name {string}")
	public void je_saisie_le_first_name(String fName) {
		registerPage.fillFirstName(fName);
	}

	@When("je saisie le Last Name {string}")
	public void je_saisie_le_last_name(String lName) {
		registerPage.fillLastName(lName);   
	}

	@When("je saisie le Phone {string}")
	public void je_saisie_le_phone(String nPhone) {
		registerPage.fillPhone(nPhone);
	}

	@When("je saisie le Email {string}")
	public void je_saisie_le_email(String mail) {
		registerPage.fillEmail(mail);
	}

	@When("je saisie lAddress {string}")
	public void je_saisie_l_address(String adress) {
		registerPage.fillAddress(adress);
	}

	@When("je saisie la City {string}")
	public void je_saisie_la_city(String cite) {
		registerPage.fillCity(cite);
	}

	@When("je saisie le State {string}")
	public void je_saisie_le_state(String stat) {
		registerPage.fillState(stat);
	}

	@When("je saisie le Postal Code {string}")
	public void je_saisie_le_postal_code(String postal) {
		registerPage.fillPostalCode(postal);
	}

	@When("je selectionne le Country {string}")
	public void je_selectionne_le_country(String sCountry) {
		registerPage.selectCountry(sCountry);
	}
	
	@When("je saisie le Usernames {string}")
	public void je_saisie_le_usernames(String usernam) {
		registerPage.fillUsername(usernam);
	}

	@When("je saisie le Password {string}")
	public void je_saisie_le_password(String pass) {
		registerPage.fillPassword(pass);
	}

	@When("je saisie le Confirm Password {string}")
	public void je_saisie_le_confirm_password(String cPass) {
		registerPage.fillConfirmPassword(cPass);
	}

	@When("je clique sur le bouton Envoyer")
	public void je_clique_sur_le_bouton_envoyer() {
		registerPage.clickEnvoyer();
	}

	@Then("je suis redirige vers la page de confirmation")
	public void je_suis_redirige_vers_la_page_de_confirmation() {
		registerPage.verifyConfirmation();
	}

	
	
}
