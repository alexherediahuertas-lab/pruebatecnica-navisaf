package org.example.endpoint;
public enum Endpoint {

    //--------------- ENPOINTS USER ------------ //
    API_CREATE_USER(""),
    API_GET_USER_BY_ID("/{userId}"),
    API_UPDATE_USER("/{userId}"),
    API_DELETE_USER("/{userId}");

    private final String endpoint;
    Endpoint(String endpoint) {
        this.endpoint = endpoint;
    }

    public String getEndpoint() {
        return endpoint;
    }
}
