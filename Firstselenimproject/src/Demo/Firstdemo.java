package Demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Firstdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("https://portaldpd.jailsccm.in/login");
	driver.findElement(By.xpath("/html/body/app-root/app-login/div/div/div/div[1]/div/div/form/div[2]/div[2]/div/input")).sendKeys("admin");
	driver.findElement(By.xpath("/html/body/app-root/app-login/div/div/div/div[1]/div/div/form/div[2]/div[3]/div/input")).sendKeys("zxcvbnm@2");
	driver.findElement(By.xpath("/html/body/app-root/app-login/div/div/div/div[1]/div/div/form/div[2]/div[5]/a")).click();
	driver.manage().window().maximize();

	}

}
