package testpkg;
import java.io.IOException;
import org.testng.annotations.Test;



import reportpkg.report;
import basepkg.baseclass;
import pagepkg.saucelogin;
import utilitiespkg.utilities;

public class logintest extends baseclass{
	
@Test
	public  void main() throws InterruptedException, IOException
	{
		
		test=extent.createTest("login_test");
		
		saucelogin ob = new saucelogin(driver);
	
		String xl="C:\\automation\\saucedata.xlsx";
		String sheet = "Sheet1";
		int rowcount = utilities.getrowcount(xl,sheet);
		System.out.println(rowcount);
		
		for(int i=0; i<=rowcount; i++)
		{
			int cellcount = utilities.getcellcount(xl, sheet,i);
			System.out.println("cellcount:" +cellcount);
			for (int j=0; j < cellcount;j+=2)
			{
				String userNamee = utilities.getcellvalue(xl, sheet, i,j);
				System.out.println("username: "+userNamee);
				
				String paswrd= utilities.getcellvalue(xl, sheet, i, j+1);
				System.out.println("password : "+paswrd);
				
				ob.start(userNamee,paswrd);
				ob.saucelogin();
			
				Thread.sleep(2000);
				if(driver.getCurrentUrl().equals("https://www.saucedemo.com/inventory.html"))
				{
					System.out.println("Logged in successfully");
					
					test.pass("pass");

					
				}
				else
				{
					String path= report.screenmethod(driver, "login success" +userNamee);
					test.addScreenCaptureFromPath(path);
					Thread.sleep(3000);
					driver.get("https://www.saucedemo.com/");
					test.fail("fail");
				}
				
				
			}
	}

	}}
