package actionsPakage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingDragAndDropTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	driver.get("https://testautomationpractice.blogspot.com/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Actions action=new Actions(driver);
	action.dragAndDropBy(driver.findElement(By.xpath("//div[@id='slider-range']//span[@class='ui-slider-handle ui-corner-all ui-state-default'][1]")),13,0 )
	.pause(Duration.ofSeconds(2))
    .dragAndDropBy(driver.findElement(By.xpath("//div[@id='slider-range']//span[@class='ui-slider-handle ui-corner-all ui-state-default'][2]")),49,0)
    .perform();
	
}catch(Exception e) {
	e.printStackTrace();
}
	}

}
