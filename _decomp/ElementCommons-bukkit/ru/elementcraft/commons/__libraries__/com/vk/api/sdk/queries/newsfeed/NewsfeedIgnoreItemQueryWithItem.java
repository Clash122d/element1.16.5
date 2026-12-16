// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.newsfeed;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.IgnoreItemType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.responses.IgnoreItemResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedIgnoreItemQueryWithItem extends AbstractQueryBuilder<NewsfeedIgnoreItemQueryWithItem, IgnoreItemResponse>
{
    public NewsfeedIgnoreItemQueryWithItem(final VkApiClient client, final UserActor actor, final IgnoreItemType type) {
        super(client, "newsfeed.ignoreItem", IgnoreItemResponse.class);
        this.accessToken(actor.getAccessToken());
        this.type(type);
    }
    
    @ApiParam("type")
    public NewsfeedIgnoreItemQueryWithItem type(final IgnoreItemType value) {
        return ((AbstractQueryBuilder<NewsfeedIgnoreItemQueryWithItem, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("owner_id")
    public NewsfeedIgnoreItemQueryWithItem ownerId(final Long value) {
        return ((AbstractQueryBuilder<NewsfeedIgnoreItemQueryWithItem, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public NewsfeedIgnoreItemQueryWithItem itemId(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedIgnoreItemQueryWithItem, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @Override
    protected NewsfeedIgnoreItemQueryWithItem getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("type", "access_token");
    }
}
