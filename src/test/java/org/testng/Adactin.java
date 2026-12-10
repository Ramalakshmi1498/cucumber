
package org.testng;

import java.io.IOException;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.WebElement;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import in.example.BaseClass;
import in.example.PojoClass;

public class Adactin extends BaseClass {
	@BeforeMethod
	public static void Browser() {
		launchbrowser("https://adactinhotelapp.com");
		
	}
	@Parameters({"username","password"})
	@Test(dataProvider = "logindata")
	public  void tc2(String user,String pass) throws IOException {
		System.out.println("Tc2");
		PojoClass a= new PojoClass();
		WebElement username = a.getUsername();
		WebElement password = a.getPassword();  
		WebElement login = a.getLogin();
		
		passdata(username, user);
		passdata(password, pass);
		
		click(login);
		String ExpectedURL="https://adactinhotelapp.com/SearchHotel.php";
		//Hard Assert
		Assert.assertEquals(driver.getCurrentUrl(), ExpectedURL, "check the URL");
		System.out.println("Hard Assert");
		//soft assert
		SoftAssert s= new SoftAssert();
		s.assertEquals(driver.getCurrentUrl(), ExpectedURL, "check the URL");
		System.out.println("softAssert");
		s.assertAll(); 
		
	
	}
	@DataProvider(name="logindata")
	public Object[][]data(){
		return new Object[][]{
		{"sathya123","123555"},
		{"chandru124","890374"},
		{"uma123445","6394463"},
		{"sathyachandru","Sathya@14"}
	};
	
	

}
}
