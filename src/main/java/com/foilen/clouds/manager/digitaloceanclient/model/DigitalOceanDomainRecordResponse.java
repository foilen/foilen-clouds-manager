package com.foilen.clouds.manager.digitaloceanclient.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DigitalOceanDomainRecordResponse extends BaseApiResponseWithError {

    @JsonProperty("domain_record")
    private DigitalOceanDomainRecord domainRecord;

    public DigitalOceanDomainRecord getDomainRecord() {
        return domainRecord;
    }

    public void setDomainRecord(DigitalOceanDomainRecord domainRecord) {
        this.domainRecord = domainRecord;
    }

}
