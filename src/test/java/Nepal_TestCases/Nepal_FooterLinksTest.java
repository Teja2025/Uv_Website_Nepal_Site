package Nepal_TestCases;

import java.awt.AWTException;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Nepal_PageObjects.Nepal_FooterLinks;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_FooterLinksTest extends Nepal_BaseClass {

	Nepal_FooterLinks nepal_FooterLinks;

	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/np");
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_FooterLinks=new Nepal_FooterLinks(driver); 
	}  

	//************VEHICLES***************

	@Test(description="Verify that the F77 Mach2 footer link is visible, clickable, and directs the user correctly to the F77 Mach2 page.",priority = 0)
	@Feature("F77_Mach2")
	@Description("Verify that the F77 Mach2 footer link is visible, clickable, and directs the user correctly to the F77 Mach2 page.")
	public void F77_Mach2() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.F77_Mach2);
		waitForElementToBeVisible(nepal_FooterLinks.F77_Mach2);
		waitForElementToBeClickable(nepal_FooterLinks.F77_Mach2);
		nepal_FooterLinks.f77_Mach2();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the F77 Mach2 Book Button is visible, clickable, and directs the user correctly to the F77 Mach2 Configure page",priority = 1)
	@Feature("")
	@Description("Verify that the F77 Mach2 Book Button is visible, clickable, and directs the user correctly to the F77 Mach2 Configure page.")
	public void F77_Mach2_Book() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.F77_Mach2_Book);
		waitForElementToBeVisible(nepal_FooterLinks.F77_Mach2_Book);
		waitForElementToBeClickable(nepal_FooterLinks.F77_Mach2_Book);
		nepal_FooterLinks.f77_Mach2_Book();
		Thread.sleep(4000);
		navigateback();
		Thread.sleep(4000);
	}


	@Test(description="Verify that the F77 Superstreet footer link is visible, clickable, and directs the user correctly to the F77 Superstreet page.",priority = 2)
	@Feature("")
	@Description("Verify that the F77 Superstreet footer link is visible, clickable, and directs the user correctly to the F77 Superstreet page.")
	public void F77_Superstreet() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.F77_Superstreet);
		waitForElementToBeVisible(nepal_FooterLinks.F77_Superstreet);
		waitForElementToBeClickable(nepal_FooterLinks.F77_Superstreet);
		nepal_FooterLinks.f77_Superstreet();	
		Thread.sleep(3000);
	}

//	@Test(description="Verify that the F77_Superstreet_Book Button is visible, clickable, and directs the user correctly to the F77_Superstreet Configure page.",priority = 3)
//	@Feature("")
//	@Description("Verify that the F77_Superstreet_Book Button is visible, clickable, and directs the user correctly to the F77_Superstreet Configure page")
//	public void F77_Superstreet_Book() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.F77_Superstreet_Book);
//		waitForElementToBeVisible(nepal_FooterLinks.F77_Superstreet_Book);
//		waitForElementToBeClickable(nepal_FooterLinks.F77_Superstreet_Book);
//		nepal_FooterLinks.f77_Superstreet_Book();	
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//	}

	@Test(description="Verify that the Tesseract footer link is visible, clickable, and directs the user correctly to the Tesseract page.",priority = 3)
	@Feature("")
	@Description("Verify that the Tesseract footer link is visible, clickable, and directs the user correctly to the Tesseract page.")
	public void Tesseract() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Tesseract);
		waitForElementToBeVisible(nepal_FooterLinks.Tesseract);
		waitForElementToBeClickable(nepal_FooterLinks.Tesseract);
		nepal_FooterLinks.tesseract();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

//	@Test(description="Verify that the Tesseract_Book Button is visible, clickable, and directs the user correctly to the Tesseract Configure page",priority = 5)
//	@Feature("")
//	@Description("Verify that the Tesseract  Button is visible, clickable, and directs the user correctly to the Tesseract Configure page")
//	public void Tesseract_Book() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.Tesseract_Book);
//		waitForElementToBeVisible(nepal_FooterLinks.Tesseract_Book);
//		waitForElementToBeClickable(nepal_FooterLinks.Tesseract_Book);
//		nepal_FooterLinks.tesseract_Book();	
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//	}

	@Test(description="Verify that the Shockwave footer link is visible, clickable, and directs the user correctly to the Shockwave page.",priority = 4)
	@Feature("")
	@Description("Verify that the Shockwave footer link is visible, clickable, and directs the user correctly to the Shockwave page.")
	public void Shockwave() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Shockwave);
		waitForElementToBeVisible(nepal_FooterLinks.Shockwave);
		waitForElementToBeClickable(nepal_FooterLinks.Shockwave);
		nepal_FooterLinks.shockwave();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

