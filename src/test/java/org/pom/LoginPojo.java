package org.pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.utilities.ReusableClass;

public class LoginPojo extends ReusableClass {

	public LoginPojo() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "username")
	private WebElement userName;
	
	@FindBy(name = "password")
	private WebElement password;

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement LoginButton;
	
	@FindBy(xpath = "//span[text()='Admin']")
	private WebElement adminField;
	
	@FindBy(xpath = "//span[text()='User Management ']")
	private WebElement userManagement;
	
	@FindBy(xpath = "//a[text()='Users']")
	private WebElement userField;
	
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement searchField;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement submitButton;
	
	@FindBy(xpath = "//div[text()='henry5 user']")
	private WebElement record;
	
	

	public WebElement getRecord() {
		return record;
	}

	public void setRecord(WebElement record) {
		this.record = record;
	}

	public WebElement getSubmitButton() {
		return submitButton;
	}

	public void setSubmitButton(WebElement submitButton) {
		this.submitButton = submitButton;
	}

	public WebElement getSearchField() {
		return searchField;
	}

	public void setSearchField(WebElement searchField) {
		this.searchField = searchField;
	}

	public WebElement getUserField() {
		return userField;
	}

	public void setUserField(WebElement userField) {
		this.userField = userField;
	}

	public WebElement getUserManagement() {
		return userManagement;
	}

	public void setUserManagement(WebElement userManagement) {
		this.userManagement = userManagement;
	}

	public WebElement getAdminField() {
		return adminField;
	}

	public void setAdminField(WebElement adminField) {
		this.adminField = adminField;
	}

	public WebElement getUserName() {
		return userName;
	}

	public void setUserName(WebElement userName) {
		this.userName = userName;
	}

	public WebElement getPassword() {
		return password;
	}

	public void setPassword(WebElement password) {
		this.password = password;
	}

	public WebElement getLoginButton() {
		return LoginButton;
	}

	public void setLoginButton(WebElement loginButton) {
		LoginButton = loginButton;
	}

}
