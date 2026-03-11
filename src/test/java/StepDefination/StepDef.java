package StepDefination;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pages.loginPage;
import cucumber.annotation.en.And;
import cucumber.annotation.en.Given;
import cucumber.annotation.en.Then;
import cucumber.annotation.en.When;

public class StepDef {
	
	WebDriver driver=new ChromeDriver();
	
	
	loginPage Page=new loginPage(driver);
	
	@Given("User should on Test Login")
	public void user_should_on_test_login() {
		
		driver.get("https://practicetestautomation.com/practice-test-login/");

	}

	@When("User Entered {string} and {string}")
	public void user_entered_and(String string, String string2) {

		Page.enterUsernameAndPass(string, string2);
	}

	@Then("user Click on submit button and validate title")
	public void user_click_on_submit_button_and_validate_title() {

		Page.btnClick();

	}
	/*@Given("User is on the flipkrt Page")
	public void user_is_on_the_flipkrt_page() {

		driver.get("https://practicetestautomation.com/practice-test-login/");
		driver.manage().window().maximize();
	}

	@When("User enters {string} and {string}")
	public void user_enters_and(String UserName, String passWord) {


			Page.enterUsernameAndPass(UserName, passWord);

	}

	@When("User clicks on the Login button")
	public void user_clicks_on_the_login_button() {
		
		Page.btnClick();

	}

	@Then("User should be navigated to the Home page")
	public void user_should_be_navigated_to_the_home_page() {

		
		String actTitle=driver.getTitle();
		System.out.println(actTitle);
	}



*/
}
