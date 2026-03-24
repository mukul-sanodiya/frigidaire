package com.automation.fsus.EPIC_02_HomePage;

import com.automation.BaseTest;
import com.automation.familystoreus.pages.FooterPageActionsFsus;
import com.automation.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.Test;


public class EPIC_02_TC_03_AQA_Homepage_Footer_Fsus extends BaseTest {

    private final FooterPageActionsFsus homePage = new FooterPageActionsFsus();

    @Test(groups = {"regression", "TC_03"})
    public void EPIC_02_HomePage_TC_03_verifyFooterSectionVisible() {
        homePage.navigateToHomePage();
        homePage.scrollFooter();
        Assert.assertTrue(homePage.isFooterDisplayed(), "Footer should be visible.");

        ExtentReportManager.getTest().pass("Footer is visible at the bottom of the page");
    }

    @Test(groups = {"regression", "TC_03"})
    public void EPIC_02_HomePage_TC_03_verifyFooterLinksDisplayed() {
        homePage.navigateToHomePage();
        homePage.scrollFooter();

        // Section headings
        Assert.assertTrue(homePage.isContactSupportSectionVisible(), "CONTACT & SUPPORT section should be visible");
        Assert.assertTrue(homePage.isAboutElectroluxSectionVisible(), "ABOUT ELECTROLUX section should be visible");
        Assert.assertTrue(homePage.isTermsConditionsSectionVisible(), "TERMS & CONDITIONS section should be visible");

        // CONTACT & SUPPORT links
        Assert.assertTrue(homePage.isFooter_ContactUsDisplayed(), "Contact Us link should be visible");
        Assert.assertTrue(homePage.isFooter_PrepareYourDelivery(), "Contact Us link should be visible");
        Assert.assertTrue(homePage.isFooter_Financing(), "Contact Us link should be visible");

        // ABOUT ELECTROLUX links
        Assert.assertTrue(homePage.isFooter_PressNewsDisplayed(), "Press and News link should be visible");
        Assert.assertTrue(homePage.isFooter_ElectroluxGroupDisplayed(), "Electrolux Group link should be visible");

        // TERMS & CONDITIONS links
        Assert.assertTrue(homePage.isFooter_PrivacyPolicyDisplayed(), "Privacy Policy link should be visible");
        Assert.assertTrue(homePage.isFooter_TermsAndConditionsDisplayed(), "Terms and Conditions link should be visible");
        Assert.assertTrue(homePage.isFooter_WarrantyInformationDisplayed(), "Warranty Information link should be visible");
        Assert.assertTrue(homePage.isFooter_ShippingReturnPolicyDisplayed(), "Shipping & Return Policy link should be visible");

        ExtentReportManager.getTest().pass("All required footer sections and links are displayed");
    }

    @Test(groups = {"regression", "TC_03"}, description = "Verify external vs internal link behaviors from footer")
    public void EPIC_02_HomePage_TC_03_verifyFooterLinksFunctionality() throws InterruptedException {

        homePage.navigateToHomePage();
        homePage.scrollFooter();

        Assert.assertTrue(homePage.validateLinkOpensInSameTab(), "Internal link should open in same tab");

        ExtentReportManager.getTest().pass("Footer internal link validated to open in same tab");

        homePage.navigateToHomePage();
        homePage.scrollFooter();

        Assert.assertTrue(homePage.validateLinkOpensInNewTab(), "External link should open in new tab, internal link should open in same tab");

        ExtentReportManager.getTest().pass("Footer links validated for internal vs external navigation behavior");
    }

    @Test(groups = {"regression", "TC_03"}, description = "Verify Live Chat Icon opens chat interface")
    public void EPIC_02_HomePage_TC_03_verifyLiveChatIconShowsInterface() throws InterruptedException {
        homePage.navigateToHomePage();
        homePage.scrollFooter();
        Assert.assertTrue(homePage.clickAndValidateLiveChatOpened(), "Live Chat icon should open chat interface");

        ExtentReportManager.getTest().pass("Live Chat icon opens chat interface successfully");
    }

}
