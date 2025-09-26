package pe.interbank.ccd.endpoint;

/**
 * This class provides utility methods for common operations in Java.
 * It contains methods for loading properties, retrieving templates, queries, and variables,
 * generating random numbers and codes, converting lists to strings, and parsing data tables.
 * The methods in this class are static and can be accessed without creating an instance of the class.
 * @author Joham Romucho
 */
public enum Endpoint {

    //--------------- ENPOINTS ADMIN ------------ //

    API_AUTHENTICATION_ROLE("/system-auth/authentication-role"),
    API_AUTHENTICATION_ROLE_PIP("/v1/issued-device-administration-ccd/access-token-oauth2/create"),
    API_AUTHENTICATION_ROLE_VERSION_DOS("/auth/authentication"),
    API_AUTHENTICATION_ROLE_SELECTION("/auth/authentication/role-selection"),
    API_OFFICIALS("/admin/officials"),
    API_OFFICIALS_INFORMATION_PIP("/v1/employee-access-ccd/official/full-information/retrieve"),
    API_LOGIN_USERS_CREATE("/admin/login-users"),
    API_LOGIN_USERS_CREATE_PIP("/v1/employee-access-ccd/official/office-assignment/create"),
    API_OFFICE_ASSIGMENT_DELETE("/admin/login-users"),
    API_OFFICE_ASSIGMENT_DELETE_PIP("/v1/employee-access-ccd/official/office-assignment/execute"),
    API_SYSTEM_PARAMETERS("/admin/system-parameters"),
    API_SYSTEM_PARAMETERS_PIP("/v1/systems-administration-ccd/parameters/retrieve"),
    API_USER_ROLES("/admin/user-roles/{login}"),
    API_USER_ROLES_PIP(""),
    API_OFFICERS("/admin/officers"),
    API_OFFICERS_PIP(""),
    API_OFFICERS_UPDATE("/admin/officers/{officerCode}"),
    API_OFFICERS_UPDATE_PIP(""),
    //--------------- FIN: ENPOINTS ADMIN PRESENTE EN CATALOGO------------ //


    ///party-reference-data-directory-customer-ccd
    API_CUSTOMER_ADDITIONAL_DATA("/customers/{customerId}/additional-data"),
    API_CUSTOMER_ADDITIONAL_DATA_PIP("/v1/party-reference-data-directory-customer-ccd/customer/{customerId}/additional-data/create"),
    API_CUSTOMER_UPDATE_DATA("/customers/{customerId}/additional-data/{additionalDataId}"),
    API_CUSTOMER_UPDATE_DATA_PIP("/v1/party-reference-data-directory-customer-ccd/customer/{customerId}/additional-data/{additionalDataId}/update"),

    ////LOANS

    API_LOANS_BANKING_PRODUCTS("/banking-products/{module}"),
    API_LOANS_BANKING_PRODUCTS_PIP("/v1/product-directory-ccd/corporate-loan/all-information/{moduleId}/retrieve"),
    API_LOANS_CURRENCIES("/banking-products/currencies"),
    API_LOANS_MANAGED_PROCESSES("/banking-products/managed-processes"),



    //--------------- ENPOINT CARTERA PRESENTE EN CATALOGO------------ //

