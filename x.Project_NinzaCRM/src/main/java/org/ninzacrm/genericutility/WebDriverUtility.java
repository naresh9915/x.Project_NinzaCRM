package org.ninzacrm.genericutility;

import java.util.Set;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {
public void toMaximize(WebDriver driver) {
	//maximize browser
	driver.manage().window().maximize();
}
public void toMinimize(WebDriver driver) {
	//minimize browser
	driver.manage().window().minimize();
}
//fullscreen browser
public void toFullScreen(WebDriver driver) {
	
	driver.manage().window().fullscreen();
}
/**
 * 
 * @param driver
 * @param width
 * @param height
 */
public void toGetSize(WebDriver driver,int width,int height) {
	Dimension d = new Dimension(width, height);
	
	driver.manage().window().setSize(d);
}
/**
 * This method is used to capture height and width of the browser
 * @param driver
 * @return
 */
public  Dimension toGetSize(WebDriver driver) {
	Dimension result=driver.manage().window().getSize();
	return result;
}
/**
 * This method is used to set the size of the browser
 * @param driver
 * @param width
 * @param height
 */
public void toSetSize(WebDriver driver,int width,int height) {
	Dimension d = new Dimension(width, height );
	driver.manage().window().setSize(d);
}
/**
 * this method is used to set position of the browser
 * @param driver
 * @param x
 * @param y
 */
public void toSetPosition(WebDriver driver,int x,int y) {
	Point p = new Point(x, y);
	driver.manage().window().setPosition(p);
}
/**
 * This method is used to get position of the browser
 * @param driver
 * @return
 */
public Point toGetPosition(WebDriver driver) {
	Point result = driver.manage().window().getPosition();
	return result;
}
/**
 * 
 * @param element
 * @param index
 */
public void selectByIndex(WebElement element,int index) {
	Select sc = new Select(element);
	sc.selectByIndex(index);
	
}
/**
 * 
 * @param element
 * @param value
 */
public void selectByValue(WebElement element,String value) {
	Select sc = new Select(element);
	sc.selectByValue(value);
}
/**
 * this method is used select from dropdown by visible text
 * @param element
 * @param text
 */
public void selectByVisibleText(WebElement element,String text ) {
	Select sc = new Select(element);
	sc.selectByVisibleText(text);
}
/**
 * This Method is used scroll by amount
 * @param driver
 * @param x
 * @param y
 */
public void toscrollByAmount(WebDriver driver,int x,int y) {
	Actions act = new Actions(driver);
	act.scrollByAmount(x, y).perform();
}
/**
 * This method is used perform scroll by element
 * @param driver
 * @param element
 */
public void toscrollToElement(WebDriver driver,WebElement element) {
	Actions act = new Actions(driver);
	act.scrollToElement(element).perform();
	
}
/**
 * This method is used to perform mouse hover action
 * @param driver
 * @param element
 */
public void tomoveToElement(WebDriver driver,WebElement element) {
	Actions act = new Actions(driver);
	act.moveToElement(element).perform();
}
/**
 * to switch one window to another window
 * @param driver
 * @param WindowTitle
 */
public void toswitchTo(WebDriver driver,String WindowTitle) {
	Set<String> allsessionID = driver.getWindowHandles();
	for(String string :allsessionID) {
		driver.switchTo().window(string);
		String title=driver.getTitle();
		if(title.contains(WindowTitle)) {
			break;
		}
	}
}












}
