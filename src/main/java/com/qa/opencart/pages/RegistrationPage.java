package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.utils.ElementUtil;

import constant.AppConstant;

public class RegistrationPage {
	private WebDriver driver;
	private ElementUtil eleutil;
	private By firstName = By.id("input-firstname");
	private By lastName = By.id("input-lastname");
	private By email = By.id("input-email");
	private By telephone = By.id("input-telephone");
	private By password = By.id("input-password");
	private By confirmpassword = By.id("input-confirm");
	private By subscribeYes = By.xpath("//div/label[@class='radio-inline']//input[(@type='radio') and (@value='1')]");
	private By subscribeNo = By.xpath("//div/label[@class='radio-inline']//input[(@type='radio') and (@value='0')]");
	private By agreeCheckBox = By.name("agree");
	private By continueBtn = By.xpath("//input[@type='submit' and @value='Continue']");

	private By sucessMessg = By.cssSelector("div#content h1");

	private By logoutLink = By.linkText("Logout");
	private By registerLink = By.linkText("Register");
	private By pop = By.linkText("pop");
	
	
	public RegistrationPage(WebDriver driver) {
		this.driver=driver;
		eleutil=new ElementUtil(driver); 
	}
	
	public boolean userRegister(String firstName, String lastName, String email, String telephone, String password,
			String subscribe) {
		eleutil.waitForElementVisible(this.firstName, 10).sendKeys(firstName);
		eleutil.doSendkey(this.lastName, lastName);
		eleutil.doSendkey(this.email, email);
		eleutil.doSendkey(this.telephone, telephone);
		eleutil.doSendkey(this.password, password);
		eleutil.doSendkey(this.confirmpassword, password);
		
		
		if(subscribe.equalsIgnoreCase("yes")) {
			eleutil.doclick(subscribeYes);
		}else {
			eleutil.doclick(subscribeNo);
		}
		
		eleutil.doclick(agreeCheckBox);
		eleutil.doclick(continueBtn);
		
		String regSuccessMsg=eleutil.waitForElementVisible(sucessMessg, 5).getText();
		System.out.println(regSuccessMsg);
		
		if(regSuccessMsg.equals(AppConstant.USER_REG_SUCCESS_MSG)) {
			
			eleutil.doclick(logoutLink);
			eleutil.doclick(registerLink);
			
			return true;
		}
		return false;
	}
	
	

}
