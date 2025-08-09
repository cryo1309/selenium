package testing3;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class instagram {
	public static void main(String[] args) {
		
		
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.instagram.com/");
		driver.findElement(By.xpath("//input[@aria-label='Password']")).sendKeys("pass");
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement show=driver.findElement(By.xpath("//button[@class=' _aswp _aswq _aswv _asw_ _asx2']"));
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@class=' _aswp _aswq _aswv _asw_ _asx2']")));
		show.click();
	}

}
