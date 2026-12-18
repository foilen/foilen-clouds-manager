package com.foilen.clouds.manager.azureclient.model;

import java.util.Map;

public class AzureWebSiteConfigProperties extends BaseApiResponse {

    private Map<String, AzureWebSiteConfigPropertiesStorageAccount> azureStorageAccounts;

    public Map<String, AzureWebSiteConfigPropertiesStorageAccount> getAzureStorageAccounts() {
        return azureStorageAccounts;
    }

    public void setAzureStorageAccounts(Map<String, AzureWebSiteConfigPropertiesStorageAccount> azureStorageAccounts) {
        this.azureStorageAccounts = azureStorageAccounts;
    }
}
