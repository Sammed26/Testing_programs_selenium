package com;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CookiesHandling {

	public static void main(String[] args)
	{
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (3)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://http-cookie-demo.netlify.app/");
		driver.manage().window().maximize();
		
		/*
		int[] arr = {1, 3, 2, 5, 3};
		for(int element : arr)
		{
			System.out.print(element + " ");
		}
		*/
		
		// retrieve all the cookies
		System.out.println("all cookie related");
		Set<Cookie> cookies = driver.manage().getCookies();
		System.out.println(cookies.size());
		for(Cookie cookie : cookies)
		{
//			System.out.println(cookie);
			System.out.println(cookie.getName());
		}
		
		// get a single cookie named "...."
		System.out.println("single cookie related");
		Cookie name3cookie = driver.manage().getCookieNamed("name3");
		System.out.println(name3cookie.getValue());
		
		// add a custom cookie
		System.out.println("adding new cookie related");
		Cookie newcookie = new Cookie("TB37testing", "4 students are there");
		driver.manage().addCookie(newcookie);
		Cookie newcookie1 = new Cookie("Hello", "how are you?");
		driver.manage().addCookie(newcookie1);
		
		cookies = driver.manage().getCookies();
		System.out.println(cookies.size());
		for(Cookie cookie : cookies)
		{
//			System.out.println(cookie);
			System.out.println(cookie.getName());
		}
		
		
		
		// delete specific cookie
		System.out.println("deleting cookie");
//		driver.manage().deleteCookieNamed("Hello");
//		driver.manage().deleteAllCookies();
		driver.manage().deleteCookie(newcookie1);
		
		
		cookies = driver.manage().getCookies();
		System.out.println(cookies.size());
		for(Cookie cookie : cookies)
		{
			System.out.print(cookie.getName() + " ");
			System.out.print(cookie.isHttpOnly() + " ");
			System.out.println(cookie.getDomain());
			System.out.println(cookie.getPath());
			System.out.println(cookie.getExpiry());
			System.out.println(cookie.isSecure());
		}
		
		
		
	}
	
}
