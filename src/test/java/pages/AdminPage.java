package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdminPage {
	WebDriver driver;
	
	By admin = By.xpath("//*[@class='oxd-main-menu-item' and contains(.,'Admin')]");
	By add = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button");
	
	public AdminPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void clickadmin() {
		driver.findElement(admin).click();
	}
	
	public void clickadd() {
		driver.findElement(add).click();
	}
}
