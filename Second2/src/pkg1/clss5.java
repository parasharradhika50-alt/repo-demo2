package pkg1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class clss5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.get("https://www.saucedemo.com/");
driver.findElement(By.xpath("//*[@id=\"user-name\"]")).sendKeys("standard_user");
	
Actions a=new Actions(driver);

for(int b=1;b<=3;b++) {
a.sendKeys(Keys.BACK_SPACE);
a.build().perform();
}
	
	
	
	
	}

}