//	@Test(description="Verify that the Shockwave_Book Button is visible, clickable, and directs the user correctly to the Shockwave_Book Configure page",priority = 7)
//	@Feature("")
//	@Description("Verify that the Shockwave_Book Button is visible, clickable, and directs the user correctly to the Shockwave_Book Configure page")
//	public void Shockwave_Book() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.Shockwave_Book);
//		waitForElementToBeVisible(nepal_FooterLinks.Shockwave_Book);
//		waitForElementToBeClickable(nepal_FooterLinks.Shockwave_Book);
//		nepal_FooterLinks.shockwave_Book();
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//	}

	@Test(description="Verify that the Uv_Racing_Platform footer link is visible, clickable, and directs the user correctly to the F99 page.",priority = 5)
	@Feature("")
	@Description("Verify that the Uv_Racing_Platform footer link is visible, clickable, and directs the user correctly to the F99 page.")
	public void Uv_Racing_Platform() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Uv_Racing_Platform);
		waitForElementToBeVisible(nepal_FooterLinks.Uv_Racing_Platform);
		waitForElementToBeClickable(nepal_FooterLinks.Uv_Racing_Platform);
		nepal_FooterLinks.uv_Racing_Platform();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

//	@Test(description="Verify that the Limited_Edition footer link is visible, clickable, and directs the user correctly to the Limited_Edition page.",priority = 9)
//	@Feature("")
//	@Description("Verify that the Limited_Edition footer link is visible, clickable, and directs the user correctly to the Limited_Edition page.")
//	public void Limited_Edition() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.Limited_Edition);
//		waitForElementToBeVisible(nepal_FooterLinks.Limited_Edition);
//		waitForElementToBeClickable(nepal_FooterLinks.Limited_Edition);
//		nepal_FooterLinks.limited_Edition();	
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//	}

	//****************PURCHASE*****************

	@Test(description="Verify that the Book_Online footer link is visible, clickable, and directs the user correctly to the configure page.",priority = 6)
	@Feature("")
	@Description("Verify that the Book_Online footer link is visible, clickable, and directs the user correctly to the configure page.")
	public void Book_Online() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Book_Online);
		waitForElementToBeVisible(nepal_FooterLinks.Book_Online);
		waitForElementToBeClickable(nepal_FooterLinks.Book_Online);
		nepal_FooterLinks.book_Online();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	@Test(description="Verify that the Book_Online footer link is visible, clickable, and directs the user correctly to the configure page.",priority = 7)
	@Feature("")
	@Description("Verify that the Book_Online footer link is visible, clickable, and directs the user correctly to the configure page.")
	public void Register_Interest() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Register_Interest);
		waitForElementToBeVisible(nepal_FooterLinks.Register_Interest);
		waitForElementToBeClickable(nepal_FooterLinks.Register_Interest);
		nepal_FooterLinks.register_Interest();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	
	
