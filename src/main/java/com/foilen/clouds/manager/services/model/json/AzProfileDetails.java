package com.foilen.clouds.manager.services.model.json;

import com.foilen.smalltools.restapi.model.AbstractApiBase;

import java.util.ArrayList;
import java.util.List;

public class AzProfileDetails extends AbstractApiBase {

    private List<AzSubscription> subscriptions = new ArrayList<>();

    public List<AzSubscription> getSubscriptions() {
        return subscriptions;
    }

    public void setSubscriptions(List<AzSubscription> subscriptions) {
        this.subscriptions = subscriptions;
    }

}
