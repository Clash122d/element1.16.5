// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.wall;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.wall.responses.CreateCommentResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class WallCreateCommentQuery extends AbstractQueryBuilder<WallCreateCommentQuery, CreateCommentResponse>
{
    public WallCreateCommentQuery(final VkApiClient client, final GroupActor actor, final Integer postId) {
        super(client, "wall.createComment", CreateCommentResponse.class);
        this.accessToken(actor.getAccessToken());
        this.postId(postId);
    }
    
    public WallCreateCommentQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "wall.createComment", CreateCommentResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    public WallCreateCommentQuery(final VkApiClient client, final UserActor actor, final Integer postId) {
        super(client, "wall.createComment", CreateCommentResponse.class);
        this.accessToken(actor.getAccessToken());
        this.postId(postId);
    }
    
    public WallCreateCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "wall.createComment", CreateCommentResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("owner_id")
    public WallCreateCommentQuery ownerId(final Long value) {
        return ((AbstractQueryBuilder<WallCreateCommentQuery, R>)this).unsafeParam("owner_id", value);
    }
    
    @ApiParam("post_id")
    public WallCreateCommentQuery postId(final Integer value) {
        return ((AbstractQueryBuilder<WallCreateCommentQuery, R>)this).unsafeParam("post_id", (int)value);
    }
    
    @ApiParam("from_group")
    public WallCreateCommentQuery fromGroup(final Long value) {
        return ((AbstractQueryBuilder<WallCreateCommentQuery, R>)this).unsafeParam("from_group", value);
    }
    
    @ApiParam("message")
    public WallCreateCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<WallCreateCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("reply_to_comment")
    public WallCreateCommentQuery replyToComment(final Integer value) {
        return ((AbstractQueryBuilder<WallCreateCommentQuery, R>)this).unsafeParam("reply_to_comment", (int)value);
    }
    
    @ApiParam("sticker_id")
    public WallCreateCommentQuery stickerId(final Integer value) {
        return ((AbstractQueryBuilder<WallCreateCommentQuery, R>)this).unsafeParam("sticker_id", (int)value);
    }
    
    @ApiParam("guid")
    public WallCreateCommentQuery guid(final String value) {
        return ((AbstractQueryBuilder<WallCreateCommentQuery, R>)this).unsafeParam("guid", value);
    }
    
    @ApiParam("attachments")
    public WallCreateCommentQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<WallCreateCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public WallCreateCommentQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<WallCreateCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected WallCreateCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("post_id", "access_token");
    }
}
