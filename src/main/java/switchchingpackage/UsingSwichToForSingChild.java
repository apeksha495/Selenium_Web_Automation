package switchchingpackage;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingSwichToForSingChild {

	public static void main(String[] args) {
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://www.amazon.in/");
			Thread.sleep(2000);
			String parentId=driver.getWindowHandle();
			driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("beyblade motal fusion");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
			Thread.sleep(2000);
//			driver.findElement(By.xpath(""))
//			Thread.sleep(2000);
//			Set<String>allPageIds=driver.getWindowHandle();
//			for(String PageId:allPageIds) {
//				if(!PageId.equals(PageId))
//				{
//					driver.switchTo().Window(PageId);
//					break;
//					}
//				}
			
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
