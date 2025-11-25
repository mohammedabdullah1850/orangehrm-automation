package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	WebDriver driver;
	
	By username = By.name("username");
	By password = By.name("password");
	By loginbtn = By.xpath("//button[@type=\"submit\"]");
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	public void enterusername(String user) {
		driver.findElement(username).sendKeys(user);
	}
	public void enterpassword(String pass) {
		driver.findElement(password).sendKeys(pass);
		
	}
	public void clicklogin() {
		driver.findElement(loginbtn).click();
	}
}
