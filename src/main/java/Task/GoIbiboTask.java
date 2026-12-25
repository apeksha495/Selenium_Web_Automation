package Task;
	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.edge.EdgeOptions;
	import org.openqa.selenium.interactions.Actions;

	import java.time.Duration;
	import java.time.LocalDate;

	public class GoIbiboTask
	{
	    public static void main(String[] args) {

	        try
	        {

	            EdgeOptions options = new EdgeOptions();

	            options.addArguments("--disable-notifications");
	            options.addArguments("--incognito");


	            WebDriver driver = new EdgeDriver(options);

	            driver.manage().window().maximize();

	            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

	            driver.get("https://www.goibibo.com/");

	            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	            driver.findElement(By.xpath("//span[@role='presentation']"))
	                    .click();

	            driver.findElement(By.xpath("//label[@for='toCity']"))
	                    .click();

	            driver.findElement(By.xpath("//input[@placeholder='To']"))
	                    .sendKeys("Hyderabad");

	            driver.findElement(By.xpath("//div[@role='combobox']/descendant::span[text()='HYD']"))
	                    .click();

	            LocalDate date = LocalDate.now().plusDays(7);

	            int day = date.getDayOfMonth();

	            driver.findElement(By.xpath("//div[@class='DayPicker-Month']/descendant::p[text()='"+day+"']"))
	                    .click();

	            driver.findElement(By.xpath("//div[@data-cy='flightTraveller']"))
	                    .click();

	            driver.findElement(By.xpath("//li[@data-cy='adults-2']")).click();

	            driver.findElement(By.xpath("//li[@data-cy='children-1']")).click();

	            driver.findElement(By.xpath("//li[text()='Economy/Premium Economy']"))
	                    .click();

	            driver.findElement(By.xpath("//button[text()='APPLY']"))
	                    .click();

	            driver.findElement(By.xpath("//button[text()='Search']"))
	                    .click();

	            WebElement startingTime = driver.findElement(By.xpath("//p[text()='Departure From New Delhi']/parent::div/descendant::div[@data-test='component-handle-min']"));

	            WebElement landingTime = driver.findElement(By.xpath("//p[text()='Departure From New Delhi']/parent::div/descendant::div[@data-test='component-handle-max']"));

	            Actions action = new Actions(driver);

	            action.dragAndDrop(startingTime,driver.findElement(By.xpath("//p[text()='Departure From New Delhi']/parent::div/descendant::i[@style='left: 25.0174%;']")))
	                    .dragAndDrop(landingTime, driver.findElement(By.xpath("left: 50.0347%;")))
	                    .perform();

	            action.click(driver.findElement(By.xpath("(//p[normalize-space()='Air India'])[2]/ancestor::label[normalize-space(@class)='checkboxContainer']/descendant::input")))
	                    .pause(Duration.ofSeconds(1))
	                    .click(driver.findElement(By.xpath("(//p[normalize-space()='IndiGo'])[2]/ancestor::label[normalize-space(@class)='checkboxContainer']/descendant::input")))
	                    .perform();






	        }

	        catch (Exception e)

	        {
	            e.printStackTrace();
	        }


	    }
	}

