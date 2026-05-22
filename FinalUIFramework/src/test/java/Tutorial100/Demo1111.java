package Tutorial100;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import BaseLayer.BaseClass;
import UtilityLayer.WindowHelper;

public class Demo1111 extends BaseClass {

	public static void main(String[] args) throws Exception {

		BaseClass.initialization();

		WebElement wb = getDriver().findElement(By.name("fname"));

		wb.sendKeys("abc");

		Thread.sleep(5000);

		getDriver().findElement(By.xpath("//a[text()='SauceDemo Link']")).click();

		Thread.sleep(5000);

		Set<String> all = getDriver().getWindowHandles();

		WindowHelper.handleWindow(all, 1);

		getDriver().findElement(By.id("user-name")).sendKeys("standard_user");
		getDriver().findElement(By.id("password")).sendKeys("secret_sauce");
		getDriver().findElement(By.id("login-button")).click();

		Thread.sleep(5000);

		WindowHelper.handleWindow(all, 0);

		WebElement wb1 = getDriver().findElement(By.name("lname"));
		wb1.sendKeys("xyz");

		Thread.sleep(5000);
		getDriver().findElement(By.xpath("//a[text()='Visit Orange HRM']")).click();

		Thread.sleep(5000);
		all = getDriver().getWindowHandles();

		WindowHelper.handleWindow(all, 2);

		getDriver().findElement(By.name("username")).sendKeys("Admin");
		getDriver().findElement(By.name("password")).sendKeys("admin123");
		getDriver().findElement(By.xpath("//button[text()=' Login ']")).click();

		Thread.sleep(5000);

		WindowHelper.handleWindow(all, 1);

		getDriver().findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

		Thread.sleep(5000);
		WindowHelper.handleWindow(all, 0);

		getDriver().findElement(By.name("address")).sendKeys("pune");

		getDriver().findElement(By.xpath("//a[text()='Visit Facebook']")).click();

		all = getDriver().getWindowHandles();

		WindowHelper.handleWindow(all, 3);

		getDriver().findElement(By.name("firstname")).sendKeys("Rahul");
		getDriver().findElement(By.name("lastname")).sendKeys("patil");
	}

}
