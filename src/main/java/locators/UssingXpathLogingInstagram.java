package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UssingXpathLogingInstagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://www.instagram.com/");
			Thread.sleep(2000);
			driver.findElement(By.xpath(""));

			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
