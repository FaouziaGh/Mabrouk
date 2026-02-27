package Pages;

import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Helper.Config;

public class ChemiseBlousePage {
	
	@FindBy(xpath="/html/body/div[2]")
	WebElement accept;
	
	@FindBy(id="select2-ycmv-container")
	WebElement triProductSelect;
	
	
	@FindBy(xpath="/html/body/div[6]/div[3]/div[4]/main/div/div[4]/div/ul/li/div/div[2]/div[3]/div[1]/h6/a")
	List<WebElement> menus;
	
	@FindBy(tagName="h1")
	WebElement verifProd;
	
	public ChemiseBlousePage() {
		PageFactory.initElements(Config.driver, this);
	}
	
	public void triProduct(String tri) {
		Select select = new Select(triProductSelect);
		select.selectByVisibleText(tri);
	}
	
	public void clicOnProduct(String productTitle)throws Exception {
		accept.click();
		Config.attent(10);
		try {
			for(WebElement menu:menus) {
				if(menu.getText().contains(productTitle)) {
					Actions action=new Actions(Config.driver);
					action.moveToElement(menu).perform();
					
					menu.click();
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
	
	public void verifProduct(String productName) {
		String actualText = verifProd.getText();
		Assert.assertEquals(productName, actualText);
	}
	

}
