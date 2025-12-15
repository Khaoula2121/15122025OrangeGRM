package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Pages.LoginPage;
import io.cucumber.java.en.Given;

public class CommunStepDef {
	
	@Given("admin is connected with valid credentials")
	public void admin_is_connected_with_valid_credentials() {
	    
		Config.driver = new ChromeDriver () ;
		Config.maximize();
		String url = "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index" ;
		Config.driver.get(url);
	
		LoginPage p = new LoginPage ();
		p.connect("Admin", "admin123");
		
	}

}
