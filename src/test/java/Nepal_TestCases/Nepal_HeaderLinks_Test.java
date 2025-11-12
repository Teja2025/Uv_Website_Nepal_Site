package Nepal_TestCases;

import java.time.Duration;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Nepal_PageObjects.Nepal_HeaderLinks;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_HeaderLinks_Test extends Nepal_BaseClass{
	
	Nepal_HeaderLinks nepal_HeaderLinks;

		@BeforeClass
		public void setup()
		{
			driver.get("https://www.ultraviolette.com/np");
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			nepal_HeaderLinks=new Nepal_HeaderLinks(driver); 
		} 

		@Test(description="",priority = 0)
		@Feature("")
		@Description("")
		public void Vehicles() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Vehicles);
			waitForElementToBeClickable(nepal_HeaderLinks.Vehicles);
			nepal_HeaderLinks.vehicles();
			Thread.sleep(3000);
		}

		@Test(description="",priority = 1)
		@Feature("")
		@Description("")
		public void Tesseract() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Tesseract);
			waitForElementToBeClickable(nepal_HeaderLinks.Tesseract);
			nepal_HeaderLinks.tesseract();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}

		@Test(description="",priority = 2)
		@Feature("")
		@Description("")
		public void Shockwave() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Vehicles);
			waitForElementToBeClickable(nepal_HeaderLinks.Vehicles);
			nepal_HeaderLinks.vehicles();
			Thread.sleep(3000);
			waitForElementToBeVisible(nepal_HeaderLinks.Shockwave);
			waitForElementToBeClickable(nepal_HeaderLinks.Shockwave);
			nepal_HeaderLinks.shockwave();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}
		
		@Test(description="",priority = 3)
		@Feature("")
		@Description("")
		public void F77_Mach2() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Vehicles);
			waitForElementToBeClickable(nepal_HeaderLinks.Vehicles);
			nepal_HeaderLinks.vehicles();
			Thread.sleep(3000);
			waitForElementToBeVisible(nepal_HeaderLinks.F77_Mach2);
			waitForElementToBeClickable(nepal_HeaderLinks.F77_Mach2);
			nepal_HeaderLinks.f77_Mach2();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}

		@Test(description="",priority = 4)
		@Feature("")
		@Description("")
		public void  F77_Superstreet() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Vehicles);
			waitForElementToBeClickable(nepal_HeaderLinks.Vehicles);
			nepal_HeaderLinks.vehicles();
			Thread.sleep(3000);
			waitForElementToBeVisible(nepal_HeaderLinks.F77_Superstreet);
			waitForElementToBeClickable(nepal_HeaderLinks.F77_Superstreet);
			nepal_HeaderLinks.f77_Superstreet();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}
		
