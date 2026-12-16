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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.newsfeed.UnsubscribeType;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class NewsfeedUnsubscribeQuery extends AbstractQueryBuilder<NewsfeedUnsubscribeQuery, OkResponse>
{
    public NewsfeedUnsubscribeQuery(final VkApiClient client, final UserActor actor, final UnsubscribeType type, final Integer itemId) {
        super(client, "newsfeed.unsubscribe", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.type(type);
        this.itemId(itemId);
    }
    
    public NewsfeedUnsubscribeQuery(final VkApiClient client, final UserActor actor) {
        super(client, "newsfeed.unsubscribe", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("type")
    public NewsfeedUnsubscribeQuery type(final UnsubscribeType value) {
        return ((AbstractQueryBuilder<NewsfeedUnsubscribeQuery, R>)this).unsafeParam("type", (EnumParam)value);
    }
    
    @ApiParam("owner_id")
    public NewsfeedUnsubscribeQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<NewsfeedUnsubscribeQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public NewsfeedUnsubscribeQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<NewsfeedUnsubscribeQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @Override
    protected NewsfeedUnsubscribeQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "type", "access_token");
    }
}
