package testing3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class facebook {
	public static void main(String[] args) {
		
WebDriver driver=new ChromeDriver();

		
		driver.get("https://www.facebook.com/r.php?locale=en_GB&display=page");
		
		WebElement day=driver.findElement(By.id("day"));
		Select days= new Select(day);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));						//implicitly

		days.selectByValue("25");
		
		WebElement month= driver.findElement(By.id("month"));
		Select months= new Select(month);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));						//implicitly
        months.selectByValue("7");
        
        WebElement year= driver.findElement(By.id("year"));
		Select years= new Select(year);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));						//implicitly
        years.selectByValue("1987");
        
		
	}

}
