package actionsPakage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UsingClickMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
	driver.get("https://demoqa.com/buttons");
	WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
	WebElement singleClickButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Click Me']")));
	WebElement rightClickButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='rightClickBtn']")));
	WebElement doubleClickButton=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='doubleClickBtn']")));
	Actions action=new Actions(driver);
	action.click(singleClickButton)
	.pause(Duration.ofSeconds(1))
	.doubleClick(doubleClickButton)
	.pause(Duration.ofSeconds(1))
	.contextClick(rightClickButton)
	.perform();
	
	
}catch(Exception e) {
	e.printStackTrace();
}
	}

}
