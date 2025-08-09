package testing3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

public class demowebshop {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/");		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  //works only on findElement (or) findElements is present

		//Thread.sleep(2000);
		
		//driver.findElement(By.xpath("//input[@type='radio'and @type='radio' and @name='pollanswers-1'and @value='4']")).click();
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		
		
		driver.findElement(By.xpath("//label[text()='poor']/..//input[@id='pollanswers-3']"));
	}
}
