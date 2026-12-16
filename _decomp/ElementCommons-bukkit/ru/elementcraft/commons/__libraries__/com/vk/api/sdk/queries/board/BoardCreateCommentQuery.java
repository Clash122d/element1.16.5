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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class BoardCreateCommentQuery extends AbstractQueryBuilder<BoardCreateCommentQuery, Integer>
{
    public BoardCreateCommentQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer topicId) {
        super(client, "board.createComment", Integer.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.topicId(topicId);
    }
    
    public BoardCreateCommentQuery(final VkApiClient client, final UserActor actor) {
        super(client, "board.createComment", Integer.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public BoardCreateCommentQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardCreateCommentQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("topic_id")
    public BoardCreateCommentQuery topicId(final Integer value) {
        return ((AbstractQueryBuilder<BoardCreateCommentQuery, R>)this).unsafeParam("topic_id", (int)value);
    }
    
    @ApiParam("message")
    public BoardCreateCommentQuery message(final String value) {
        return ((AbstractQueryBuilder<BoardCreateCommentQuery, R>)this).unsafeParam("message", value);
    }
    
    @ApiParam("from_group")
    public BoardCreateCommentQuery fromGroup(final Boolean value) {
        return ((AbstractQueryBuilder<BoardCreateCommentQuery, R>)this).unsafeParam("from_group", (boolean)value);
    }
    
    @ApiParam("sticker_id")
    public BoardCreateCommentQuery stickerId(final Integer value) {
        return ((AbstractQueryBuilder<BoardCreateCommentQuery, R>)this).unsafeParam("sticker_id", (int)value);
    }
    
    @ApiParam("guid")
    public BoardCreateCommentQuery guid(final String value) {
        return ((AbstractQueryBuilder<BoardCreateCommentQuery, R>)this).unsafeParam("guid", value);
    }
    
    @ApiParam("attachments")
    public BoardCreateCommentQuery attachments(final String... value) {
        return ((AbstractQueryBuilder<BoardCreateCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @ApiParam("attachments")
    public BoardCreateCommentQuery attachments(final List<String> value) {
        return ((AbstractQueryBuilder<BoardCreateCommentQuery, R>)this).unsafeParam("attachments", value);
    }
    
    @Override
    protected BoardCreateCommentQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "topic_id", "access_token");
    }
}
