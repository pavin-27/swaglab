package testpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import pagepkg.cartpage;
import pagepkg.information;
import pagepkg.overviewpage;
import pagepkg.productpage;
import reportpkg.report;

public class overview_test extends report{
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
	
	info.contin();
	
	overviewpage op=new overviewpage(driver);
	Thread.sleep(4000);
	op.clicking();
	

}}
