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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketEditCommentQuery extends AbstractQueryBuilder<MarketEditCommentQuery, OkResponse>
{
    public MarketEditCommentQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer commentId) {
        super(client, "market.editComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.commentId(commentId);
    }
    
    public MarketEditCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.editComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketEditCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketEditCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public MarketEditCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<MarketEditCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("message")
    public MarketEditCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<MarketEditCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("attachments")
    public MarketEditCommentQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<MarketEditCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public MarketEditCommentQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<MarketEditCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected MarketEditCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "comment_id", "access_token");
    }
}
