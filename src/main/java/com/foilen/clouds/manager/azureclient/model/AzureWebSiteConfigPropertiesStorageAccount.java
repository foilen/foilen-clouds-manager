package com.foilen.clouds.manager.azureclient.model;

public class AzureWebSiteConfigPropertiesStorageAccount extends BaseApiResponse {

    private String accountName;
    private String shareName;
    private String mountPath;

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getShareName() {
        return shareName;
    }

    public void setShareName(String shareName) {
        this.shareName = shareName;
    }

    public String getMountPath() {
        return mountPath;
    }

    public void setMountPath(String mountPath) {
        this.mountPath = mountPath;
    }
}
