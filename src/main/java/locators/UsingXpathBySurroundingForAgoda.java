package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathBySurroundingForAgoda {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://www.agoda.com/");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@data-element-name='flight-tab']")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//div[@data-element-name='flight-departure']")).click();
			Thread.sleep(2000);
			while(true) {
				String Month=driver.findElement(By.xpath("")).getText();
			}
			
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}

	}

}
