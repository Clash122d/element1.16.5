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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedUnignoreItemQuery extends AbstractQueryBuilder<NewsfeedUnignoreItemQuery, OkResponse>
{
    public NewsfeedUnignoreItemQuery(final VkApiClient client, final UserActor actor, final IgnoreItemType type) {
        super(client, "newsfeed.unignoreItem", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.type(type);
    }
    
    public NewsfeedUnignoreItemQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.unignoreItem", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("type")
    public NewsfeedUnignoreItemQuery type(final IgnoreItemType value) {
        return ((AbstractQueryBuilder<NewsfeedUnignoreItemQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("owner_id")
    public NewsfeedUnignoreItemQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<NewsfeedUnignoreItemQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public NewsfeedUnignoreItemQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedUnignoreItemQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("track_code")
    public NewsfeedUnignoreItemQuery trackCode(final String value) {
        return ((AbstractQueryBuilder<NewsfeedUnignoreItemQuery, R>)this).unsafeParam("track_code", value);
    }
    
    @Override
    protected NewsfeedUnignoreItemQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("type", "access_token");
    }
}
