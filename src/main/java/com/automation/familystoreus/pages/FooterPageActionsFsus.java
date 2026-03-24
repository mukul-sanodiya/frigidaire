package com.automation.familystoreus.pages;

import com.automation.familystoreus.locators.FooterLocatorsFsus;
import com.automation.utils.ConfigReader;
import com.automation.utils.DriverManager;
import com.automation.utils.WaitUtils;
import com.automation.utils.WebElementUtil;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

import static com.automation.utils.WaitUtils.untilClickable;

public class FooterPageActionsFsus {
    FooterLocatorsFsus locators = new FooterLocatorsFsus();


    public FooterPageActionsFsus navigateToHomePage() {
        WebElementUtil.navigateTo(ConfigReader.getAppUrl());
        try {
            WebElement acceptBtn = untilClickable(locators.acceptButtonLocator, 15);
            if (acceptBtn != null) {
                acceptBtn.click();
            }
        } catch (Exception ignored) {
            // Cookie banner not present or not interactable; continue
        }
        return this;
    }

    public void scrollFooter() {
        WebElementUtil.waitForElementToBeVisible(locators.footer_Root, 30);
        WebElementUtil.scrollToElementStable(locators.footer_Root);
    }
    public boolean isFooterDisplayed() { return WebElementUtil.isDisplayed(locators.footer_Root); }

    // Footer section headings visibility
    public boolean isContactSupportSectionVisible(){
        return WebElementUtil.isDisplayed(locators.contactSupport)
                || WebElementUtil.isDisplayed(locators.contactUs)
                || WebElementUtil.isDisplayed(locators.prepareYourDelivery)
                || WebElementUtil.isDisplayed(locators.financing);
    }
    public boolean isAboutElectroluxSectionVisible() {
        scrollFooter();
        try { WaitUtils.untilPresent(locators.aboutElectrolux, 10); } catch (Exception ignored) {}
        return WebElementUtil.isDisplayed(locators.aboutElectrolux)
                || WebElementUtil.isDisplayed(locators.pressNews)
                || WebElementUtil.isDisplayed(locators.electroluxGroup);
    }
    public boolean isTermsConditionsSectionVisible(){
        return WebElementUtil.isDisplayed(locators.termsConditions)
                || WebElementUtil.isDisplayed(locators.privacyPolicy)
                || WebElementUtil.isDisplayed(locators.termsAndConditions)
                || WebElementUtil.isDisplayed(locators.warrantyInformation)
                || WebElementUtil.isDisplayed(locators.shippingReturnPolicy);
    }

    // CONTACT & SUPPORT visibility
    public boolean isFooter_ContactUsDisplayed(){ return WebElementUtil.isDisplayed(locators.contactUs); }
    public boolean isFooter_PrepareYourDelivery(){ return WebElementUtil.isDisplayed(locators.prepareYourDelivery); }
    public boolean isFooter_Financing(){ return WebElementUtil.isDisplayed(locators.financing); }

    // ABOUT ELECTROLUX visibility
    public boolean isFooter_PressNewsDisplayed(){ return WebElementUtil.isDisplayed(locators.pressNews); }
    public boolean isFooter_ElectroluxGroupDisplayed(){ return WebElementUtil.isDisplayed(locators.electroluxGroup); }

    public boolean isFooter_PrivacyPolicyDisplayed(){ return WebElementUtil.isDisplayed(locators.privacyPolicy); }
    public boolean isFooter_TermsAndConditionsDisplayed(){ return WebElementUtil.isDisplayed(locators.termsAndConditions); }
    public boolean isFooter_WarrantyInformationDisplayed(){ return WebElementUtil.isDisplayed(locators.warrantyInformation); }
    public boolean isFooter_ShippingReturnPolicyDisplayed(){ return WebElementUtil.isDisplayed(locators.shippingReturnPolicy); }


    private void acceptCookiesIfPresent() {
        try {
            try { WaitUtils.untilPresent(locators.cookie_AcceptButton, 5); } catch (Exception ignored) {}
            if (WebElementUtil.isDisplayed(locators.cookie_AcceptButton)) {
                WebElementUtil.clickElement(locators.cookie_AcceptButton);
                WaitUtils.sleep(500);
            }
        } catch (Exception ignored) {}
    }

    public boolean clickAndValidateLiveChatOpened() {
//        WebDriver driver = DriverManager.getDriver();
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(30));

