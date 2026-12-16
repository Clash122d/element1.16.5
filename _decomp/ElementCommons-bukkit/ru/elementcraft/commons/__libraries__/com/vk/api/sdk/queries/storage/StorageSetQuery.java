// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.storage;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StorageSetQuery extends AbstractQueryBuilder<StorageSetQuery, OkResponse>
{
    public StorageSetQuery(final VkApiClient client, final GroupActor actor, final String key) {
        super(client, "storage.set", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.key(key);
    }
    
    public StorageSetQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "storage.set", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public StorageSetQuery(final VkApiClient client, final ServiceActor actor, final String key) {
        super(client, "storage.set", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.key(key);
    }
    
    public StorageSetQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "storage.set", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public StorageSetQuery(final VkApiClient client, final UserActor actor, final String key) {
        super(client, "storage.set", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.key(key);
    }
    
    public StorageSetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "storage.set", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("key")
    public StorageSetQuery key(final String value) {
        return ((AbstractQueryBuilder<StorageSetQuery, R>)this).unsafeParam("key", value);
    }
    
    @ApiParam("value")
    public StorageSetQuery value(final String value) {
        return ((AbstractQueryBuilder<StorageSetQuery, R>)this).unsafeParam("value", value);
    }
    
    @ApiParam("user_id")
    public StorageSetQuery userId(final Long value) {
        return ((AbstractQueryBuilder<StorageSetQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @Override
    protected StorageSetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("key", "access_token");
    }
}
