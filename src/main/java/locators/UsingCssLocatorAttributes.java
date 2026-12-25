package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingCssLocatorAttributes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://www.youtube.com/");
			Thread.sleep(2000);
			driver.findElement(By.name("search_query")).sendKeys("dude orchestral suite song");
			Thread.sleep(2000);
			driver.findElement(By.className("ytSearchboxComponentSearchButton")).click();
			Thread.sleep(2000);
			WebElement video=driver.findElement(By.cssSelector("video-stream.html5-main-video"));
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
