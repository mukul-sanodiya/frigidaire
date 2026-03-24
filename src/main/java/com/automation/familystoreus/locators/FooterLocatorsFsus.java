package com.automation.familystoreus.locators;

import org.openqa.selenium.By;

public class FooterLocatorsFsus {

    public final By footer_Root = By.xpath("//footer");
    public final By cookie_AcceptButton = By.id("onetrust-accept-btn-handler");
    public final By acceptButtonLocator = By.xpath("//button[@id='onetrust-accept-btn-handler']");
    public final By searchBox = By.xpath("//input[@aria-label='search']");
    public final By homeLink = By.xpath("//cx-page-slot[contains(@class,'SiteLogo')]//a[@class='siteLogo']");

    // CONTACT & SUPPORT (Customer Service + Owner Support mapping)
    public final By contactUs = By.xpath("//footer//a[normalize-space()='Contact Us']");
    public final By prepareYourDelivery = By.xpath("//footer//a[normalize-space()='Prepare for Your Delivery']");
    public final By financing = By.xpath("//footer//a[normalize-space()='Financing']");

    // ABOUT ELECTROLUX
    public final By pressNews = By.xpath("//footer//a[normalize-space()='Press and News']");
    public final By electroluxGroup = By.xpath("//footer//a[normalize-space()='Electrolux Group: Sustainability']");

    // TERMS & CONDITIONS (Others)
    public final By privacyPolicy = By.xpath("//footer//a[normalize-space()='Privacy Policy']");
    public final By termsAndConditions = By.xpath("//footer//a[normalize-space()='Terms and Conditions']");
    public final By warrantyInformation = By.xpath("//footer//a[normalize-space()='Warranty Information']");
    public final By shippingReturnPolicy = By.xpath("//footer//a[normalize-space()='Shipping & Return Policy']");

    // Not in USA? and Live Chat
    public final By footer_LiveChatIcon = By.xpath("//footer//*[contains(translate(@alt,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'chat') or contains(translate(@aria-label,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'chat') or contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'chat') or contains(translate(@id,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'chat')]");
    public final By liveChat_Interface = By.xpath("//*[contains(@class,'chat') or contains(@id,'chat') or contains(@title,'Chat')]");
    public final By chatIcon_Global = By.xpath("//*[contains(translate(@aria-label,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'chat') or contains(translate(@id,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'chat') or contains(translate(@class,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'chat')][not(self::script)]");

    // Footer section headings
    public final By contactSupport = By.xpath("//span[normalize-space()='Contact & Support']");
    public final By aboutElectrolux = By.xpath("//span[normalize-space()='About Electrolux']");
    public final By termsConditions = By.xpath("//span[normalize-space()='Terms & Conditions']");

    // Live chat iframes
    public final By liveChatLauncherFrame = By.cssSelector("iframe.genesys-mxg-launcher-frame");
    public final By liveChatContainerFrame = By.id("genesys-mxg-container-frame");

    // Live chat button
    public final By liveChatButton = By.cssSelector("button.mxg-launcher-btn");

    // Chat UI validation element
    public final By liveChatContainer = By.cssSelector("div.cx-messenger-container");

}
