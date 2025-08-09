package testing3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class browse {
public static void main(String[] args) {
	
	WebDriver driver =new ChromeDriver();
	driver.get("https://www.amazon.in/");
	//WebElement b=driver.findElement(By.xpath("//button[@type='submit']"));
	WebElement a=driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
	WebElement c=driver.findElement(By.xpath("//input[@type='text']"));

//	b.click();
	c.sendKeys("mobiles");
	a.click();

	
	
}
}
