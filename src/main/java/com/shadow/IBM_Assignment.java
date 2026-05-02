package com.shadow;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class IBM_Assignment {

	public static void main(String[] args) {
			   ChromeOptions chromeOptions=new ChromeOptions();
			   chromeOptions.addArguments("--start-maximized");
		       WebDriver driver = new ChromeDriver(chromeOptions);
		       driver.get("https://www.ibm.com/in-en");
		       
		       By softwareLinkLocator=By.xpath("//c4d-megamenu-top-nav-menu[@menu-label=\"Software\"]");
		       WebElement softwareLink=driver.findElement(softwareLinkLocator);
		       SearchContext shadowRootLocator=softwareLink.getShadowRoot();
		       
		       By shadowLocator=By.cssSelector("a");
		       WebElement shadowElement=shadowRootLocator.findElement(shadowLocator);
		       shadowElement.click();
		       System.out.println(shadowElement.getText());
		       
		       
		       By shadowRootLocator2=By.xpath("//c4d-megamenu-tab[@target='panel-0-4']");
		       WebElement shadowElement2=driver.findElement(shadowRootLocator2);
		       SearchContext subShadowElement=shadowElement2.getShadowRoot();
		       
		       By shadowDomElementLocator=By.cssSelector("button[data-attribute3^='Security']");
		       WebElement shadowDomElement=subShadowElement.findElement(shadowDomElementLocator);
		       shadowDomElement.click();

	}

}
