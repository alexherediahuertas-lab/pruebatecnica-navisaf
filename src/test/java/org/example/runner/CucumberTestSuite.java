package org.example.runner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(features = "src/test/resources/features/",
        plugin = {"pretty", "json:target/cucumber/cucumber.json"},
        glue = "org.example.stepdefinition",
        tags = "@CRUD",
        snippets = CucumberOptions.SnippetType.CAMELCASE)
public class CucumberTestSuite {

}

