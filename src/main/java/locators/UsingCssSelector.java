package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssSelector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://www.instagram.com/");
			Thread.sleep(2000);
			driver.findElement(By.cssSelector("input[name='email']")).sendKeys("7498187397");
			Thread.sleep(2000);
			driver.findElement(By.cssSelector("input[name='pass']")).sendKeys("7498187397@");
			Thread.sleep(2000);
			driver.findElement(By.cssSelector("div[aria-label='Log In']")).click();
			

	}catch(Exception e) {
		e.printStackTrace();
	}

}
}
