package pagepkg;



import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class productpage {
	
	WebDriver driver;
	
	@FindBy(xpath = "//button[text()=\"Add to cart\"]")
	List<WebElement>cartbutton;
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select") // or use appropriate locator
	WebElement sortDropdown;

	public void sortPro(String option) {
	    Select sort = new Select(sortDropdown);
	    sort.selectByVisibleText(option);
	}
	public productpage(WebDriver driver)

	{
		this.driver=driver;
		PageFactory.initElements(driver, this);// TODO Auto-generated constructor stub
	}


	public void addproduct() throws InterruptedException
	{
		for(WebElement items:cartbutton) {
			Thread.sleep(2000);
			items.click();
			
		}
	}

}
