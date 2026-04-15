package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class UnhappyCase {
    static WebDriver driver = null;
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));;
        driver.get("https://saucelabs.com/request-demo");
        //driver.navigate().refresh();
        //driver.navigate().to("https://saucelabs.com/request-demo");
        WebElement email = driver.findElement(By.id("Email"));
        email.sendKeys("minhnh2996@gmail.com");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebElement firstName = driver.findElement(By.id("FirstName"));
        firstName.sendKeys("Minh");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        WebElement lastName = driver.findElement(By.id("LastName"));
        lastName.sendKeys("Nguyen");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        //WebElement company = driver.findElement(By.id("Company"));
        //company.sendKeys("DevPro");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        WebElement phoneNumber = driver.findElement(By.id("Phone"));
        phoneNumber.sendKeys("0123456789");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        WebElement country = driver.findElement(By.id("Country"));
        country.click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebElement option1 = driver.findElement(By.xpath("//option[@value=\"Vietnam\"]"));
        option1.click();
        WebElement solution = driver.findElement(By.id("Solution_Interest__c"));
        solution.click();
        WebElement option2 = driver.findElement(By.xpath("//option[@value=\"Sauce AI Agents\"]"));
        option2.click();
        WebElement comment = driver.findElement(By.id("Sales_Contact_Comments__c"));
        comment.sendKeys("abcde12345");
        WebElement checkbox = driver.findElement(By.xpath("//label[@id=\"LblmktoCheckbox_47709_0\"]"));
        checkbox.click();
        WebElement submit = driver.findElement(By.xpath("//button[@class=\"mktoButton\"]"));
        submit.click();
    }
}
