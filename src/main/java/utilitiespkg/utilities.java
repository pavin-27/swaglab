package utilitiespkg;



	import java.io.FileInputStream;
	import java.io.IOException;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	import com.aventstack.extentreports.reporter.configuration.Theme;

	import org.apache.poi.ss.usermodel.CellType;
	import org.apache.poi.xssf.usermodel.XSSFCell;
	import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class utilities {
		public static String getcellvalue(String xl, String sheet,int r , int c) throws IOException
		{
			FileInputStream fi = new FileInputStream(xl);
			
			XSSFWorkbook wb = new XSSFWorkbook(fi);
			XSSFCell cell = wb.getSheet(sheet).getRow(r).getCell(c);
			
			if(cell.getCellType()==CellType.STRING)
			{
				return cell.getStringCellValue();
			}
			else {
				return cell.getRawValue();
			}
			
		}
		
		public static int getrowcount(String xl, String sheet) throws IOException
		
		{
			FileInputStream fi = new FileInputStream(xl);
			XSSFWorkbook wb = new XSSFWorkbook(fi);
			return wb.getSheet(sheet).getLastRowNum();
		}
		
		public static int getcellcount(String xl, String sheet,int r) throws IOException
		{
			FileInputStream fi = new FileInputStream(xl);
			XSSFWorkbook wb = new XSSFWorkbook(fi);
			return wb.getSheet(sheet).getRow(r).getLastCellNum();
		}
		
		 private static ExtentReports extent;

		    public static ExtentReports getReportInstance() {
		        if (extent == null) {
		            String reportPath = System.getProperty("user.dir") + "\\reports\\SwagLabs_TestReport.html";
		            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
		            reporter.config().setDocumentTitle("Swag Labs Automation Report");
		            reporter.config().setReportName("Login Test Results");
		            reporter.config().setTheme(Theme.STANDARD);

		            extent = new ExtentReports();
		            extent.attachReporter(reporter);
		            extent.setSystemInfo("Tester", "Gayathry S A");
		            extent.setSystemInfo("Environment", "QA");
		            extent.setSystemInfo("Browser", "Chrome");
		        }
		        return extent;

}
	}
