package org.stepdefinition;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.pom.LoginPojo;
import org.utilities.ReusableClass;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class Login extends ReusableClass {

	public static LoginPojo l;

	@Given("Configure the chrome application")
	public void configure_the_chrome_application() {

		browserConfiguration();
		maxWindow();

	}

	@When("Launch OrangeHRM Url")
	public void launch_OrangeHRM_Url() {

		launchBrowser("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}

	@When("User is on the Login page")
	public void user_is_on_the_Login_page() throws IOException, InterruptedException {

		Thread.sleep(3000);

		screenShort("C:\\Users\\Syed Irfan\\eclipse-workspace\\Redblox\\ReportsScreenshort\\LoginPage.png");

	}

	@When("User enters username on name field")
	public void user_enters_username_on_name_field() {

		implicitlyWaits(10);

		l = new LoginPojo();
		WebElement userName = l.getUserName();
		fillTextBox(userName, "Admin");

	}

	@When("User enters password on password field")
	public void user_enters_password_on_password_field() {

		l = new LoginPojo();
		WebElement password = l.getPassword();
		fillTextBox(password, "admin123");
	}

	@When("User clicks on Login button")
	public void user_clicks_on_Login_button() {

		l = new LoginPojo();
		WebElement loginButton = l.getLoginButton();
		buttonClick(loginButton);

	}

	@Then("User should see the Dashboard page")
	public void user_should_see_the_Dashboard_page() throws IOException, InterruptedException {

		Thread.sleep(3000);

		screenShort("C:\\Users\\Syed Irfan\\eclipse-workspace\\Redblox\\ReportsScreenshort\\Table.png");
	}

		@When("The table column headers should be correct")
		public void the_table_column_headers_should_be_correct() {
		   
			l = new LoginPojo();
			WebElement adminFeild = l.getAdminField();
			moveToElement(adminFeild);
			
			buttonClick(adminFeild);
			
			WebElement userField = l.getUserManagement();
			buttonClick(userField);
			
			WebElement userField2 = l.getUserField();
			moveToElement(userField2);
			buttonClick(userField2);
		}

		@When("The table rows should load properly")
		public void the_table_rows_should_load_properly() throws IOException {
		    
			screenShort("C:\\Users\\Syed Irfan\\eclipse-workspace\\Redblox\\ReportsScreenshort\\LoginPage.png");

			
		}

		@When("I enter username  in search field")
		public void i_enter_username_in_search_field() {
		    
			l = new LoginPojo();
			WebElement searchField = l.getSearchField();
			fillTextBox(searchField, "Admin");
		}

		@When("I click on Search button")
		public void i_click_on_Search_button() {
		   
			l = new LoginPojo();
			WebElement submitButton = l.getSubmitButton();
			buttonClick(submitButton);
		}

		@When("I should see user in the results")
		public void i_should_see_user_in_the_results() throws InterruptedException {
		 
			Thread.sleep(3000);
			l = new LoginPojo();
			WebElement record = l.getRecord();
			
			JavascriptExecutor("arguments[0].scrollIntoView(true)", record);
			String text = record.getText();
			System.out.println(text);
		}

		@Then("Close the page")
		public void close_the_page() {
			
		   CloseBrowser();
		}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
