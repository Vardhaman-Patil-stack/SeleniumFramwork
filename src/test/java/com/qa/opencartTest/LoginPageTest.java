package com.qa.opencartTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.pages.AccountPage;
import com.qa.opencartBase.BaseTest;

import constant.AppConstant;

public class LoginPageTest extends BaseTest {

	
	
	@Test(priority=1)
	public void loginPageTitleTest() {
		String acttitle=loginpage.getLoginPageTitle();
		Assert.assertEquals(acttitle, AppConstant.LOGIN_PAGE_TITLE);
	}
	@Test(priority=2)
	public void LoginPageUrlTest() {
			String acturl=loginpage.getLoginPageUrl();
			Assert.assertTrue(acturl.contains(AppConstant.ACCOUNT_PAGE_URL_FRACTION));
	}
	@Test(priority=3)
	public void ForgotlinkExistTest() {
		Assert.assertTrue(loginpage.isForgotlinkExist());
	}
	
	@Test(priority=4)
	public void doLoginTest() throws InterruptedException {
		AccountPage actaccountpage=loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
		
		Assert.assertEquals(actaccountpage, "ACCOUNT_PAGE_TITLE");
	}
	
	
	
	
	
	
	
	
	
}
