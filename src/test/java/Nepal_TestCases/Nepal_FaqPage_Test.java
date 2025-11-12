package Nepal_TestCases;

import java.awt.AWTException;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Nepal_PageObjects.Nepal_Faq_Page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_FaqPage_Test extends Nepal_BaseClass{
	
	Nepal_Faq_Page nepal_Faq_Page;
	
	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/np/faq");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_Faq_Page=new Nepal_Faq_Page(driver); 
	}  

	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		nepal_Faq_Page.pageTitle();
	}

	@Test(description=".",priority = 1)
	@Feature("")
	@Description(".")
	public void spec_Sheet() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Spec_Sheet);
		waitForElementToBeClickable(nepal_Faq_Page.Spec_Sheet);
		parentToSwitch(nepal_Faq_Page.Spec_Sheet);
		Thread.sleep(3000);

	}

//	@Test(description=".",priority = 2)
//	@Feature("")
//	@Description(".")
//	public void F77_Mach2_Contact() throws AWTException, InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.F77_Mach2_Contact);
//		waitForElementToBeClickable(nepal_Faq_Page.F77_Mach2_Contact);
//		nepal_Faq_Page.f77_Mach2_Contact();
//		Thread.sleep(3000);
//		robotclass();
//	}

	//	@Test(description=".",priority = 3)
	//	@Feature("")
	//	@Description(".")
	//	public void F77_Mach2_Email() throws InterruptedException, AWTException
	//	{
	//		waitForElementToBeVisible(faqsPage.F77_Mach2_Email);
	//		waitForElementToBeClickable(faqsPage.F77_Mach2_Email);
	//		faqsPage.f77_Mach2_Email();
	//		Thread.sleep(3000);
	//		robotclass();
	//	}

	@Test(description=".",priority = 2)
	@Feature("")
	@Description(".")
	public void F77_Mach2_Configure() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.F77_Mach2_Configure);
		waitForElementToBeClickable(nepal_Faq_Page.F77_Mach2_Configure);
		parentToSwitch(nepal_Faq_Page.F77_Mach2_Configure);
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 3)
	@Feature("")
	@Description(".")
	public void F77_Mach2_Smarttech() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.F77_Mach2_Smarttech);
		waitForElementToBeClickable(nepal_Faq_Page.F77_Mach2_Smarttech);
		parentToSwitch(nepal_Faq_Page.F77_Mach2_Smarttech);
		Thread.sleep(3000);
	}


//	@Test(description=".",priority = 5)
//	@Feature("")
//	@Description(".")
//	public void F77_Mach2_Configure2() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.F77_Mach2_Configure2);
//		waitForElementToBeClickable(nepal_Faq_Page.F77_Mach2_Configure2);
//		parentToSwitch(nepal_Faq_Page.F77_Mach2_Configure2);
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 6)
//	@Feature("")
//	@Description(".")
//	public void  F77_Superstreet() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.F77_Superstreet);
//		waitForElementToBeClickable(nepal_Faq_Page.F77_Superstreet);
//		nepal_Faq_Page.f77_Superstreet();
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 7)
//	@Feature("")
//	@Description(".")
//	public void F77_Superstreet_Configure() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.F77_Superstreet_Configure);
//		waitForElementToBeClickable(nepal_Faq_Page.F77_Superstreet_Configure);
//		parentToSwitch(nepal_Faq_Page.F77_Superstreet_Configure);
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 8)
//	@Feature("")
//	@Description(".")
//	public void Street_Talk() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Street_Talk);
//		waitForElementToBeClickable(nepal_Faq_Page.Street_Talk);
//		nepal_Faq_Page.street_Talk();
//		Thread.sleep(3000);
//	}

	@Test(description=".",priority = 4)
	@Feature("")
	@Description(".")
	public void Product() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Product);
		waitForElementToBeClickable(nepal_Faq_Page.Product);
		nepal_Faq_Page.product();
		Thread.sleep(3000);
	}

