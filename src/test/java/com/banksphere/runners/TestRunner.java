package com.banksphere.runners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "src/test/resources/features",

        glue = {
                "com.banksphere.stepdefinitions",
                "com.banksphere.hooks"
        },

        plugin = {
                "pretty",

                "html:target/cucumber-reports/report.html",

                "json:target/cucumber-reports/report.json",

                "junit:target/cucumber-reports/report.xml",

                "rerun:target/cucumber-reports/failed-scenarios.txt"
        },

        monochrome = true

)

public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {

        return super.scenarios();
    }
}