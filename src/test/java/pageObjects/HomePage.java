package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import BasePage.BaseClass;

public class HomePage extends BaseClass{
	
	
	public HomePage(WebDriver driver) {
		
		super(driver);
		
		
	}
	
	
 @FindBy(xpath="//a[@id='signin2']")
 WebElement btnsignUp;

@FindBy(xpath="//a[@id='login2']")
WebElement btnLogin;

@FindBy(xpath="//input[@id='sign-username']")
WebElement txtUsername;

@FindBy(xpath="//input[@id='sign-password']")
WebElement txtPassword;


@FindBy(xpath="//button[normalize-space()='Sign up']")
WebElement btnSignUp2;

@FindBy(xpath="//div[@id='signInModal']//button[@type='button'][normalize-space()='Close']")
WebElement btnClose;

@FindBy(xpath="//a[@id='login2']")
WebElement lnkLogin;

@FindBy(xpath="//input[@id='loginusername']")
WebElement txtloginUsername;

@FindBy(xpath="//input[@id='loginpassword']")
WebElement txtloginPassword;

@FindBy(xpath="//button[normalize-space()='Log in']")
WebElement btnMainLogin;

@FindBy(xpath="//div[@id='logInModal']//button[@type='button'][normalize-space()='Close']")
WebElement btnLoginClose;

@FindBy(xpath="//a[@id='nameofuser']")
WebElement loggedInUser;

@FindBy(xpath="//a[@id='logout2']")
WebElement lnkLogout;


public  void clickSignUpLink() {
	
	btnsignUp.click();
	
}

public  void clickLoginLink() {
	
	lnkLogin.click();
	
}
public  void clickMainLoginButton() {
	
	btnMainLogin.click();
	
}
public  void clickLoginCloseButton() {
	
	btnLoginClose.click();
	
}
 
public void clickLogin() {
	btnLogin.click();
}
	
public void setUsername(String uname) {
	
	txtUsername.sendKeys(uname);
}

public void setPassword(String pwd) {
	
	txtPassword.sendKeys(pwd);
}

public void clickSignUpBtn() {
	
	 btnSignUp2.click();
}

public void clickCloseBtn() {
	
	btnClose.click();
}

public void setLoginUsername(String uname) {
	
	txtloginUsername.sendKeys(uname);
}

public void setLoginPassword(String pwd) {
	
	txtloginPassword.sendKeys(pwd);
}

public String checkLoggedinUser() {

    wait.until(ExpectedConditions.textToBePresentInElement(loggedInUser, "Welcome"));
    return loggedInUser.getText();
}

public void clickLogoutBtn() {
	
   lnkLogout.click();
}



}
