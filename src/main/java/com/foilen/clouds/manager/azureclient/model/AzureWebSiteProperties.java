package com.foilen.clouds.manager.azureclient.model;

public class AzureWebSiteProperties extends BaseApiResponse {

    private String customDomainVerificationId;

    public String getCustomDomainVerificationId() {
        return customDomainVerificationId;
    }

    public void setCustomDomainVerificationId(String customDomainVerificationId) {
        this.customDomainVerificationId = customDomainVerificationId;
    }
}
