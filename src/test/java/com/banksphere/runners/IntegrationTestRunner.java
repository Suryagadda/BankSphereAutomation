package com.banksphere.runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "src/test/resources/features/integrations",

        glue = {
                "com.banksphere.stepdefinitions",
                "com.banksphere.hooks"
        },

        tags = "@integration",

        plugin = {
                "pretty",
                "html:target/cucumber-reports/integration-report.html",
                "json:target/cucumber-reports/integration-report.json",
                "junit:target/cucumber-reports/integration-report.xml",
                "rerun:target/cucumber-reports/integration-failed-scenarios.txt"
        },

        monochrome = true
)

public class IntegrationTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {

        return super.scenarios();
    }
}