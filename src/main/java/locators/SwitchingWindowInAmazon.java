package locators;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchingWindowInAmazon {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.amazon.in/");
			Thread.sleep(2000);
			String parentPageId=driver.getWindowHandle();
			driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("Lego star wavs");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//h2[contains(@aria-label,'Sponsored Ad - Space Warship 1681 Pieces Building ')]")).click();
			Thread.sleep(2000);
			Set<String>allPageId=driver.getWindowHandles();
			for(String pageId:allPageId) {
				if(pageId.equals(parentPageId)) {
					continue;
				}
				else {
					driver.switchTo().window(pageId);
					break;
				}
			}
				driver.findElement(By.xpath("//input[@id='buy-now-button']")).click();
			 	//driver.close();
                 driver.quit();
	}catch(Exception e) {
		e.printStackTrace();
	}

}
}