//
//	@Test(description="Verify that the Testride footer link is visible, clickable, and directs the user correctly to the Testride page.",priority = 11)
//	@Feature("")
//	@Description("Verify that the Testride footer link is visible, clickable, and directs the user correctly to the Testride page.")
//	public void Testride() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.Testride);
//		waitForElementToBeVisible(nepal_FooterLinks.Testride);
//		waitForElementToBeClickable(nepal_FooterLinks.Testride);
//		nepal_FooterLinks.testride();	
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//	}
//
//	@Test(description="Verify that the Potential_Fuel_Savings footer link is visible, clickable, and directs the user correctly to the Configure page.",priority = 12)
//	@Feature("")
//	@Description("Verify that the Potential_Fuel_Savings footer link is visible, clickable, and directs the user correctly to the Configure page.")
//	public void Potential_Fuel_Savings() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.Potential_Fuel_Savings);
//		waitForElementToBeVisible(nepal_FooterLinks.Potential_Fuel_Savings);
//		waitForElementToBeClickable(nepal_FooterLinks.Potential_Fuel_Savings);
//		nepal_FooterLinks.potential_Fuel_Savings();	
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//	}
//
//	@Test(description="Verify that the Uv_Squadron footer link is visible, clickable, and directs the user correctly to the Uv_Squadron page.",priority = 11)
//	@Feature("")
//	@Description("Verify that the Uv_Squadron footer link is visible, clickable, and directs the user correctly to the Uv_Squadron page.")
//	public void Uv_Squadron() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.Uv_Squadron);
//		waitForElementToBeVisible(nepal_FooterLinks.Uv_Squadron);
//		waitForElementToBeClickable(nepal_FooterLinks.Uv_Squadron);
//		nepal_FooterLinks.uv_Squadron();	
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//	}

	//	@Test(description="",priority = 0)
	//	@Feature("")
	//	@Description("")
	//	public void Rollout_Calendar() throws InterruptedException
	//	{
	//		scrollToElement(nepal_FooterLinks.Rollout_Calendar);
	//		waitForElementToBeVisible(footerLinks.Rollout_Calendar);
	//		footerLinks.rollout_Calendar();	
	//
	//	}
	//
	//	@Test(description="",priority = 0)
	//	@Feature("")
	//	@Description("")
	//	public void Locate_Us_Here() throws InterruptedException
	//	{
	//
	//		waitForElementToBeClickable(nepal_FooterLinks.Uv_Squadron);
	//		footerLinks.locate_Us_Here();	
	//		navigateback();
	//	}
	//
	//
	//	@Test(description="",priority = 0)
	//	@Feature("")
	//	@Description("")
	//	public void Rollout_Calendar_Close_Button() throws InterruptedException
	//	{
	//
	//		footerLinks.rollout_Calendar();	
	//		waitForElementToBeClickable(nepal_FooterLinks.Uv_Squadron);
	//		footerLinks.rollout_Calendar_Close_Button();	
	//
	//	}

	@Test(description="Verify that the Faqs footer link is visible, clickable, and directs the user correctly to the Faqs page.",priority = 8)
	@Feature("")
	@Description("Verify that the Faqs footer link is visible, clickable, and directs the user correctly to the Faqs page.")
	public void Faqs() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Faqs);
		waitForElementToBeVisible(nepal_FooterLinks.Faqs);
		waitForElementToBeClickable(nepal_FooterLinks.Faqs);
		nepal_FooterLinks.faqs();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Owners_Manual footer link is visible, clickable, and Owners_Manual popup will opens.",priority = 9)
	@Feature("")
	@Description("Verify that the Owners_Manual footer link is visible, clickable, and Owners_Manual popup will opens.")
	public void Owners_Manual() throws InterruptedException
	{   

		scrollToElement(nepal_FooterLinks.Owners_Manual);
		waitForElementToBeVisible(nepal_FooterLinks.Owners_Manual);
		waitForElementToBeClickable(nepal_FooterLinks.Owners_Manual);
//		nepal_FooterLinks.owners_Manual();
//		Thread.sleep(3000);
		parentToSwitch(nepal_FooterLinks.Owners_Manual);
		Thread.sleep(3000);
//		parentToSwitch(nepal_FooterLinks.F77_Mach2_Popup_Arrow);
//		Thread.sleep(3000);
//		nepal_FooterLinks.specSheetPopupCloseButton();
//		Thread.sleep(3000);
	}

