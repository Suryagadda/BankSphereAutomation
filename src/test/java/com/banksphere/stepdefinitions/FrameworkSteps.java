
package com.banksphere.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class FrameworkSteps {

    private boolean frameworkInitialized = false;

    @Given("BankSphere framework is initialized")
    public void initializeFramework() {

        frameworkInitialized = true;

        System.out.println(
                "BankSphere Framework Initialized"
        );
    }

    @Then("framework should be ready for execution")
    public void verifyFramework() {

        Assert.assertTrue(
                frameworkInitialized,
                "Framework initialization failed"
        );

        System.out.println(
                "Framework is Ready!"
        );
    }
}
