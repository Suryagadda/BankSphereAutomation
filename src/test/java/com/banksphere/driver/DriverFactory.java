
package com.banksphere.driver;

import com.banksphere.config.ConfigReader;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.HashMap;
import java.util.Map;
import java.time.Duration;

public class DriverFactory {

    private static final Logger logger =
            LogManager.getLogger(DriverFactory.class);

    private static WebDriver driver;


    public static void initializeDriver() {

        String browser =
                ConfigReader.getProperty("browser");

        try {

            switch (browser.toLowerCase()) {

                case "chrome":

                    ChromeOptions options =
                            new ChromeOptions();

                    Map<String, Object> prefs =
                            new HashMap<>();

                    // Disable Chrome password manager

                    prefs.put(
                            "credentials_enable_service",
                            false
                    );

                    prefs.put(
                            "profile.password_manager_enabled",
                            false
                    );

                    prefs.put(
                            "profile.password_manager_leak_detection",
                            false
                    );

                    // Disable autofill

                    prefs.put(
                            "autofill.profile_enabled",
                            false
                    );

                    prefs.put(
                            "autofill.credit_card_enabled",
                            false
                    );

                    options.setExperimentalOption(
                            "prefs",
                            prefs
                    );

                    options.addArguments(
                            "--disable-save-password-bubble"
                    );

                    options.addArguments(
                            "--disable-notifications"
                    );

                    driver = new ChromeDriver(options);

                    break;


                case "edge":

                    driver = new EdgeDriver();

                    break;


                case "firefox":

                    driver = new FirefoxDriver();

                    break;


                default:

                    throw new IllegalArgumentException(
                            "Unsupported browser: " + browser
                    );
            }

            driver.manage().window().maximize();

            int implicitWait =
                    ConfigReader.getIntProperty("implicitWait");

            driver.manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(implicitWait)
            );

            logger.info(
                    "{} browser launched successfully",
                    browser
            );

        } catch (Exception e) {

            logger.error(
                    "Unable to initialize browser: {}",
                    browser,
                    e
            );

            throw e;
        }
    }


    public static WebDriver getDriver() {

        if (driver == null) {

            throw new IllegalStateException(
                    "Driver is not initialized!"
            );
        }

        return driver;
    }


    public static void quitDriver() {

        if (driver != null) {

            try {

                driver.quit();

                logger.info(
                        "Browser closed successfully"
                );

            } catch (Exception e) {

                logger.error(
                        "Error while closing browser",
                        e
                );

            } finally {

                driver = null;
            }
        }
    }
}
