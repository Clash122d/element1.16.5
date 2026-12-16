// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.storage;

import java.util.Arrays;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.storage.responses.GetResponse;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StorageGetQuery extends AbstractQueryBuilder<StorageGetQuery, List<GetResponse>>
{
    public StorageGetQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "storage.get", Utils.buildParametrizedType(List.class, GetResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    public StorageGetQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "storage.get", Utils.buildParametrizedType(List.class, GetResponse.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public StorageGetQuery(final VkApiClient client, final UserActor actor) {
        super(client, "storage.get", Utils.buildParametrizedType(List.class, GetResponse.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("key")
    public StorageGetQuery key(final String value) {
        return ((AbstractQueryBuilder<StorageGetQuery, R>)this).unsafeParam("key", value);
    }
    
    @ApiParam("user_id")
    public StorageGetQuery userId(final Long value) {
        return ((AbstractQueryBuilder<StorageGetQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("keys")
    public StorageGetQuery keys(final String... value) {
        return ((AbstractQueryBuilder<StorageGetQuery, R>)this).unsafeParam("keys", value);
    }
    
    @ApiParam("keys")
    public StorageGetQuery keys(final List<String> value) {
        return ((AbstractQueryBuilder<StorageGetQuery, R>)this).unsafeParam("keys", value);
    }
    
    @Override
    protected StorageGetQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
