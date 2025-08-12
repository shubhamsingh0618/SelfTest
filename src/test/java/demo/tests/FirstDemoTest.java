package demo.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class FirstDemoTest {
	
    @Test
	public void TestGoogle() {
	   
     RemoteWebDriver driver=new ChromeDriver();
     driver.get("https://www.google.com/");
     driver.findElement(By.className("gLFyf")).sendKeys("Hello ht");
    
     driver.close();
   }
	
}
