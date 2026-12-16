// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.apps;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.apps.SendRequestType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class AppsSendRequestQuery extends AbstractQueryBuilder<AppsSendRequestQuery, Integer>
{
    public AppsSendRequestQuery(final VkApiClient client, final UserActor actor, final Long userId) {
        super(client, "apps.sendRequest", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.userId(userId);
    }
    
    public AppsSendRequestQuery(final VkApiClient client, final UserActor actor) {
        super(client, "apps.sendRequest", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("user_id")
    public AppsSendRequestQuery userId(final Long value) {
        return ((AbstractQueryBuilder<AppsSendRequestQuery, R>)this).unsafeParam("user_id", value);
    }
    
    @ApiParam("text")
    public AppsSendRequestQuery text(final String value) {
        return ((AbstractQueryBuilder<AppsSendRequestQuery, R>)this).unsafeParam("text", value);
    }
    
    @ApiParam("type")
    public AppsSendRequestQuery type(final SendRequestType value) {
        return ((AbstractQueryBuilder<AppsSendRequestQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("name")
    public AppsSendRequestQuery name(final String value) {
        return ((AbstractQueryBuilder<AppsSendRequestQuery, R>)this).unsafeParam("name", value);
    }
    
    @ApiParam("key")
    public AppsSendRequestQuery key(final String value) {
        return ((AbstractQueryBuilder<AppsSendRequestQuery, R>)this).unsafeParam("key", value);
    }
    
    @ApiParam("separate")
    public AppsSendRequestQuery separate(final Boolean value) {
        return ((AbstractQueryBuilder<AppsSendRequestQuery, R>)this).unsafeParam("separate", (boolean)value);
    }
    
    @Override
    protected AppsSendRequestQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("user_id", "access_token");
    }
}
