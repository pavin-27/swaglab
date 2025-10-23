



package testpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import basepkg.baseclass;
import pagepkg.cartpage;
import pagepkg.information;
import pagepkg.logoutpage;
import pagepkg.overviewpage;
import pagepkg.productpage;
import reportpkg.report;
import testpkg.logintest;

public class logouttest extends baseclass {
	@Test
	public void inf() throws InterruptedException, IOException {
		
		
		logintest ob=new logintest();
		ob.main();
	    productpage pdt = new productpage(driver);
		cartpage car = new cartpage(driver);
		pdt.addproduct();
		
		Thread.sleep(4000);
		car.carticonclick();
		
		information info = new information(driver);
		info.inform("abc", "abc", "632");
		
		info.contin();
		
		overviewpage op=new overviewpage(driver);
		op.clicking();
		
		logoutpage end=new logoutpage(driver);
		end.out();
		Thread.sleep(2000);
		end.loggg();
}
}