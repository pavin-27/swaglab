package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class information {
	WebDriver driver;
	
	@FindBy(id="first-name")
	WebElement firstname;
	
	@FindBy(id="last-name")
	WebElement lastname;
	
	@FindBy(id="postal-code")
	WebElement code;
	
	@FindBy(id="continue")
	WebElement conti;
	
	public information(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		// TODO Auto-generated constructor stub
	}

	public void inform(String fname, String lname,String pin)
	{
		
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		code.sendKeys(pin);
		
		}
	
	public void contin()
	{
		conti.click();
	}

		
	}
