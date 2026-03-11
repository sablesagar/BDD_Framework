package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {
	
	WebDriver driver;
	
	public loginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(id="username")
	WebElement user;
	@FindBy(id="password")
	WebElement pass;
	@FindBy(id="submit")
	WebElement submit;
	
	public void enterUsernameAndPass(String userName,String passWord)
	{
		user.sendKeys(userName);
		pass.sendKeys(passWord);
	}
	public void btnClick()
	{
		submit.click();
	}
	
	
	
	
	
	
	
	

}
