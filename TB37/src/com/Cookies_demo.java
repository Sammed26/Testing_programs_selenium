package com;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cookies_demo {

	public static void main(String args[])
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (7)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.goindigo.in/");
		
		driver.manage().window().maximize();
		
		Set<Cookie> all_cookies = driver.manage().getCookies();
		System.out.println("total cookies = " + all_cookies.size());
		
		// printing all cookies
		for(Cookie c : all_cookies)
		{
			System.out.println("cookie name = " + c.getName());
			System.out.println("cookie value = " + c.getValue());
			System.out.println("domain = " + c.getDomain());
			System.out.println("path = " + c.getPath());
			System.out.println("isHTTPOnly = " + c.isHttpOnly());
			System.out.println("isSecure = " + c.isSecure());
			System.out.println("expiry = " + c.getExpiry());
			System.out.println();
		}
		
		
		// adding a custome cookie
//		new Cookie("name", "value", "path", "domain", "version", "comment", "expiry", "issecure")
		Cookie my_cookie = new Cookie("TB37_Cookie_demo", "this is custom cookie");
		driver.manage().addCookie(my_cookie);
		
		
		all_cookies = driver.manage().getCookies();
		System.out.println("total cookies = " + all_cookies.size());
		
		// printing all cookies
		for(Cookie c : all_cookies)
		{
			System.out.println("cookie name = " + c.getName());
			System.out.println("cookie value = " + c.getValue());
			
			System.out.println();
		}
		
	}
	
}
