package in.example;

import org.openqa.selenium.WebElement;

public class AdactinTask extends BaseClass {
	public static void main(String[] args) {
		launchbrowser("https://adactinhotelapp.com");
		
	PojoClass p =new PojoClass();
		WebElement username = p.getUsername();
	passdata(username, "sathyachandru");
	driver.navigate().refresh();
	passdata(username, "sathyachandru");
	
		WebElement password = p.getPassword();
		passdata(password, "Sathya@14");
		p.getLogin().click();
		
		
	}

}
