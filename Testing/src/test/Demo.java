package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
    public static void main(String[] args) {
        System.out.println("Hello");
        
        System.setProperty("webdriver.chrome.driver", "s:\\java_eclipse\\Testing\\chromedriver-win64");
        
        WebDriver driver = new ChromeDriver(); // Semicolon added here
    }
}