package com.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class chrome {

    public static void main(String[] args) throws InterruptedException {

        // Download and setup chromedriver automatically
        WebDriverManager.chromedriver().setup();

        // Launch Chrome browser
        ChromeDriver driver = new ChromeDriver();

        // Maximize window
        driver.manage().window().maximize();

        // Open Amazon
        driver.get("https://www.amazon.in");

        System.out.println("Amazon opened successfully!");

        // Wait for page load
        Thread.sleep(3000);

        // Find search box
        WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));

        // Type product name
        searchBox.sendKeys("mobiles under 15000");

        // Click search button
        driver.findElement(By.id("nav-search-submit-button")).click();

        System.out.println("Search performed!");

        // Wait to see results
        Thread.sleep(5000);

        // Close browser
        driver.quit();
    }
}