        try {
            // Wait for launcher iframe to be PRESENT (not switched yet)
            WebElement launcherFrame = wait.until(ExpectedConditions.presenceOfElementLocated(locators.liveChatLauncherFrame));

            // Switch manually
            DriverManager.getDriver().switchTo().frame(launcherFrame);

            // Click chat launcher button
            WebElement chatButton = wait.until(ExpectedConditions.elementToBeClickable(locators.liveChatButton));
            chatButton.click();

            // Back to main DOM
            DriverManager.getDriver().switchTo().defaultContent();

            // Wait for chat container iframe
            WebElement chatFrame = wait.until(ExpectedConditions.presenceOfElementLocated(locators.liveChatContainerFrame));

            DriverManager.getDriver().switchTo().frame(chatFrame);

            // Validate chat UI opened
            WebElement chatUI = wait.until(ExpectedConditions.visibilityOfElementLocated(locators.liveChatContainer));

            return chatUI.isDisplayed();

        } catch (Exception e) {
            System.err.println("Live chat did not open correctly: " + e.getMessage());
            return false;
        } finally {
            DriverManager.getDriver().switchTo().defaultContent();
        }
    }

    private void suppressObstructingOverlays() {
        try {
            String script = "const sels=[" +
                    "'[aria-label=\\'chat\\' i]', '[id*=\\'chat\\' i]', '[class*=\\'chat\\' i]'," +
                    "'[aria-label=\\'feedback\\' i]', '[class*=\\'feedback\\' i]'," +
                    "'iframe[src*=\\'chat\\']', 'iframe[src*=\\'livechat\\']'," +
                    "'#onetrust-banner-sdk', '#onetrust-pc-sdk', '[id*=\\'onetrust\\' i]', '.ot-sdk-container'" +
                    "];" +
                    "document.querySelectorAll('#onetrust-banner-sdk,#onetrust-pc-sdk,[id*=onetrust],.ot-sdk-container').forEach(el=>{try{el.style.pointerEvents='none'; el.style.display='none'; el.style.visibility='hidden'; el.style.zIndex='-1';}catch(e){}});" +
                    "sels.forEach(sel=>{document.querySelectorAll(sel).forEach(el=>{try{el.style.pointerEvents='none'; el.style.zIndex='0';}catch(e){}})});";
            ((JavascriptExecutor) DriverManager.getDriver()).executeScript(script);
        } catch (Exception ignored) {}
    }

    public boolean validateLinkOpensInNewTab() {
//        WebDriver driver = DriverManager.getDriver();
        String parentWindow = DriverManager.getDriver().getWindowHandle();
        Set<String> windowsBefore = DriverManager.getDriver().getWindowHandles();

        try {
            WebElement link = WebElementUtil.waitForElementToBeClickable(locators.pressNews, 30);
            link.click();

            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(20));
            wait.until(d -> d.getWindowHandles().size() > windowsBefore.size());

            Set<String> windowsAfter = DriverManager.getDriver().getWindowHandles();
            windowsAfter.removeAll(windowsBefore);

            if (windowsAfter.isEmpty()) {
                return false;
            }

            String newTab = windowsAfter.iterator().next();
            DriverManager.getDriver().switchTo().window(newTab);

            // Optional validation
            String newTabUrl = DriverManager.getDriver().getCurrentUrl();
            if (newTabUrl == null || newTabUrl.isEmpty()) {
                return false;
            }

            DriverManager.getDriver().close();
            DriverManager.getDriver().switchTo().window(parentWindow);

            return true;

        } catch (Exception e) {
            DriverManager.getDriver().switchTo().window(parentWindow);
            return false;
        }
    }


    public boolean validateLinkOpensInSameTab() {
//        WebDriver driver = DriverManager.getDriver();
        String currentUrl = DriverManager.getDriver().getCurrentUrl();

        try {
            WebElement link = WebElementUtil.waitForElementToBeClickable(locators.prepareYourDelivery, 20);
            link.click();

            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(20));
            wait.until(ExpectedConditions.not(
                    ExpectedConditions.urlToBe(currentUrl)));

            String newUrl = DriverManager.getDriver().getCurrentUrl();
            return !newUrl.equals(currentUrl);

        } catch (Exception e) {
            return false;
        }
    }



}
