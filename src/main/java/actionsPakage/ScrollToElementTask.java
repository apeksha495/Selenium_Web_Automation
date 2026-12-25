package actionsPakage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollToElementTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	driver.get("https://www.amazon.in/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Actions action=new Actions(driver);
	action.pause(Duration.ofSeconds(2))
    .scrollToElement(driver.findElement(By.xpath("//div[text()='Back to top']"))).perform();
	
    action.click(driver.findElement(By.xpath("//a[@class='a-button-text']"))).perform();
    
    action.click(driver.findElement(By.xpath("//input[@id='ap_email_login']"))).sendKeys("9876543210").perform();
	
}catch(Exception e) {
	e.printStackTrace();
}
	}

}
