
package com.banksphere.hooks;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.banksphere.api.context.ScenarioContext;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class ApiHooks {

    private static final Logger logger =
            LogManager.getLogger(ApiHooks.class);


    // BEFORE API SCENARIO

    @Before(value = "@api", order = 1)
    public void initializeApiScenario(Scenario scenario) {

        ScenarioContext.clear();

        logger.info(
                "========== API SCENARIO STARTED: {} ==========",
                scenario.getName()
        );
    }


    // AFTER API SCENARIO

    @After(value = "@api", order = 0)
    public void cleanApiScenario(Scenario scenario) {

        try {

            if (scenario.isFailed()) {

                logger.error(
                        "API scenario failed: {}",
                        scenario.getName()
                );

            } else {

                logger.info(
                        "API scenario passed: {}",
                        scenario.getName()
                );
            }

        } finally {

            ScenarioContext.clear();

            logger.info(
                    "ScenarioContext cleared for: {}",
                    scenario.getName()
            );
        }
    }
}