//	//*************SHOP************
//
//	@Test(description="Verify that the Uv_Airspace footer link is visible, clickable, and directs the user correctly to the Uv_Airspace page.",priority = 14)
//	@Feature("")
//	@Description("Verify that the Uv_Airspace footer link is visible, clickable, and directs the user correctly to the Uv_Airspace page.")
//	public void Uv_Airspace() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.Uv_Airspace);
//		waitForElementToBeVisible(nepal_FooterLinks.Uv_Airspace);
//		waitForElementToBeClickable(nepal_FooterLinks.Uv_Airspace);
//		nepal_FooterLinks.uv_Airspace();	
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//
//	}
//
//	@Test(description="Verify that the F99_Collectible footer link is visible, clickable, and directs the user correctly to the F99_Collectible page.",priority = 15)
//	@Feature("")
//	@Description("Verify that the F99_Collectible footer link is visible, clickable, and directs the user correctly to the F99_Collectible page.")
//	public void F99_Collectible() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.F99_Collectible);
//		waitForElementToBeVisible(nepal_FooterLinks.F99_Collectible);
//		waitForElementToBeClickable(nepal_FooterLinks.F99_Collectible);
//		parentToSwitch(nepal_FooterLinks.F99_Collectible);
//		Thread.sleep(3000);
//	}
//
//	@Test(description="Verify that the Uv_Lync footer link is visible, clickable, and directs the user correctly to the Uv_Lync page.",priority = 16)
//	@Feature("")
//	@Description("Verify that the Uv_Lync footer link is visible, clickable, and directs the user correctly to the Uv_Lync page.")
//	public void Uv_Lync() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.Uv_Lync);
//		waitForElementToBeVisible(nepal_FooterLinks.Uv_Lync);
//		waitForElementToBeClickable(nepal_FooterLinks.Uv_Lync);
//		nepal_FooterLinks.uv_Lync();
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//	}
//
//	@Test(description="Verify that the Accessories footer link is visible, clickable, and directs the user correctly to the Accessories page.",priority = 17)
//	@Feature("")
//	@Description("Verify that the Accessories footer link is visible, clickable, and directs the user correctly to the Accessories page.")
//	public void Accessories() throws InterruptedException
//	{
//		scrollToElement(nepal_FooterLinks.Accessories);
//		waitForElementToBeVisible(nepal_FooterLinks.Accessories);
//		waitForElementToBeClickable(nepal_FooterLinks.Accessories);
//		nepal_FooterLinks.accessories();	
//		Thread.sleep(3000);
//		navigateback();
//		Thread.sleep(3000);
//	}


	//*******************DISCOVER UV***************

	@Test(description="Verify that the About_Us footer link is visible, clickable, and directs the user correctly to the About_Us page.",priority = 10)
	@Feature("")
	@Description("Verify that the About_Us footer link is visible, clickable, and directs the user correctly to the About_Us page.")
	public void About_Us() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.About_Us);
		waitForElementToBeVisible(nepal_FooterLinks.About_Us);
		waitForElementToBeClickable(nepal_FooterLinks.About_Us);
		nepal_FooterLinks.about_Us();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the In_The_News footer link is visible, clickable, and directs the user correctly to the Press page.",priority = 11)
	@Feature("")
	@Description("Verify that the In_The_News footer link is visible, clickable, and directs the user correctly to the Press page.")
	public void In_The_News() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.In_The_News);
		waitForElementToBeVisible(nepal_FooterLinks.In_The_News);
		waitForElementToBeClickable(nepal_FooterLinks.In_The_News);
		nepal_FooterLinks.in_The_News();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Careers footer link is visible, clickable, and directs the user correctly to the Careers page.",priority = 12)
	@Feature("")
	@Description("Verify that the Careers footer link is visible, clickable, and directs the user correctly to the Careers page.")
	public void Careers() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.In_The_News);
		waitForElementToBeVisible(nepal_FooterLinks.Careers);
		waitForElementToBeClickable(nepal_FooterLinks.Careers);
		nepal_FooterLinks.careers();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}
	//
	@Test(description="Verify that the Uv_Smart_Tech footer link is visible, clickable, and directs the user correctly to the Uv_Smart_Tech page.",priority = 13)
	@Feature("")
	@Description("Verify that the Uv_Smart_Tech footer link is visible, clickable, and directs the user correctly to the Uv_Smart_Tech page.")
	public void Uv_Smart_Tech() throws InterruptedException
	{

		scrollToElement(nepal_FooterLinks.Uv_Smart_Tech);
		waitForElementToBeVisible(nepal_FooterLinks.Uv_Smart_Tech);
		waitForElementToBeClickable(nepal_FooterLinks.Uv_Smart_Tech);
		nepal_FooterLinks.uv_Smart_Tech();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	//**************REACH OUT************

	@Test(description="Verify that the Locate_A_Spacestation footer link is visible, clickable, and directs the user correctly to the Location page.",priority = 14)
	@Feature("")
	@Description("Verify that the Locate_A_Spacestation footer link is visible, clickable, and directs the user correctly to the Location page.")
	public void Locate_A_Spacestation() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Locate_A_Spacestation);
		waitForElementToBeVisible(nepal_FooterLinks.Locate_A_Spacestation);
		waitForElementToBeClickable(nepal_FooterLinks.Locate_A_Spacestation);
		nepal_FooterLinks.locate_A_Spacestation();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Contact footer link is visible, clickable, and directs the user correctly to the Contact page.",priority = 15)
	@Feature("")
	@Description("Verify that the Contact footer link is visible, clickable, and directs the user correctly to the Contact page.")
	public void Contact() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Contact);
		waitForElementToBeVisible(nepal_FooterLinks.Contact);
		waitForElementToBeClickable(nepal_FooterLinks.Contact);
		nepal_FooterLinks.contact();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Grievance footer link is visible, clickable, and directs the user correctly to the Contact page.",priority = 16)
	@Feature("")
	@Description("Verify that the Grievance footer link is visible, clickable, and directs the user correctly to the Contact page.")
	public void Grievance() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Grievance);
		waitForElementToBeVisible(nepal_FooterLinks.Grievance);
		waitForElementToBeClickable(nepal_FooterLinks.Grievance);
		nepal_FooterLinks.grievance();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Enquiry footer link is visible, clickable, and directs the user correctly to the Enquiry page.",priority = 17)
	@Feature("")
	@Description("Verify that the Enquiry footer link is visible, clickable, and directs the user correctly to the Enquiry page.")
	public void Enquiry() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Enquiry);
		waitForElementToBeVisible(nepal_FooterLinks.Enquiry);
		waitForElementToBeClickable(nepal_FooterLinks.Enquiry);
		nepal_FooterLinks.enquiry();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Retail_Partnership footer link is visible, clickable, and directs the user correctly to the Retail_Partnership page.",priority = 18)
	@Feature("")
	@Description("Verify that the Retail_Partnership footer link is visible, clickable, and directs the user correctly to the Retail_Partnership page.")
	public void Retail_Partnership() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Retail_Partnership);
		waitForElementToBeVisible(nepal_FooterLinks.Retail_Partnership);
		waitForElementToBeClickable(nepal_FooterLinks.Retail_Partnership);
		nepal_FooterLinks.retail_Partnership();	
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	//***********LEGAL*************

	@Test(description="Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.",priority = 19)
	@Feature("")
	@Description("Verify that the Privacy Policy footer link is visible, clickable, and that the Privacy Policy PDF loads properly.")
	public void Privacy_Policy() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Privacy_Policy);
		waitForElementToBeVisible(nepal_FooterLinks.Privacy_Policy);
		waitForElementToBeClickable(nepal_FooterLinks.Privacy_Policy);
		parentToSwitch(	nepal_FooterLinks.Privacy_Policy);
		Thread.sleep(3000);
	}

	@Test(description="Verify that the Terms_Of_Use footer link is visible, clickable, and that the Terms_Of_Use PDF loads properly.",priority = 20)
	@Feature("")
	@Description("Verify that the Terms_Of_Use footer link is visible, clickable, and that the Terms_Of_Use PDF loads properly.")
	public void Terms_Of_Use() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_FooterLinks.Terms_Of_Use);
		waitForElementToBeClickable(nepal_FooterLinks.Terms_Of_Use);
		parentToSwitch(nepal_FooterLinks.Terms_Of_Use);
		Thread.sleep(3000);
	}	
	
	@Test(description="Verify that the Terms_Of_Use footer link is visible, clickable, and that the Terms_Of_Use PDF loads properly.",priority = 21)
	@Feature("")
	@Description("Verify that the Terms_Of_Use footer link is visible, clickable, and that the Terms_Of_Use PDF loads properly.")
	public void Manage_Your_Data_Consent() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_FooterLinks.Manage_Your_Data_Consent);
		waitForElementToBeClickable(nepal_FooterLinks.Manage_Your_Data_Consent);
		parentToSwitch(nepal_FooterLinks.Manage_Your_Data_Consent);
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}	

