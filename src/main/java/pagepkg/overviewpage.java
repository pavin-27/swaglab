package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class overviewpage {
	WebDriver driver;
	
	@FindBy(id ="finish")
	WebElement fin;
	@FindBy(id  = "back-to-products")
	WebElement btp;
	
	
	public overviewpage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);// TODO Auto-generated constructor stub
	}


	public void clicking() throws InterruptedException
	{
		Thread.sleep(3000);
		fin.click();
		
		btp.click();
	}
	
}


