package com.shadow;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ShadowDOM_Assignment {

	public static void main(String[] args) {
	   ChromeOptions chromeOptions=new ChromeOptions();
	   chromeOptions.addArguments("--start-maximized");
       WebDriver driver = new ChromeDriver(chromeOptions);
       driver.get("https://jatin99.github.io/ShadowDomAssignment/");
       By emailLocator=By.cssSelector("input#email");
       WebElement email=driver.findElement(emailLocator);
       email.sendKeys("Jwala");
       
       By divHeaderLocator= By.cssSelector("div.header");
       List<WebElement> divHeaders=driver.findElements(divHeaderLocator);
       System.out.println(divHeaders.get(0).getText());
       
       By usernameLocator=By.cssSelector("input[name='username']");
       List<WebElement> username=driver.findElements(usernameLocator);
       username.get(0).sendKeys(" - assignement");
       
       By submitButtonLocator=By.cssSelector("button[type='submit']");
       WebElement submit=driver.findElement(submitButtonLocator);
       submit.click();
       System.out.println(submit.getText());
       
       By mainHeaderLocator=By.cssSelector("div.main.header");
       WebElement mainHeaderText=driver.findElement(mainHeaderLocator);
       System.out.println(mainHeaderText.getText());
       
       By childListLocator=By.cssSelector("ul>li");
       WebElement childList=driver.findElement(childListLocator);
       System.out.println(childList.getText());
       
       List<WebElement> childListItem=driver.findElements(childListLocator);
       System.out.println(childListItem.size());
       
       By thirdItemLocator=By.cssSelector("ul>li:nth-child(3)");
       WebElement thirdListItem=driver.findElement(thirdItemLocator);
       System.out.println(thirdListItem.getText());
       
       By spanTextLocator= By.cssSelector("div>span");
       WebElement spanText=driver.findElement(spanTextLocator);
       System.out.println(spanText.getText());
       
       By loginLinkLocator=By.cssSelector("a[href*=\"login\"]");
       WebElement loginLink=driver.findElement(loginLinkLocator);
       loginLink.click();
       
       driver.navigate().back();
       
       By nameLocator=By.cssSelector("input[placeholder^=\"Enter\"]");
       WebElement name=driver.findElement(nameLocator);
       name.sendKeys("Jwala");
    
       
       By emailTextBoxLocator=By.cssSelector("input[placeholder^=\"your email\"]");
       WebElement emailBox=driver.findElement(emailTextBoxLocator);
       emailBox.sendKeys("admin@test");
       
       
       
       // to find the element in the shadow root
       By myComponentLocator=By.xpath("//my-component");
       WebElement mycomponent=driver.findElement(myComponentLocator);
       SearchContext shadowContext= mycomponent.getShadowRoot();
       
       
       By shadowDivHeaderLocator= By.cssSelector("div.header");
       WebElement shadowDivHeader=shadowContext.findElement(shadowDivHeaderLocator);
       System.out.println(shadowDivHeader.getText());

	}

}
