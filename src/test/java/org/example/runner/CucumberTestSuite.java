package pe.interbank.ccd.runner;

import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
import pe.interbank.ads.testing.traceability.manager.TraceabilityManager;
import pe.interbank.ads.testing.traceability.manager.config.SerenityRunner;
import pe.interbank.ads.testing.traceability.manager.exception.TraceabilityException;
import pe.interbank.ads.testing.traceability.manager.utils.RunAfter;
import pe.interbank.ads.testing.traceability.manager.utils.RunBefore;

import java.io.IOException;

@RunWith(SerenityRunner.class)
@CucumberOptions(features = "src/test/resources/features/",
        plugin = {"pretty", "json:target/cucumber/cucumber.json"},
        glue = "pe.interbank.ccd.stepdefinition",
        tags = "@ProbandoLoginEvarlarApp",
        snippets = CucumberOptions.SnippetType.CAMELCASE)
public class CucumberTestSuite  {
    private static TraceabilityManager traceabilityManager = new TraceabilityManager();

    @RunBefore
    public static void startTraceabilityProcess() throws IOException, TraceabilityException {
        traceabilityManager.startTraceabilityProcess();
    }

    @RunAfter
    public static void completeTraceabilityProcess() throws TraceabilityException {
        traceabilityManager.completeTraceabilityProcess();
    }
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
