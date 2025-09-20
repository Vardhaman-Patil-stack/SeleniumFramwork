package com.qa.opencartTest;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencartBase.BaseTest;

public class ProductInfoPageTest extends BaseTest{
	
	@BeforeClass
	public void infopagesetUp() {
		acctpage=loginpage.doLogin(prop.getProperty("username"), prop.getProperty("password"));
		
	}
	
	
	@DataProvider
	public Object[] getHeaderTestData() {
		return new Object[][] {
				{"macbook", "MacBook Air"},
				{"imac",  "iMac"}
		};
	}
	
	@Test(dataProvider="getHeaderTestData")
	public void productHeaderTest(String searchkey, String selectkay) {
		searchresult = acctpage.doSearch(searchkey);
		productinfo=searchresult.selectProduct(selectkay);
		Assert.assertEquals(productinfo.getProductHeader(), selectkay);
	}
	
	
	@DataProvider
	public Object[][] getProductImageData() {
		return new Object[][] {
			{"macbook", "MacBook Air", 3 },
				
			
		};
	}
	@Test(dataProvider="getProductImageData")
	
	public void ProductImagesCountTest(String searchkey, String productName, int imageCount) {
		searchresult = acctpage.doSearch(searchkey);
		productinfo=searchresult.selectProduct(productName);
	Assert.assertEquals(productinfo.getProductImagesCount(),imageCount);	;
	
	}
	@Test
	public void productInfoTest() {
		searchresult = acctpage.doSearch("macbook");
		productinfo=searchresult.selectProduct("MacBook Pro");
		Map<String, String> proActDetailMap=productinfo.getProductMetaData();
		softassert.assertEquals(proActDetailMap.get("Brand"), "Apple");
		softassert.assertEquals(proActDetailMap.get("Product Code"), "Product 18");
		softassert.assertEquals(proActDetailMap.get("Availability"), "Out Of Stock");
		//softassert.assertEquals(proActDetailMap.get("price"), "$2000.00");
		//softassert.assertEquals(proActDetailMap.get("extraprice"), "$2000.00");
		softassert.assertAll();
		
	}
	
	@Test
	public void successorderTest() {
		searchresult = acctpage.doSearch("macbook");
		productinfo=searchresult.selectProduct("MacBook Air");
		String massage=productinfo.sendproquntity("4");
		Assert.assertTrue(massage.contains("Success: You have added"));
	}
	
	
	
	
	

}
