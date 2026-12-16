// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.storage;

import java.util.Collection;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.Utils;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class StorageGetKeysQuery extends AbstractQueryBuilder<StorageGetKeysQuery, List<String>>
{
    public StorageGetKeysQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "storage.getKeys", Utils.buildParametrizedType(List.class, String.class));
        this.accessToken(actor.getAccessToken());
    }
    
    public StorageGetKeysQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "storage.getKeys", Utils.buildParametrizedType(List.class, String.class));
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public StorageGetKeysQuery(final VkApiClient client, final UserActor actor) {
        super(client, "storage.getKeys", Utils.buildParametrizedType(List.class, String.class));
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public StorageGetKeysQuery userId(final Long value) {
        return ((AbstractQueryBuilder<StorageGetKeysQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("offset")
    public StorageGetKeysQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<StorageGetKeysQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public StorageGetKeysQuery count(final Integer value) {
        return ((AbstractQueryBuilder<StorageGetKeysQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @Override
    protected StorageGetKeysQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("access_token");
    }
}
