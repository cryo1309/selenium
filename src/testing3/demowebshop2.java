package testing3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class demowebshop2 {
	
	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();

		
		driver.get("https://demowebshop.tricentis.com/");	
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));						//implicitly

		driver.findElement(By.xpath("//a[@href='/jewelry']")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));						//implicitly

		driver.findElement(By.xpath("(//a[text()='Black & White Diamond Heart'])[2]/../..//input[@type='button']")).click();
		
	}

}
 