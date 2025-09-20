package com.qa.opencart.utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.opencart.exception.ElementException;

public class ElementUtil {

	private WebDriver driver;

	private final String DEFAULT_ELEMENT_TIME_OUT_MESSAGE = "Time out... Element is not found...";
	private final String DEFAULT_ALERT_TIME_OUT_MESSAGE = "Time out... Alert is not found...";

	

	public ElementUtil(WebDriver driver) {
		this.driver = driver;
	}

	private void nullBlankCheck(String value) {
		if (value == null || value.length() == 0) {
			throw new ElementException(value + "--visible text can not be null or blank");
		}
	}

	public By getBy(String locatortype, String locatorvalue) {
		By locator = null;

		switch (locatortype.toLowerCase().trim()) {
		case "id":
			locator = By.id(locatorvalue);
		case "className":
			locator = By.className(locatorvalue);
		case "name":
			locator = By.name(locatorvalue);
		case "xpath":
			locator = By.xpath(locatorvalue);
		case "cssselector":
			locator = By.cssSelector(locatorvalue);
		case "linktext":
			locator = By.linkText(locatorvalue);
		case "partiallinktext":
			locator = By.partialLinkText(locatorvalue);
		case "tagName":
			locator = By.tagName(locatorvalue);

			break;

		default:
			System.out.println("Please pass the correct locatorvalue");
			break;
		}
		return locator;
	}

	public WebElement getElement(String locatortype, String locatorvalue) {
		return driver.findElement(getBy(locatortype, locatorvalue));

	}

	public void doSendkey(String locatortype, String locatorvalue, String value) {
		nullBlankCheck(value);
		// getElement(locatortype, locatorvalue).sendKeys(value);

	}

	public WebElement getElement(By locator) {
		WebElement element = null;
		try {
			element = driver.findElement(locator);

		} catch (NoSuchElementException e) {
			System.out.println("Element is not present on the page");
			e.printStackTrace();
			//return null;
		}
		return element;

	}

	public void doSendkey(By locator, String value) {
		nullBlankCheck(value);
		getElement(locator).clear();
		getElement(locator).sendKeys(value);

	}
	
	

	public void dosendkey(By locator, String value, int timeout) {
		waitForElementPresence(locator, timeout).sendKeys(value);
	}

	public void doclick(By locator) {
		getElement(locator).click();
	}

	public void doClick(By locator, int timeOut) {
		waitForElementVisible(locator, timeOut).click();
	}

	public String getElementext(By locator) {
		return getElement(locator).getText();

	}

	public List<WebElement> getElements(By locator) {
		return driver.findElements(locator);
	}

	public int getTotalLink(By locator) {
		return getElements(locator).size();
	}
	
	public boolean isElementDisplayed(By locator) {
		return getElement(locator).isDisplayed();
	}

	public boolean isElementExist(By locator) {
		if (getElements(locator).size() == 1) {
			return true;
		}
		return false;
	}

	public ArrayList<String> doGetElementtext(By locator) {
		List<WebElement> textlist = getElements(locator);
		ArrayList<String> eleTextList = new ArrayList<String>();
		for (WebElement e : textlist) {
			String alllinktext = e.getText();
			if (alllinktext.length() != 0) {
				eleTextList.add(alllinktext);
			}

		}
		return eleTextList;
		
		

	}
	
	public String doGetElementText(By locator) {
		return getElement(locator).getText();
	}

	public String doElementGetAttribute(By locator, String attrName) {
		return getElement(locator).getAttribute(attrName);
	}

	public ArrayList<String> geteElementAttriList(By locator, String name) {
		List<WebElement> eleList = getElements(locator);
		ArrayList<String> attList = new ArrayList<String>();
		for (WebElement e : eleList) {
			String attvalue = e.getAttribute(name);
			if (attvalue.length() != 0) {
				attList.add(attvalue);
			}

		}
		return attList;
	}

	/*******************
	 * Dropdownselection using select class
	 **********************/

	public ArrayList<String> doGetDropDownValueTextList(By locator) {
		List<WebElement> elemntlist = doGetDropDownOptionList(locator);
		ArrayList<String> elementTextList = new ArrayList<String>();
		for (WebElement e : elemntlist) {
			String elementText = e.getText();
			elementTextList.add(elementText);
		}
		return elementTextList;
	}

	public List<WebElement> doGetDropDownOptionList(By locator) {
		WebElement element = driver.findElement(locator);
		Select select = new Select(element);
		return select.getOptions();
	}

	public int getDropDownValueCount(By locator) {
		return doGetDropDownOptionList(locator).size();
	}

	public void doselectDropdownvalue(By locator, String value) {
		List<WebElement> elemntlist = doGetDropDownOptionList(locator);
		for (WebElement e : elemntlist) {
			String elementText = e.getText();
			System.out.println(elementText);
			if (elementText.equals(value)) {
				e.click();
				break;
			}

		}
	}

	public void printSelectDropDownValue(By locator) {
		List<WebElement> optionsList = doGetDropDownOptionList(locator);
		for (WebElement e : optionsList) {
			String text = e.getText();
			System.out.println(text);
		}
	}

	/********* select dropdown without using select class ***********/

	public void doselectValuefromDropDown(By locator, String value) {
		List<WebElement> element = driver.findElements(locator);
		System.out.println(element.size());

		for (WebElement e : element) {
			String text = e.getText();
			if (text.equals("India")) {
				e.click();
				break;
			}
		}
	}

