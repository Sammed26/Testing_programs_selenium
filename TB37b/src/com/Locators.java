package com;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Locators {

	public static void main(String[] args) throws InterruptedException
	{		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\91942\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("S:\\programs\\html_and_css_codes\\form.html");
		
		Thread.sleep(2000);
		
		/*
		WebElement countrySelect = driver.findElement(By.id("country"));
		Select se = new Select(countrySelect);
//		se.selectByIndex(2);
		se.selectByVisibleText("UK");
		
		*/
		
		
		/*
		 Link Text = you can locate hyperlink by using Link Text locator
		 <a href="https://www.suzuki.com">Visit Suzuki</a>
		 linkText("Visit Suzuki") 
		  
		 */
		
//		WebElement link = driver.findElement(By.linkText("Visit Suzuki"));
//		link.click();
		
		/*
		//partialLinkText
		WebElement partialSelectedLink = driver.findElement(By.partialLinkText("sit S"));
		partialSelectedLink.click();
		*/
		
		
		
		// xpaths
		
		// a) absolute xpath
		// starts from root of the html and follows the elements
		// ex. /html/body/form/input[3]
		// ex. /html/body/div[@class='container']/div[2]/div[7]/div[1]/ul/li[3]
		//driver.findElement(By.xpath("/html/body/form/input[3]")).sendKeys("sam@gmail.com");
		
		
		// b) relative xpath
		// you can start from any element
		// ex. //form/input[3]
		// ex. //form[@class='feedback-form']/input[2]
		// ex. //ul[@class='first-ul']/li[3]
		
		
		// c) Dynamic xpath
				// i) parent
						// syntax = //child_element/parent ::parent_element
						// ex. //div[@class='navbar']/parent ::div
		
		
				// ii) child
						// syntax = //parent_element/child ::child_element
						// ex. //div[@class='skills']/child ::ul
		
		
				// iii) sibling
					// 1) preceding sibling
						// syntax = //element1/preceding-sibling ::element2
						// ex. //div[@id='EDUCATION']/preceding-sibling ::div[1]
		
		
					// 2) following sibling
						// syntax = //element1/following-sibling ::element2
						// ex. //div[@id='EDUCATION']/following-sibling ::div[3]
		
		
					// 3) immediate preceding sibling
						// syntax = //element1/preceding-sibling ::*[index]
						// ex. //div[@class='project-boxes']/preceding-sibling ::*[2]
		
					// 4) immediate following sibling
						// syntax = //element1/following-sibling ::*[index]
						// ex. //div[@class='projects-content']/child ::p[@class='title']/following-sibling ::*[3]
						// ex. //div[@class='projects-content']/p[@class='title']/following-sibling ::*[3]
		
		
				// iv) regular expression
					// syntax = //tagname[contains(@attribute, attribute_value)]
					// ex. //div[contains(@class, 'intro-div')]
					// ex. //div[contains(@class, 'dot-container')]
		
		
		
		
		
		
		// CSS Locators
			// a) Id and value (tag and idvalue)
				// syntax = tagname#idvalue
				// ex. div#EXPERIENCE
		
		
			// b) class and value (tag and classname)
				// syntax = tagname.classname
				// ex. div.experience-content
		
		
			// c) tagname, attribute and attribute value
				// syntax = tagname[attribute='attribute value']
				// ex. div[class='education-content']
		
		
			// d) tagname, classname, attribute and attribute value
				// syntax = tagname.classname[attribute='attribute value']
				// ex. div.education-content[id='EDUCATION']
		
		
			// e) Match with Substring
				// 1) Match with Prefix (^)
					// syntax = tagname[attribute ^= 'value']
					// ex. div[class^='education-c']
					// ex. a[href^='https://drive.google.com/file/d/1z']
		
				// 2) Match with Suffix ($)
					// syntax = tagname[attribute $= 'value']
					// ex. a[href$='g/view?usp=drive_link']
		
				// 3) Match with Contains (*)
					// syntax = tagname[attribute *= 'value']
					// ex. a[href *= '-lCI']
		
		
			// f) Direct Child
				// syntax = parent > child
				// ex. div#SKILLS > p[class='title']
				// ex. div.contact-content > h2
		
		
			// g) nth-child(n)
				// syntax = locator :nth-child(n)
				// ex. div[class='project-boxes'] > :nth-child(4)
		
		
			// h) nth-of-type(n)
				// syntax = locator tagname :nth-of-type(n)
				// ex. div[class='skills-content'] div:nth-of-type(2)
		
		
		
	}
	
}
