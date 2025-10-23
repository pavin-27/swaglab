package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class cartpage {
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"shopping_cart_container\"]/a/span")
	WebElement carticon;
	@FindBy(id ="checkout")
	WebElement checkout;
	
	
	public cartpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);// TODO Auto-generated constructor stub
	}


	public void carticonclick() throws InterruptedException
	{
		
		carticon.click();
		checkout.click();
	}

}
