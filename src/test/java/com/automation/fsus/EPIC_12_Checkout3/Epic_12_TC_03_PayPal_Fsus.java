package com.automation.fsus.EPIC_12_Checkout3;

import com.automation.BaseTest;
import com.automation.familystoreus.pages.HomePageActionsFsus;
import com.automation.familystoreus.pages.LoginPageActionsFsus;
import com.automation.familystoreus.pages.PayPalPageActionsFsus;
import com.automation.familystoreus.pages.PlpPageActions_FSUS;
import com.automation.frigidaire.pages.HomePageActionsFrig;
import com.automation.frigidaire.pages.PayPalPageActionsFrig;
import com.automation.frigidaire.pages.PlpPageActionsFrig;
import com.automation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Epic_12_TC_03_PayPal_Fsus extends BaseTest {
    private final HomePageActionsFsus homePage = new HomePageActionsFsus();
    private final PayPalPageActionsFsus pdpPage = new PayPalPageActionsFsus();
    private final PlpPageActions_FSUS plpPage = new PlpPageActions_FSUS();
    private final LoginPageActionsFsus loginPage = new LoginPageActionsFsus();


    @Test(groups = {"regression"}, description = "Verify Paypal Payment option on checkout page")
    public void verifyPayPalOption() {
        loginPage.loginWithDefaultCredentials();
        homePage.navigateToHomePage();
        pdpPage.searchProduct("FRFG1723AV");
        pdpPage.selectProductFromPLP();
        plpPage.closePopupModel();
        pdpPage.clickAddToCart();
        pdpPage.selectDeliveryAndSaveAndViewCart();
        pdpPage.clickProceedToCheckout();
        pdpPage.clickContinueToDeliveryButton();
        pdpPage.selectDeliverDate();
        pdpPage.clickOnContinueToBilling();
        pdpPage.clickPayWithPayPal();
        Assert.assertTrue(pdpPage.validatePayPalWindowOpened(), "PayPal window did not open as expected.");

        ExtentReportManager.getTest().pass("Verify Paypal Payment option on checkout page");
    }


}
