package autoSugg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingYoutube {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
			driver.get("https://www.youtube.com/");
			 
			 driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys("GODZILLA");
			 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			 WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			 
			 List<WebElement> allSuggestion = wait.until(ExpectedConditions.visibilityOfAllElements(driver.findElements(By.xpath("//div[@role='listbox']/descendant::div[@class='ytSuggestionComponentLeftContainer']/child::span"))));

				for(WebElement Suggestion:allSuggestion) {
					if(Suggestion.getText().contains("Minus Zero")) {
						Suggestion.click();
						break;
					}
				}

	}catch(Exception e) {
		e.printStackTrace();
	}
	}

}
