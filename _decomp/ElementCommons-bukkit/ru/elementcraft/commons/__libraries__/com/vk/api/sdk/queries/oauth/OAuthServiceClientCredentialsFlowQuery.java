// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.oauth;

import java.util.Arrays;
import java.util.Collection;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.ServiceClientCredentialsFlowResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class OAuthServiceClientCredentialsFlowQuery extends AbstractQueryBuilder<OAuthServiceClientCredentialsFlowQuery, ServiceClientCredentialsFlowResponse>
{
    public OAuthServiceClientCredentialsFlowQuery(final VkApiClient client, final String endpoint, final Integer clientId, final String clientSecret) {
        super(client, endpoint, "access_token", ServiceClientCredentialsFlowResponse.class);
        this.clientId(clientId);
        this.clientSecret(clientSecret);
        this.grantType("client_credentials");
    }
    
    public OAuthServiceClientCredentialsFlowQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<OAuthServiceClientCredentialsFlowQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    public OAuthServiceClientCredentialsFlowQuery clientSecret(final String value) {
        return ((AbstractQueryBuilder<OAuthServiceClientCredentialsFlowQuery, R>)this).unsafeParam("client_secret", value);
    }
    
    OAuthServiceClientCredentialsFlowQuery grantType(final String value) {
        return ((AbstractQueryBuilder<OAuthServiceClientCredentialsFlowQuery, R>)this).unsafeParam("grant_type", value);
    }
    
    @Override
    protected OAuthServiceClientCredentialsFlowQuery getThis() {
        return this;
    }
    
    @Override
    protected Collection<String> essentialKeys() {
        return Arrays.asList("client_id", "client_secret");
    }
}
