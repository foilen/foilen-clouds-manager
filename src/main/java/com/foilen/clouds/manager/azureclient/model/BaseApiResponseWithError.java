package com.foilen.clouds.manager.azureclient.model;

public class BaseApiResponseWithError extends BaseApiResponse {

    private Error error;

    public Error getError() {
        return error;
    }

    public void setError(Error error) {
        this.error = error;
    }

    public boolean isSuccess() {
        return error == null;
    }
    
}
