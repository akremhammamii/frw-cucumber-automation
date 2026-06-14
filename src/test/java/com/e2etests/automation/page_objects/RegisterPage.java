package com.e2etests.automation.page_objects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import static org.junit.Assert.assertTrue;

import com.e2etests.automation.utils.Setup;

public class RegisterPage {
	
	@FindBy(how = How.XPATH,using ="//a[text()='REGISTER']")
	public static WebElement clickBtnRegister ;
	
	@FindBy(how = How.NAME,using ="firstName")
	public static WebElement firstName ;
	
	@FindBy(how = How.NAME,using = "lastName")
    private WebElement lastName;
	
	@FindBy(how = How.NAME,using = "phone")
    private WebElement phone;
	
	@FindBy(how = How.NAME,using = "userName")
    private WebElement email;
	
	@FindBy(how = How.NAME,using = "address1")
    private WebElement address;
	
	@FindBy(how = How.NAME,using = "city")
    private WebElement city;

    @FindBy(how = How.NAME,using = "state")
    private WebElement state;

    @FindBy(how = How.NAME,using = "postalCode")
    private WebElement postalCode;

    @FindBy(how = How.NAME,using = "country")
    private WebElement country;

    @FindBy(how = How.NAME,using = "email")
    private WebElement username;

    @FindBy(how = How.NAME,using = "password")
    private WebElement password;

    @FindBy(how = How.NAME,using = "confirmPassword")
    private WebElement confirmPassword;

    @FindBy(how = How.NAME,using = "submit")
    private WebElement submitBtn;
	
	
	public RegisterPage() {
		PageFactory.initElements(Setup.getDriver(), this);
		
	}
	
	
	public void clickBtnRegister () {
		clickBtnRegister.click();
	}
	
	public void fillFirstName(String fName) { 
		firstName.sendKeys(fName); 
	}
	
	public void fillLastName(String lName) { 
		lastName.sendKeys(lName); 
		}
	
	public void fillPhone(String nPhone) { 
		phone.sendKeys(nPhone); 
		}
	
	public void fillEmail(String mail) { 
		email.sendKeys(mail); 
		}
	
	public void fillAddress(String adress) { 
		address.sendKeys(adress); 
		}
	
	public void fillCity(String cite) { 
		city.sendKeys(cite); 
		}
	
    public void fillState(String stat) {
    	state.sendKeys(stat); 
    	}
    
    public void fillPostalCode(String postal) {
    	postalCode.sendKeys(postal); 
    	}
    
    public void selectCountry(String sCountry) {
    	country.sendKeys(sCountry); 
    	}
    
    public void fillUsername(String usernam) { 
    	username.sendKeys(usernam); 
    	}
    
    public void fillPassword(String pass) {
    	password.sendKeys(pass); 
    	}
    
    
    public void fillConfirmPassword(String cPass) {
    	confirmPassword.sendKeys(cPass); 
    	}
    
    public void clickEnvoyer() {
    	submitBtn.click(); 
    	}
    
    
    	public void verifyConfirmation() {
    	    String currentUrl = Setup.driver.getCurrentUrl();
    	    assertTrue(currentUrl.contains("register_sucess.php"));
    	}
    }

	
	
	
	