	public void selectChoice(By dropdownlocator, By choice, String... value) throws InterruptedException {

		getElement(dropdownlocator).click();
		Thread.sleep(3000);
		List<WebElement> choicelist = driver.findElements(choice);

		System.out.println(choicelist.size());

		// if(value.length>0 && "all".equalsIgnoreCase(value[0]))

		if (!value[0].equals("all")) {
			for (WebElement e : choicelist) {
				String choiceText = e.getText();
				System.out.println(choiceText);

				for (String val : value) {
					if (choiceText.equals(val)) {
						e.click();
					}
				}
			}

		} else {
			for (WebElement e : choicelist) {
				try {
					e.click();
				} catch (ElementNotInteractableException ex) {
					break;
				}

			}

		}

	}

	/************************ Wait Machanism *************************/

	public WebElement waitForElementPresence(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}

	public WebElement waitForElementVisible(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public String waitforUrlContains(String urlfraction, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			if (wait.until(ExpectedConditions.urlContains(urlfraction))) {
				return driver.getCurrentUrl();
			}
		} catch (Exception e) {
			System.out.println("Url is not found:" + timeout);

		}
		return null;
	}

	public String waitfortitles(String title, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			if (wait.until(ExpectedConditions.titleIs(title))) {
				return driver.getTitle();
			}

		} catch (Exception e) {
			System.out.println("title is not found within:" + timeout);
		}
		return title;
	}

	public String waitfortitlecontain(String fractiontitle, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		try {
			if (wait.until(ExpectedConditions.titleContains(fractiontitle))) {
				return driver.getTitle();
			}

		} catch (Exception e) {
			System.out.println("title is not found within:" + timeout);
		}
		return null;
	}
	
	
	/*page is loadeds
	 * 
	 */
	
	
	public  boolean isPageLoaded(int timeOut) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));
		String flag=wait.until(ExpectedConditions.jsReturnsValue("return document.readystate==='completed'")).toString();
		return Boolean.parseBoolean(flag);
	}

	/**** Alertwait ****/

	/**
	 * An expectation for checking an element is visible and enabled such that you
	 * can click it.
	 * 
	 * @param locator
	 * @param timeOut
	 */
	public void clickWhenReady(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}
	
	public Alert waitforJsalertWithFluentWait(int timeout, int pollingTime) {
		FluentWait<WebDriver> wait=new FluentWait<WebDriver>(driver)
		.withTimeout(Duration.ofSeconds(timeout))
		.pollingEvery(Duration.ofSeconds(pollingTime))
		.ignoring(NoAlertPresentException.class)
		.withMessage(DEFAULT_ALERT_TIME_OUT_MESSAGE);
return wait.until(ExpectedConditions.alertIsPresent());
		
	}
		

	public Alert waitforJsalert(int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		
		return wait.until(ExpectedConditions.alertIsPresent());
		
		
	}

	public String getAlertText(int timeOut) {
		return waitforJsalert(timeOut).getText();
	}

	public void acceptAlert(int timeOut) {
		waitforJsalert(timeOut).accept();
	}

	public void dismissAlert(int timeOut) {
		waitforJsalert(timeOut).dismiss();
	}

	public void alertSendKeys(int timeOut, String value) {
		waitforJsalert(timeOut).sendKeys(value);
	}

	public WebElement waitforintervaltime(By locator, int timeout, int intervaltime) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2), Duration.ofSeconds(5));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	public boolean waitForWindow(int totalNumberOfWindowsToBe, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.numberOfWindowsToBe(totalNumberOfWindowsToBe));
	}

	/**
	 * An expectation for checking that there is at least one element present on a
	 * web page.
	 * 
	 * @param locator
	 * @param timeOut
	 * @return
	 */
	public List<WebElement> waitForElementsPresence(By locator, int timeOut) {
		// locator:page footer locator
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	}

	public List<WebElement> waitForElementsPresenceWithFluentWait(By locator, int timeout) {
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(10))
		.pollingEvery(Duration.ofSeconds(2))
		   .ignoring(NoSuchElementException.class)
			  .withMessage(DEFAULT_ELEMENT_TIME_OUT_MESSAGE);
		
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
	}

	/**
	 * An expectation for checking that all elements present on the web page that
	 * match the locator are visible. Visibility means that the elements are not
	 * only displayed but also have a height and width that is greater than 0.
	 */
	public List<WebElement> waitForElementsVisible(By locator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
	}
	
	/****CustomeWaitforElement***/
	public WebElement retryingelement(By locator, int timeout) {
		WebElement element = null;
		int attempt = 0;

		while (attempt < timeout) {
			try {
				element = getElement(locator);
				System.out.println("element is found with interval time and " + locator + "in attempt" + attempt);
				break;

			} catch (NoSuchElementException e) {
				System.out.println("element is not found with " + locator + "in attempt" + attempt);
				TimeUtil.defaulttime();
			}
			attempt++;
		}
		if (element == null) {
			System.out.println("\"element is not found.....tried for " + timeout + " times " + " with the interval of "
					+ 500 + " milliseconds... ");
			throw new ElementException("No such element");
		}
		return element;

	}

	public  WebElement retryingelementwithintervaltime(By locator, int timeout, int intervaltime) {
		WebElement element = null;
		int attempt = 0;
		while (attempt < timeout) {
			try {
				element = getElement(locator);
				System.out.println("element is found with interval time and " + locator + "in attempt" + attempt);
				break;
			} catch (NoSuchElementException e) {
				System.out.println("element is not found with " + locator + "in attempt" + attempt);
				TimeUtil.defaulttime();

			}
			attempt++;

		}
		if (element == null) {
			System.out.println("element is not found.....tried for " + timeout + " times " + " with the interval of "
					+ intervaltime + " seconds...");
			throw new ElementException("No Such Element");
		}
		return element;

	}

}
