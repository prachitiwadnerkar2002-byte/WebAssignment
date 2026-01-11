package demoWeb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SignInUsingPassword {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://dev.sovio.id/sign-in");
		
		//Sign in using password
		
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div/form/div[1]/div/input")).sendKeys("prachitiwadnerkar2002@gmail.com");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div/form/div[2]/div/input")).sendKeys("@321Prac");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div/form/button")).click();
				
        //Logout
		driver.findElement(By.xpath("/html/body/div[2]/main/header/div[2]/button[2]/span/span")).click();
		driver.findElement(By.xpath("/html/body/div[3]/div/div[4]")).click();
	}

}
