package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class UsingRelativeLocatorforBusTracking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://tgsrtc.telangana.gov.in/");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//span[text()='Reservations']")).click();
			Thread.sleep(2000);
			driver.findElement(RelativeLocator.with(By.xpath("//span[contains(.,'Airport Timings')]")).below(By.xpath("//span[contains(.,'e-Ticket')]"))).click();
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
