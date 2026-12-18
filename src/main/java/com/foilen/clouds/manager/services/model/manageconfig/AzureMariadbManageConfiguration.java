package com.foilen.clouds.manager.services.model.manageconfig;

import com.foilen.clouds.manager.services.model.AzureMariadb;
import com.foilen.databasetools.manage.mariadb.MariadbManagerConfig;

public class AzureMariadbManageConfiguration {

    private AzureMariadb resource;
    private MariadbManagerConfig config;

    public AzureMariadb getResource() {
        return resource;
    }

    public AzureMariadbManageConfiguration setResource(AzureMariadb resource) {
        this.resource = resource;
        return this;
    }

    public MariadbManagerConfig getConfig() {
        return config;
    }

    public AzureMariadbManageConfiguration setConfig(MariadbManagerConfig config) {
        this.config = config;
        return this;
    }
}
