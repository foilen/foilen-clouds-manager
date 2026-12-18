package com.foilen.clouds.manager.services.model.manageconfig;

import com.foilen.clouds.manager.services.model.AzureWebApp;

public class AzureWebAppManageConfiguration {

    private AzureWebApp resource;

    public AzureWebApp getResource() {
        return resource;
    }

    public AzureWebAppManageConfiguration setResource(AzureWebApp resource) {
        this.resource = resource;
        return this;
    }

}
