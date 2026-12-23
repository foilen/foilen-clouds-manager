package com.foilen.clouds.manager.commands;

import com.foilen.clouds.manager.services.CloudAzureService;
import com.foilen.clouds.manager.services.CloudDigitalOceanService;
import com.foilen.clouds.manager.services.CloudInMemoryService;
import com.foilen.clouds.manager.services.LetsEncryptService;
import com.foilen.clouds.manager.services.model.AzureWebApp;
import com.foilen.clouds.manager.services.model.DigitalOceanDnsZone;
import com.foilen.clouds.manager.services.model.DnsZone;
import com.foilen.clouds.manager.services.model.InMemorySecretStore;
import com.foilen.clouds.manager.services.model.SecretStore;
import com.foilen.smalltools.tools.DirectoryTools;
import com.foilen.smalltools.tools.FileTools;
import com.foilen.smalltools.tools.StringTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.Option;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Optional;

@Component
public class LetsEncryptCommands {

    @Autowired
    private CloudAzureService cloudAzureService;
    @Autowired
    private CloudDigitalOceanService cloudDigitalOceanService;
    @Autowired
    private CloudInMemoryService cloudInMemoryService;
    @Autowired
    private LetsEncryptService letsEncryptService;

    @Command(description = "Update the Let's Encrypt in local files using an Azure DNS zone")
    public void letsEncryptFileAzure(
            @Option String domain,
            @Option String contactEmail,
            @Option String azureDnsZoneId,
            @Option String outDirectory,
            @Option(defaultValue = "false") boolean staging
    ) {

        Optional<DnsZone> dnsZone = cloudAzureService.dnsFindById(azureDnsZoneId);
        if (dnsZone.isEmpty()) {
            System.out.println("Unknown Dns Zone");
            return;
        }

        letsEncryptToLocalFiles(domain, contactEmail, dnsZone.get(), outDirectory, staging);

    }

    @Command(description = "Update the Let's Encrypt in local files using a DigitalOcean DNS zone")
    public void letsEncryptFileDigitalOcean(
            @Option String domain,
            @Option String contactEmail,
            @Option(description = "The name of the DigitalOcean DNS zone (ex: foilen.net)") String digitalOceanDnsZone,
            @Option String outDirectory,
            @Option(defaultValue = "false") boolean staging
    ) {

        Optional<DigitalOceanDnsZone> dnsZone = cloudDigitalOceanService.domainList().stream()
                .filter(it -> StringTools.safeEquals(it.getName(), digitalOceanDnsZone))
                .findFirst();
        if (dnsZone.isEmpty()) {
            System.out.println("Unknown Dns Zone");
            return;
        }

        letsEncryptToLocalFiles(domain, contactEmail, dnsZone.get(), outDirectory, staging);

    }

    @Command(description = "Update the Let's Encrypt certificate in Azure")
    public void letsEncryptUpdateAzure(
            @Option String domain,
            @Option String contactEmail,
            @Option String azureDnsZoneId,
            @Option String azureKeyVaultId,
            @Option String azureWebappId,
            @Option(defaultValue = "false") boolean staging
    ) {

        Optional<DnsZone> dnsZone = cloudAzureService.dnsFindById(azureDnsZoneId);
        if (dnsZone.isEmpty()) {
            System.out.println("Unknown Dns Zone");
            return;
        }
        Optional<SecretStore> secretStore = cloudAzureService.keyVaultFindById(azureKeyVaultId);
        if (secretStore.isEmpty()) {
            System.out.println("Unknown Secret Store");
            return;
        }
        Optional<AzureWebApp> httpsWebAppToPushCert = azureWebappId == null ? Optional.empty() : cloudAzureService.webappFindById(azureWebappId);
        letsEncryptService.update(domain, dnsZone.get(), secretStore.get(), Optional.of(httpsWebAppToPushCert.get()), staging, contactEmail);

    }

    private void letsEncryptToLocalFiles(String domain, String contactEmail, DnsZone dnsZone, String outDirectory, boolean staging) {

        String secretNamespace = domain + (staging ? "-staging" : "");

        DirectoryTools.createPath(outDirectory);

        var secretStore = new InMemorySecretStore();
        secretStore.setName("letsencrypt");

        // Add existing
        var all = cloudInMemoryService.keyVaultSecretGetAll(secretStore);
        addIfFileExists(outDirectory + "/account-keypair.pem", all, "account|keypairPem");
        addIfFileExists(outDirectory + "/caCertificate.pem", all, secretNamespace + "|caCertificatePem");
        addIfFileExists(outDirectory + "/certificate.pem", all, secretNamespace + "|certificatePem");
        addIfFileExists(outDirectory + "/privateKey.pem", all, secretNamespace + "|privateKeyPem");
        addIfFileExists(outDirectory + "/publicKey.pem", all, secretNamespace + "|publicKeyPem");
        addIfFileExists(outDirectory + "/pfxPassword.txt", all, secretNamespace + "|pfxPassword");

        letsEncryptService.update(domain, dnsZone, secretStore, Optional.empty(), staging, contactEmail);

        // Save
        all = cloudInMemoryService.keyVaultSecretGetAll(secretStore);
        FileTools.writeFile(all.get("account|keypairPem"), outDirectory + "/account-keypair.pem");
        FileTools.writeFile(all.get(secretNamespace + "|caCertificatePem"), outDirectory + "/caCertificate.pem");
        FileTools.writeFile(all.get(secretNamespace + "|certificatePem"), outDirectory + "/certificate.pem");
        FileTools.writeFile(all.get(secretNamespace + "|privateKeyPem"), outDirectory + "/privateKey.pem");
        FileTools.writeFile(all.get(secretNamespace + "|publicKeyPem"), outDirectory + "/publicKey.pem");
        FileTools.writeFile(all.get(secretNamespace + "|pfxPassword"), outDirectory + "/pfxPassword.txt");

    }

    private void addIfFileExists(String filePath, Map<String, String> all, String key) {
        if (FileTools.exists(filePath)) {
            all.put(key, FileTools.getFileAsString(filePath));
        }
    }

}
