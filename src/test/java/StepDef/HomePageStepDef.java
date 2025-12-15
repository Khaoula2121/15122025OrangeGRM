package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {
	
	
	@When("admin clic on menu {string}")
	public void admin_clic_on_menu(String menuTitle) {
		
		HomePage home = new HomePage ();
	    home.clickOnMenu(menuTitle);
		
	    
	}
	@Then("menu page is displayed {string}")
	public void menu_page_is_displayed(String menuTitle) {
	    
		HomePage home = new HomePage ();
		home.verifMenu(menuTitle);
	}

}
