
package com.banksphere.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.banksphere.config.ConfigReader;

public class AccountCreationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By openNewAccountLink =
            By.linkText("Open New Account");

    private By accountTypeDropdown =
            By.id("type");

    private By fundingAccountDropdown =
            By.id("fromAccountId");

    private By openAccountButton =
            By.xpath("//input[@value='Open New Account']");

    private By successMessage =
            By.xpath("//*[contains(text(),'Congratulations')]");

    private By newAccountNumber =
            By.id("newAccountId");

    // Constructor
    public AccountCreationPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty("explicitWait")
                )
        );
    }

    // Click Open New Account link
    public void clickOpenNewAccount() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        openNewAccountLink
                )
        ).click();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        accountTypeDropdown
                )
        );
    }

    // Select account type
    public void selectAccountType(String accountType) {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        accountTypeDropdown
                )
        );

        Select select = new Select(
                driver.findElement(accountTypeDropdown)
        );

        select.selectByVisibleText(accountType);
    }

    // Select existing account as funding account
    public void selectFundingAccount() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        fundingAccountDropdown
                )
        );

        Select select = new Select(
                driver.findElement(fundingAccountDropdown)
        );

        if (select.getOptions().isEmpty()) {
            throw new RuntimeException(
                    "No existing funding account is available"
            );
        }

        select.selectByIndex(0);
    }

    // Submit account creation request
    public void clickOpenAccountButton() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        openAccountButton
                )
        ).click();
    }

    // Verify account creation success
    public boolean isAccountCreated() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        successMessage
                )
        ).isDisplayed();
    }

    // Get newly created account number
    public String getNewAccountNumber() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        newAccountNumber
                )
        ).getText();
    }
}
