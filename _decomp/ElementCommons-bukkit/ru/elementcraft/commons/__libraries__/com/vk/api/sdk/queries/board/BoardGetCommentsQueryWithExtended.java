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
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.board.responses.GetCommentsExtendedResponse;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client.AbstractQueryBuilder;

public class BoardGetCommentsQueryWithExtended extends AbstractQueryBuilder<BoardGetCommentsQueryWithExtended, GetCommentsExtendedResponse>
{
    public BoardGetCommentsQueryWithExtended(final VkApiClient client, final ServiceActor actor, final Long groupId, final Integer topicId) {
        super(client, "board.getComments", GetCommentsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.clientSecret(actor.getClientSecret());
        this.groupId(groupId);
        this.topicId(topicId);
        this.extended(true);
    }
    
    public BoardGetCommentsQueryWithExtended(final VkApiClient client, final UserActor actor, final Long groupId, final Integer topicId) {
        super(client, "board.getComments", GetCommentsExtendedResponse.class);
        this.accessToken(actor.getAccessToken());
        this.groupId(groupId);
        this.topicId(topicId);
        this.extended(true);
    }
    
    @ApiParam("group_id")
    public BoardGetCommentsQueryWithExtended groupId(final Long value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQueryWithExtended, R>)this).unsafeParam("group_id", value);
    }
    
    @ApiParam("topic_id")
    public BoardGetCommentsQueryWithExtended topicId(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQueryWithExtended, R>)this).unsafeParam("topic_id", (int)value);
    }
    
    @ApiParam("need_likes")
    public BoardGetCommentsQueryWithExtended needLikes(final Boolean value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQueryWithExtended, R>)this).unsafeParam("need_likes", (boolean)value);
    }
    
    @ApiParam("start_comment_id")
    public BoardGetCommentsQueryWithExtended startCommentId(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQueryWithExtended, R>)this).unsafeParam("start_comment_id", (int)value);
    }
    
    @ApiParam("offset")
    public BoardGetCommentsQueryWithExtended offset(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQueryWithExtended, R>)this).unsafeParam("offset", (int)value);
    }
    
    @ApiParam("count")
    public BoardGetCommentsQueryWithExtended count(final Integer value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQueryWithExtended, R>)this).unsafeParam("count", (int)value);
    }
    
    @ApiParam("extended")
    protected BoardGetCommentsQueryWithExtended extended(final Boolean value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQueryWithExtended, R>)this).unsafeParam("extended", (boolean)value);
    }
    
    @ApiParam("sort")
    public BoardGetCommentsQueryWithExtended sort(final GetCommentsSort value) {
        return ((AbstractQueryBuilder<BoardGetCommentsQueryWithExtended, R>)this).unsafeParam("sort", (EnumParam)value);
    }
    
    @Override
    protected BoardGetCommentsQueryWithExtended getThis() {
        return this;
    }
    
    @Override
    protected List<String> essentialKeys() {
        return Arrays.asList("group_id", "topic_id", "access_token");
    }
}
