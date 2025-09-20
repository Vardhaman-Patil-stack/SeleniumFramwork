package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.utils.ElementUtil;

public class LoginPage {
	private WebDriver driver;
	private ElementUtil eleutil;
	
	// 1.private By locator
	// 2.Page class constructor
	// 3.page actions/methods
	private By emailId = By.xpath("//input[@id='input-email']");
	private By pwd = By.xpath("//input[@id='input-password']");
	private By forgotPwdlink = By.linkText("Forgotten Password");
	private By loginButton = By.xpath("//input[@value='Login']");
	private By registerlink=By.linkText("Register");
	

	// 2.Page class constructor

	public  LoginPage(WebDriver driver) {
		this.driver = driver;
		eleutil = new ElementUtil(driver);
	}

	public String getLoginPageTitle() {
		eleutil = new ElementUtil(driver);
		String title = eleutil.waitfortitles("Account Login", 5);

		System.out.println("Login page title:" + title);
		return title;
	}

	public String getLoginPageUrl() {
		String url = eleutil.waitforUrlContains("route=account/login", 5);

		System.out.println("Login page url:" + url);
		return url;
	}

	public boolean isForgotlinkExist() {
		return eleutil.isElementDisplayed(forgotPwdlink);
	}

	public AccountPage doLogin(String username, String password) {
		System.out.println("user credentials:" + username + "," + password);
		eleutil.waitForElementVisible(emailId, 5).sendKeys(username);
		eleutil.doSendkey(pwd, password);
		eleutil.doclick(loginButton);
		return new AccountPage(driver);
	}
	
	
	public RegistrationPage navigateToRegisterPage() {
		eleutil.waitForElementVisible(registerlink, 10).click();
		return new RegistrationPage(driver);
	}

}
