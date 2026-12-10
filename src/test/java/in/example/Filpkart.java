package in.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Filpkart {
	public static void main(String[]args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.flipkart.com/");

}
}
