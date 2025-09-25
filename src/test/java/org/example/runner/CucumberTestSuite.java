package org.example.runner;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(features = "src/test/resources/features/",
        plugin = {"pretty", "json:target/cucumber/cucumber.json"},
        glue = "org.example.stepdefinition",
        tags = "@CompraUnProductoYVariosProductos",
        snippets = CucumberOptions.SnippetType.CAMELCASE)
public class CucumberTestSuite {

}


//package pe.interbank.ccd.runner;
//
//import io.cucumber.junit.CucumberOptions;
//import net.serenitybdd.cucumber.CucumberWithSerenity;
//import org.junit.runner.RunWith;
//import pe.interbank.ads.config.BaseCucumberTestSuite;
//
//@RunWith(CucumberWithSerenity.class)
//
//@CucumberOptions(features = "src/test/resources/feature/",
//        plugin = {"pretty", "json:target/cucumber/cucumber.json"},
//        glue = "pe.interbank.ccd.stepdefinition",
//        tags = "@test01",
//        snippets = CucumberOptions.SnippetType.CAMELCASE)
//
//
//public class CucumberTestSuite extends BaseCucumberTestSuite {
//
//}
