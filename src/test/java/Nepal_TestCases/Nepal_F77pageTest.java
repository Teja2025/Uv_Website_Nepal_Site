package Nepal_TestCases;

import java.time.Duration;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import Nepal_PageObjects.Nepal_F77page;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import nepal_Base_Classes.Nepal_BaseClass;

public class Nepal_F77pageTest extends Nepal_BaseClass{
	
	Nepal_F77page nepal_F77page;
	
	@BeforeClass
	public void setup()
	{
		driver.get("https://www.ultraviolette.com/np/f77");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		nepal_F77page=new Nepal_F77page(driver); 
	}  


	@Test(description="The actual page title perfectly matches the expected page title.",priority = 0)
	@Feature("PageTitle")
	@Description("The actual page title perfectly matches the expected page title.")
	public void PageTitle()
	{
		nepal_F77page.pageTitle();
	}


	// Info and caution pop up is pending 


	@Test(description="The 'Book Your F77' Button is clickable and successfully navigates to the corresponding configure page.",priority=1)
	@Feature("Book your f77 button")
	@Description("The 'Book Your F77' Button is clickable and successfully navigates to the corresponding configure page.")
	public void F77Button() throws InterruptedException
	{
		nepal_F77page.f77Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);	
	}


	@Test(description="The 'Tech park video' play butyon is clickable and After clicking the play button, the video starts playing.",priority=2)
	@Feature("Tech park video play button")
	@Description("The 'Tech park video' play butyon is clickable and After clicking the play button, the video starts playing.")
	public void TechParkVideo() throws InterruptedException
	{
		scrollToElement(nepal_F77page.Tech_park_video);
		nepal_F77page.techParkVideo();
		Thread.sleep(3000);
		nepal_F77page.techParkvideoMuteButton();
		Thread.sleep(3000);
		nepal_F77page.techparkvideoReplayButton();
		Thread.sleep(3000);

	}

	@Test(description="The F77 superstreet 'STREET' button is clickable and successfully navigates to the corresponding configure page.",priority=3)
	@Feature("F77 superstreet 'STREET' button")
	@Description("The F77 superstreet 'STREET' button is clickable and successfully navigates to the corresponding configure page.")
	public void StreetButton() throws InterruptedException 
	{
		scrollToElement(nepal_F77page.Street_Button);
		nepal_F77page.streetButton();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);	
	}



	@Test(description="The F77 Mach 2 'SPORT' button is clickable and successfully navigates to the corresponding configure page.",priority=4)
	@Feature("F77 Mach2 'SPORT' button")
	@Description("The F77 Mach2 'SPORT' button is clickable and successfully navigates to the corresponding configure page.")
	public void SportButton() throws InterruptedException
	{
		scrollToElement(nepal_F77page.Sport_Button);
		nepal_F77page.sportButton();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);	
	}

	@Test(description="The 'Configure Your F77' button is clickable and successfully navigates to the corresponding configure page.",priority=5)
	@Feature("'Configure Your F77' Button")
	@Description("The 'Configure Your F77' button is clickable and successfully navigates to the corresponding configure page.")
	public void ConfigureYourF77Button() throws InterruptedException
	{
		scrollToElement(nepal_F77page.Configure_Your_F77_Button);
		nepal_F77page.configureYourF77Button();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);	
	}


	@Test(description="The power text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=6)
	@Feature("Power text button")
	@Description("The power text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void PowerTextButton() throws InterruptedException 
	{
		scrollToElement(nepal_F77page.Configure_Your_F77_Button);
		nepal_F77page.powerTextButton();
		Thread.sleep(3000);
	}

	@Test(description="The torque text button is clickable, and after clicking it, the relevant video and content are displayed.",priority=7)
	@Feature("Torque text button")
	@Description("The torque text button is clickable, and after clicking it, the relevant video and content are displayed.")
	public void TorqueTextButton() throws InterruptedException 
	{
		nepal_F77page.torqueTextButton();
		Thread.sleep(3000);
	}

	@Test(description="The range text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=8)
	@Feature("Range text button")
	@Description("The range text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void RangeTextButton() throws InterruptedException 
	{

		nepal_F77page.rangeTextButton();
		Thread.sleep(3000);
	}

	@Test(description="The top speed text button is clickable, and after clicking it, the relevant video and content are displayed.",priority=9)
	@Feature("Top speed text button")
	@Description("The top speed text button is clickable, and after clicking it, the relevant video and content are displayed.")
	public void topSpeedTextButton() throws InterruptedException 
	{
		nepal_F77page.topSpeedTextButton();
		Thread.sleep(3000);
	} 

	@Test(description="The 'Download full specifications' text button is clickable, and after clicking it, the spec sheet popup is displayed.",priority=10)
	@Feature("Download full specifications text button")
	@Description("The 'Download full specifications' text button is clickable, and after clicking it, the spec sheet popup is displayed.")
	public void DownloadSpecSheet() throws InterruptedException 
	{
		scrollToElement(nepal_F77page.Power_Text_Button);
		waitForElementToBeVisible(nepal_F77page.Download_Spec_Sheet);
		waitForElementToBeClickable(nepal_F77page.Download_Spec_Sheet);
		parentToSwitch(nepal_F77page.Download_Spec_Sheet);
		//nepal_F77page.downloadSpecSheet();
		Thread.sleep(3000);
	}  

//	@Test(description="The 'F77 Superstreet Specifications' text button is clickable, and after clicking it, the 'F77 Superstreet' spec sheet is downloaded.",priority=11)
//	@Feature("F77 Superstreet Specifications text button")
//	@Description("The 'F77 Superstreet Specifications' text button is clickable, and after clicking it, the 'F77 Superstreet' spec sheet is downloaded.")
//	public void F77SuperstreetPopupArrow() throws InterruptedException 
//	{
//		parentToSwitch(nepal_F77page.F77_Superstreet_Popup_Arrow);
//		Thread.sleep(3000);
//	}
//
//	@Test(description="The 'F77 Mach2 Specifications' text button is clickable, and after clicking it, the 'F77 Mach2' spec sheet is downloaded.",priority=12)
//	@Feature("F77 Mach2 Specifications text button")
//	@Description("The 'F77 Mach2 Specifications' text button is clickable, and after clicking it, the 'F77 Mach2' spec sheet is downloaded.")
//	public void F77Mach2PopupArrow() throws InterruptedException 
//	{
//		parentToSwitch(nepal_F77page.F77_Mach2_Popup_Arrow);
//		Thread.sleep(3000);
//	}
//
//	@Test(description="The 'Download full specifications' popup close button is clickable, and after clicking it, the popup is closed",priority=13)
//	@Feature("'Download full specification' popup close button")
//	@Description("The 'Download full specifications' popup close button is clickable, and after clicking it, the popup is closed")
//	public void SpecSheetPopupCloseButton()throws InterruptedException 
//	{
//		nepal_F77page.specSheetPopupCloseButton();
//		Thread.sleep(3000);
//	}

	@Test(description="The 'Book a Test Ride' button is clickable, and navigates to the relevant test ride page.",priority=11)
	@Feature("Book a test ride button")
	@Description("The 'Book a Test Ride' button is clickable, and navigates to the relevant test ride page.")
	public void BookTestRideButton()throws InterruptedException 
	{
		scrollToElement(nepal_F77page.Download_Spec_Sheet);
		nepal_F77page.bookTestRideButton();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="The 'Media reviews content' button1 is clickable, and after clicking it, the relevant image and content are displayed.",priority=12)
	@Feature("'Media reviews content' button1")
	@Description("The 'Media reviews content' button1 is clickable, and after clicking it, the relevant image and content are displayed.")
	public void MediaReviewsContentButton1()throws InterruptedException 
	{
		waitForElementToBeVisible(nepal_F77page.Media_Reviews_Content_Button1);
		waitForElementToBeClickable(nepal_F77page.Media_Reviews_Content_Button1);
		nepal_F77page.mediaReviewsContentButton1();
		Thread.sleep(3000);
	}
	
	@Test(description="The 'Media reviews content' button2 is clickable, and after clicking it, the relevant image and content are displayed.",priority=13)
	@Feature("'Media reviews content' button2")
	@Description("The 'Media reviews content' button2 is clickable, and after clicking it, the relevant image and content are displayed.")
	public void MediaReviewsContentButton2()throws InterruptedException 
	{
		waitForElementToBeVisible(nepal_F77page.Media_Reviews_Content_Button2);
		waitForElementToBeClickable(nepal_F77page.Media_Reviews_Content_Button2);
		nepal_F77page.mediaReviewsContentButton2();
		Thread.sleep(3000);
	}
	
	@Test(description="The 'Media reviews content' button3 is clickable, and after clicking it, the relevant image and content are displayed.",priority=14)
	@Feature("'Media reviews content' button3")
	@Description("The 'Media reviews content' button3 is clickable, and after clicking it, the relevant image and content are displayed.")
	public void MediaReviewsContentButton3()throws InterruptedException 
	{
		nepal_F77page.mediaReviewsContentButton3();
		Thread.sleep(3000);
	}
	
	@Test(description="The 'Media reviews content' button4 is clickable, and after clicking it, the relevant image and content are displayed.",priority=15)
	@Feature("'Media reviews content' button4")
	@Description("The 'Media reviews content' button4 is clickable, and after clicking it, the relevant image and content are displayed.")
	public void MediaReviewsContentButton4()throws InterruptedException 
	{
		nepal_F77page.mediaReviewsContentButton4();
		Thread.sleep(3000);
	}
	
	@Test(description="The 'Media reviews content' button5 is clickable, and after clicking it, the relevant image and content are displayed.",priority=16)
	@Feature("'Media reviews content' button5")
	@Description("The 'Media reviews content' button5 is clickable, and after clicking it, the relevant image and content are displayed.")
	public void MediaReviewsContentButton5()throws InterruptedException 
	{
		scrollToElement(nepal_F77page.Book_Test_Ride_Button);
		nepal_F77page.mediaReviewsContentButton5();
		Thread.sleep(3000);
	}

	@Test(description="The 'View F77 Videos' text button is clickable, and after clicking it, the page scrolls up to the F77 YouTube videos.",priority=17)
	@Feature("'View F77 Videos' text button")
	@Description("The 'View F77 Videos' text button is clickable, and after clicking it, the page scrolls up to the F77 YouTube videos.")
	public void ViewF77VideosTextButton() throws InterruptedException
	{
		scrollToElement(nepal_F77page.View_F77_Videos_Text_Button);
		waitForElementToBeVisible(nepal_F77page.View_F77_Videos_Text_Button);
		waitForElementToBeClickable(nepal_F77page.View_F77_Videos_Text_Button);
		nepal_F77page.viewF77VideosTextButton();
		Thread.sleep(3000);
	}
	
	
	@Test(description="When we hover the mouse over the New console themes icon, the text 'New Console Themes' Text  is displayed.",priority=18)
	@Feature("New console themes icon")
	@Description("When we hover the mouse over the New console themes icon, the text 'New Console Themes' Text is displayed.")
	public void NewConsoleThemes()throws InterruptedException 
	{
		scrollToElement(nepal_F77page.Learn_More_Button);
		waitForElementToBeVisible(nepal_F77page.New_Console_Themes);
		waitForElementToBeClickable(nepal_F77page.New_Console_Themes);
		nepal_F77page.newConsoleThemes();
		Thread.sleep(4000);
	}
	
	@Test(description="When we hover the mouse over the Delta Watch icon, the text 'Delta Watch' Text is displayed.",priority=19)
	@Feature("Delta watch icon")
	@Description("When we hover the mouse over the Delta Watch icon, the text 'Delta Watch' Text is displayed.")
	public void DeltaWatch()throws InterruptedException  
	{
	
		waitForElementToBeVisible(nepal_F77page.Delta_Watch);
		waitForElementToBeClickable(nepal_F77page.Delta_Watch);
		nepal_F77page.deltaWatch();
		Thread.sleep(4000);
	}

	@Test(description="When we hover the mouse over the Anti collision warning system icon, the text 'Anti-Collision Warning System' Text is displayed.",priority=20)
	@Feature("Anti collision warning system icon")
	@Description("When we hover the mouse over the Anti collision warning system icon, the text 'Anti-Collision Warning System' Text is displayed.")
	public void AntiCollisionWarningSystem()throws InterruptedException 
	{
		nepal_F77page.antiCollisionWarningSystem();
		Thread.sleep(3000);
	}

	@Test(description="When we hover the mouse over the Remote lockdown icon, the text 'Remote Lockdown' Text is displayed.",priority=21)
	@Feature("Remote lockdown icon")
	@Description("When we hover the mouse over the Remote lockdown icon, the text 'Remote Lockdown' Text is displayed.")
	public void RemoteLockdown()throws InterruptedException 
	{
		nepal_F77page.remoteLockdown();
		Thread.sleep(3000);
	}

	@Test(description="When we hover the mouse over the Crash alert icon, the text 'Crash Alert' Text is displayed.",priority=22)
	@Feature("Crash alert icon")
	@Description("When we hover the mouse over the Crash alert icon, the text 'Crash Alert' Text is displayed.")
	public void CrashAlert()throws InterruptedException 
	{
		nepal_F77page.crashAlert();
		Thread.sleep(3000);
	}


	@Test(description="When we hover the mouse over the Lowtyre pressure alerts icon, the text 'Low Tyre Pressure Alerts' Text is displayed.",priority=23)
	@Feature("Lowtyre pressure alerts icon")
	@Description("When we hover the mouse over the Lowtyre pressure alerts icon, the text 'Low Tyre Pressure Alerts' Text is displayed.")
	public void LowTyrePressureAlerts()throws InterruptedException 
	{
		nepal_F77page.lowTyrePressureAlerts();
		Thread.sleep(3000);
	}

	@Test(description="The 'Learn more' Button is clickable and successfully navigates to the corresponding smarttech page.",priority=24)
	@Feature("'Learn more' Button")
	@Description("The 'Learn more' Button is clickable and successfully navigates to the corresponding smarttech page.")
	public void LearnMoreButton()throws InterruptedException 
	{
		//scrollToElement(homePage.Learn_More_Button);
		nepal_F77page.learnMoreButton();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);

	}

	@Test(description="The 'Sound of the Future' play button is clickable, and after clicking it, the sound becomes audible along with the relevant video.",priority=25)
	@Feature("Sound of the future play button")
	@Description("The 'Sound of the Future' play button is clickable, and after clicking it, the sound becomes audible along with the relevant video.")
	public void soundOfTheFuture()throws InterruptedException 
	{
		scrollToElement(nepal_F77page.Sound_Of_The_Future);
		Thread.sleep(3000);
		nepal_F77page.soundOfTheFuture();
		Thread.sleep(3000);
		nepal_F77page.soundOfTheFutureMuteButton();
		Thread.sleep(3000);
		nepal_F77page.soundOfTheFutureReplayButton();
		Thread.sleep(3000);

	}

	@Test(description="When you click on the 'Sharp and charismatic' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.",priority=26)
	@Feature("'Sharp and charismatic' video")
	@Description("When you click on the 'Sharp and charismatic' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.")
	public void SharpAndCharismatic()throws InterruptedException 
	{
		scrollToElement(nepal_F77page.Sharp_And_Charismatic);
		nepal_F77page.sharpAndCharismatic();
		Thread.sleep(3000);
		//for(int i=2; i<=2; i++) {
		nepal_F77page.sharpAndCharismaticMuteButton();
		Thread.sleep(3000);
		//}
	}

	@Test(description="When you click on the 'Passion and adrenaline' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.",priority=27)
	@Feature("'Passion and adrenaline' video")
	@Description("When you click on the 'Passion and adrenaline' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.")
	public void PassionAndAdrenaline()throws InterruptedException 
	{

		nepal_F77page.passionAndAdrenaline();
		Thread.sleep(3000);
		//for(int i=2; i<=2; i++) {
		nepal_F77page. passionAndAdrenalineMuteButton();
		Thread.sleep(3000);
		//	}

	}

	@Test(description="When you click on the 'Covert and enigmatic' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.",priority=28)
	@Feature("'Covert and enigmatic' video")
	@Description("When you click on the 'Covert and enigmatic' video, it plays, and clicking the mute button will make the audio audible, while clicking it again will mute the audio.")
	public void CovertAndEnigmatic()throws InterruptedException 
	{

		nepal_F77page.covertAndEnigmatic();
		Thread.sleep(4000);
		//for(int i=2; i<=2; i++) {
		nepal_F77page.covertAndEnigmaticMuteButton();
		Thread.sleep(4000);
		//}

	}


	@Test(description="The 'Advanced 5 Levels of Safety' 1st video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=29)
	@Feature("Advanced 5levels of safety 1st video play button")
	@Description("The 'Advanced 5 Levels of Safety' 1st video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void  Advanced5LevelsOfSafety1stVideo()throws InterruptedException 
	{
		scrollToElement(nepal_F77page.Advanced_5Levels_Of_Safety_Videos_Forword_Arrow_Button);
		nepal_F77page. advanced5LevelsOfSafety1stVideo();
		Thread.sleep(3000);
		nepal_F77page.advanced5LevelsOfSafetyVideosForwordArrowButton();
		Thread.sleep(3000);

	}

	@Test(description="The 'Advanced 5 Levels of Safety' 2nd video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=30)
	@Feature("Advanced 5levels of safety 2nd video play button")
	@Description("The 'Advanced 5 Levels of Safety' 2nd video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety2ndVideo()throws InterruptedException 
	{

		nepal_F77page.advanced5LevelsOfSafety2ndVideo();
		Thread.sleep(3000);
		nepal_F77page.advanced5LevelsOfSafetyVideosForwordArrowButton();
		Thread.sleep(3000);
		

	}

	@Test(description="The 'Advanced 5 Levels of Safety' 3rd video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=31)
	@Feature("Advanced 5levels of safety 3rd video play button")
	@Description("The 'Advanced 5 Levels of Safety' 3rd video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety3rdVideo()throws InterruptedException 
	{

		nepal_F77page.advanced5LevelsOfSafety3rdVideo();
		Thread.sleep(3000);
		nepal_F77page.advanced5LevelsOfSafetyVideosForwordArrowButton();
		Thread.sleep(3000);

	}

	@Test(description="The 'Advanced 5 Levels of Safety' 4th video play button is clickable, and after clicking, it plays smoothly without any interruptions",priority=32)
	@Feature("Advanced 5levels of safety 4th video play button")
	@Description("The 'Advanced 5 Levels of Safety' 4th video play button is clickable, and after clicking, it plays smoothly without any interruptions")
	public void Advanced5LevelsOfSafety4rdVideo()throws InterruptedException 
	{

		nepal_F77page.advanced5LevelsOfSafety4rdVideo();
		Thread.sleep(3000);
		nepal_F77page.advanced5LevelsOfSafetyVideosBackwordArrowButton();
		Thread.sleep(3000);
	}


	@Test(description="The Traction Control text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=33)
	@Feature("'Traction Control text' button")
	@Description("The Traction Control text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void TakeChargeVideoPlayButton()throws InterruptedException 
	{

		scrollToElement(nepal_F77page.Take_Charge_Backword_Arrow_Button);
		nepal_F77page.takeChargeVideoPlayButton();
		Thread.sleep(3000);
		nepal_F77page.takeChargeForwordArrowButton();
		Thread.sleep(3000);
		nepal_F77page.takeChargeBackwordArrowButton();
		Thread.sleep(3000);
	}

	@Test(description="The Traction Control text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=34)
	@Feature("'Traction Control text' button")
	@Description("The Traction Control text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void TractionControl()throws InterruptedException 
	{

		scrollToElement(nepal_F77page.Traction_Control);
		nepal_F77page.tractionControl();
		Thread.sleep(3000);

	}

	@Test(description="The 'Dynamic Regen' text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=35)
	@Feature("'Dynamic Regen'text button")
	@Description("The 'Dynamic Regen' text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void DynamicRegen()throws InterruptedException 
	{

		nepal_F77page.dynamicRegen();
		Thread.sleep(3000);

	}

	@Test(description="The 'Delta Watch' Feature text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=36)
	@Feature("'Delta Watch Feature' text button ")
	@Description("The 'Delta Watch' Feature text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void DeltaWatchFeature()throws InterruptedException 
	{

		nepal_F77page.deltaWatchFeature();
		Thread.sleep(3000);

	}

	@Test(description="The 'Hill Hold' text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=37)
	@Feature("'Hill Hold' text button")
	@Description("The 'Hill Hold' text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void HillHold()throws InterruptedException 
	{

		nepal_F77page.hillHold();
		Thread.sleep(3000);

	}

	@Test(description="The 'Park Assist' text button is clickable, and after clicking it, the relevant image and content are displayed.",priority=38)
	@Feature("'Park Assist' text button")
	@Description("The 'Park Assist' text button is clickable, and after clicking it, the relevant image and content are displayed.")
	public void ParkAssist()throws InterruptedException 
	{

		nepal_F77page.parkAssist();
		Thread.sleep(3000);

	}

	@Test(description="The 'LearnMore' Text Button is clickable and successfully navigates to the corresponding smarttech page.",priority=39)
	@Feature("'LearnMore' Text Button")
	@Description("The 'LearnMore' Text Button is clickable and successfully navigates to the corresponding smarttech page.")
	public void LearnMore()throws InterruptedException 
	{
		scrollToElement(nepal_F77page.Traction_Control);
		nepal_F77page.learnMore();
		Thread.sleep(3000);
		navigateback();
		Thread.sleep(3000);
	}

	@Test(description="",priority=40)
	@Feature("")
	@Description()
	public void F77VideosForworAndBackwordButtons()throws InterruptedException 
	{
		scrollToElement(nepal_F77page.F77_Videos_Forword_Button);
		nepal_F77page.f77VideosForwordButton();
		Thread.sleep(3000);
		nepal_F77page.f77VideosBackwordButton();
		Thread.sleep(3000);
	}
}

