package pkg1;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class clsss9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/5566");
		driver.manage().window().maximize();
		WebElement dop=driver.findElement(By.linkText("Desktops"));
		Actions a=new Actions(driver);
		a.moveToElement(dop);
		a.perform();
//		
//		for (int b=1;b<=2;b++) {
//			a.sendKeys(Keys.ARROW_DOWN).perform();
//			}
		driver.findElement(By.xpath("//*[@id=\"menu\"]/div[2]/ul/li[1]/div/div/ul/li[1]/a")).click();
	}

}
