package com.qa.opencartTest;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.qa.opencartBase.BaseTest;

import constant.AppConstant;

public class AccountLoginPageTest extends BaseTest{
	@BeforeClass
	public void acctSetUp() {
		acctpage=loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}
	@Test
	public void  getAcctPageTitleTest() {
		String title=acctpage.getAcctPageTitle();
		Assert.assertEquals(title, AppConstant.ACCOUNT_PAGE_TITLE);
		
	}
	@Test
	public void getAcctPageurlTest() {
		String url=acctpage.getAcctPageurl();
		Assert.assertTrue(url.contains(AppConstant.ACCOUNT_PAGE_URL_FRACTION));
	}
	@Test
	public void isMyAcctlinkexistTest() {
		Assert.assertTrue(acctpage.isMyAcctlinkexist());
		
	}
	@Test
	public void isAccttlinkexistTest() {
	Assert.assertTrue(acctpage.isAccttlinkexist());
	}
	@Test
	public void getpageheaderlistTest() {
		List<String> headerlist=acctpage.getpageheaderlist();
	System.out.println(headerlist);
	}
	
	public void doSearchTest(String searchkey) {
		acctpage.doSearch("macbook");
	}

}
