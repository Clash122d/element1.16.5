// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class BoardEditCommentQuery extends AbstractQueryBuilder<BoardEditCommentQuery, OkResponse>
{
    public BoardEditCommentQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer topicId, final Integer commentId) {
        super(client, "board.editComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.topicId(topicId);
        this.commentId(commentId);
    }
    
    public BoardEditCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "board.editComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public BoardEditCommentQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardEditCommentQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("topic_id")
    public BoardEditCommentQuery topicId(final Integer value) {
        return ((AbstractQueryBuilder<BoardEditCommentQuery, R>)this).unsafeParam("topic_id", (int)value);
    }
    
    @ApiParam("comment_id")
    public BoardEditCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<BoardEditCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @ApiParam("message")
    public BoardEditCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<BoardEditCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("attachments")
    public BoardEditCommentQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<BoardEditCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public BoardEditCommentQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<BoardEditCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected BoardEditCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "topic_id", "comment_id", "access_token");
    }
}
