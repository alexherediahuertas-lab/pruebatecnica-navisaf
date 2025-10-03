package org.example.endpoint;

import net.serenitybdd.core.di.SerenityInfrastructure;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.util.EnvironmentVariables;

public class BaseUrl {

    EnvironmentVariables environmentVariables = SerenityInfrastructure.getEnvironmentVariables();

    public String getUrlApiReqRes() {
        return EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("restapi.baseurl");
    }
}