//		@Test(description="",priority = 5)
//		@Feature("")
//		@Description("")
//		public void Shockwave_Prebook() throws InterruptedException
//		{
//			nepal_HeaderLinks.vehicles();
//			Thread.sleep(3000);
//			waitForElementToBeVisible(nepal_HeaderLinks.Shockwave_Prebook);
//			waitForElementToBeClickable(nepal_HeaderLinks.Shockwave_Prebook);
//			nepal_HeaderLinks.shockwave_Prebook();
//			Thread.sleep(3000);
//			navigateback();
//			Thread.sleep(3000);
//
//		}
//
//		@Test(description="",priority = 6)
//		@Feature("")
//		@Description("")
//		public void Tesseract_Prebook() throws InterruptedException
//		{
//			waitForElementToBeVisible(nepal_HeaderLinks.Vehicles);
//			waitForElementToBeClickable(nepal_HeaderLinks.Vehicles);
//			nepal_HeaderLinks.vehicles();
//			Thread.sleep(3000);
//			waitForElementToBeVisible(nepal_HeaderLinks.Tesseract_Prebook);
//			waitForElementToBeClickable(nepal_HeaderLinks.Tesseract_Prebook);
//			nepal_HeaderLinks.tesseract_Prebook();
//			Thread.sleep(3000);
//			navigateback();
//			Thread.sleep(3000);
//
//		}
//
//
//		@Test(description="",priority = 7)
//		@Feature("")
//		@Description("")
//		public void F77_Mach2_Prebook() throws InterruptedException
//		{
//			waitForElementToBeVisible(nepal_HeaderLinks.Vehicles);
//			waitForElementToBeClickable(nepal_HeaderLinks.Vehicles);
//			nepal_HeaderLinks.vehicles();
//			Thread.sleep(3000);
//			waitForElementToBeVisible(nepal_HeaderLinks.F77_Mach2_Prebook);
//			waitForElementToBeClickable(nepal_HeaderLinks.F77_Mach2_Prebook);
//			nepal_HeaderLinks.f77_Mach2_Prebook();
//			Thread.sleep(3000);
//			navigateback();
//			Thread.sleep(3000);
//		}
//		
//		@Test(description="",priority = 8)
//		@Feature("")
//		@Description("")
//		public void F77_Superstreet_Prebook() throws InterruptedException
//		{
//			waitForElementToBeVisible(nepal_HeaderLinks.Vehicles);
//			waitForElementToBeClickable(nepal_HeaderLinks.Vehicles);
//			nepal_HeaderLinks.vehicles();
//			Thread.sleep(3000);
//			waitForElementToBeVisible(nepal_HeaderLinks.F77_Superstreet_Prebook);
//			waitForElementToBeClickable(nepal_HeaderLinks.F77_Superstreet_Prebook);
//			nepal_HeaderLinks.f77_Superstreet_Prebook();
//			Thread.sleep(3000);
//			navigateback();
//			Thread.sleep(3000);
//
//		}

		@Test(description="",priority = 5)
		@Feature("")
		@Description("")
		public void Smart_Tech() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Smart_Tech);
			waitForElementToBeClickable(nepal_HeaderLinks.Smart_Tech);
			nepal_HeaderLinks.smart_Tech();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}

		@Test(description="",priority = 6)
		@Feature("")
		@Description("")
		public void Uv_Racing() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Uv_Racing);
			waitForElementToBeClickable(nepal_HeaderLinks.Uv_Racing);
			nepal_HeaderLinks.uv_Racing();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}
		
		@Test(description="",priority = 7)
		@Feature("")
		@Description("")
		public void About() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.About);
			waitForElementToBeClickable(nepal_HeaderLinks.About);
			nepal_HeaderLinks.about();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}

//		@Test(description="",priority = 8)
//		@Feature("")
//		@Description("")
//		public void Uv_Squadron() throws InterruptedException
//		{
//			waitForElementToBeVisible(nepal_HeaderLinks.Uv_Squadron);
//			waitForElementToBeClickable(nepal_HeaderLinks.Uv_Squadron);
//			nepal_HeaderLinks.uv_Squadron();
//			Thread.sleep(3000);
//			navigateback();
//			Thread.sleep(3000);
//		}

//		@Test(description="",priority = 12)
//		@Feature("")
//		@Description("")
//		public void F99_Collectible() throws InterruptedException
//		{
//			waitForElementToBeVisible(nepal_HeaderLinks.F99_Collectible);
//			waitForElementToBeClickable(nepal_HeaderLinks.F99_Collectible);
//			parentToSwitch(nepal_HeaderLinks.F99_Collectible);
//			Thread.sleep(3000);
//		}
		
//		@Test(description="",priority = 12)
//		@Feature("")
//		@Description("")
//		public void Shop()throws InterruptedException
//		{
//			waitForElementToBeVisible(nepal_HeaderLinks.Shop);
//			waitForElementToBeClickable(nepal_HeaderLinks.Shop);
//			nepal_HeaderLinks.shop();
//			Thread.sleep(3000);
//		}
//		
//		@Test(description="",priority = 13)
//		@Feature("")
//		@Description("")
//		public void Uv_Airspace()throws InterruptedException
//		{
//			waitForElementToBeVisible(nepal_HeaderLinks.Uv_Airspace);
//			waitForElementToBeClickable(nepal_HeaderLinks.Uv_Airspace);
//			parentToSwitch(nepal_HeaderLinks.Uv_Airspace);
//			Thread.sleep(3000);
//		}
//		
//		@Test(description="",priority = 14)
//		@Feature("")
//		@Description("")
//		public void accessories()throws InterruptedException
//		{
//			nepal_HeaderLinks.shop();
//			waitForElementToBeVisible(nepal_HeaderLinks.Accessories);
//			waitForElementToBeClickable(nepal_HeaderLinks.Accessories);
//			parentToSwitch(nepal_HeaderLinks.Accessories);
//			Thread.sleep(3000);
//		}
		

		@Test(description="",priority = 8)
		@Feature("")
		@Description("")
		public void Discover()throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Discover);
			waitForElementToBeClickable(nepal_HeaderLinks.Discover);
			nepal_HeaderLinks.discover();
			Thread.sleep(3000);
		}
		

		@Test(description="",priority = 9)
		@Feature("")
		@Description("")
		public void Locate_Us()throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Locate_Us);
			waitForElementToBeClickable(nepal_HeaderLinks. Locate_Us);
			nepal_HeaderLinks.locate_Us();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}


