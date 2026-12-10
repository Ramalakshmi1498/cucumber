package in.example;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class BaseClass {
public static	WebDriver driver;
	
	 public static void launchbrowser(String url) {
		 
	 driver = new ChromeDriver();
	 driver.manage().window().maximize();
	 driver.get(url);
	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 
	}
	 
	 public static void movetoelement(WebElement element) {
		 Actions as = new Actions(driver);
		 as.moveToElement(element).perform();
		 
	}
	 
 public static void click(WebElement element) {
		 element.click();

	}
 public static void passdata(WebElement element,String value ) {
	    element.sendKeys(value);

}
 
 public static void enterkey(WebElement element) throws AWTException {
	 Robot r = new Robot();
	 r.keyPress(KeyEvent.VK_ENTER);
	 r.keyRelease(KeyEvent.VK_ENTER);
	 
 }
 public void takeScreenshot(String fileName) throws IOException {

     TakesScreenshot ts = (TakesScreenshot) driver;

     File source = ts.getScreenshotAs(OutputType.FILE);

     File destination = new File("./screenshots/" + fileName + ".png");

     FileUtils.copyFile(source, destination);
 }
 
 public void jsClick(Object element) {

     JavascriptExecutor js = (JavascriptExecutor) driver;

     js.executeScript("arguments[0].click();", element); 
     
 }   
     
     public void enterTextUsingJS(Object element, String text) { 

         JavascriptExecutor js = (JavascriptExecutor) driver;

         js.executeScript( "arguments[0].setAttribute('value', arguments[1]);", element, text);
     }
     
     public void doubleClick(WebElement element) {

         Actions actions = new Actions(driver);

         actions.doubleClick(element).perform();
     }
     
     public void rightClick(WebElement element) {

         Actions actions = new Actions(driver);

         actions.contextClick(element).perform();
     }
     
     public void dragAndDrop(WebElement source, WebElement target) {

         Actions actions = new Actions(driver);

         actions.dragAndDrop(source, target).perform();
     }
     
     public static String readExceldata(String excelName,String sheetName, int rowNo, int cellNo) throws IOException {
    	 File f = new File(System.getProperty("user.dir")+"\\target\\"+excelName+".xlsx");
		 FileInputStream fis = new FileInputStream(f);
		 Workbook w = new XSSFWorkbook(fis);
		 Sheet sheet = w.getSheet(sheetName);
		 Row row = sheet.getRow(rowNo);
		 Cell cell = row.getCell(cellNo);
		 int cellType = cell.getCellType();
		 String value="";
		 if(cellType==1) {
			 value= cell.getStringCellValue();
		 }
		 else if(DateUtil.isCellDateFormatted(cell)) {
			 Date d= cell.getDateCellValue();
			 SimpleDateFormat s = new SimpleDateFormat("dd-MM-yyyy");
			 value = s.format(d);
		 }
		 else {
			 double d= cell.getNumericCellValue();
			 long l = (long)d;
			 value = String.valueOf(l);
		 }
		 return value;
     }
     // createsheetrowcell
     public static void CreateSheetRowCell(String excelName,String sheetName, int newRow, int newCell, String setData) throws IOException {
    	 File f = new File(System.getProperty("user.dir")+"\\target\\"+excelName+".xlsx");
		 Workbook w = new XSSFWorkbook();
		 Sheet sheet = w.createSheet(sheetName);
		 Row row = sheet.createRow(newRow);
		 Cell cell = row.createCell(newCell);
		 cell.setCellValue(setData);
		 FileOutputStream fos = new FileOutputStream(f);
		 w.write(fos);
		 System.out.println("written");
     }
     
     // create cell
     public static void CreateCell(String excelName, String SheetName, int rowNo, int newCell,String setData) throws IOException {
    	 File f = new File(System.getProperty("user.dir")+"\\target\\"+excelName+".xlsx");
    	 FileInputStream fis = new FileInputStream(f);
    	 Workbook w = new XSSFWorkbook(fis);
    	 Sheet sheet = w.getSheet(SheetName);
    	 Row row = sheet.getRow(rowNo);
    	 Cell cell = row.createCell(newCell);
    	 cell.setCellValue(setData);
    	 FileOutputStream fos = new FileOutputStream(f);
    	 w.write(fos);
    	 System.out.println("written");
    	 
    	 
     }
     
		 
		 
		 
     
     
     
     
 
 
 
	 
	 
	 
	 
	

}


