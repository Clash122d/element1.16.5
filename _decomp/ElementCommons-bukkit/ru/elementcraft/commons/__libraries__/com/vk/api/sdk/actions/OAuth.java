// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.actions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.oauth.OAuthServiceClientCredentialsFlowQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.oauth.OAuthGroupAuthorizationCodeFlowQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.oauth.OAuthUserAuthorizationCodeFlowQuery;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractAction;

public class OAuth extends AbstractAction
{
    public OAuth(final VkApiClient client) {
        super(client);
    }
    
    public OAuthUserAuthorizationCodeFlowQuery userAuthorizationCodeFlow(final Integer clientId, final String clientSecret, final String redirectUri, final String code) {
        return new OAuthUserAuthorizationCodeFlowQuery(this.getClient(), this.getClient().getOAuthEndpoint(), clientId, clientSecret, redirectUri, code);
    }
    
    public OAuthGroupAuthorizationCodeFlowQuery groupAuthorizationCodeFlow(final Integer clientId, final String clientSecret, final String redirectUri, final String code) {
        return new OAuthGroupAuthorizationCodeFlowQuery(this.getClient(), this.getClient().getOAuthEndpoint(), clientId, clientSecret, redirectUri, code);
    }
    
    public OAuthServiceClientCredentialsFlowQuery serviceClientCredentialsFlow(final Integer clientId, final String clientSecret) {
        return new OAuthServiceClientCredentialsFlowQuery(this.getClient(), this.getClient().getOAuthEndpoint(), clientId, clientSecret);
    }
}
