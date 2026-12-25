package Synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingImplicitWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.youtube.com/");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			//Thread.sleep(2000);
			driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("kalyani song");
			//Thread.sleep(2000);
			driver.findElement(By.xpath("//button[@title='Search']")).click();
			//Thread.sleep(2000);
			driver.findElement(By.xpath("//yt-formatted-string [text()='KALYANI (with Shreya Ghoshal) ARJN | KDS | FIFTY4 | RONN | Kya Fitoor Door Raha Kyun JaayeNa Lyrical']")).click();
			driver.manage().window().fullscreen();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
