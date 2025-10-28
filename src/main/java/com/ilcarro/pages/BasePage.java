package com.ilcarro.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;

public class BasePage {

    public static WebDriver driver;
    public static JavascriptExecutor js;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        js = (JavascriptExecutor) driver;
    }

    public void launchesBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

    }

    public void openUrl() {
        driver.get("https://icarro-v1.netlify.app/search?page=0&size=10");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void click(WebElement element) {
        element.click();
    }

    public void type(WebElement element, String text) {
        if (text != null) {
            click(element);
            element.clear();
            element.sendKeys(text);
        }
    }

    public boolean isElementDisplayed(WebElement element) {
        try {
            element.isDisplayed();
            return true;
        } catch (NoSuchElementException exception) {
            exception.getMessage();
            return false;
        }
    }

    public void pause(int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void attach(WebElement fileInput, String relativePath) {
        Path path = Paths.get(relativePath).toAbsolutePath().normalize();

        if (!Files.exists(path)) {
            throw new RuntimeException("File not found" + path);
        }
        fileInput.sendKeys(path.toString());


    }
    public void clickWithJs(WebElement element, int x, int y) {

        //JavascriptExecutor js = (JavascriptExecutor)driver;
        moveWithJs(x, y);
        click(element);

    }
    public void moveWithJs(int x, int y) {
        js.executeScript("window.scrollBy(" + x + "," + y + ")");

}

}
