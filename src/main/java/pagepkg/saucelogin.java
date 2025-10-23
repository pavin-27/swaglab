package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class saucelogin {
	WebDriver driver;
	@FindBy(id="user-name")
	WebElement username;
	@FindBy(id="password")
	WebElement password;
	@FindBy(id="login-button")
	WebElement login;
	
	
	public saucelogin(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	public void start(String sauceuser,String saucepass)
	{
		username.sendKeys(sauceuser);
		password.sendKeys(saucepass);
	}
	
	public void saucelogin()
	{
		login.click();
	}

}
