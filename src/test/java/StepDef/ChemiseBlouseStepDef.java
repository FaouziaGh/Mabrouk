package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.ChemiseBlousePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ChemiseBlouseStepDef {
	
	@Given("User is on the Shirts & Blouses product page")
	public void user_is_on_the_shirts_blouses_product_page() throws Exception{
	    Config.driver=new ChromeDriver();
	    Config.maximazwindow();
	    Config.driver.get(Utils.getProperty("ChemisesBlouses_link"));
	}
	@When("User clicks on the product {string}")
	public void user_clicks_on_the_product(String prod) throws Exception {
	    ChemiseBlousePage product = new ChemiseBlousePage();
	    product.clicOnProduct(prod);
	}
	@Then("User is on the page {string}")
	public void user_is_on_the_page(String verifProd) {
	    ChemiseBlousePage product = new ChemiseBlousePage();
	    product.verifProduct(verifProd);
	}
}
