package AmrutaProject1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage {
	
	WebDriver driver;
	public LandingPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//PageFactory : We can reduce a Syntax of creating our webElement 
	
	//WebElement firstName = driver.findElement(By.id("firstname"));
	
	@FindBy(id ="firstname")
	WebElement firstNameLogin;
	
	//WebElement lastName = driver.findElement(By.cssSelector("input#lastname"));

	@FindBy(css ="input#lastname")
	WebElement lastNameLogin;
	
    //WebElement submit = 	driver.findElement(By.cssSelector("input#saving"));
	@FindBy(css ="input#saving")
	WebElement submit;
	
	public void actions(String firstName , String lastName)
	{
		firstNameLogin.sendKeys(firstName);
		lastNameLogin.sendKeys(lastName);
		
		firstNameLogin.sendKeys(firstName1);
		lastNameLogin.sendKeys(lastName1);
		//submit.click();
	}
	public void goTo()
	{
        driver.get("https://proleed.academy/exercises/selenium/automation-practice-form-with-radio-button-check-boxes-and-drop-down.php");

	}

}
