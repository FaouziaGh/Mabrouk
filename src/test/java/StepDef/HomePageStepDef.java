package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {
	@Given("User is on Home Page")
	public void user_is_on_home_page() throws Exception {
	    Config.driver = new ChromeDriver();
	    Config.maximazwindow();
	    Config.driver.get(Utils.getProperty("HomePage_link"));
	}
	@When("user clic on menu {string} then choose the submenu {string}")
	public void user_clic_on_menu_then_choose_the_submenu(String menu, String submenu) throws Exception {
	    HomePage home = new HomePage();
	    home.mouseHoverMenu(menu, submenu);
	}
	@Then("user is in the Page {string}")
	public void user_is_in_the_page(String verifSubmenu) {
	    HomePage home = new HomePage();
	    home.verifSubMenu(verifSubmenu);
	}
}
