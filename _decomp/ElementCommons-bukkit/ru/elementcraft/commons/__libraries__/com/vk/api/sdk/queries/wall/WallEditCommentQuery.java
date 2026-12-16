// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallEditCommentQuery extends AbstractQueryBuilder<WallEditCommentQuery, OkResponse>
{
    public WallEditCommentQuery(final VkApiClient client, final UserActor actor, final Integer commentId) {
        super(client, "wall.editComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.commentId(commentId);
    }
    
    public WallEditCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.editComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallEditCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallEditCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("comment_id")
    public WallEditCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<WallEditCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("message")
    public WallEditCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<WallEditCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("attachments")
    public WallEditCommentQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<WallEditCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public WallEditCommentQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<WallEditCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected WallEditCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("comment_id", "access_token");
    }
}
