package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class logoutpage {
WebDriver driver;
@FindBy(id = "react-burger-menu-btn")
WebElement burger;
@FindBy(xpath  = "//*[@id=\"logout_sidebar_link\"]")
WebElement logout;


public logoutpage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);// TODO Auto-generated constructor stub
}


public void out()
{
	burger.click();
	
}
public void loggg()
{
	logout.click();
}
}