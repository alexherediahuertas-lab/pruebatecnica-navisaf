package pe.interbank.ccd.endpoint;

public enum EndpointCliente {
    API_NATURAL_PERSON_REGISTER("/customers/natural-persons"),
    API_NATURAL_PERSON_REGISTER_PIP("/v1/party-reference-data-directory-customer-ccd/natural-person/register"),

    API_NATURAL_PERSON_UPDATE("/customers/natural-persons/{customerId}"),
    API_NATURAL_PERSON_UPDATE_PIP("/v1/party-reference-data-directory-customer-ccd/natural-person/{customerId}/update"),

    API_NATURAL_PERSON_RETRIEVE("/customers/natural-persons/{customerId}"),
    API_NATURAL_PERSON_RETRIEVE_PIP("/v1/party-reference-data-directory-customer-ccd/natural-person/{customerId}/retrieve"),

    API_NATURAL_PERSON_EXTERNAL_RETRIEVE("/customers/natural-persons/by-external-code/{externalCode}"),
    API_NATURAL_PERSON_EXTERNAL_RETRIEVE_PIP("/v1/party-reference-data-directory-customer-ccd/natural-person/external-code/{externalCode}/retrieve");




    private final String endpoint;

    EndpointCliente(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getEndpoint() {
        return endpoint;
    }
}
