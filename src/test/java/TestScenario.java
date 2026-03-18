import org.example.Pages.*;
import org.testng.annotations.Test;

public class TestScenario extends BaseTest{
    Register_page registerPage;
    Login_page loginPage;
    Product_page product_page;
    Cart_page cartPage;
    Payment_page paymentPage;
    @Test
    public void test_scenrio(){
        registerPage=new Register_page(driver);
        loginPage=new Login_page(driver);
        product_page=new Product_page(driver);
        cartPage=new Cart_page(driver);
        paymentPage=new Payment_page(driver);
        registerPage.enterBasicInfo();
        registerPage.enter_register_form();
        loginPage.logout_login();
        product_page.test_product();
        cartPage.test_cart();
        cartPage.proceed_to_checkout();
        paymentPage.tes_payment();
    }
}
