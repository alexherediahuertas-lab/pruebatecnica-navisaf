package pe.interbank.ccd.endpoint;
import net.serenitybdd.core.di.SerenityInfrastructure;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.util.EnvironmentVariables;
import pe.interbank.ccd.util.ConfigurationApis;
import pe.interbank.ccd.util.JavaUtil;


public class BaseUrl {

    EnvironmentVariables environmentVariables = SerenityInfrastructure.getEnvironmentVariables();

    public String getUrlAdmin() {
        return EnvironmentSpecificConfiguration.from(environmentVariables).getProperty(sendBaseUrl("environments.dev.restapi.baseurl.baseurladmin"));
    }
    public String getUrlCalendar() {
        return EnvironmentSpecificConfiguration.from(environmentVariables).getProperty(sendBaseUrl("environments.dev.restapi.baseurl.baseurlcalendar"));
    }
    public String getUrlOfficials() {
        return EnvironmentSpecificConfiguration.from(environmentVariables).getProperty(sendBaseUrl("environments.dev.restapi.baseurl.baseurlofficials"));
    }
    //CUSTOMERS
    public String getUrlLegalPersons() {
        return EnvironmentSpecificConfiguration.from(environmentVariables).getProperty(sendBaseUrl("environments.dev.restapi.baseurl.baseurllegalpersons"));
    }

    public String getUrl() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.zippopotam")));
    }
    public String getUrlCobisIn() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisIn")));
    }
    public String getUrlAdminCobisIn() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisAdminIn")));
    }
    public String getUrlAdminCobisIn2() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisAdminIn2")));
    }

    public String getUrlCustomersCobisIn1() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisCustomers1")));
    }

    public String getTerminalCobisIn1() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.terminals.terminal1")));
    }
    public String getTerminalCobisIn2() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.terminals.terminal2")));
    }

    public String getAuthOfficialsV2() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisAuthOfficialsV2")));
    }



    public String getUrlRegresIn() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.regresIn")));
    }
    public String getUrlCobisCustomer() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisCustomer")));
    }

    ////LOANS

    public String getUrlCobisLoan() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisLoan")));
    }
    public String getUrlCobisLoanV2() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisLoanV2")));
    }
    public String getLoansPostByidentifierV2() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisLoansPostByidentifierV2")));
    }
    public String getUrlAdditionalData() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisLoanAdditionalData")));
    }
    public String getUrlCobisLoanTransactionalV2() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisLoanTransactionalV2")));
    }
    public String getUrlCobisRestructuring() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisRestructuring")));
    }
    public String getUrlCobisInfraBusiness() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisInfraBusiness")));
    }
    public String getUrlCobisLoanSimulation() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisLoanSimulation")));
    }
    public String getUrlCobisLoanChangeSituation() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisLoanChangeSituation")));
    }
    public String getUrlCobisLoanBalances() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisLoanBalances")));
    }
    public String getUrlCobisLoanAmortizations() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisLoanAmortizations")));
    }
    public String getUrlCobisDisbursements() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisDisbursements")));
    }
    public String getUrlCobisProductManager() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisProductManager")));
    }
    public String getUrlAdditionalDataV2() {
        return environmentVariables.getProperty(JavaUtil.getEnvironment(sendBaseUrl("restapi.baseurl.cobisLoanAdditionalDataV2")));
    }

    public static String getBDUrl() {
        EnvironmentVariables envConf =SerenityInfrastructure.getEnvironmentVariables();
        String bdType = envConf.getProperty("bd.manager");
        String server =envConf.getProperty("bd.server");
        String bd = envConf.getProperty("bd.BD");
        String port = envConf.getProperty("bd.port");
        return "jdbc:"+bdType+"://"+server+":"+port+";database="+bd+";encrypt=true;trustServerCertificate=false;hostNameInCertificate=*.database.windows.net;loginTimeout=30;";
    }

    public String sendBaseUrl(String baseUrl){
        String variableFinal;
        String variableAmbiente= ConfigurationApis.getApiAmbiente();
        if(variableAmbiente == null){variableAmbiente="pipeline";}
        if(variableAmbiente.equalsIgnoreCase("local")){
            variableFinal=baseUrl;
        } else if (variableAmbiente.equalsIgnoreCase("dev")) {
            variableFinal="restapi.baseurl.dev";
        } else{
            variableFinal="restapi.baseurl.pipeline";
        }
        return variableFinal;
    }


}

