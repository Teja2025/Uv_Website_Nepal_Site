package Nepal_PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import nepal_Base_Classes.Nepal_Basepage;

public class Nepal_F99Enquiry_Page extends Nepal_Basepage {

	public Nepal_F99Enquiry_Page(WebDriver driver)
	{
		super(driver);
	}
	
	//locators
	
	public @FindBy(id="enteredFullName")
	WebElement Full_Name;
	
	public	@FindBy(id="enteredPincode")
	WebElement Pincode;

	public	@FindBy(id="phone-text")
	WebElement Mobile_Number;
	
	public	@FindBy(id="enteredEmailId")
	WebElement Email;
	
	public	@FindBy(xpath="(//input[contains(@type,'checkbox')])[1]")
	WebElement Consent_Checkbox;
	
	public	@FindBy(xpath="(//input[contains(@type,'checkbox')])[2]")
	WebElement Subscribe_Checkbox;

	public	@FindBy(xpath="//div[text()='NEXT']")
	WebElement Next;

	//Action methods

	public void full_Name(String name)
	{
		Full_Name.sendKeys(name);
	}
	
	public void pincode(String mobilenumber)
	{
		Pincode.sendKeys(mobilenumber);
	}

	public void mobile_Number(String mobilenumber)
	{
		Mobile_Number.sendKeys(mobilenumber);
	}

	public void email(String email)
	{
		Email.sendKeys(email);
	}
	
	public void consent_Checkbox()
	{
		Consent_Checkbox.click();
	}
	
	public void subscribe_Checkbox()
	{
		Subscribe_Checkbox.click();
	}
	
	public void next()
	{
		Next.click();
	}
}
