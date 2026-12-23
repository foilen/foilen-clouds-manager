package com.foilen.clouds.manager.services;

import com.foilen.clouds.manager.CliException;
import com.foilen.clouds.manager.commands.model.RawDnsEntry;
import com.foilen.clouds.manager.services.model.*;
import com.foilen.smalltools.crypt.bouncycastle.cert.RSACertificate;
import com.foilen.smalltools.tools.AbstractBasics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class CloudService extends AbstractBasics {

    @Autowired
    private CloudAzureService cloudAzureService;
    @Autowired
    private CloudDigitalOceanService cloudDigitalOceanService;
    @Autowired
    private CloudInMemoryService cloudInMemoryService;

    private String azureKeyFullName(String namespace, String name) {
        return namespace + "--" + name;
    }

    private String inMemoryKeyFullName(String namespace, String name) {
        return namespace + "|" + name;
    }

    public List<RawDnsEntry> dnsListEntries(DnsZone dnsZone) {

        switch (dnsZone.getProvider()) {
            case AZURE:
                return cloudAzureService.dnsZoneEntryList((AzureDnsZone) dnsZone);
            case DIGITAL_OCEAN:
                return cloudDigitalOceanService.dnsZoneEntryList((DigitalOceanDnsZone) dnsZone);
        }

        throw new CliException("Unknown provider");
    }

    public void dnsSetEntry(DnsZone dnsZone, RawDnsEntry rawDnsEntry) {

        switch (dnsZone.getProvider()) {
            case AZURE:
                cloudAzureService.dnsSetEntry((AzureDnsZone) dnsZone, rawDnsEntry.getName(), rawDnsEntry.getType(), Collections.singletonList(rawDnsEntry));
                return;
            case DIGITAL_OCEAN:
                cloudDigitalOceanService.dnsSetEntry((DigitalOceanDnsZone) dnsZone, rawDnsEntry);
                return;
        }

        throw new CliException("Unknown provider");

    }

    public void pushCertificate(String hostname, WebApp httpsWebApp, RSACertificate caRsaCertificate, RSACertificate rsaCertificate, String pfxPassword) {

        switch (httpsWebApp.getProvider()) {
            case AZURE:
                cloudAzureService.webAppServicePushCertificate(hostname, (AzureWebApp) httpsWebApp, caRsaCertificate, rsaCertificate, pfxPassword);
                return;
        }

        throw new CliException("Unknown provider");
    }

    public String secretGetAsText(SecretStore secretStore, String namespace, String name) {

        switch (secretStore.getProvider()) {
            case AZURE:
                return cloudAzureService.keyVaultSecretGetAsText((AzureKeyVault) secretStore, azureKeyFullName(namespace, name));
            case IN_MEMORY:
                return cloudInMemoryService.keyVaultSecretGetAsText((InMemorySecretStore) secretStore, inMemoryKeyFullName(namespace, name));
        }

        throw new CliException("Unknown provider");
    }

    public void secretSetAsTextOrFail(SecretStore secretStore, String namespace, String name, String value) {

        switch (secretStore.getProvider()) {
            case AZURE:
                cloudAzureService.keyVaultSecretSetAsTextOrFail((AzureKeyVault) secretStore, azureKeyFullName(namespace, name), value);
                return;
            case IN_MEMORY:
                cloudInMemoryService.keyVaultSecretSetAsTextOrFail((InMemorySecretStore) secretStore, inMemoryKeyFullName(namespace, name), value);
                return;
        }

        throw new CliException("Unknown provider");

    }

}
