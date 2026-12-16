// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.board;

import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.queries.EnumParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.GetCommentsSort;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.ApiParam;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.UserActor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.actors.ServiceActor;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.VkApiClient;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.responses.GetCommentsResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class BoardGetCommentsQuery extends AbstractQueryBuilder<BoardGetCommentsQuery, GetCommentsResponse>
{
    public BoardGetCommentsQuery(final VkApiClient client, final ServiceActor actor, final Long groupId, final Integer topicId) {
        super(client, "board.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
        this.topicId(topicId);
    }
    
    public BoardGetCommentsQuery(final VkApiClient client, final ServiceActor actor) {
        super(client, "board.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
    }
    
    public BoardGetCommentsQuery(final VkApiClient client, final UserActor actor, final Long groupId, final Integer topicId) {
        super(client, "board.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.topicId(topicId);
    }
    
    public BoardGetCommentsQuery(final VkApiClient client, final UserActor actor) {
        super(client, "board.getComments", GetCommentsResponse.class);
        this.accessToken(actor.getAccessToken());
    }
    
    @ApiParam("group_id")
    public BoardGetCommentsQuery groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQuery, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("topic_id")
    public BoardGetCommentsQuery topicId(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQuery, R>)this).unsafeParam("topic_id", (int)value);
    }
    
    @ApiParam("need_likes")
    public BoardGetCommentsQuery needLikes(final Boolean value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQuery, R>)this).unsafeParam("need_likes", (boolean)value);
    }
    
    @ApiParam("start_comment_id")
    public BoardGetCommentsQuery startCommentId(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQuery, R>)this).unsafeParam("start_comment_id", (int)value);
    }
    
    @ApiParam("offset")
    public BoardGetCommentsQuery offset(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQuery, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public BoardGetCommentsQuery count(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQuery, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    public BoardGetCommentsQuery extended(final Boolean value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQuery, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("sort")
    public BoardGetCommentsQuery sort(final GetCommentsSort value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQuery, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @Override
    protected BoardGetCommentsQuery getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "topic_id", "access_token");
    }
}
