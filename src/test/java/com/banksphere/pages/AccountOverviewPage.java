
package com.banksphere.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.banksphere.config.ConfigReader;

public class AccountOverviewPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By accountTable = By.id("accountTable");

    private By accountRows =
            By.cssSelector("#accountTable tbody tr");

    public AccountOverviewPage(WebDriver driver) {

        this.driver = driver;

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(
                        ConfigReader.getIntProperty("explicitWait")
                )
        );
    }

    public boolean isAccountOverviewDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        accountTable
                )
        ).isDisplayed();
    }

    public String getFirstAccountNumber() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        accountRows
                )
        );

        List<WebElement> rows =
                driver.findElements(accountRows);

        if (rows.isEmpty()) {
            throw new RuntimeException(
                    "No account rows found in Account Overview"
            );
        }

        return rows.get(0)
                .findElement(By.cssSelector("td:nth-child(1)"))
                .getText()
                .trim();
    }

    public String getFirstAccountBalance() {

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        accountRows
                )
        );

        List<WebElement> rows =
                driver.findElements(accountRows);

        if (rows.isEmpty()) {
            throw new RuntimeException(
                    "No account rows found in Account Overview"
            );
        }

        return rows.get(0)
                .findElement(By.cssSelector("td:nth-child(2)"))
                .getText()
                .trim();
    }
}