//	@Test(description=".",priority = 10)
//	@Feature("")
//	@Description(".")
//	public void General_Terms_And_Condition() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.General_Terms_And_Condition);
//		waitForElementToBeClickable(nepal_Faq_Page.General_Terms_And_Condition);
//		parentToSwitch(nepal_Faq_Page.General_Terms_And_Condition);
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 11)
//	@Feature("")
//	@Description(".")
//	public void General_Squadron() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.General_Squadron);
//		waitForElementToBeClickable(nepal_Faq_Page.General_Squadron);
//		parentToSwitch(nepal_Faq_Page.General_Squadron);
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 12)
//	@Feature("")
//	@Description(".")
//	public void General_Youtube_Video1() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.General_Youtube_Video1);
//		waitForElementToBeClickable(nepal_Faq_Page.General_Youtube_Video1);
//		parentToSwitch(nepal_Faq_Page.General_Youtube_Video1);
//		Thread.sleep(3000);
//	}
//	@Test(description=".",priority = 13)
//	@Feature("")
//	@Description(".")
//	public void General_Youtube_Video2() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.General_Youtube_Video2);
//		waitForElementToBeClickable(nepal_Faq_Page.General_Youtube_Video2);
//		parentToSwitch(nepal_Faq_Page.General_Youtube_Video2);
//		Thread.sleep(3000);
//	}

	@Test(description=".",priority = 5)
	@Feature("")
	@Description(".")
	public void Battery() throws InterruptedException
	{
		scrollToElement(nepal_Faq_Page.Product);
		waitForElementToBeVisible(nepal_Faq_Page.Battery);
		waitForElementToBeClickable(nepal_Faq_Page.Battery);
		nepal_Faq_Page.battery();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 6)
	@Feature("")
	@Description(".")
	public void Range() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Range);
		waitForElementToBeClickable(nepal_Faq_Page.Range);
		nepal_Faq_Page.range();
		Thread.sleep(3000);
	}

//	@Test(description=".",priority = 16)
//	@Feature("")
//	@Description(".")
//	public void Charging() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Charging);
//		waitForElementToBeClickable(nepal_Faq_Page.Charging);
//		nepal_Faq_Page.charging();
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 17)
//	@Feature("")
//	@Description(".")
//	public void Warranty() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Warranty);
//		waitForElementToBeClickable(nepal_Faq_Page.Warranty);
//		nepal_Faq_Page.warranty();
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 18)
//	@Feature("")
//	@Description(".")
//	public void Warranty_Terms_And_Conditions() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Warranty_Terms_And_Conditions);
//		waitForElementToBeClickable(nepal_Faq_Page.Warranty_Terms_And_Conditions);
//		parentToSwitch(nepal_Faq_Page.Warranty_Terms_And_Conditions);
//		Thread.sleep(3000);
//	}

	@Test(description=".",priority = 7)
	@Feature("")
	@Description(".")
	public void Sales() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-500);");
		waitForElementToBeVisible(nepal_Faq_Page.Sales);
		waitForElementToBeClickable(nepal_Faq_Page.Sales);
		nepal_Faq_Page.sales();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 8)
	@Feature("")
	@Description(".")
	public void Testride_Testride() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Testride_Testride);
		waitForElementToBeClickable(nepal_Faq_Page.Testride_Testride);
		parentToSwitch(nepal_Faq_Page.Testride_Testride);
		Thread.sleep(3000);
	}

//	@Test(description=".",priority = 21)
//	@Feature("")
//	@Description(".")
//	public void Booking() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Booking);
//		waitForElementToBeClickable(nepal_Faq_Page.Booking);
//		nepal_Faq_Page.booking();
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 22)
//	@Feature("")
//	@Description(".")
//	public void Finance() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Finance);
//		waitForElementToBeClickable(nepal_Faq_Page.Finance);
//		nepal_Faq_Page.finance();
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 23)
//	@Feature("")
//	@Description(".")
//	public void Finance_Contact_Number() throws InterruptedException, AWTException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Finance_Contact_Number);
//		waitForElementToBeClickable(nepal_Faq_Page.Finance_Contact_Number);
//		nepal_Faq_Page.finance_Contact_Number();
//		Thread.sleep(3000);
//		robotclass();
//
//	}

	//	@Test(description=".",priority = 17)
	//	@Feature("")
	//	@Description(".")
	//	public void Finance_Email() throws InterruptedException
	//	{
	//	waitForElementToBeVisible(faqsPage.Finance_Email);
	//	waitForElementToBeClickable(faqsPage.Finance_Email);
	//		faqsPage.finance_Email();
	//		Thread.sleep(3000);
	//	}

