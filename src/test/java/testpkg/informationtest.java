package testpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import basepkg.baseclass;
import pagepkg.cartpage;
import pagepkg.information;
import pagepkg.productpage;
import pagepkg.saucelogin;
import reportpkg.report;

public class informationtest  extends baseclass{
	@Test
	public void inf() throws InterruptedException, IOException {
		
	
	logintest ob=new logintest();
	ob.main();
    productpage pdt = new productpage(driver);
	cartpage car = new cartpage(driver);
	pdt.addproduct();
	car.carticonclick();
	
	information info = new information(driver);
	info.inform("pavin", "p", "632");
	Thread.sleep(4000);
	info.contin();
	

}}