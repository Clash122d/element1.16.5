// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.users.Fields;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.GetCommentsSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.market.responses.GetCommentsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketGetCommentsQuery extends AbstractQueryBuilder<MarketGetCommentsQuery, GetCommentsResponse>
{
    public MarketGetCommentsQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer itemId) {
        super(client, "market.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.itemId(itemId);
    }
    
    public MarketGetCommentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketGetCommentsQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketGetCommentsQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public MarketGetCommentsQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetCommentsQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("need_likes")
    public MarketGetCommentsQuery needLikes(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetCommentsQuery, R>)this).unsafeParam("need_likes", (boolean)value);
    }
    
    @ApiParam("start_comment_id")
    public MarketGetCommentsQuery startCommentId(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetCommentsQuery, R>)this).unsafeParam("start_comment_id", (int)value);
    }
    
    @ApiParam("offset")
    public MarketGetCommentsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetCommentsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public MarketGetCommentsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<MarketGetCommentsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("sort")
    public MarketGetCommentsQuery sort(final GetCommentsSort value) {
        return ((AbstractQueryBuilder<MarketGetCommentsQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @ApiParam("extended")
    public MarketGetCommentsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<MarketGetCommentsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("fields")
    public MarketGetCommentsQuery fields(final Fields... value) {
        return ((AbstractQueryBuilder<MarketGetCommentsQuery, R>)this).unsafeParam("fields", (EnumParam[])value);
    }
    
    @ApiParam("fields")
    public MarketGetCommentsQuery fields(final List<Fields> value) {
        return ((AbstractQueryBuilder<MarketGetCommentsQuery, R>)this).unsafeParam("fields", value);
    }
    
    @Override
    protected MarketGetCommentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "owner_id", "access_token");
    }
}
