package Pages;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class LoginPage {
	
	@FindBy(xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")
	WebElement username ;
	
	@FindBy(xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")
	WebElement pwd ;
	
	@FindBy (tagName="h6")
	WebElement verifvalid ;
	
	@FindBy (xpath="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p")
	WebElement verifinvalid ; 
	
	public LoginPage () {
		PageFactory.initElements(Config.driver, this);
	}
	
	
	public void connect (String name, String password ) {
		
		Config.attente();
		username.sendKeys(name);
		pwd.sendKeys(password+Keys.ENTER);
	}
	
	public void verifLogin (String verif) {
		
		Assert.assertEquals(verifvalid.getText(), verif);
		
	}
	
     public void verifinvalidlogin (String verif) {
		
		Assert.assertEquals(verifinvalid.getText(), verif);
		
	}
	
	

}
