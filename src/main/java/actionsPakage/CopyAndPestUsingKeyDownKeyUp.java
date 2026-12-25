package actionsPakage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class CopyAndPestUsingKeyDownKeyUp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	driver.get("https://demoqa.com/automation-practice-form");
	Actions actions=new Actions(driver);
	actions.pause(Duration.ofSeconds(10)).click(driver.findElement(By.xpath("//input[@id='firstName']")))
	.sendKeys("name")
	.keyDown(Keys.CONTROL)
	.sendKeys("A")
	.sendKeys("C")
	.keyUp(Keys.CONTROL)
	.perform();
	actions.click(driver.findElement(By.xpath("//input[@id='lastName']")))
	.keyDown(Keys.CONTROL)
	.sendKeys("V")
	.keyUp(Keys.CONTROL)
	.perform();
	

	
	
//	Thread.sleep(2000);
//	driver.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Name");
//	Thread.sleep(2000);
//	String name=driver.findElement(By.xpath("//input[@id='firstName']")).getAttribute("value");
//	Thread.sleep(2000);
//	driver.findElement(By.xpath("//input[@id='lastName']")).sendKeys(name);
//	
}catch(Exception e) {
	e.printStackTrace();
}
	}

}
