package shadowDom;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class handlingBasicShadowDom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
try {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	driver.get("https://selectorshub.com/xpath-practice-page/");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	Actions action=new Actions(driver);
	action.scrollToElement(driver.findElement(By.xpath("//h6[text()='Dropdown, Disabled element, Popup Alert and Complex Element']"))).perform();
	JavascriptExecutor executor=(JavascriptExecutor)driver;
	executor.executeScript("document.querySelector(\"div#userName\").shadowRoot.querySelector(\"input[placeholder='enter name']\").value=\"HELLO\"");
	
	
	
}catch(Exception e) {
	e.printStackTrace();
}
	}

}
