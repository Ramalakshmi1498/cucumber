package in.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Amazon extends BaseClass {
	public static void main(String[] args) throws Exception {
		
		launchbrowser("https://www.flipkart.com");
		
		
		WebElement l = driver.findElement(By.xpath("//span[@role='button']"));
		 movetoelement(l);
		 click(l);
		WebElement s = driver.findElement(By.xpath("( //input[@title='Search for Products, Brands and More'])[1]"));
		passdata(s,"Iphone");
	    enterkey(s);
		WebElement lm = driver.findElement(By.xpath("//div[text()='Apple iPhone 17 (Black, 256 GB)']"));
		click(lm);
		
			
	}
	
		
}


