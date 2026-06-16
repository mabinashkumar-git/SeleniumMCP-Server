package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AutomationExerciseAccountCreatedPage {

    private final WebDriver driver;

    public AutomationExerciseAccountCreatedPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isAccountCreatedHeaderPresent() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // first check URL
        try {
            String url = driver.getCurrentUrl();
            if (url != null && url.contains("account_created")) {
                return true;
            }
        } catch (Exception ignored) {}

        By[] locators = new By[]{
                By.xpath("//h2[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'account created')]") ,
                By.xpath("//h1[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'account created')]") ,
                By.xpath("//*[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'account created')]")
        };

        for (By b : locators) {
            try {
                WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(b));
                if (el != null && el.isDisplayed()) return true;
            } catch (Exception ignored) {
            }
        }

        // fallback: check body text for phrase
        try {
            String body = wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("body"))).getText();
            if (body != null && body.toLowerCase().contains("account created")) return true;
        } catch (Exception ignored) {
        }

        // fallback: check URL again
        try {
            String url2 = driver.getCurrentUrl();
            if (url2 != null && url2.toLowerCase().contains("account_created")) return true;
        } catch (Exception ignored) {}

        return false;
    }

    public void clickContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By[] locators = new By[]{
                By.xpath("//a[normalize-space()='Continue']"),
                By.xpath("//button[normalize-space()='Continue']"),
                By.xpath("//a[contains(.,'Continue')]")
        };
        for (By b : locators) {
            try {
                WebElement el = wait.until(ExpectedConditions.elementToBeClickable(b));
                try { el.click();
                } catch (Exception e) { ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el); }
                // handle potential new window
                try {
                    String original = driver.getWindowHandle();
                    for (String h : driver.getWindowHandles()) {
                        if (!h.equals(original)) {
                            driver.switchTo().window(h);
                            break;
                        }
                    }
                } catch (Exception ignored) {}
                return;
            } catch (Exception ignored) {}
        }
        // final fallback: try navigating home
        try { driver.get("https://www.automationexercise.com/"); } catch (Exception ignored) {}
    }

    public void clickLogoutIfPresent() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        By[] locators = new By[]{ By.linkText("Logout"), By.xpath("//a[contains(.,'Logout')]") };
        for (By b : locators) {
            try {
                WebElement el = wait.until(ExpectedConditions.elementToBeClickable(b));
                try { el.click(); return; } catch (Exception e) { ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el); return; }
            } catch (Exception ignored) {}
        }
    }
}

