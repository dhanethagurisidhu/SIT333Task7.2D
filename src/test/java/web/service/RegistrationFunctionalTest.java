package web.service;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.junit.Assert;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationFunctionalTest {

    private void sleep(long sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private WebDriver openRegisterPage() {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.navigate().to(
                "file:///Users/gurisidhu25/Downloads/7.1P-resources%202/webservice1/src/main/resources/pages/register.html"
        );

        sleep(2);

        return driver;
    }

    private void enterRegistrationDetails(
            WebDriver driver,
            String fname,
            String lname,
            String email,
            String dob) {

        WebElement ele = driver.findElement(By.id("fname"));
        ele.clear();
        ele.sendKeys(fname);

        ele = driver.findElement(By.id("lname"));
        ele.clear();
        ele.sendKeys(lname);

        ele = driver.findElement(By.id("email"));
        ele.clear();
        ele.sendKeys(email);

        ele = driver.findElement(By.id("dob"));
        ele.clear();
        ele.sendKeys(dob);
    }

    @Test
    public void testRegistrationSuccess() {

        WebDriver driver = openRegisterPage();

        enterRegistrationDetails(
                driver,
                "Gursharanpreet",
                "Sidhu",
                "guri@example.com",
                "01/01/2000"
        );

        WebElement submitButton = driver.findElement(By.cssSelector("[type=submit]"));
        submitButton.submit();

        sleep(2);

        String title = driver.getTitle();

        Assert.assertEquals("success", title);

        driver.close();
    }

    @Test
    public void testRegistrationFailWithInvalidEmail() {

        WebDriver driver = openRegisterPage();

        enterRegistrationDetails(
                driver,
                "Gursharanpreet",
                "Sidhu",
                "invalidemail",
                "01/01/2000"
        );

        WebElement submitButton = driver.findElement(By.cssSelector("[type=submit]"));
        submitButton.submit();

        sleep(2);

        String title = driver.getTitle();

        Assert.assertEquals("fail", title);

        driver.close();
    }
}