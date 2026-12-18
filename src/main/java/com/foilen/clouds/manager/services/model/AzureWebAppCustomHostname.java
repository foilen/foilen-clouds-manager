package com.foilen.clouds.manager.services.model;

import com.foilen.smalltools.tools.AbstractBasics;

public class AzureWebAppCustomHostname extends AbstractBasics {

    private String domainName;
    private boolean createCertificate;

    public String getDomainName() {
        return domainName;
    }

    public void setDomainName(String domainName) {
        this.domainName = domainName;
    }

    public boolean isCreateCertificate() {
        return createCertificate;
    }

    public void setCreateCertificate(boolean createCertificate) {
        this.createCertificate = createCertificate;
    }

}
