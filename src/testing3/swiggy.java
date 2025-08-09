package testing3;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class swiggy {
	
	public static void main(String[] args) throws InterruptedException {
		
		
		WebDriver driver =new ChromeDriver();
		//driver.get("https://www.swiggy.com/search");
		driver.get("https://www.swiggy.com/restaurants");
		//String parentid=driver.getWindowHandle();
		
		driver.findElement(By.xpath("//a[@href='/search']")).click();
		//Set<String> all_ids=driver.getWindowHandles();
		//all_ids.remove(parentid);
		//for(String s: all_ids)
			//driver.switchTo().window(s);
		
		//driver.findElement(By.className("class='ssM7E'")).sendKeys("briyani");
		
		WebDriverWait wait=  new WebDriverWait(driver, Duration.ofSeconds(10));
		
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));                          //implicitly
//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='text']")));       //explicitly
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("briyani");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));						//implicitly

		//wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@data-testid='autosuggest-item']")));		//explicitly
		driver.findElement(By.xpath("//button[@data-testid='autosuggest-item']")).click();


		
	}

}
