package actionsPakage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingMoveToElementOnAmazon{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	driver.get("https://www.amazon.in/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Actions action=new Actions(driver);
	action.moveToElement(driver.findElement(By.xpath("//div[@id='nav-link-accountList']")))
	.pause(Duration.ofSeconds(2))
	.click(driver.findElement(By.xpath("//a[.='Sign in']")))
	.perform();
	

	
}catch(Exception e) {
	e.printStackTrace();
}
	
	}
}
