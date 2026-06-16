package com.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page object for AutomationExercise signup / enter account information page.
 */
public class AutomationExerciseSignupPage {

    private final WebDriver driver;

    @FindBy(linkText = "Signup / Login")
    private WebElement signupLoginLink;

    @FindBy(id = "id_gender1")
    private WebElement titleMrRadio;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "days")
    private WebElement daysSelect;

    @FindBy(id = "months")
    private WebElement monthsSelect;

    @FindBy(id = "years")
    private WebElement yearsSelect;

    @FindBy(name = "first_name")
    private WebElement firstNameInput;

    @FindBy(name = "last_name")
    private WebElement lastNameInput;

    @FindBy(name = "address1")
    private WebElement address1Input;

    @FindBy(id = "country")
    private WebElement countrySelect;

    @FindBy(name = "state")
    private WebElement stateInput;

    @FindBy(name = "city")
    private WebElement cityInput;

    @FindBy(name = "zipcode")
    private WebElement zipcodeInput;

    @FindBy(name = "mobile_number")
    private WebElement mobileInput;

    public AutomationExerciseSignupPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void openHomePage() {
        driver.get("https://www.automationexercise.com/");
    }

    public void clickSignupLogin() {
        // try to clear overlays/iframes that may block the link
        com.framework.utils.ReusableMethods.dismissOverlays(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        By linkBy = By.linkText("Signup / Login");
        try {
            WebElement link = wait.until(ExpectedConditions.elementToBeClickable(linkBy));
            try {
                link.click();
                return;
            } catch (Exception e) {
                // fallback to JS click
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", link);
                return;
            }
        } catch (Exception ignored) {
        }

        // final fallback: try partial text xpath
        try {
            WebElement alt = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(.,'Signup') and contains(.,'Login')]")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", alt);
            return;
        } catch (Exception ignored) {
        }

        // If clicking the link repeatedly times out (ads/iframes blocking), navigate directly
        try {
            driver.get("https://www.automationexercise.com/login");
        } catch (Exception ignored) {
        }
    }

    public void fillNameAndEmail(String name, String email) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By nameBy = By.xpath("//input[@data-qa='signup-name']|//input[@name='name']|//input[@placeholder='Name']");
        By emailBy = By.xpath("//input[@data-qa='signup-email']");
        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(nameBy));
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(emailBy));
        nameInput.clear();
        nameInput.sendKeys(name);
        emailInput.clear();
        emailInput.sendKeys(email);
        // attempt to remove overlays/iframes that may intercept the click
        com.framework.utils.ReusableMethods.dismissOverlays(driver);
        WebElement signupBtn = driver.findElement(By.xpath("//button[@data-qa='signup-button' or text()='Signup']|//button[contains(.,'Signup')]") );
        try {
            signupBtn.click();
        } catch (org.openqa.selenium.ElementClickInterceptedException e) {
            try {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true); arguments[0].click();", signupBtn);
            } catch (Exception ignored) {
                try {
                    org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
                    actions.moveToElement(signupBtn).pause(java.time.Duration.ofMillis(200)).click().perform();
                } catch (Exception ignored2) {
                }
            }
        }

        // wait for account information or password field on next form
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.id("password")),
                    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(.,'Enter Account Information') or contains(.,'ACCOUNT INFORMATION')]") )
            ));
        } catch (Exception ignored) {
        }
    }

    public void selectTitleMr() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By[] locators = new By[]{
                By.id("id_gender1"),
                By.xpath("//input[@value='Mr']"),
                By.xpath("//label[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'mr')]/input"),
                By.xpath("//label[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'mr')]")
        };
        for (By b : locators) {
            try {
                if (b.toString().contains("label")) {
                    WebElement lbl = wait.until(ExpectedConditions.visibilityOfElementLocated(b));
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", lbl);
                } else {
                    WebElement el = wait.until(ExpectedConditions.elementToBeClickable(b));
                    el.click();
                }
                return;
            } catch (Exception ignored) {
            }
        }
    }

    public void setPassword(String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        By[] fallbacks = new By[]{
                By.id("password"),
                By.xpath("//input[@data-qa='signup-email']"),
                By.xpath("//input[@name='password']"),
                By.xpath("//input[contains(@placeholder,'Password') and @type='password']"),
                By.xpath("//input[@type='password']")
        };
        for (By b : fallbacks) {
            try {
                WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(b));
                el.clear();
                el.sendKeys(password);
                return;
            } catch (Exception ignored) {
            }
        }
    }

    public void selectDOB(String day, String month, String year) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            org.openqa.selenium.support.ui.Select d = new org.openqa.selenium.support.ui.Select(
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("days"))));
            d.selectByVisibleText(day);
        } catch (Exception ignored) {}
        try {
            org.openqa.selenium.support.ui.Select m = new org.openqa.selenium.support.ui.Select(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("months"))));
            m.selectByVisibleText(month);
        } catch (Exception ignored) {}
        try {
            org.openqa.selenium.support.ui.Select y = new org.openqa.selenium.support.ui.Select(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("years"))));
            y.selectByVisibleText(year);
        } catch (Exception ignored) {}
    }

    public void fillAddress(String firstName, String lastName, String address, String country,
                            String state, String city, String zipcode, String mobile) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By firstBy = By.xpath("//input[@name='first_name']|//input[@id='first_name']|//input[@placeholder='First Name']|//input[@data-qa='first-name']");
        By lastBy = By.xpath("//input[@name='last_name']|//input[@id='last_name']|//input[@placeholder='Last Name']|//input[@data-qa='last-name']");
        By addrBy = By.xpath("//input[@name='address1']|//input[@id='address1']|//textarea[@name='address1']|//input[@placeholder='Address']");
        By countryBy = By.xpath("//select[@id='country']|//select[@name='country']");
        By stateBy = By.xpath("//input[@name='state']|//input[@id='state']");
        By cityBy = By.xpath("//input[@name='city']|//input[@id='city']");
        By zipBy = By.xpath("//input[@name='zipcode']|//input[@id='zipcode']");
        By mobileBy = By.xpath("//input[@name='mobile_number']|//input[@id='mobile_number']|//input[@name='mobile']");

        try {
            WebElement f = wait.until(ExpectedConditions.visibilityOfElementLocated(firstBy));
            f.clear();
            f.sendKeys(firstName);
        } catch (Exception ignored) {}
        try {
            WebElement l = wait.until(ExpectedConditions.visibilityOfElementLocated(lastBy));
            l.clear();
            l.sendKeys(lastName);
        } catch (Exception ignored) {}
        try {
            WebElement a = wait.until(ExpectedConditions.visibilityOfElementLocated(addrBy));
            a.clear();
            a.sendKeys(address);
        } catch (Exception ignored) {}
        try {
            org.openqa.selenium.support.ui.Select c = new org.openqa.selenium.support.ui.Select(wait.until(ExpectedConditions.visibilityOfElementLocated(countryBy)));
            c.selectByVisibleText(country);
        } catch (Exception ignored) {}
        try {
            WebElement s = wait.until(ExpectedConditions.visibilityOfElementLocated(stateBy));
            s.clear();
            s.sendKeys(state);
        } catch (Exception ignored) {}
        try {
            WebElement ci = wait.until(ExpectedConditions.visibilityOfElementLocated(cityBy));
            ci.clear();
            ci.sendKeys(city);
        } catch (Exception ignored) {}
        try {
            WebElement z = wait.until(ExpectedConditions.visibilityOfElementLocated(zipBy));
            z.clear();
            z.sendKeys(zipcode);
        } catch (Exception ignored) {}
        try {
            WebElement m = wait.until(ExpectedConditions.visibilityOfElementLocated(mobileBy));
            m.clear();
            m.sendKeys(mobile);
        } catch (Exception ignored) {}
    }

    public void clickCreateAccount() {
        // overlays sometimes block the create button
        com.framework.utils.ReusableMethods.dismissOverlays(driver);
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement createBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(.,'Create Account') or @data-qa='create-account']")));
            createBtn.click();
            return;
        } catch (Exception ignored) {
        }

        try {
            WebElement alt = driver.findElement(By.xpath("//button[contains(.,'Create Account') or contains(.,'Create Account')]"));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", alt);
        } catch (Exception ignored) {}
    }
}
