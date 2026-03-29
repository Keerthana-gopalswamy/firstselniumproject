package Demo;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alertpromps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//js alert
		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[1]/button")).click();
		Alert jsalert = driver.switchTo().alert();
		String text1 = jsalert.getText();
		System.out.println(text1);
		jsalert.accept();
		
		//JS Confirm
		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[2]/button")).click();
		Alert jsconfirm = driver.switchTo().alert();
		String jsconfirmtext = jsconfirm.getText();
		System.out.println(jsconfirmtext);
		jsconfirm.accept();
		//jsconfirm.dismiss();
		System.out.println("completed");
	
	//js prompt
	driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();
	Alert jsprompt = driver.switchTo().alert();
	String jsprompttext = jsprompt.getText();
	System.out.println(jsprompttext);
	jsprompt.sendKeys("jsprompt");
	jsprompt.accept();
		
	}

}
