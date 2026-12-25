package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingByContainsofYouTube {

	public static void main(String[] args) {
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://www.youtube.com/");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("Kalyani Song");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//button[contains(@class,'ComponentSearchButton')]")).click();
			Thread.sleep(2000);
			driver.findElement(By.xpath("//a[ contains( @title,'KALYANI (with Shreya Ghoshal) ARJN | KDS | FIFTY4 | RONN')]")).click();
			Thread.sleep(2000);
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