//		@Test(description="",priority = 17)
//		@Feature("")
//		@Description("")
//		public void Limited_Edition() throws InterruptedException
//		{
//			waitForElementToBeVisible(nepal_HeaderLinks.Discover);
//			waitForElementToBeClickable(nepal_HeaderLinks.Discover);
//			nepal_HeaderLinks.discover();
//			Thread.sleep(3000);
//			waitForElementToBeVisible(nepal_HeaderLinks.Limited_Edition);
//			waitForElementToBeClickable(nepal_HeaderLinks.Limited_Edition);
//			nepal_HeaderLinks.limited_Edition();
//			Thread.sleep(3000);
//			navigateback();
//			Thread.sleep(3000);
//		}
//
//
//		@Test(description="",priority = 18)
//		@Feature("")
//		@Description("")
//		public void About_Us() throws InterruptedException
//		{
//			waitForElementToBeVisible(nepal_HeaderLinks.Discover);
//			waitForElementToBeClickable(nepal_HeaderLinks.Discover);
//			nepal_HeaderLinks.discover();
//			Thread.sleep(3000);
//			waitForElementToBeVisible(nepal_HeaderLinks.About_Us);
//			waitForElementToBeClickable(nepal_HeaderLinks.About_Us);
//			nepal_HeaderLinks.about_Us();
//			Thread.sleep(3000);
//			navigateback();
//			Thread.sleep(3000);
//		}

		@Test(description="",priority = 10)
		@Feature("")
		@Description("")
		public void Careers() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Discover);
			waitForElementToBeClickable(nepal_HeaderLinks.Discover);
			nepal_HeaderLinks.discover();
			Thread.sleep(3000);
			waitForElementToBeVisible(nepal_HeaderLinks.Careers);
			waitForElementToBeClickable(nepal_HeaderLinks.Careers);
			nepal_HeaderLinks.careers();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}

		@Test(description="",priority = 11)
		@Feature("")
		@Description("")
		public void Press() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Discover);
			waitForElementToBeClickable(nepal_HeaderLinks.Discover);
			nepal_HeaderLinks.discover();
			Thread.sleep(3000);
			waitForElementToBeVisible(nepal_HeaderLinks.Press);
			waitForElementToBeClickable(nepal_HeaderLinks.Press);
			nepal_HeaderLinks.press();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}

		@Test(description="",priority = 12)
		@Feature("")
		@Description("")
		public void Book_Test_Ride() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Book_Test_Ride);
			waitForElementToBeClickable(nepal_HeaderLinks.Book_Test_Ride);
			nepal_HeaderLinks.book_Test_Ride();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}

		@Test(description="",priority = 13)
		@Feature("")
		@Description("")
		public void Configure() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Configure);
			waitForElementToBeClickable(nepal_HeaderLinks.Configure);
			nepal_HeaderLinks.configure();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}


		@Test(description="",priority = 14)
		@Feature("")
		@Description("")
		public void Country_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
		}


		@Test(description="",priority = 15)
		@Feature("")
		@Description("")
		public void India_Dropdown() throws InterruptedException
		{
		
			waitForElementToBeVisible(nepal_HeaderLinks.India_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.India_Dropdown);
			nepal_HeaderLinks.india_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);

		}
		
		@Test(description="",priority = 16)
		@Feature("")
		@Description("")
		public void Nepal_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Nepal_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Nepal_Dropdown);
			nepal_HeaderLinks.nepal_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}

		//			@Test(description="",priority = 27)
		//			@Feature("")
		//			@Description("")
		//			public void Turkiye_Dropdown() throws InterruptedException
		//			{
		//waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
		//waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
		//				nepal_HeaderLinks.country_Dropdown();
		//				Thread.sleep(3000);
		//waitForElementToBeVisible(nepal_HeaderLinks.Turkiye_Dropdown);
		// waitForElementToBeClickable(nepal_HeaderLinks.Turkiye_Dropdown);
		//				headerLinks.turkiye_Dropdown();
		//				Thread.sleep(3000);
		//	       	navigateback();
		//			}

		@Test(description="",priority = 17)
		@Feature("")
		@Description("")
		public void Germany_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Germany_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Germany_Dropdown);
			nepal_HeaderLinks.germany_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}

		@Test(description="",priority = 18)
		@Feature("")
		@Description("")
		public void Italy_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Italy_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Italy_Dropdown);
			nepal_HeaderLinks.italy_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}

		@Test(description="",priority = 19)
		@Feature("")
		@Description("")
		public void Netherlands_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Netherlands_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Netherlands_Dropdown);
			nepal_HeaderLinks.netherlands_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}

		@Test(description="",priority = 20)
		@Feature("")
		@Description("")
		public void Belgium_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Belgium_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Belgium_Dropdown);
			nepal_HeaderLinks.belgium_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}

		@Test(description="",priority = 21)
		@Feature("")
		@Description("")
		public void United_Kingdom_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.United_Kingdom_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.United_Kingdom_Dropdown);
			nepal_HeaderLinks.united_Kingdom_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}

		@Test(description="",priority = 22)
		@Feature("")
		@Description("")
		public void Ireland_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Ireland_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Ireland_Dropdown);
			nepal_HeaderLinks.ireland_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}
		
		@Test(description="",priority = 23)
		@Feature("")
		@Description("")
		public void France_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.France_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.France_Dropdown);
			nepal_HeaderLinks.france_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}
		
		@Test(description="",priority = 24)
		@Feature("")
		@Description("")
		public void Spain_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Spain_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Spain_Dropdown);
			nepal_HeaderLinks.spain_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}
		
		@Test(description="",priority = 25)
		@Feature("")
		@Description("")
		public void Portugal_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Portugal_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Portugal_Dropdown);
			nepal_HeaderLinks.portugal_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}
		
		@Test(description="",priority = 26)
		@Feature("")
		@Description("")
		public void Austria_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Austria_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Austria_Dropdown);
			nepal_HeaderLinks.austria_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}
		
		@Test(description="",priority = 27)
		@Feature("")
		@Description("")
		public void Luxembourg_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Luxembourg_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Luxembourg_Dropdown);
			nepal_HeaderLinks.luxembourg_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}
		
		@Test(description="",priority = 28)
		@Feature("")
		@Description("")
		public void Switzerland_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Switzerland_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Switzerland_Dropdown);
			nepal_HeaderLinks.switzerland_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}
		

		@Test(description="",priority = 29)
		@Feature("")
		@Description("")
		public void Global_Dropdown() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Country_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Country_Dropdown);
			nepal_HeaderLinks.country_Dropdown();
			Thread.sleep(4000);
			waitForElementToBeVisible(nepal_HeaderLinks.Global_Dropdown);
			waitForElementToBeClickable(nepal_HeaderLinks.Global_Dropdown);
			nepal_HeaderLinks.global_Dropdown();
			Thread.sleep(4000);
			navigateback();
			Thread.sleep(4000);
		}

		@Test(description="",priority = 30)
		@Feature("")
		@Description("")
		public void Sign_In() throws InterruptedException
		{
			waitForElementToBeVisible(nepal_HeaderLinks.Discover);
			waitForElementToBeClickable(nepal_HeaderLinks.Discover);
			nepal_HeaderLinks.discover();
			Thread.sleep(3000);
			waitForElementToBeVisible(nepal_HeaderLinks.Sign_In);
			waitForElementToBeClickable(nepal_HeaderLinks.Sign_In);
			nepal_HeaderLinks.sign_In();
			Thread.sleep(3000);
			navigateback();
			Thread.sleep(3000);
		}

	}
