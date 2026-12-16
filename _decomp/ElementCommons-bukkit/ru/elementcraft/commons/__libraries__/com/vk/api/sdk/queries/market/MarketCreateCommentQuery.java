// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketCreateCommentQuery extends AbstractQueryBuilder<MarketCreateCommentQuery, Integer>
{
    public MarketCreateCommentQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer itemId) {
        super(client, "market.createComment", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.itemId(itemId);
    }
    
    public MarketCreateCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.createComment", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketCreateCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketCreateCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("item_id")
    public MarketCreateCommentQuery itemId(final Integer value) {
        return ((AbstractQueryBuilder<MarketCreateCommentQuery, R>)this).unsafeParam("item_id", (int)value);
    }
    
    @ApiParam("message")
    public MarketCreateCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<MarketCreateCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("from_group")
    public MarketCreateCommentQuery fromGroup(final Boolean value) {
        return ((AbstractQueryBuilder<MarketCreateCommentQuery, R>)this).unsafeParam("from_group", (boolean)value);
    }
    
    @ApiParam("reply_to_comment")
    public MarketCreateCommentQuery replyToComment(final Integer value) {
        return ((AbstractQueryBuilder<MarketCreateCommentQuery, R>)this).unsafeParam("reply_to_comment", (int)value);
    }
    
    @ApiParam("sticker_id")
    public MarketCreateCommentQuery stickerId(final Integer value) {
        return ((AbstractQueryBuilder<MarketCreateCommentQuery, R>)this).unsafeParam("sticker_id", (int)value);
    }
    
    @ApiParam("guid")
    public MarketCreateCommentQuery guid(final String value) {
        return ((AbstractQueryBuilder<MarketCreateCommentQuery, R>)this).unsafeParam("guid", value);
    }
    
    @ApiParam("attachments")
    public MarketCreateCommentQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<MarketCreateCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public MarketCreateCommentQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<MarketCreateCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected MarketCreateCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("item_id", "owner_id", "access_token");
    }
}
