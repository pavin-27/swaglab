package testpkg;

import org.testng.annotations.Test;

import basepkg.baseclass;
import pagepkg.productpage;
import pagepkg.saucelogin;

public class producttest extends baseclass {
	@Test
	public void additemcart() throws InterruptedException
	{
		saucelogin log=new saucelogin(driver);
		productpage pdt=new productpage(driver);
		log.saucelogin();
		
		pdt.sortPro("price(low to high)");
		Thread.sleep(5000);
		pdt.addproduct();
	}

}
