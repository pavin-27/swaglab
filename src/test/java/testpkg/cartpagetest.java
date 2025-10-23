package testpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import basepkg.baseclass;
import pagepkg.cartpage;
import pagepkg.productpage;
import pagepkg.saucelogin;
import reportpkg.report;

public class cartpagetest extends baseclass{
	
	
	@Test

	public void cart() throws InterruptedException, IOException
	{
		
		logintest ob=new logintest();
		ob.main();
		productpage pdt = new productpage(driver);
		cartpage car = new cartpage(driver);
		pdt.addproduct();
		Thread.sleep(4000);
		car.carticonclick();
		

	}
}
