// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.oauth;

import java.util.Arrays;
import java.util.Collection;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.GroupAuthResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class OAuthGroupAuthorizationCodeFlowQuery extends AbstractQueryBuilder<OAuthGroupAuthorizationCodeFlowQuery, GroupAuthResponse>
{
    public OAuthGroupAuthorizationCodeFlowQuery(final VkApiClient client, final String endpoint, final Integer clientId, final String clientSecret, final String redirectUri, final String code) {
        super(client, endpoint, "access_token", GroupAuthResponse.class);
        this.clientId(clientId);
        this.clientSecret(clientSecret);
        this.redirectUri(redirectUri);
        this.code(code);
    }
    
    public OAuthGroupAuthorizationCodeFlowQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<OAuthGroupAuthorizationCodeFlowQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    public OAuthGroupAuthorizationCodeFlowQuery clientSecret(final String value) {
        return ((AbstractQueryBuilder<OAuthGroupAuthorizationCodeFlowQuery, R>)this).unsafeParam("client_secret", value);
    }
    
    public OAuthGroupAuthorizationCodeFlowQuery redirectUri(final String value) {
        return ((AbstractQueryBuilder<OAuthGroupAuthorizationCodeFlowQuery, R>)this).unsafeParam("redirect_uri", value);
    }
    
    public OAuthGroupAuthorizationCodeFlowQuery code(final String value) {
        return ((AbstractQueryBuilder<OAuthGroupAuthorizationCodeFlowQuery, R>)this).unsafeParam("code", value);
    }
    
    @Override
    protected OAuthGroupAuthorizationCodeFlowQuery getThis() {
        return this;
    }
    
    @Override
    protected Collection<String> essentialKeys() {
        return Arrays.asList("client_id", "client_secret", "redirect_uri", "code");
    }
}
