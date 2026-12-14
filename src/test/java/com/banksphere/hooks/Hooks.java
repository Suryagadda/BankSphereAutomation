
package com.banksphere.hooks;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.banksphere.driver.DriverFactory;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private static final Logger logger =
            LogManager.getLogger(Hooks.class);


    // BEFORE HOOK

    @Before(value = "@ui", order = 0)
    public void setUp(Scenario scenario) {

        logger.info(
                "========== UI SCENARIO STARTED: {} ==========",
                scenario.getName()
        );

        try {

            DriverFactory.initializeDriver();

            logger.info("Browser initialized successfully");

        } catch (Exception e) {

            logger.error(
                    "Browser initialization failed for scenario: {}",
                    scenario.getName(),
                    e
            );

            throw e;
        }
    }


    // AFTER HOOK

    @After(value = "@ui", order = 1000)
    public void tearDown(Scenario scenario) {

        try {

            if (scenario.isFailed()) {

                logger.error(
                        "UI scenario failed: {}",
                        scenario.getName()
                );

                captureScreenshot(scenario);

            } else {

                logger.info(
                        "UI scenario passed: {}",
                        scenario.getName()
                );
            }

        } finally {

            DriverFactory.quitDriver();

            logger.info(
                    "========== UI SCENARIO COMPLETED: {} | STATUS: {} ==========",
                    scenario.getName(),
                    scenario.getStatus()
            );
        }
    }


    // SCREENSHOT CAPTURE

    private void captureScreenshot(Scenario scenario) {

        try {

            WebDriver driver = DriverFactory.getDriver();

            byte[] screenshot =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.BYTES);

            // Create screenshot directory

            Path screenshotDirectory =
                    Path.of("target", "screenshots");

            Files.createDirectories(screenshotDirectory);

            // Create unique screenshot name

            String scenarioName =
                    scenario.getName()
                            .replaceAll("[^a-zA-Z0-9-_]", "_");

            String timestamp =
                    LocalDateTime.now().format(
                            DateTimeFormatter.ofPattern(
                                    "yyyyMMdd_HHmmss_SSS"
                            )
                    );

            String fileName =
                    scenarioName + "_" + timestamp + ".png";

            Path screenshotPath =
                    screenshotDirectory.resolve(fileName);

            // Save screenshot to file

            Files.write(screenshotPath, screenshot);

            // Attach screenshot to Cucumber report

            scenario.attach(
                    screenshot,
                    "image/png",
                    fileName
            );

            logger.info(
                    "Failure screenshot saved: {}",
                    screenshotPath.toAbsolutePath()
            );

        } catch (Exception e) {

            logger.error(
                    "Unable to capture screenshot for scenario: {}",
                    scenario.getName(),
                    e
            );
        }
    }
}
