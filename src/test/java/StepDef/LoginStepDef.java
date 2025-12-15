package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDef {
	
	@Given("admin is on login page")
	public void admin_is_on_login_page() {
		
		Config.driver = new ChromeDriver () ;
		Config.maximize();
		String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login" ;
		Config.driver.get(url);
		Config.attente();
		
	}
	@When("admin enter correct username is {string} and correct Passeword is {string}")
	public void admin_enter_correct_username_is_and_correct_passeword_is(String x, String y) {
		
		LoginPage p = new LoginPage ();
		p.connect(x, y);
	    
	}
	@Then("admin is directed to Home page that contains {string}")
	public void admin_is_directed_to_home_page_that_contains(String z) {
		 
		LoginPage p = new LoginPage ();
		p.verifLogin(z);
		Config.driver.quit();
	    
	}
	
	@When("admin enter wrong username {string} and wrong password {string}")
	public void admin_enter_wrong_username_and_wrong_password(String name, String pwd) {
		
		LoginPage p = new LoginPage ();
		p.connect(name, pwd);
	}
	@Then("admin is stil on login page that contains message {string}")
	public void admin_is_stil_on_login_page_that_contains_message(String verif) {
		
		LoginPage p = new LoginPage ();
		p.verifinvalidlogin(verif);
		Config.driver.quit();
		
	   
	}
	


}
