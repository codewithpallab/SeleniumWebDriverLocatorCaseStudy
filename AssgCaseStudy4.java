package com.SeleniumWebDriver;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.WebElement;

public class AssgCaseStudy4 {

    public static void main(String[] args) {

        WebDriver driver = new EdgeDriver();

      
        String url = "http://automationpractice.com/index.php";
        driver.get(url);
        driver.manage().window().maximize();

        
        String title = driver.getTitle();
        System.out.println("Page Title: " + title);
        System.out.println("Title Length: " + title.length());

        
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        
        if (currentUrl.equals(url)) {
            System.out.println("Got Desired Result ✅");
        } else {
            System.out.println("Not Got Desired Result ❌");
        }

       
        String pageSource = driver.getPageSource();
        System.out.println("Page Source Length: " + pageSource.length());

        
        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total Links: " + links.size());

        
        for (WebElement link : links) {
            System.out.println(link.getText());
        }

      
        //driver.quit();
    }
}