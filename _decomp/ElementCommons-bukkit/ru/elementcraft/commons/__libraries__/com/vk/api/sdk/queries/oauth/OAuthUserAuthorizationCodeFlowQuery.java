// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.oauth;

import java.util.Arrays;
import java.util.Collection;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.UserAuthResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class OAuthUserAuthorizationCodeFlowQuery extends AbstractQueryBuilder<OAuthUserAuthorizationCodeFlowQuery, UserAuthResponse>
{
    public OAuthUserAuthorizationCodeFlowQuery(final VkApiClient client, final String endpoint, final Integer clientId, final String clientSecret, final String redirectUri, final String code) {
        super(client, endpoint, "access_token", UserAuthResponse.class);
        this.clientId(clientId);
        this.clientSecret(clientSecret);
        this.redirectUri(redirectUri);
        this.code(code);
    }
    
    public OAuthUserAuthorizationCodeFlowQuery clientId(final Integer value) {
        return ((AbstractQueryBuilder<OAuthUserAuthorizationCodeFlowQuery, R>)this).unsafeParam("client_id", (int)value);
    }
    
    public OAuthUserAuthorizationCodeFlowQuery clientSecret(final String value) {
        return ((AbstractQueryBuilder<OAuthUserAuthorizationCodeFlowQuery, R>)this).unsafeParam("client_secret", value);
    }
    
    public OAuthUserAuthorizationCodeFlowQuery redirectUri(final String value) {
        return ((AbstractQueryBuilder<OAuthUserAuthorizationCodeFlowQuery, R>)this).unsafeParam("redirect_uri", value);
    }
    
    public OAuthUserAuthorizationCodeFlowQuery code(final String value) {
        return ((AbstractQueryBuilder<OAuthUserAuthorizationCodeFlowQuery, R>)this).unsafeParam("code", value);
    }
    
    @Override
    protected OAuthUserAuthorizationCodeFlowQuery getThis() {
        return this;
    }
    
    @Override
    protected Collection<String> essentialKeys() {
        return Arrays.asList("client_id", "client_secret", "redirect_uri", "code");
    }
}
