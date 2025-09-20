package com.qa.opencart.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.opencart.utils.ElementUtil;

public class SearchResultPage {
	private WebDriver driver;
	private ElementUtil eleutil;
	
	private By searchText=By.cssSelector("div#content h1");
	private By product=By.xpath("//div[@class='product-thumb']");
	private By productname=By.linkText("MacBook Air");
	
	
	// 1.private By locator
	// 2.Page class constructor
	// 3.page actions/methods
	
	

	// 2.Page class constructor

	public SearchResultPage(WebDriver driver) {
		this.driver = driver;
		eleutil=new ElementUtil(driver);
	}
	
	public String getsearchheadertext() {
		return eleutil.getElementext(searchText);
	}
	
	public int getSearchProductCount() {;
		return eleutil.waitForElementsVisible(product, 10).size();
	}
	
	public ProductInfoPage selectProduct(String productname) {
		eleutil.waitForElementVisible(By.linkText(productname), 10).click();
	
		return new ProductInfoPage(driver);
	}

}
