package com.foilen.clouds.manager.services.model;

import com.foilen.smalltools.tools.AbstractBasics;

public class AzureUidDnsEntry extends AbstractBasics {

    private String webappResourceGroupName;
    private String webappName;

    public String getWebappResourceGroupName() {
        return webappResourceGroupName;
    }

    public void setWebappResourceGroupName(String webappResourceGroupName) {
        this.webappResourceGroupName = webappResourceGroupName;
    }

    public String getWebappName() {
        return webappName;
    }

    public void setWebappName(String webappName) {
        this.webappName = webappName;
    }
}