//	@Test(description="Verify that the Sales_TC footer link is visible, clickable, and that the Sales_TC PDF loads properly.",priority = 29)
//	@Feature("")
//	@Description("Verify that the Sales_TC footer link is visible, clickable, and that the Sales_TC PDF loads properly.")
//	public void Sales_TC() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_FooterLinks.Sales_TC);
//		waitForElementToBeClickable(nepal_FooterLinks.Sales_TC);
//		parentToSwitch(nepal_FooterLinks.Sales_TC);
//		Thread.sleep(3000);
//	}


//	@Test(description="Verify that the Booking_Agreement footer link is visible, clickable, and that the Booking_Agreement PDF loads properly.",priority = 30)
//	@Feature("")
//	@Description("Verify that the Booking_Agreement footer link is visible, clickable, and that the Booking_Agreement PDF loads properly.")
//	public void Booking_Agreement() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_FooterLinks.Booking_Agreement);
//		waitForElementToBeClickable(nepal_FooterLinks.Booking_Agreement);
//		parentToSwitch(nepal_FooterLinks.Booking_Agreement);
//		Thread.sleep(3000);
//	}
//
//	@Test(description="Verify that the Pre_Booking_TC footer link is visible, clickable, and that the Pre_Booking_TC PDF loads properly.",priority = 31)
//	@Feature("")
//	@Description("Verify that the Pre_Booking_TC footer link is visible, clickable, and that the Pre_Booking_TC PDF loads properly.")
//	public void Pre_Booking_TC() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_FooterLinks.Pre_Booking_TC);
//		waitForElementToBeClickable(nepal_FooterLinks.Pre_Booking_TC);
//		parentToSwitch(nepal_FooterLinks.Pre_Booking_TC);
//		Thread.sleep(3000);
//	}

	@Test(description="Verify that the Instagram footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Instagram page.",priority = 22)
	@Feature("")
	@Description("Verify that the Instagram footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Instagram page.")
	public void  Instagram() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_FooterLinks.Instagram);
		waitForElementToBeClickable(nepal_FooterLinks.Instagram);	
		parentToSwitch(nepal_FooterLinks.Instagram);
		Thread.sleep(3000);
	}

	@Test(description="Verify that the You_Tube footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette You_Tube page.",priority = 23)
	@Feature("")
	@Description("Verify that the You_Tube footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette You_Tube page.")
	public void  You_Tube() throws InterruptedException
	{
		scrollToElement(nepal_FooterLinks.Contact_Number);
		waitForElementToBeVisible(nepal_FooterLinks.You_Tube);
		waitForElementToBeClickable(nepal_FooterLinks.You_Tube);	
		parentToSwitch(nepal_FooterLinks.You_Tube);
		Thread.sleep(4000);
	}

	@Test(description="Verify that the Linked_In footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Linked_In page.",priority = 24)
	@Feature("")
	@Description("Verify that the Linked_In footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Linked_In page.")
	public void  Linked_In() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_FooterLinks.Linked_In);
		waitForElementToBeClickable(nepal_FooterLinks.Linked_In);	
		parentToSwitch(nepal_FooterLinks.Linked_In);
		Thread.sleep(4000);
	}

	@Test(description="Verify that the Twitter footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Twitter page.",priority = 25)
	@Feature("")
	@Description("Verify that the Twitter footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Twitter page.")
	public void Twitter() throws InterruptedException
	{
		waitForElementToBeVisible(nepal_FooterLinks.Twitter);
		waitForElementToBeClickable(nepal_FooterLinks.Twitter);		
		parentToSwitch(nepal_FooterLinks.Twitter);
		Thread.sleep(4000);
	}

	

//	@Test(description="Verify that the Watsapp footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Watsapp page.",priority = 36)
//	@Feature("")
//	@Description("Verify that the Watsapp footer Symbol is visible, clickable, and directs the user correctly to the Ultraviolette Watsapp page.")
//	public void Watsapp() throws InterruptedException
//	{
//		waitForElementToBeVisible(nepal_FooterLinks.Watsapp);
//		waitForElementToBeClickable(nepal_FooterLinks.Watsapp);	
//		nepal_FooterLinks.watsapp();
//		Thread.sleep(4000);
//		navigateback();
//		Thread.sleep(4000);
//	}
	
	@Test(description="Verify that the Contact_Number Text link is visible, clickable, and directs the user correctly to the Ultraviolette Contact page.",priority = 26)
	@Feature("")
	@Description("Verify that the Contact_Number Text link  is visible, clickable, and directs the user correctly to the Ultraviolette Contact page.")
	public void Contact_Number() throws InterruptedException, AWTException
	{
		waitForElementToBeVisible(nepal_FooterLinks.Contact_Number);
		waitForElementToBeClickable(nepal_FooterLinks.Contact_Number);	
		nepal_FooterLinks.contact_Number();	
		robotclass();
		Thread.sleep(3000);
	}
}


