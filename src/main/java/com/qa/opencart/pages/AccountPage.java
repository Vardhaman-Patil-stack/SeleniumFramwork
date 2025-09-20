package com.qa.opencart.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.utils.ElementUtil;

public class AccountPage {
	private WebDriver driver;
	private ElementUtil eleutil;
	// 1.private By locator
	// 2.Page class constructor
	// 3.page actions/methods
	private By myAcctlink = By.linkText("My Account");
	private By acctlink = By.xpath("//a[normalize-space()='Account']");
	private By header=By.cssSelector("div#content h2");
	private By search=By.cssSelector("input[name='search']");
	private By searchicon=By.xpath("//div[@id='search']//button");
	
	

	// 2.Page class constructor

	public AccountPage(WebDriver driver) {
		this.driver = driver;
		eleutil = new ElementUtil(driver);
	}
	
	
	public String getAcctPageTitle() {
		 String title=eleutil.waitfortitles("My Account", 5);
		System.out.println("Acct page title:" + title);
		return title;
	}
	
	public String getAcctPageurl() {
		 String url=eleutil.waitforUrlContains("route=account/account", 5);
		System.out.println("Acct page url:" + url);
		return url;
	}
	
	public boolean isMyAcctlinkexist() {
		return eleutil.isElementDisplayed(myAcctlink);
	}
	
	public boolean isAccttlinkexist() {
		return eleutil.isElementExist(acctlink);
	}
	
	public List<String> getpageheaderlist() {
		List<WebElement> headerlist=eleutil.getElements(header);
		List<String> acctheaderlist= new ArrayList<String>();
		System.out.println(headerlist);
		for(WebElement e: headerlist) {
			String header=e.getText();
			acctheaderlist.add((header));
		}
		
		return acctheaderlist;
	}
	
	public SearchResultPage doSearch(String searchkey) {
		System.out.println("searching for:"+searchkey );
		
		eleutil.doSendkey(search, searchkey);
		eleutil.doclick(searchicon);
		return new SearchResultPage(driver);
	}
	
	
	
	
}
