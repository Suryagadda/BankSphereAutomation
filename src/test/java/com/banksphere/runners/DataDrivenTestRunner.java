package com.banksphere.runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "src/test/resources/features/datadriven",

        glue = {
                "com.banksphere.stepdefinitions",
                "com.banksphere.hooks"
        },

        tags = "@datadriven",

        plugin = {
                "pretty",
                "html:target/cucumber-reports/datadriven-report.html",
                "json:target/cucumber-reports/datadriven-report.json",
                "junit:target/cucumber-reports/datadriven-report.xml",
                "rerun:target/cucumber-reports/datadriven-failed-scenarios.txt"
        },

        monochrome = true
)

public class DataDrivenTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {

        return super.scenarios();
    }
}