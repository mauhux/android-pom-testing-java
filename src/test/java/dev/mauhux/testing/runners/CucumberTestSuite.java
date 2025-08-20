package dev.mauhux.testing.runners;

import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
import net.serenitybdd.cucumber.CucumberWithSerenity;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        plugin = {"pretty"},
        features = "src/test/resources/features",
        glue = "dev.mauhux.testing.stepDefinitions",
        tags = "@login"
)
public class CucumberTestSuite {
}
