package com.foilen.clouds.manager.digitaloceanclient.model;

import java.util.ArrayList;
import java.util.List;

public class DigitalOceanDomainsResponse extends BaseApiResponseWithError {

    private List<DigitalOceanDomain> domains = new ArrayList<>();

    public List<DigitalOceanDomain> getDomains() {
        return domains;
    }

    public void setDomains(List<DigitalOceanDomain> domains) {
        this.domains = domains;
    }

}