//	@Test(description=".",priority = 24)
//	@Feature("")
//	@Description(".")
//	public void Purchase() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Purchase);
//		waitForElementToBeClickable(nepal_Faq_Page.Purchase);
//		nepal_Faq_Page.purchase();
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 25)
//	@Feature("")
//	@Description(".")
//	public void Accessories() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Accessories);
//		waitForElementToBeClickable(nepal_Faq_Page.Accessories);
//		nepal_Faq_Page.accessories();
//		Thread.sleep(3000);
//	}

	@Test(description=".",priority = 9)
	@Feature("")
	@Description(".")
	public void Service() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Service);
		waitForElementToBeClickable(nepal_Faq_Page.Service);
		nepal_Faq_Page.service();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 10)
	@Feature("")
	@Description(".")
	public void Service_Frequency() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Service_Frequency);
		waitForElementToBeClickable(nepal_Faq_Page.Service_Frequency);
		nepal_Faq_Page.service_Frequency();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 11)
	@Feature("")
	@Description(".")
	public void Free_Service() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Free_Service);
		waitForElementToBeClickable(nepal_Faq_Page.Free_Service);
		nepal_Faq_Page.free_Service();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 12)
	@Feature("")
	@Description(".")
	public void Service_Scheduling() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Service_Scheduling);
		waitForElementToBeClickable(nepal_Faq_Page.Service_Scheduling);
		nepal_Faq_Page.service_Scheduling();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 13)
	@Feature("")
	@Description(".")
	public void Service_Scheduling_Contact_Number() throws InterruptedException, AWTException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Service_Scheduling_Contact_Number);
		waitForElementToBeClickable(nepal_Faq_Page.Service_Scheduling_Contact_Number);
		parentToSwitch(nepal_Faq_Page.Service_Scheduling_Contact_Number);
		Thread.sleep(3000);
		//robotclass();
	}

	//	@Test(description=".",priority = 31)
	//	@Feature("")
	//	@Description(".")
	//	public void Service_Scheduling_Email() throws InterruptedException
	//	{
	//		waitForElementToBeVisible(faqsPage.Service_Scheduling_Email);
	//		waitForElementToBeClickable(faqsPage.Service_Scheduling_Email);
	//		faqsPage.service_Scheduling_Email();
	//		Thread.sleep(3000);
	//	}

	@Test(description=".",priority = 14)
	@Feature("")
	@Description(".")
	public void Rsa() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Rsa);
		waitForElementToBeClickable(nepal_Faq_Page.Rsa);
		nepal_Faq_Page.rsa();
		Thread.sleep(3000);
	}

	@Test(description=".",priority = 15)
	@Feature("")
	@Description(".")
	public void Home_Maintenance() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_Faq_Page.Home_Maintenance);
		waitForElementToBeClickable(nepal_Faq_Page.Home_Maintenance);
		nepal_Faq_Page.home_Maintenance();
		Thread.sleep(3000);
	}

//	@Test(description=".",priority = 33)
//	@Feature("")
//	@Description(".")
//	public void Public_Charging() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Public_Charging);
//		waitForElementToBeClickable(nepal_Faq_Page.Public_Charging);
//		nepal_Faq_Page.public_Charging();
//		Thread.sleep(3000);
//	}
//
//	@Test(description=".",priority = 34)
//	@Feature("")
//	@Description(".")
//	public void Customer_Care_Number() throws InterruptedException, AWTException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Customer_Care_Number);
//		waitForElementToBeClickable(nepal_Faq_Page.Customer_Care_Number);
//		nepal_Faq_Page.customer_Care_Number();
//		Thread.sleep(3000);
//		robotclass();
//	}
//
//	@Test(description=".",priority = 35)
//	@Feature("")
//	@Description(".")
//	public void Toll_Free_Number1() throws InterruptedException, AWTException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Toll_Free_Number1);
//		waitForElementToBeClickable(nepal_Faq_Page.Toll_Free_Number1);
//		nepal_Faq_Page.toll_Free_Number1();
//		Thread.sleep(3000);
//		robotclass();
//	}
//
//	//	@Test(description=".",priority = 33)
//	//	@Feature("")
//	//	@Description(".")
//	//	public void Supernova_Email() throws InterruptedException
//	//	{
//	//		waitForElementToBeVisible(faqsPage.Supernova_Email);
//	//		waitForElementToBeClickable(faqsPage.Supernova_Email);
//	//		faqsPage.supernova_Email();
//	//		Thread.sleep(3000);
//	//	}
//
//	@Test(description=".",priority = 36)
//	@Feature("")
//	@Description(".")
//	public void Toll_Free_Number2() throws InterruptedException, AWTException
//	{
//		waitForElementToBeVisible(nepal_Faq_Page.Toll_Free_Number2);
//		waitForElementToBeClickable(nepal_Faq_Page.Toll_Free_Number2);
//		nepal_Faq_Page.toll_Free_Number2();
//		Thread.sleep(3000);
//		robotclass();
//	}
	
	@Test(description=".",priority = 16)
	@Feature("")
	@Description(".")
	public void F77_Mach2() throws InterruptedException, AWTException
	{
		waitForElementToBeVisible(nepal_Faq_Page.F77_Mach2);
		waitForElementToBeClickable(nepal_Faq_Page.F77_Mach2);
		nepal_Faq_Page.f77_Mach2();
		Thread.sleep(3000);
		//robotclass();
	}
}
