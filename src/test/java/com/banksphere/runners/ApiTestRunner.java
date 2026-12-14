package com.banksphere.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(

        features = "src/test/resources/features/api",

        glue = {
                "com.banksphere.stepdefinitions",
                "com.banksphere.hooks"
        },

        tags = "@api and not @manual",

        plugin = {
                "pretty",
                "html:target/cucumber-reports/api-report.html",
                "json:target/cucumber-reports/api-report.json",
                "junit:target/cucumber-reports/api-report.xml",
                "rerun:target/cucumber-reports/api-failed-scenarios.txt"
        },

        monochrome = true
)

public class ApiTestRunner extends AbstractTestNGCucumberTests {

}