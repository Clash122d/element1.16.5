// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.mariadb.plugin.credential.aws;

import software.amazon.awssdk.services.rds.model.GenerateAuthenticationTokenRequest;
import net.skinsrestorer.shadow.mariadb.plugin.Credential;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.regions.providers.DefaultAwsRegionProviderChain;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.rds.RdsUtilities;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import net.skinsrestorer.shadow.mariadb.HostAddress;
import java.util.Properties;

public class AwsCredentialGenerator
{
    private final String authenticationToken;
    private final String userName;
    
    public AwsCredentialGenerator(final Properties nonMappedOptions, final String userName, final HostAddress hostAddress) {
        this.userName = userName;
        final String accessKeyId = nonMappedOptions.getProperty("accessKeyId");
        final String secretKey = nonMappedOptions.getProperty("secretKey");
        final String region = nonMappedOptions.getProperty("region");
        AwsCredentialsProvider awsCredentialsProvider;
        if (accessKeyId != null && secretKey != null) {
            awsCredentialsProvider = (AwsCredentialsProvider)StaticCredentialsProvider.create((AwsCredentials)AwsBasicCredentials.create(accessKeyId, secretKey));
        }
        else {
            awsCredentialsProvider = (AwsCredentialsProvider)DefaultCredentialsProvider.builder().build();
        }
        final RdsUtilities utilities = RdsUtilities.builder().credentialsProvider(awsCredentialsProvider).region((region != null) ? Region.of(region) : new DefaultAwsRegionProviderChain().getRegion()).build();
        this.authenticationToken = utilities.generateAuthenticationToken(builder -> builder.username(userName).hostname(hostAddress.host).port(hostAddress.port).credentialsProvider(awsCredentialsProvider));
    }
    
    public Credential getToken() {
        return new Credential(this.userName, this.authenticationToken);
    }
}