    API_DISBURSEMENTS("/loans/disbursements"),
    API_DISBURSEMENTS_INITIATE_PIP("/v1/disbursement-ccd/transaction/initiate"),
    API_DISBURSEMENTS_EXECUTE_PIP("/v1/disbursement-ccd/transaction/execute"),
    API_RECORD_DISBURSEMENTS("/loans/record-disbursements"),
    API_RECORD_DISBURSEMENTS_PIP("/v1/disbursement-ccd/transaction/capture"),
    API_LIQUIDATE_DISBURSEMENTS("/loans/liquidate-disbursements"),
    API_LIQUIDATE_DISBURSEMENTS_PIP("/v1/disbursement-ccd/transaction/execute"),
    API_LOANS_PAYMENT("/loans/payments"),
    API_LOANS_PAYMENT_SIMPLE("/loans/payments"),
    API_LOANS_PAYMENT_PIP("/v1/payment-execution-ccd/loan-payment/initiate"),
    API_LOANS_GET_PAYMENT_DETAIL("/loans/{LoanNumber}/payment-details"),
    API_LOANS_GET_PAYMENT_DETAIL_PIP("/v1/payment-execution-ccd/loan-payment/{LoanNumber}/payment-details/retrieve"),
    API_LOANS_GET_NEXT_PAYMENT("/loans/{LoanNumber}/next-payment"),
    API_LOANS_GET_NEXT_PAYMENT_PIP("/v1/payment-execution-ccd/loan-payment/{LoanNumber}/next-payment/retrieve"),
    API_LOANS("/loans"),
    API_LOANS_PIP("/loans"),
    API_LOANS_RETRIEVE_PIP("/v1/corporate-loan-ccd/arrangement/retrieve"),
    API_LOANS_INITIATE_PIP("/v1/corporate-loan-ccd/arrangement/initiate"),
    API_LOANS_ACTIVE_BY_IDENTIFIER("/loans/active/by-identifier"),
    API_LOANS_ACTIVE_BY_IDENTIFIER_PIP("/v1/corporate-loan-ccd/active-arrangement/update"),
    API_LOANS_BY_IDENTIFIER("/loans/by-identifier"),
    API_LOANS_BY_IDENTIFIER_RETRIEVE_PIP("/v1/corporate-loan-ccd/arrangement/details/retrieve"),
    API_LOANS_BY_IDENTIFIER_UPDATE_PIP("/v1/corporate-loan-ccd/arrangement/update"),
    API_REVERSE_TRANSACTIONS("/loans/transactions/reverse"),
    API_TRANSACTIONS("/loans/transactions"),
    API_TRANSACTIONS_PIP("/loans/transactions"),
    API_REVERSE_TRANSACTIONS_PIP("/v1/corporate-loan-ccd/transaction/loan-reverse/execute"),
    API_RESTRUCTURING("/loans/restructuring/async"),
    API_RESTRUCTURING_PIP("/v1/corporate-loan-ccd/loan-restructuring/execute"),
    API_SIMULATION_RESTRUCTURING("/loans/restructuring/simulation"),
    API_SIMULATION_RESTRUCTURING_PIP("/v1/corporate-loan-ccd/loan-restructuring/simulation/evaluate"),
    API_INFRA_BUSINESS("/infrastructure/async-processing/{asyncWorkOrderId}"),
    API_INFRA_BUSINESS_PIP("/v1/corporate-loan-ccd/loan-restructuring/{asyncWorkOrderId}"),
    API_LOANS_LOAN_ITEMS("/loans/by-loan-number/{LoanNumber}/items"),
    API_LOANS_LOAN_ITEMS_PIP("/v1/corporate-loan-ccd/arrangement/{LoanNumber}/additional-data/retrieve"),
    API_LOANS_SIMULATIONS("/loans/simulations"),
    API_LOANS_SIMULATIONS_PIP("/v1/corporate-loan-ccd/simulation/evaluate"),
    API_BACK_VALUE("/loans/back-value/by-identifier"),
    API_POSSIBLES_STATES("/loans/possibles-states"),
    API_POSSIBLES_STATES_PIP("/v1/corporate-loan-ccd/state-transition/retrieve"),
    API_SITUATION_CHANGES_BY_IDENTIFIER("/loans/situation-changes/by-identifier"),
    API_SITUATION_CHANGES_BY_IDENTIFIER_PIP("/v1/corporate-loan-ccd/state-transition/update"),
    API_SITUATION_CHANGES_LEGAL_BY_IDENTIFIER("/loans/situation-changes/legal/by-identifier"),
    API_SITUATION_CHANGES_LEGAL_BY_IDENTIFIER_PIP("/v1/corporate-loan-ccd/state-transition/legal/update"),
    API_SITUATION_CHANGES_PUNISHMENT_BY_IDENTIFIER("/loans/situation-changes/punishment/by-identifier"),
    API_SITUATION_CHANGES_PUNISHMENT_BY_IDENTIFIER_PIP("/v1/corporate-loan-ccd/state-transition/punishment/update"),
    API_SITUATION_CHANGES_REJECTED_BY_IDENTIFIER("/loans/situation-changes/rejected/by-identifier"),
    API_SITUATION_CHANGES_REJECTED_BY_IDENTIFIER_PIP("/v1/corporate-loan-ccd/state-transition/rejected/update"),
    API_BALANCE_POST_BY_IDENTIFIER("/loans/balances/by-identifier"),
    API_BALANCE_POST_BY_IDENTIFIER_PIP("/v1/corporate-loan-ccd/balance/retrieve"),
    API_LOANS_AMORTIZATIONS("/loans/amortizations/by-identifier"),
    API_LOANS_AMORTIZATIONS_PIP("/v1/corporate-loan-ccd/loan-payment/schedule/retrieve"),
    API_LOANS_ADDITIONAL_DATA("/loans/additional-data"),
    API_LOANS_ADDITIONAL_DATA_PIP("/v1/product-directory-ccd/corporate-loan/additional-data/retrieve"),
    API_LOANS_GENERAL_INFORMATION("/banking-products/general-information"),
    API_LOANS_GENERAL_INFORMATION_PIP("/v1/product-directory-ccd/corporate-loan/general-information/retrieve"),
    API_LOANS_ADDITIONAL_DATA_V2("/loans/additional-data/by-identifier"),
    API_LOANS_ADDITIONAL_DATA_IDENTIFIER("/loans/additional-data/by-identifier"),
    //--------------- FIN: ENPOINT CARTERA PRESENTE EN CATALOGO------------ //


    //POR DEFECTO

    API_GETALL_USER("/api/users"),
    API_GET_USER_BY_ID("/api/users/{userId}"),
    API_DELETE_USER("/api/users/{userId}"),
    API_CREATE_USER("/api/users"),
    API_UPDATE_USER("/api/users/{userId}");
    private final String endpoint;

    Endpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getEndpoint() {
        return endpoint;
    }
}
