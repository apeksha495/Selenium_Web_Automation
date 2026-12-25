package Task;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
public class HandlingAmazonPriceSorting {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));

		try 
		{
			driver.get("https://www.amazon.in/");

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='twotabsearchtextbox']")));

			driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("samsung");

			driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();

			Select priceDropDown = new Select(driver.findElement(By.xpath("//select[@id='s-result-sort-select']")));

			priceDropDown.selectByVisibleText("Price: Low to High");

			//click on black color
			driver.findElement(By.xpath("//li[contains(@id,'p_n_size_two_browse-vebin/15563995031')]"))
			.click();
			
            //6,900
			//7,900
			
			List<WebElement> mobileList = driver.findElements(By.xpath("//span[@class='a-price-whole']"));

			boolean condition = true;

			for (int i = 1;i <= mobileList.size()-1; i++) 
			{
				//System.out.println(replacedStringPrice);

				int previousPrice = Integer.parseInt(mobileList.get(i-1).getText().replace(",", ""));//6900
				int nextPrice = Integer.parseInt(mobileList.get(i).getText().replace(",", ""));//7900

				if (nextPrice>previousPrice) //7900>6999
				{
					condition= true;

				}
				else {
					condition = false;
				}
			}
			if (condition==true)
			{
				System.out.println("List is sorted ");

			}
			else {
				System.out.println("List is not sorted");
			}
 //webElement://samgung 8gb black
			 //samsung 4gb black
			 //samsung 16gb black
			 //samsung 64 gb black
			
			ArrayList<WebElement> listOfMobileNames = (ArrayList<WebElement>)driver.findElements(By.xpath("//h2[contains(@aria-label,'Samsung')]/span"));

			boolean mobileNameCondition = true;

			for (WebElement webElement : listOfMobileNames) 
			{
				if (webElement.getText().contains("Black"))
				{
					mobileNameCondition = true;
				}
				else {
					mobileNameCondition = false;
				}
			}

			if (mobileNameCondition)
			{
				System.out.println("All Mobiles are Black in color");

			}
			else {
				System.out.println(" All Mobiles are not black in color");
			}
//listOfMobileNames://samgung 8gb black 0
			 //samsung 4gb black 1     size=4
			 //samsung 16gb black 2
			 //samsung 64 gb black 3
			String mobileDescription = "";
			for (int i = 0; i < listOfMobileNames.size() ; i++) //0 to <=4 0,1,2,3
			{
			if (i==2)
			{
					mobileDescription += listOfMobileNames.get(i).getText();
					listOfMobileNames.get(i).click();
					
				}
			}
		String parentPageId = driver.getWindowHandle();
			Set<String> windowIds = driver.getWindowHandles();

			for (String string : windowIds) {

				if (!parentPageId.equals(string))
				{
					driver.switchTo().window(string);
				break;

				}
			}

			String productDescription = driver.findElement(By.xpath("//span[@id='productTitle']")).getText();

			if (mobileDescription.equals(productDescription))
			{
				System.out.println("Both description is same");

			}
			else {
				System.out.println("descriptions are different");
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}

	}

}