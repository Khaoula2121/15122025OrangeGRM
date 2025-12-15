package Pages;



import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class HomePage {
	
	@FindBy(xpath="/html/body/div/div[1]/div[1]/aside/nav/div[2]/ul/li/a/span")
	List <WebElement> menus ;
	
	@FindBy(xpath="/html/body/div/div[1]/div[1]/header/div[1]/div[1]/span/h6")
	WebElement verifTitle ;
	
	public HomePage () {
		PageFactory.initElements(Config.driver, this);
	}
	
	public void clickOnMenu (String menutitle) {
		try {
			for (WebElement menu:menus) {
				System.out.println(menutitle+"click");
				
				if (menu.getText().contains(menutitle)) {
					menu.click();
				}
			}
			
		}catch (Exception e) {
			// TODO: handle exception
		}
		
	}
	
	public void verifMenu (String menuTitle) {
		System.out.println(menuTitle+"verif");
		Assert.assertEquals(verifTitle.getText(), menuTitle);
	}

}
