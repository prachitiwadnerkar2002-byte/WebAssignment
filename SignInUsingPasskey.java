package demoWeb;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SignInUsingPasskey {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://dev.sovio.id/sign-in");
		
		//Sign in using passkey
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div[2]/div[2]/button[2]")).click();
		//Email
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div/form/div[1]/div/input"))
		.sendKeys("prachitiwadnerkar2002@gmail.com");
		driver.findElement(By.xpath("/html/body/div[2]/div[2]/div/div/form/button")).click();

	}

}
