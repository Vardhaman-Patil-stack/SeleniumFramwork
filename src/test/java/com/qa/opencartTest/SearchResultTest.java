package com.qa.opencartTest;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.pages.ProductInfoPage;
import com.qa.opencartBase.BaseTest;

public class SearchResultTest extends BaseTest {
	@BeforeClass
	public void searchresultsetUp() {

		acctpage = loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
	}
	
	
	@DataProvider
	public Object[][] getProductSearchData() {
		return new Object[][] {
			{"macbook", "MacBook Pro", 4}, 
			{"imac", "iMac", 3},
			{"samsung","Samsung SyncMaster 941BW", 1},
			{"samsung","Samsung Galaxy Tab 10.1", 7}
		};
			
		}
	
	
	
	@Test(dataProvider="getProductSearchData")
	public void serchResultTest(String searchkey, String productname, int imageCount) {
		searchresult=acctpage.doSearch(searchkey);
		productinfo=searchresult.selectProduct(productname);
		Assert.assertEquals(searchresult.getSearchProductCount(), imageCount);
	}
	
//	@DataProvider
//	public Object[][] getProductdetailData() {
//		return new Object[][] {
//			{"MacBook Air"},
//			{"MacBook Pro"},
//			{"MacBook"}
//		};
//		
//	}
	
	@Test(dataProvider="getProductdetailData")	
	public void getProductdetailpageTest() {
		ProductInfoPage title=searchresult.selectProduct("Macbook Air");
		Assert.assertEquals(title, "Macbook Air");
		
	}

	

	
}

