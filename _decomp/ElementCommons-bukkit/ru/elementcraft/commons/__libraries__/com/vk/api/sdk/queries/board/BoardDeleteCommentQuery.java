// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.GroupActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.responses.OkResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class BoardDeleteCommentQuery extends AbstractQueryBuilder<BoardDeleteCommentQuery, OkResponse>
{
    public BoardDeleteCommentQuery(final VkApiClient client, final GroupActor actor, final Long groupId, final Integer topicId, final Integer commentId) {
        super(client, "board.deleteComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
        this.groupId(groupId);
        this.topicId(topicId);
        this.commentId(commentId);
    }
    
    public BoardDeleteCommentQuery(final VkApiClient client, final GroupActor actor) {
        super(client, "board.deleteComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(actor.getGroupId());
    }
    
    public BoardDeleteCommentQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer topicId, final Integer commentId) {
        super(client, "board.deleteComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.topicId(topicId);
        this.commentId(commentId);
    }
    
    public BoardDeleteCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "board.deleteComment", OkResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public BoardDeleteCommentQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardDeleteCommentQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("topic_id")
    public BoardDeleteCommentQuery topicId(final Integer value) {
        return ((AbstractQueryBuilder<BoardDeleteCommentQuery, R>)this).unsafeParam("topic_id", (int)value);
    }
    
    @ApiParam("comment_id")
    public BoardDeleteCommentQuery commentId(final Integer value) {
        return ((AbstractQueryBuilder<BoardDeleteCommentQuery, R>)this).unsafeParam("comment_id", (int)value);
    }
    
    @Override
    protected BoardDeleteCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "topic_id", "comment_id", "access_token");
    }
}
