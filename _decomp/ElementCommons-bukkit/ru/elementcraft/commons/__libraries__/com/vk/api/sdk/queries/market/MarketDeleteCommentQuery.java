// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.market;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.BoolResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class MarketDeleteCommentQuery extends AbstractQueryBuilder<MarketDeleteCommentQuery, BoolResponse>
{
    public MarketDeleteCommentQuery(final VkApiClient client, final UserActor actor, final Long ownerId, final Integer commentId) {
        super(client, "market.deleteComment", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
        this.ownerId(ownerId);
        this.commentId(commentId);
    }
    
    public MarketDeleteCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "market.deleteComment", BoolResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public MarketDeleteCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<MarketDeleteCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public MarketDeleteCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<MarketDeleteCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @Override
    protected MarketDeleteCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("owner_id", "comment_id", "access_token");
    }
}
