package org.junit;

import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.WebElement;

import in.example.BaseClass;
import in.example.PojoClass;

public class AdactinHotel extends BaseClass {
	@BeforeClass
	public static void Browser() {
		System.out.println("launch Browser");
		launchbrowser("https://adactinhotelapp.com");
		
	}
	@Before
	public void startTime() {
		System.out.println("starttime");
		Date d = new Date();
		System.out.println(d);
		
	}
	@Test
	public void tc1() throws IOException { 
		System.out.println("Tc1");
		PojoClass a= new PojoClass();
		WebElement username = a.getUsername();
		WebElement password = a.getPassword();
		WebElement login = a.getLogin();
		String userdata = readExceldata("mavenpro","sheet1",1,1);
		passdata(username, userdata);
		passdata(password, readExceldata("mavenpro","sheet1",2,1));
		click(login);
			
	}
	@After
	public void endTime() {
		System.out.println("EndTime");
		Date d = new Date();
		System.out.println(d);
	}
	@Test
	public  void tc2() throws IOException {
		System.out.println("Tc2");
		PojoClass a= new PojoClass();
		WebElement username = a.getUsername();
		WebElement password = a.getPassword();  
		WebElement login = a.getLogin();
		String userdata = readExceldata("mavenpro","sheet1",0,1);
		passdata(username, userdata);
		passdata(password, readExceldata("mavenpro","sheet1",1,1));
		click(login); 
	
	}
	@AfterClass
	public static void closeTheBrowser() {
		System.out.println("Close the Browser");
	}

}
