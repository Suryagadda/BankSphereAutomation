package com.banksphere.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "@target/cucumber-reports/failed-scenarios.txt",

        glue = {
                "com.banksphere.stepdefinitions",
                "com.banksphere.hooks"
        },

        plugin = {
                "pretty",
                "html:target/cucumber-reports/rerun-report.html",
                "json:target/cucumber-reports/rerun-report.json"
        },

        monochrome = true

)

public class FailedTestRunner extends AbstractTestNGCucumberTests {

}