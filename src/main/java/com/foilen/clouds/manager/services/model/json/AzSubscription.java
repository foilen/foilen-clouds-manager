package com.foilen.clouds.manager.services.model.json;

import com.foilen.smalltools.restapi.model.AbstractApiBase;

public class AzSubscription extends AbstractApiBase {

    private String id;
    private String name;
    private String tenantId;
    private AzSubscriptionUser user;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTenantId() {
        return tenantId;
    }

    public void setTenantId(String tenantId) {
        this.tenantId = tenantId;
    }

    public AzSubscriptionUser getUser() {
        return user;
    }

    public void setUser(AzSubscriptionUser user) {
        this.user = user;
    }

}
