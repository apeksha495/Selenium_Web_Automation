package jsPackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;

public class taskOrangeHRM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//	FluentWait<WebDriver>wait=new FluentWait<>(driver);
//	 wait.pollingEvery(Duration.ofSeconds(2));
//	 wait.withTimeout(Duration.ofSeconds(20));
//	 wait.ignoring(Exception.class);
	
	 JavascriptExecutor executor=(JavascriptExecutor) driver;
	 WebElement username=driver.findElement(By.cssSelector("input[name='username']"));
	 WebElement password=driver.findElement(By.cssSelector("input[name='password']"));
	 WebElement loging=driver.findElement(By.cssSelector("button[class^='oxd-button oxd-button']"));
	 
	 executor.executeScript("argumments[0].value='Admin'",username);
	 executor.executeScript("argumments[0].value='Admin123'",password);
	 executor.executeScript("argumments[0].");
	 
	 
	
}catch(Exception e) {
	e.printStackTrace();
}
	}

}
