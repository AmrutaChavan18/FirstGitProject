package AmrutaProject1;
import java.time.Duration;
import java.time.Month;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
//import java.util.concurrent.TimeUnit;
import org.testng.Assert;

public class StandAlonTestFramework {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

        WebDriver driver = new ChromeDriver();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		//driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        //driver.get("https://www.spicejet.com/");
        //driver.get("https://proleed.academy/exercises/selenium/automation-practice-form-with-radio-button-check-boxes-and-drop-down.php");
        
		/*
		 * driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 * 
		 * driver.manage().window().maximize();
		 * 
		 * JavascriptExecutor j1 = (JavascriptExecutor) driver;
		 * j1.executeScript("window.scrollBy(0,500)", "");
		 */
		
		/*-------------------------Gender Selector-------------------*/		
		
		
		LandingPage landingpage = new LandingPage(driver);
		landingpage.goTo();
		landingpage.actions("Amruta", "Chavan");
		
		WebElement g1 = driver.findElement(By.xpath("//select[@id='prefix']"));
		Select gender = new Select(g1);
		gender.selectByIndex(2);
        
		/*
		 * driver.findElement(By.id("firstname")).sendKeys("Amruta");
		 * driver.findElement(By.cssSelector("input#lastname")).sendKeys("Chavan");
		 * driver.findElement(By.cssSelector("input#saving")).click();
		 */
		
		driver.findElement(By.xpath("//input[@name='fathername']")).sendKeys("Ramesh");
		driver.findElement(By.xpath("//input[@name='mothername']")).sendKeys("Vandana");
		
		driver.findElement(By.id("studentid")).click();
		driver.findElement(By.id("identity_number")).sendKeys("12345");
		driver.findElement(By.id("female")).click();
		
        //AllActivities m1 = new AllActivities();
		
		WebElement m= driver.findElement(By.id("dob_month"));
		Select month = new Select(m);
		month.selectByIndex(4);
	
		/*
		 * public String month(WebDriver driver) {
		 * 
		 * WebElement m= driver.findElement(By.id("dob_month")); Select date = new
		 * Select(m); date.selectByIndex(4); return date; }
		 */
		
		
		 WebElement d = driver.findElement(By.id("dob_date")); 
		 Select date = new Select(d); 
		 date.selectByContainsVisibleText("18");
		 
        
        //driver.findElement(By.id("dob_date")).click();
        
        List<WebElement> list = driver.findElements(By.id("dob_date"));
        for(int i = 0; i<list.size(); i++)
        {
        	String date1= list.get(i).getText();
            System.out.println(date1);
            //System.out.println(date1.toString().length());
        }
	
		
		 WebElement y = driver.findElement(By.id("dob_year")); 
		 Select year = new Select(y);
		 year.selectByVisibleText("1997");
		 
		 driver.findElement(By.cssSelector("input#single")).click();
		 
		 //List<WebElement> code  = driver.findElements(By.id("country_code"));
		 
		// Select s1 = new Select((WebElement) code);
		 
		/*
		 * for(WebElement country : code) { //country.click();
		 * if(country.getText().contains("India")); { country.click(); break; } }
		 */
		 
			 
			 WebElement india = driver.findElement(By.xpath("//select[@id='country_code']/option[contains(text(),'India')]"));

			 ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", india);
			 india.click();
			 
			 driver.findElement(By.id("mobile")).sendKeys("9730093");
			 
			 //========================Ask ==========================================
				/*
				 * Select nationality = new Select(driver.findElement(By.id("nationality")));
				 * nationality.selectByVisibleText("India");
				 */
				/*
				 * WebElement sub = driver.findElement(By.cssSelector("input[type='submit']"));
				 * 
				 * ((JavascriptExecutor)
				 * driver).executeScript("arguments[0].scrollIntoView(true);", sub);
				 * 
				 * Select nationality = new Select(driver.findElement(By.id("nationality")));
				 * nationality.selectByVisibleText("India");
				 */
			 JavascriptExecutor js = (JavascriptExecutor) driver;
			 js.executeScript("window.scrollBy(0, 200);");
			 
				/*    Ask ----------------------------------
				 * Select nationality = new Select(driver.findElement(By.id("nationality")));
				 * nationality.selectByVisibleText("India");
				 */
			 WebElement india1 = driver.findElement(By.xpath("//select[@id='nationality']/option[contains(text(),'India')]"));

			 ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", india1);
			 india1.click();
			 
			 driver.findElement(By.name("address")).sendKeys("At Post");
			 driver.findElement(By.id("state")).sendKeys("MH");
			 
			 WebElement india2 = driver.findElement(By.xpath("//select[@id='country']/option[contains(text(),'India')][2]"));
			 ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", india2);
			 india2.click();
			 
			 driver.findElement(By.xpath("//input[@value='Submit']")).click();
			String thank =  driver.findElement(By.xpath("//div/h2[text()='Thank You!']")).getText();
			System.out.println(thank);
			String thank1 = "Thank You!";
			System.out.println(thank1);
			Assert.assertEquals(thank, thank1);
			 
 	}

}
