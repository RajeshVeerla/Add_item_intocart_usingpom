//package StepDefinitions;
//
//
//import Pageobjects.LoginPage;
//import Pageobjects.ProductPage;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.junit.Assert;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class Steps {
//
//    WebDriver driver;
//    LoginPage loginPage;
//    ProductPage productPage;
//    @Given("the user is on the login page")
//    public void the_user_is_on_the_login_page() {
//        driver = new ChromeDriver();
//        loginPage = new LoginPage(driver);
//        productPage = new ProductPage(driver);
//    }
//
//    @When("the user enters valid username and password")
//    public void the_user_enters_valid_username_and_password() {
//       loginPage.enterUsername("standard_user");
//       loginPage.enterPassword("standard_user");
//    }
//
//    @When("clicks the login button")
//    public void clicks_the_login_button() {
//        loginPage.clickLogin();
//    }
//
//    @Then("the user should be redirected to the homepage")
//    public void the_user_should_be_redirected_to_the_homepage() {
//        Assert.assertTrue("Not on the product page", productPage.isOnProductPage());
//
//    }
//
//    @Then("the user adds the product to the cart")
//    public void the_user_adds_the_product_to_the_cart() {
//        productPage.addFirstProductToCart();
//
//    }
//
//    @Then("the cart should show the product")
//    public void the_cart_should_show_the_product() {
//        Assert.assertTrue("Cart icon not visible", productPage.isCartIconVisible());
//        productPage.clickCartIcon();
//    }
//}
