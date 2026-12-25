package Synchronization;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class UsingFluentWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
			driver.get("https://demoqa.com/automation-practice-form");
			 FluentWait<WebDriver>wait=new FluentWait<>(driver);
			 wait.pollingEvery(Duration.ofSeconds(2));
			 wait.withTimeout(Duration.ofSeconds(20));
			 wait.ignoring(Exception.class);
			 
			 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='firstName']"))).sendKeys("FirstName");
			 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='lastName']"))).sendKeys("LastName");
			 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='userEmail']"))).sendKeys("dummyMail@gmail.com");
			 List<WebElement> allGenders=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id='genterWrapper']/descendant::label")));
			 
			 for(WebElement gender:allGenders)
			 {
	                if (gender.getText().equals("Female"))
	                {
	                    gender.click();
	                    break;
	                }
	            }

	            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='userNumber']")))
	                    .sendKeys("9988776655");

	            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='subjectsInput']")))
	                    .sendKeys("English");
	            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='option']"))).click();
			 
			    List<WebElement> allHobbies=wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@id='hobbiesWrapper']/descendant::div[starts-with(@class,'col-md-9')]/descendant::label")));
			    for(WebElement hobbies:allHobbies) {
			    	if(hobbies.getText().equals("Reading")) {
			    		hobbies.click();
			    		break;
			    	}
			    }
			    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//textarea[@id='currentAddress']"))).sendKeys("Hyderabad");
			 wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']"))).click();

		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
