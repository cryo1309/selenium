package testing3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class zomato {
	
	public static void main(String[] args) {
		
		
		WebDriver driver =new ChromeDriver();

		driver.get("https://www.zomato.com/chennai/restaurants");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));						//implicitly

		
driver.findElement(By.xpath("//input[@placeholder='Search for restaurant, cuisine or a dish']")).sendKeys("coffee");
driver.findElement(By.xpath("//input[@placeholder='Search for restaurant, cuisine or a dish']")).clickm();


//'//p[text()='Theka Coffee']/../../..'
	}

}
