package jsPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingScrollIntoView {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	driver.get("https://www.worldometers.info/geography/flags-of-the-world/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	JavascriptExecutor executor=(JavascriptExecutor) driver;
	//executor.executeScript("document.querySelector(\"img[alt='Flag of India']\").scrollIntoView({block:'start',behaviour:'smooth'})");
	WebElement ourflag=driver.findElement(By.cssSelector("img[alt='Flag of India']"));
	WebElement theirflag=driver.findElement(By.cssSelector("img[alt='Flag of Japan']"));
	executor.executeScript("arguments[0].scrollIntoView({block:'start',behavior:'smooth'});"+"arguments[1].click();",ourflag,theirflag);
	
}catch(Exception e) {
	e.printStackTrace();
}
	}

}
