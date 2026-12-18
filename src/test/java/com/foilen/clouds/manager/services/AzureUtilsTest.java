package com.foilen.clouds.manager.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AzureUtilsTest {

    @Test
    public void getAzIdDetails_1() {
        var details = AzureUtils.getAzIdDetails("/subscriptions/mySubId/resourceGroups/myRG/providers/Microsoft.Web/sites/myName/config");
        Assertions.assertEquals("mySubId", details.getSubscriptionId());
        Assertions.assertEquals("myRG", details.getResourceGroupName());
        Assertions.assertEquals("myName", details.getName());
    }

    @Test

    public void getAzIdDetails_2() {
        var details = AzureUtils.getAzIdDetails("/subscriptions/mySubId/resourceGroups/myRG/providers/Microsoft.Web/sites/myName");
        Assertions.assertEquals("mySubId", details.getSubscriptionId());
        Assertions.assertEquals("myRG", details.getResourceGroupName());
        Assertions.assertEquals("myName", details.getName());
    }
}