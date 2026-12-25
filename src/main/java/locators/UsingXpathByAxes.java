package locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UsingXpathByAxes {

	public static void main(String[] args) {
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			Thread.sleep(2000);
			driver.get("https://proleed.academy/exercises/selenium/automate-the-signup-form-using-selenium-webdriver.php");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//label[text()='First Name']/parent::div/descendant::input")).sendKeys("Apeksha");
			Thread.sleep(2000);
			driver.findElement(By.xpath("//label[text()='Last Name']/parent::div/descendant::input")).sendKeys("Natkar");
			Thread.sleep(2000);
			List<WebElement> allGenders=(List<WebElement>) driver.findElement(By.xpath("//label[text()='Gender']/parent::div/descendant::input"));
			for(WebElement gender:allGenders) {
				
			}
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
