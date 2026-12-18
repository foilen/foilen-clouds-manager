/*
    Foilen Clouds Manager
    https://github.com/foilen/foilen-clouds-manager
    Copyright (c) 2021-2025 Foilen (https://foilen.com)

    The MIT License
    http://opensource.org/licenses/MIT

 */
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