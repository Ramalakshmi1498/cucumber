package in.stepdefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class Loginstep {
    WebDriver driver;
	
	@Given("user is on the Adactin login page")
	public void user_is_on_the_Adactin_login_page() {
		driver = new EdgeDriver();

		driver.manage().window().maximize();

		driver.get("https://adactinhotelapp.com/");
	   
	}

	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
		 driver.findElement(By.id("username")).sendKeys("sathyachandru");

		driver.findElement(By.id("password")).sendKeys("Sathya@14");
		
	}

	@When("user clicks the login button")
	public void user_clicks_the_login_button() {
		driver.findElement(By.id("login")).click();
	    
	}

	@Then("user should navigate to the Search Hotel page")
	public void user_should_navigate_to_the_Search_Hotel_page() {
		String title = driver.getTitle();

	    Assert.assertTrue(title.contains("Adactin"));

	    driver.quit();
	    
	}

}
