package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class HomePage {
	
	@FindBy(xpath="/html/body/div[2]")
	WebElement accept;
	
	//@FindBy(xpath="/html/body/div[14]/div/div[2]/div/div/div/div/div/button/svg/path")
	//WebElement accept2;
	
	@FindBy(xpath="/html/body/div[6]/header/div/div/div[2]/nav/div/div[2]/div[1]/ul/li/a/span")
	List<WebElement> menus;
	
	@FindBy(xpath="/html/body/div[6]/header/div/div/div[2]/nav/div/div[2]/div[1]/ul/li[3]/div/ul/li/a/span")
	List<WebElement> submenus;
	
	@FindBy(xpath="/html/body/div[6]/div[3]/div[2]/div[2]/div/h1")
	WebElement veriftitle;
	
	public HomePage() {
		PageFactory.initElements(Config.driver, this);
	}
	
	public void mouseHoverMenu(String menuTitle, String submenuTitle) throws Exception{
		accept.click();
		Config.attent(10);
		try {
			for(WebElement menu:menus) {
				if(menu.getText().contains(menuTitle)) {
					Actions action=new Actions(Config.driver);
					action.moveToElement(menu).perform();
					for(WebElement submenu:submenus) {
						if(submenu.getText().contains(submenuTitle)) {
							submenu.click();
						}
					}
				}
				
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	public void verifSubMenu(String subMenuTitle) {
		String actualText = veriftitle.getText();
		Assert.assertEquals(subMenuTitle, actualText);
	}

}
