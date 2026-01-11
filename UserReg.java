package demoWeb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UserReg {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://dev.sovio.id/sign-in");
		driver.findElement(By.partialLinkText("Create")).click();
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div[2]/form/div/input"))
		.sendKeys("prachitiwadnerkar2002@gmail.com");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div[2]/form/button")).click();
		//First Name
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div[2]/form/div[1]/div[1]/input")).sendKeys("Prachiti");
		//Last Name
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div[2]/form/div[1]/div[2]/input")).sendKeys("Wadnerkar");
		//Password
		driver.findElement(By.name("password")).sendKeys("@123Prac");
		//Confirm Password
		driver.findElement(By.name("confirmPassword")).sendKeys("@123Prac");
		//Submit button
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div[2]/form/div[6]/button")).click();
		
		

	}

}
