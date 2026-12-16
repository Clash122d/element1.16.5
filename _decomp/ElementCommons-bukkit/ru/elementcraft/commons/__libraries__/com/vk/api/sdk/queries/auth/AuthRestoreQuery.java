// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.auth;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.auth.responses.RestoreResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AuthRestoreQuery extends AbstractQueryBuilder<AuthRestoreQuery, RestoreResponse>
{
    public AuthRestoreQuery(final VkApiClient client, final String phone, final String lastName) {
        super(client, "auth.restore", RestoreResponse.class);
        this.phone(phone);
        this.lastName(lastName);
    }
    
    public AuthRestoreQuery(final VkApiClient client) {
        super(client, "auth.restore", RestoreResponse.class);
    }
    
    public AuthRestoreQuery(final VkApiClient client, final ServiceActor actor, final String phone, final String lastName) {
        super(client, "auth.restore", RestoreResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.phone(phone);
        this.lastName(lastName);
    }
    
    public AuthRestoreQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "auth.restore", RestoreResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public AuthRestoreQuery(final VkApiClient client, final UserActor actor, final String phone, final String lastName) {
        super(client, "auth.restore", RestoreResponse.class);
        this.accessToken(actor.getAccessToken());
        this.phone(phone);
        this.lastName(lastName);
    }
    
    public AuthRestoreQuery(final VkApiClient client, final UserActor actor) {
        super(client, "auth.restore", RestoreResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("phone")
    public AuthRestoreQuery phone(final String value) {
        return ((AbstractQueryBuilder<AuthRestoreQuery, R>)this).unsafeParam("phone", value);
    }
    
    @ApiParam("last_name")
    public AuthRestoreQuery lastName(final String value) {
        return ((AbstractQueryBuilder<AuthRestoreQuery, R>)this).unsafeParam("last_name", value);
    }
    
    @Override
    protected AuthRestoreQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("phone", "last_name");
    }
}
