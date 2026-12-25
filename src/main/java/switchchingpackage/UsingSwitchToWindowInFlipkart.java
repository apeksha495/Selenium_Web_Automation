package switchchingpackage;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingSwitchToWindowInFlipkart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.flipkart.com/");
			Thread.sleep(2000);
			String parentPageId=driver.getWindowHandle();
			driver.findElement(By.xpath("//span[@role='button']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//form[contains(@class,'lilxh_ header-form-search')]//input[@title='Search for Products, Brands and More']")).sendKeys("Beyblade metal fusion");
			Thread.sleep(2000);
			driver.findElement(By.xpath("(//button[@aria-label='Search for Products, Brands and More'])[1]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[contains(@title,'Battlekid BB 104 Basalt Horogium 145WD ')]")).click();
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
			driver.findElement(By.xpath("//div[contains(text(),'Add to cart')]")).click();
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
