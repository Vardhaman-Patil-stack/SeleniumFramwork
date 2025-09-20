package com.qa.opencartTest;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.utils.StringUtil;
import com.qa.opencartBase.BaseTest;

public class RegistrationPageTest extends BaseTest {
	@BeforeClass
	public void regSetUp() {
		registerpage=loginpage.navigateToRegisterPage();
	}
	
	@DataProvider
	public Object[][] getUserRegTestData() {
		return new Object[][] {
			{"Gurav", "Singa", "9857486589", "gg@123", "yes"},
			{"Nama", "patril", "8958485596", "Nama@123", "no"},
			{"shiva", "Nama", "8957458925", "Almsa@123", "Yes"}
		};
	}
	
	
	@Test(dataProvider="getUserRegTestData")
	public void userRegTest(String firstName, String LastName, String telephone, String password, String subscribe) {
		Assert.assertTrue(registerpage.userRegister(firstName, LastName, StringUtil.getRandomEmailId(), telephone, password, subscribe));
	}
	
	
	
	
	
	
}
